package com.mibot.cap.phone.a11y;

import android.R;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorDescription;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.autofill.HintConstants;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.common.Scopes;
import com.mibot.cap.phone.display.AgentDisplay;
import com.mibot.cap.phone.display.FrameMath;
import com.mibot.cap.phone.display.LazyDisplay;
import com.mibot.cap.phone.shell.AsciiTextKeys;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.WebScreen;
import com.mibot.core.access.AppAccessDenied;
import com.mibot.core.access.AppAccessPolicy;
import com.mibot.core.access.AppAccessState;
import com.mibot.core.cap.phone.GesturePacing;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.cap.phone.TypingPacing;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.UntilOutcome;
import com.mibot.core.uistate.AccuracyKt;
import com.mibot.core.uistate.ActionResult;
import com.mibot.core.uistate.AfterTaskMarks;
import com.mibot.core.uistate.AppCopy;
import com.mibot.core.uistate.AppProfiles;
import com.mibot.core.uistate.AppWait;
import com.mibot.core.uistate.ChoiceOption;
import com.mibot.core.uistate.ElementLocator;
import com.mibot.core.uistate.LaunchChoice;
import com.mibot.core.uistate.LaunchChooser;
import com.mibot.core.uistate.OpenedElsewhere;
import com.mibot.core.uistate.Relocation;
import com.mibot.core.uistate.ScreenCheck;
import com.mibot.core.uistate.ScreenDiagnosis;
import com.mibot.core.uistate.ScreenEvent;
import com.mibot.core.uistate.ScreenFacts;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.uistate.ScreenPortKt;
import com.mibot.core.uistate.ScreenSnapshot;
import com.mibot.core.uistate.SystemAction;
import com.mibot.core.uistate.SystemActionResult;
import com.mibot.core.uistate.SystemCommandResult;
import com.mibot.core.uistate.TextField;
import com.mibot.core.uistate.UiElement;
import com.mibot.core.uistate.UiTreeNode;
import com.mibot.core.uistate.UiWindowTree;
import com.mibot.core.uistate.UnseenField;
import com.mibot.core.uistate.UserProfile;
import com.mibot.core.uistate.Verification;
import com.mibot.core.uistate.VisibleTextLine;
import com.mibot.core.uistate.WheelOutcome;
import com.mibot.core.visual.FrameGrid;
import com.mibot.shell.IMikaShell;
import com.openminis.app.BuildConfig;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.mibot.module.ModuleCapability;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.ShellTransparentNet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: AndroidScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 \u009a\u00032\u00020\u0001:\u0012\u0092\u0003\u0093\u0003\u0094\u0003\u0095\u0003\u0096\u0003\u0097\u0003\u0098\u0003\u0099\u0003\u009a\u0003B½\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u000b\u0012\u001a\b\u0002\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\u0014\u00128\b\u0002\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\r0\u0014\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\u0016\b\u0002\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020 0\u000b\u0012:\b\u0002\u0010!\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0014\u0012:\b\u0002\u0010$\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0014\u0012\b\b\u0002\u0010%\u001a\u00020&\u0012:\b\u0002\u0010'\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\f0\u0014\u0012\u008b\u0001\b\u0002\u0010(\u001a\u0084\u0001\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(+\u0012)\u0012'\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,\u0012\u0006\u0012\u0004\u0018\u00010-0\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(.\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0,\u0012\u0006\u0012\u0004\u0018\u00010-0)¢\u0006\u0004\b0\u00101J\u000e\u0010T\u001a\b\u0012\u0004\u0012\u00020V0UH\u0002J\u0016\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120UH\u0086@¢\u0006\u0002\u0010XJ\b\u0010Y\u001a\u00020ZH\u0002J\b\u0010[\u001a\u00020*H\u0002J\u000e\u0010\\\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010XJ\u000e\u0010]\u001a\u00020^H\u0096@¢\u0006\u0002\u0010XJ\u000e\u0010_\u001a\u00020^H\u0096@¢\u0006\u0002\u0010XJ\u0016\u0010`\u001a\u00020^2\u0006\u0010a\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010bJ\n\u0010c\u001a\u0004\u0018\u00010\u0012H\u0002J\f\u0010d\u001a\b\u0012\u0004\u0012\u00020E0eJ\u0010\u0010f\u001a\u0004\u0018\u00010gH\u0096@¢\u0006\u0002\u0010XJ\b\u0010j\u001a\u00020\fH\u0002J\u0016\u0010k\u001a\u00020\r2\u0006\u0010l\u001a\u00020*H\u0082@¢\u0006\u0002\u0010mJ\u0016\u0010n\u001a\n\u0012\u0004\u0012\u00020o\u0018\u00010UH\u0096@¢\u0006\u0002\u0010XJ\u0010\u0010p\u001a\u0004\u0018\u00010qH\u0096@¢\u0006\u0002\u0010XJ\u000e\u0010r\u001a\u00020sH\u0096@¢\u0006\u0002\u0010XJ\u0016\u0010t\u001a\u00020\f2\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0002\u0010mJ\u0016\u0010u\u001a\u00020\f2\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0002\u0010mJ(\u0010v\u001a\u00020\f2\u0006\u0010w\u001a\u00020\u00122\b\u0010x\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0002\u0010yJ\u0018\u0010z\u001a\u00020\f2\u0006\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020\u0012H\u0002J+\u0010~\u001a\u0004\u0018\u00010\u007f2\u0007\u0010\u0080\u0001\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0002\u0010yJ;\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u007f0U2\u0007\u0010\u0080\u0001\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u00122\u0007\u0010\u0082\u0001\u001a\u00020*2\u0007\u0010\u0083\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010\u0084\u0001J\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010\u0088\u0001J#\u0010\u0089\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u00122\u0007\u0010\u008c\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010\u008d\u0001J#\u0010\u008e\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u00152\u0007\u0010\u0090\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010\u0091\u0001J#\u0010\u0092\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u00122\u0007\u0010\u008c\u0001\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010\u008d\u0001J#\u0010\u0093\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u00152\u0007\u0010\u0090\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010\u0091\u0001J&\u0010\u0094\u0001\u001a\u00020\f2\u0014\u0010\u0095\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0096\u0001H\u0082@¢\u0006\u0003\u0010\u0097\u0001J>\u0010\u0098\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u0099\u0001\u001a\u00020\u00152\u0007\u0010\u009a\u0001\u001a\u00020\u00152\u0007\u0010\u009b\u0001\u001a\u00020\u00152\u0007\u0010\u009c\u0001\u001a\u00020\u00152\u0007\u0010\u0082\u0001\u001a\u00020*H\u0096@¢\u0006\u0003\u0010\u009d\u0001J<\u0010\u009e\u0001\u001a\u00030\u008a\u00012 \u0010\u009f\u0001\u001a\u001b\u0012\u0017\u0012\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0096\u00010U0U2\u0007\u0010\u0082\u0001\u001a\u00020*H\u0096@¢\u0006\u0003\u0010 \u0001J0\u0010¡\u0001\u001a\u00030\u008a\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00122\u0007\u0010¢\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010£\u0001J\u001a\u0010¤\u0001\u001a\u00020\f2\b\u0010¥\u0001\u001a\u00030¦\u0001H\u0096@¢\u0006\u0003\u0010§\u0001J\u0010\u0010¨\u0001\u001a\u00030\u008a\u0001H\u0096@¢\u0006\u0002\u0010XJ\u001a\u0010©\u0001\u001a\u00030\u008a\u00012\u0007\u0010ª\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010«\u0001J/\u0010¬\u0001\u001a\u00030\u008a\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00122\u0006\u0010}\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010\u00ad\u0001J'\u0010®\u0001\u001a\u00030\u008a\u00012\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0003\u0010\u008d\u0001J+\u0010¯\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u00152\u0007\u0010\u0090\u0001\u001a\u00020\u00152\u0006\u0010}\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010°\u0001J7\u0010±\u0001\u001a\u0005\u0018\u00010\u008a\u00012\b\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010\u0019\u001a\u00030´\u00012\u0007\u0010µ\u0001\u001a\u00020\u00152\u0006\u0010}\u001a\u00020\u0012H\u0082@¢\u0006\u0003\u0010¶\u0001J\u0013\u0010·\u0001\u001a\u00020\f2\b\u0010²\u0001\u001a\u00030³\u0001H\u0002J\u001c\u0010¸\u0001\u001a\u00020\f2\b\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010\u0019\u001a\u00030´\u0001H\u0002J\u001c\u0010¹\u0001\u001a\u00020\f2\u0007\u0010{\u001a\u00030³\u00012\b\u0010º\u0001\u001a\u00030³\u0001H\u0002J#\u0010»\u0001\u001a\u00030\u008a\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u00152\u0007\u0010\u0090\u0001\u001a\u00020\u0015H\u0096@¢\u0006\u0003\u0010\u0091\u0001J$\u0010¼\u0001\u001a\u00030\u008a\u00012\u0006\u0010}\u001a\u00020\u00122\t\b\u0002\u0010½\u0001\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010¾\u0001J\u0019\u0010¿\u0001\u001a\u0004\u0018\u00010\u00152\u0006\u0010}\u001a\u00020\u0012H\u0002¢\u0006\u0003\u0010À\u0001J\u001e\u0010Á\u0001\u001a\u0005\u0018\u00010³\u00012\u0007\u0010\u008f\u0001\u001a\u00020\u00152\u0007\u0010\u0090\u0001\u001a\u00020\u0015H\u0002J2\u0010Â\u0001\u001a\u0018\u0012\u0005\u0012\u00030Ã\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020V0U\u0018\u00010\u0096\u00012\b\u0010²\u0001\u001a\u00030³\u00012\u0007\u0010\u0019\u001a\u00030´\u0001H\u0002J%\u0010Ä\u0001\u001a\u0005\u0018\u00010\u008a\u00012\b\u0010²\u0001\u001a\u00030³\u00012\u0006\u0010}\u001a\u00020\u0012H\u0082@¢\u0006\u0003\u0010Å\u0001J\u001b\u0010Æ\u0001\u001a\u00030\u008a\u00012\t\b\u0002\u0010½\u0001\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010bJ\u0012\u0010Ç\u0001\u001a\u00020\u00152\u0007\u0010ª\u0001\u001a\u00020\u0015H\u0002J\u0007\u0010È\u0001\u001a\u00020\fJ\u0011\u0010É\u0001\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010UH\u0002J\f\u0010Ê\u0001\u001a\u0005\u0018\u00010Ã\u0001H\u0002J\"\u0010Ë\u0001\u001a\u00030\u008a\u00012\u0006\u0010\"\u001a\u00020\u00122\u0007\u0010Ì\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010¾\u0001J+\u0010Í\u0001\u001a\u00030\u008a\u00012\u0006\u0010\"\u001a\u00020\u00122\u0007\u0010Î\u0001\u001a\u00020\u00152\u0007\u0010Ì\u0001\u001a\u00020\fH\u0096@¢\u0006\u0003\u0010Ï\u0001J+\u0010Ð\u0001\u001a\u00020/2\u0006\u0010\"\u001a\u00020\u00122\t\u0010Î\u0001\u001a\u0004\u0018\u00010\u00152\u0006\u0010+\u001a\u00020*H\u0096@¢\u0006\u0003\u0010Ñ\u0001J!\u0010Ò\u0001\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0003\u0010Ó\u0001J,\u0010Ô\u0001\u001a\u00030\u008a\u00012\u0006\u0010\"\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010\u00152\u0007\u0010Ì\u0001\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010Õ\u0001J!\u0010Ö\u0001\u001a\u00030\u008a\u00012\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010}\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010\u008d\u0001J\u001b\u0010×\u0001\u001a\u00030\u008a\u00012\b\u0010Ø\u0001\u001a\u00030Ù\u0001H\u0086@¢\u0006\u0003\u0010Ú\u0001JQ\u0010Û\u0001\u001a\u00030\u008a\u00012\u0006\u0010\"\u001a\u00020\u00122\t\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010Ý\u0001\u001a\u0004\u0018\u00010\u00122\t\b\u0002\u0010Þ\u0001\u001a\u00020\f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00152\t\b\u0002\u0010ß\u0001\u001a\u00020*H\u0082@¢\u0006\u0003\u0010à\u0001J7\u0010á\u0001\u001a\u00030\u008a\u00012\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00152\t\u0010Ü\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010Ý\u0001\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0003\u0010â\u0001J#\u0010ã\u0001\u001a\u00030ä\u00012\u0006\u0010#\u001a\u00020\u00152\t\u0010å\u0001\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0003\u0010æ\u0001J1\u0010ç\u0001\u001a\u0017\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0096\u0001\u0018\u00010U2\u0006\u0010\"\u001a\u00020\u00122\t\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0012H\u0002J1\u0010è\u0001\u001a\u00030\u008a\u00012\t\u0010é\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010ê\u0001\u001a\u0004\u0018\u00010\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0003\u0010\u00ad\u0001J!\u0010ë\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010é\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010ê\u0001\u001a\u0004\u0018\u00010\u0012H\u0002J!\u0010ì\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010é\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010ê\u0001\u001a\u0004\u0018\u00010\u0012H\u0002J\u001d\u0010í\u0001\u001a\u00020\u00122\t\u0010î\u0001\u001a\u0004\u0018\u00010\u00122\u0007\u0010ï\u0001\u001a\u00020\u0012H\u0002J\u000f\u0010ð\u0001\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010XJ\"\u0010ñ\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0096\u00010UH\u0096@¢\u0006\u0002\u0010XJ\u001b\u0010ò\u0001\u001a\u00030ó\u00012\b\u0010é\u0001\u001a\u00030ô\u0001H\u0096@¢\u0006\u0003\u0010õ\u0001J!\u0010ö\u0001\u001a\u00030ó\u00012\u000e\u0010÷\u0001\u001a\t\u0012\u0005\u0012\u00030ø\u00010UH\u0096@¢\u0006\u0003\u0010ù\u0001J\u001d\u0010ú\u0001\u001a\u00020\u00122\t\u0010î\u0001\u001a\u0004\u0018\u00010\u00122\u0007\u0010ï\u0001\u001a\u00020\u0012H\u0002J+\u0010û\u0001\u001a\u00030ü\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u00122\u0007\u0010\u008c\u0001\u001a\u00020\u00122\u0006\u0010x\u001a\u00020\u0012H\u0096@¢\u0006\u0003\u0010\u00ad\u0001J\u000b\u0010ý\u0001\u001a\u0004\u0018\u00010\u0012H\u0002J\u001f\u0010þ\u0001\u001a\u0005\u0018\u00010ÿ\u00012\u0006\u0010\"\u001a\u00020\u00122\t\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0012H\u0002J\u001e\u0010\u0080\u0002\u001a\u0004\u0018\u00010\u00122\u0006\u0010\"\u001a\u00020\u00122\t\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0012H\u0002J\u0012\u0010\u0083\u0002\u001a\u00020\f2\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0002J\u0014\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u00122\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0002J\"\u0010\u0088\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120U0\u0087\u0002H\u0096@¢\u0006\u0002\u0010XJ\u001e\u0010\u0089\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120U\u0018\u00010\u0087\u0002H\u0002J\u0016\u0010\u008a\u0002\u001a\t\u0012\u0005\u0012\u00030\u008b\u00020UH\u0096@¢\u0006\u0002\u0010XJ\u0012\u0010\u008d\u0002\u001a\u00020\u00152\u0007\u0010\u008e\u0002\u001a\u00020\u0015H\u0002J=\u0010\u008f\u0002\u001a\u00030\u008a\u00012\u000b\b\u0002\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u00122\u001d\u0010é\u0001\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,\u0012\u0006\u0012\u0004\u0018\u00010-0\u000bH\u0082@¢\u0006\u0003\u0010\u0091\u0002J\f\u0010«\u0002\u001a\u0005\u0018\u00010\u0093\u0002H\u0002J\u0012\u0010¬\u0002\u001a\u00020\r2\u0007\u0010\u00ad\u0002\u001a\u00020*H\u0002J\u001f\u0010®\u0002\u001a\u0005\u0018\u00010\u009c\u00022\n\u0010¯\u0002\u001a\u0005\u0018\u00010\u0093\u0002H\u0082@¢\u0006\u0003\u0010°\u0002J\u0012\u0010±\u0002\u001a\u0005\u0018\u00010\u009c\u0002H\u0082@¢\u0006\u0002\u0010XJ&\u0010²\u0002\u001a\u0005\u0018\u00010\u009c\u00022\b\u0010³\u0002\u001a\u00030´\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0082@¢\u0006\u0003\u0010µ\u0002J#\u0010¶\u0002\u001a\u00020\f2\b\u0010³\u0002\u001a\u00030´\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0082@¢\u0006\u0003\u0010µ\u0002J\u0014\u0010·\u0002\u001a\u0004\u0018\u00010V2\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0002J\u0012\u0010¸\u0002\u001a\u00020\f2\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0002J\u001c\u0010¹\u0002\u001a\u00020\f2\u0007\u0010º\u0002\u001a\u00020V2\b\u0010»\u0002\u001a\u00030¼\u0002H\u0002J$\u0010½\u0002\u001a\u00030\u009c\u00022\b\u0010³\u0002\u001a\u00030´\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0082@¢\u0006\u0003\u0010µ\u0002J0\u0010¾\u0002\u001a\u0005\u0018\u00010\u009c\u00022\b\u0010³\u0002\u001a\u00030´\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u00122\b\u0010¯\u0002\u001a\u00030\u0093\u0002H\u0082@¢\u0006\u0003\u0010¿\u0002J1\u0010À\u0002\u001a\u0005\u0018\u00010\u009c\u00022\b\u0010³\u0002\u001a\u00030´\u00022\u0007\u0010\u0084\u0002\u001a\u00020\u00122\t\b\u0002\u0010Á\u0002\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010Â\u0002J\u001c\u0010Ã\u0002\u001a\u0005\u0018\u00010ÿ\u00012\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0082@¢\u0006\u0003\u0010\u0088\u0001J\u0012\u0010Ä\u0002\u001a\u0005\u0018\u00010Å\u0002H\u0086@¢\u0006\u0002\u0010XJ\u001a\u0010Æ\u0002\u001a\u00020\r2\b\u0010Ç\u0002\u001a\u00030È\u0002H\u0086@¢\u0006\u0003\u0010É\u0002J\u0019\u0010Ê\u0002\u001a\u00020\f2\u0007\u0010\u0084\u0002\u001a\u00020\u0012H\u0082@¢\u0006\u0003\u0010\u0088\u0001J\u001e\u0010Ë\u0002\u001a\u0004\u0018\u00010\u00122\n\u0010¯\u0002\u001a\u0005\u0018\u00010\u0093\u0002H\u0082@¢\u0006\u0003\u0010°\u0002J$\u0010Ì\u0002\u001a\u0004\u0018\u00010\u00122\u0007\u0010\u0084\u0002\u001a\u00020\u00122\u0007\u0010Î\u0001\u001a\u00020\u0015H\u0082@¢\u0006\u0003\u0010Í\u0002J\u001a\u0010Î\u0002\u001a\t\u0012\u0005\u0012\u00030´\u00020U2\b\u0010Ï\u0002\u001a\u00030Ð\u0002H\u0002J\u0013\u0010Ñ\u0002\u001a\u00020\u00122\b\u0010Ò\u0002\u001a\u00030Ó\u0002H\u0002J.\u0010u\u001a\u00020\f2\b\u0010Ô\u0002\u001a\u00030Õ\u00022\u0007\u0010Ö\u0002\u001a\u00020*2\n\u0010×\u0002\u001a\u0005\u0018\u00010Ø\u0002H\u0082@¢\u0006\u0003\u0010Ù\u0002J\f\u0010Ú\u0002\u001a\u0005\u0018\u00010Û\u0002H\u0002J\u0011\u0010Ü\u0002\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0002\u0010XJl\u0010Ý\u0002\u001a\u00030Þ\u00022\u000b\b\u0002\u0010ß\u0002\u001a\u0004\u0018\u00010\f2\u000b\b\u0002\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u00122\f\b\u0002\u0010à\u0002\u001a\u0005\u0018\u00010á\u00022\u000b\b\u0002\u0010Ý\u0001\u001a\u0004\u0018\u00010\u00122\t\b\u0002\u0010â\u0002\u001a\u00020\f2\f\b\u0002\u0010ã\u0002\u001a\u0005\u0018\u00010\u009c\u00022\u000b\b\u0002\u0010ä\u0002\u001a\u0004\u0018\u00010\u0012H\u0082@¢\u0006\u0003\u0010å\u0002J\u0018\u0010è\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0096\u0001H\u0002J-\u0010é\u0002\u001a\u0014\u0012\u0005\u0012\u00030³\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u0096\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u00122\u0007\u0010\u008c\u0001\u001a\u00020\u0012H\u0002J\u0013\u0010ê\u0002\u001a\u00020\f2\b\u0010ë\u0002\u001a\u00030ì\u0002H\u0002J2\u0010í\u0002\u001a\u00030î\u00022\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00122\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00122\t\b\u0002\u0010ï\u0002\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010£\u0001J\u001d\u0010ð\u0002\u001a\u00020\f2\b\u0010³\u0002\u001a\u00030´\u00012\b\u0010ñ\u0002\u001a\u00030³\u0001H\u0002J\u0013\u0010ò\u0002\u001a\u00020\f2\b\u0010ñ\u0002\u001a\u00030³\u0001H\u0002J\t\u0010ó\u0002\u001a\u00020\fH\u0002J\f\u0010ô\u0002\u001a\u0005\u0018\u00010³\u0001H\u0002J\f\u0010õ\u0002\u001a\u0005\u0018\u00010³\u0001H\u0002J\u0019\u0010ö\u0002\u001a\u00020\f2\u0007\u0010{\u001a\u00030³\u0001H\u0082@¢\u0006\u0003\u0010÷\u0002J\"\u0010ø\u0002\u001a\u00020\f2\u0007\u0010\u008f\u0001\u001a\u00020\u00152\u0007\u0010\u0090\u0001\u001a\u00020\u0015H\u0082@¢\u0006\u0003\u0010\u0091\u0001J&\u0010ù\u0002\u001a\u00020\f2\u0014\u0010\u0095\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0096\u0001H\u0082@¢\u0006\u0003\u0010\u0097\u0001J>\u0010ú\u0002\u001a\u00020\f2\u001a\u0010û\u0002\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0096\u00010U2\u0007\u0010\u0082\u0001\u001a\u00020*2\u0007\u0010ü\u0002\u001a\u00020\fH\u0082@¢\u0006\u0003\u0010ý\u0002J\u0019\u0010þ\u0002\u001a\u00020\f2\u000e\u0010û\u0002\u001a\t\u0012\u0005\u0012\u00030ÿ\u00020UH\u0002J&\u0010\u0080\u0003\u001a\u00030\u0081\u00032\u001a\u0010û\u0002\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0096\u00010UH\u0002J\u0012\u0010\u0082\u0003\u001a\u00020\f2\u0007\u0010{\u001a\u00030³\u0001H\u0002J\"\u0010\u0083\u0003\u001a\u0004\u0018\u00010\u00152\u0007\u0010{\u001a\u00030³\u00012\u0006\u0010}\u001a\u00020\u0012H\u0002¢\u0006\u0003\u0010\u0084\u0003J(\u0010\u0085\u0003\u001a\u0004\u0018\u00010\u00152\u0006\u0010}\u001a\u00020\u00122\r\u0010é\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u001cH\u0002¢\u0006\u0003\u0010\u0086\u0003J\u001a\u0010\u0087\u0003\u001a\u00020\f2\u0007\u0010{\u001a\u00030³\u00012\u0006\u0010}\u001a\u00020\u0012H\u0002J,\u0010\u0088\u0003\u001a\u0005\u0018\u00010³\u00012\u0007\u0010{\u001a\u00030³\u00012\u0014\u0010\u0089\u0003\u001a\u000f\u0012\u0005\u0012\u00030³\u0001\u0012\u0004\u0012\u00020\f0\u000bH\u0082\bJ+\u0010\u008a\u0003\u001a\u0005\u0018\u00010³\u00012\u0007\u0010{\u001a\u00030³\u00012\u0014\u0010\u0089\u0003\u001a\u000f\u0012\u0005\u0012\u00030³\u0001\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\f\u0010\u008b\u0003\u001a\u0005\u0018\u00010Ø\u0002H\u0002J\u0011\u0010\u008c\u0003\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0003\u0010\u008d\u0003J?\u0010\u008e\u0003\u001a\u0003H\u008f\u0003\"\u0005\b\u0000\u0010\u008f\u00032%\u0010\u0090\u0003\u001a \b\u0001\u0012\u0005\u0012\u00030Õ\u0002\u0012\u000b\u0012\t\u0012\u0005\u0012\u0003H\u008f\u00030,\u0012\u0006\u0012\u0004\u0018\u00010-0\u0014H\u0082@¢\u0006\u0003\u0010\u0091\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\b0\u0007j\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0016\u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\r0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\u0004\u0012\u00020 0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010!\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010$\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\r0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\u00020&X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R@\u0010'\u001a4\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0004\u0012\u00020\f0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0093\u0001\u0010(\u001a\u0084\u0001\b\u0001\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\"\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(#\u0012\u0013\u0012\u00110*¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(+\u0012)\u0012'\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0,\u0012\u0006\u0012\u0004\u0018\u00010-0\u000b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(.\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0,\u0012\u0006\u0012\u0004\u0018\u00010-0)X\u0082\u0004¢\u0006\u0004\n\u0002\u00104R\u0014\u00105\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u00108\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u00107R\u0014\u0010=\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u00107R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0DX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010E0G¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR!\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00120K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bL\u0010MR\u001d\u0010P\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010O\u001a\u0004\bQ\u0010RR\u0012\u0010h\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0004\n\u0002\u0010iR\u001c\u0010\u0081\u0002\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u0082\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0086\u0002\u001a\u0017\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120U\u0018\u00010\u0087\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0015\u0010\u008c\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120KX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0092\u0002\u001a\u0005\u0018\u00010\u0093\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010\u0094\u0002\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0095\u0002\u001a\t\u0012\u0004\u0012\u00020\u00150\u0096\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0097\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0098\u00020DX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0099\u0002\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0098\u00020G¢\u0006\t\n\u0000\u001a\u0005\b\u009a\u0002\u0010IR\u0012\u0010\u009b\u0002\u001a\u0005\u0018\u00010\u009c\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u009d\u0002\u001a\n\u0012\u0005\u0012\u00030\u009f\u00020\u009e\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u0002\u001a\u00030¡\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010¢\u0002\u001a\u0005\u0018\u00010£\u0002X\u0082\u000e¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0002\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010¥\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120K8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b§\u0002\u0010O\u001a\u0005\b¦\u0002\u0010MR$\u0010¨\u0002\u001a\b\u0012\u0004\u0012\u00020\u00120K8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\bª\u0002\u0010O\u001a\u0005\b©\u0002\u0010MR\u0014\u0010æ\u0002\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0005\n\u0003\u0010ç\u0002¨\u0006\u009b\u0003"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen;", "Lcom/mibot/core/uistate/ScreenPort;", "a11y", "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;", ShellTransparentNet.SHELL_TAG, "Lcom/mibot/shell/IMikaShell;", "display", "Lcom/mibot/cap/phone/display/LazyDisplay;", "Lcom/mibot/cap/phone/display/AgentDisplay;", "Lcom/mibot/cap/phone/display/LazyAgentDisplay;", "clipHeld", "Lkotlin/Function1;", "", "", "clipLock", "Ljava/util/concurrent/locks/Lock;", "checkOtherTasks", "reserve", "", "reserveCopy", "Lkotlin/Function2;", "", "clipSaved", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "original", "ours", "handedOver", "Lkotlin/Function0;", "pacing", "Lcom/mibot/core/cap/phone/GesturePacing;", "typing", "Lcom/mibot/core/cap/phone/TypingPacing;", "beforeOpen", "packageName", "user", "notOpened", "appAccess", "Lcom/mibot/core/access/AppAccessPolicy;", "appFree", "awaitApp", "Lkotlin/Function5;", "", "timeoutMs", "Lkotlin/coroutines/Continuation;", "", "free", "Lcom/mibot/core/uistate/AppWait;", "<init>", "(Lcom/mibot/cap/phone/a11y/ScreenAccessibility;Lcom/mibot/shell/IMikaShell;Lcom/mibot/cap/phone/display/LazyDisplay;Lkotlin/jvm/functions/Function1;Ljava/util/concurrent/locks/Lock;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lcom/mibot/core/cap/phone/GesturePacing;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lcom/mibot/core/access/AppAccessPolicy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "getAppAccess", "()Lcom/mibot/core/access/AppAccessPolicy;", "Lkotlin/jvm/functions/Function5;", "displayId", "getDisplayId", "()I", "hasDisplay", "getHasDisplay", "()Z", "screenWidth", "getScreenWidth", "screenHeight", "getScreenHeight", "ids", "Lcom/mibot/cap/phone/a11y/NodeIds;", "targetPackage", "chooserPackage", "_target", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/cap/phone/a11y/AndroidScreen$TargetApp;", "target", "Lkotlinx/coroutines/flow/StateFlow;", "getTarget", "()Lkotlinx/coroutines/flow/StateFlow;", "systemPickers", "", "getSystemPickers", "()Ljava/util/Set;", "systemPickers$delegate", "Lkotlin/Lazy;", "settingsPackage", "getSettingsPackage", "()Ljava/lang/String;", "settingsPackage$delegate", "windows", "", "Landroid/view/accessibility/AccessibilityWindowInfo;", "accessPackages", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "read", "Lcom/mibot/cap/phone/a11y/ScreenRead;", "treeHash", "ensureDisplay", "snapshot", "Lcom/mibot/core/uistate/ScreenSnapshot;", "peek", "capture", ModuleCapability.REGISTER, "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundTaskPackage", "foregroundApps", "Lkotlinx/coroutines/flow/Flow;", "screenshotPng", "", "frameGuardSince", "Ljava/lang/Long;", "frameServable", "awaitFrameAfter", "startedAt", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readVisibleText", "Lcom/mibot/core/uistate/VisibleTextLine;", "frameGrid", "Lcom/mibot/core/visual/FrameGrid;", "checkScreen", "Lcom/mibot/core/uistate/ScreenCheck;", "waitStable", "awaitChange", "waitFor", "condition", "value", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "containsText", "node", "Lcom/mibot/core/uistate/UiTreeNode;", "text", "nextEvent", "Lcom/mibot/core/uistate/ScreenEvent;", "kind", "watchEvents", "durationMs", "maxEvents", "(Ljava/lang/String;Ljava/lang/String;JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "systemCommand", "Lcom/mibot/core/uistate/SystemCommandResult;", DshToolRegistry.COMMAND_TOOL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapRef", "Lcom/mibot/core/uistate/ActionResult;", "ref", "snapshotId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapXY", "x", "y", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doubleTapRef", "doubleTapXY", "doubleTapAt", MainScreenWatch.KEY_AT, "Lkotlin/Pair;", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "swipe", "x1", "y1", "x2", "y2", "(IIIIJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "gesture", "paths", "(Ljava/util/List;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "scroll", "down", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "idleScroll", "fraction", "", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "back", "pressKey", "keyCode", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeText", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearText", "typeAt", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "typeWithKeys", "anchor", "Landroid/view/accessibility/AccessibilityNodeInfo;", "Lcom/mibot/cap/phone/a11y/AndroidScreen$FieldShape;", "taskId", "(Landroid/view/accessibility/AccessibilityNodeInfo;Lcom/mibot/cap/phone/a11y/AndroidScreen$FieldShape;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pointEditorFocusMismatch", "pointEditorHasFocus", "within", "possibleAncestor", "clearAt", "typeUnseen", "atPoint", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pasteUnseen", "(Ljava/lang/String;)Ljava/lang/Integer;", "contextPasteAnchor", "contextPasteScope", "Landroid/graphics/Rect;", "pasteFromContextMenu", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearUnseen", "ctrlKey", "keyboardUp", "imeBox", "imeBounds", "openApp", "cold", "openAppCopy", "userId", "(Ljava/lang/String;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAppFree", "(Ljava/lang/String;Ljava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onOtherDisplay", "(Ljava/lang/String;Ljava/lang/Integer;)Z", AbstractCircuitBreaker.PROPERTY_NAME, "(Ljava/lang/String;Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shareText", "openOwnPage", "intent", "Landroid/content/Intent;", "(Landroid/content/Intent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitOpened", "before", "hint", "sharing", "launchedAt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Integer;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveCopyChooser", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyNotOpened", "Lcom/mibot/core/uistate/ActionResult$Failed;", "shown", "(ILjava/lang/Integer;)Lcom/mibot/core/uistate/ActionResult$Failed;", "chooserTargets", "openLink", "action", "uri", "allowedLinkHandler", "linkHandler", "hintLinkElsewhere", "top", "expected", "awaitContent", "listApps", "systemAction", "Lcom/mibot/core/uistate/SystemActionResult;", "Lcom/mibot/core/uistate/SystemAction;", "(Lcom/mibot/core/uistate/SystemAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bulkCalendarInsert", "events", "Lcom/mibot/core/uistate/SystemAction$AddCalendarEvent;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hintNotInFront", "setWheel", "Lcom/mibot/core/uistate/WheelOutcome;", "topWindowPackage", "chooserOf", "Lcom/mibot/core/uistate/LaunchChoice;", "systemPickerOf", "systemPackages", "Ljava/util/concurrent/ConcurrentHashMap;", "isSystemPackage", "pkg", "appLabel", "profiles", "", "otherProfiles", "readProfiles", "appCopies", "Lcom/mibot/core/uistate/AppCopy;", "copiedPackages", "userOf", MainScreenWatch.KEY_TASK, "verified", "relocatedTo", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watch", "Lcom/mibot/cap/phone/a11y/AndroidScreen$Watch;", "consumed", "adopted", "", "_userPick", "Lcom/mibot/cap/phone/a11y/AndroidScreen$UserPick;", "userPick", "getUserPick", "pendingReport", "Lcom/mibot/cap/phone/a11y/AndroidScreen$Spill;", "userTaps", "Ljava/util/concurrent/ConcurrentLinkedDeque;", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Tap;", "spillScope", "Lkotlinx/coroutines/CoroutineScope;", "tapWatch", "Lkotlinx/coroutines/Job;", "tapWatchUntil", "homeApps", "getHomeApps", "homeApps$delegate", "notSpills", "getNotSpills", "notSpills$delegate", "armSpillWatch", "watchUserTaps", "until", "takeSpill", "w", "(Lcom/mibot/cap/phone/a11y/AndroidScreen$Watch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lateSpill", "leavePopup", "a", "Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;", "(Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsUserWindow", "topWindowOf", "isAuthenticatorUi", "isNarrow", "window", "metrics", "Landroid/util/DisplayMetrics;", UntilOutcome.POPUP, "leaveForUser", "(Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;Ljava/lang/String;Lcom/mibot/cap/phone/a11y/AndroidScreen$Watch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pullBack", "byUser", "(Lcom/mibot/cap/phone/a11y/MainScreenSpill$Arrival;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mainChooser", "awaitUserPick", "Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult;", "afterUserStep", "r", "Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;", "(Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needsUser", "adoptFromAdopted", "inProfileOf", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseArrivals", "b", "Landroid/os/Bundle;", "hintLateSpill", "o", "Lcom/mibot/core/uistate/OpenedElsewhere;", "clock", "Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;", "beforeTree", "beforeFrame", "", "(Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;J[ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "switchedTo", "Lcom/mibot/cap/phone/a11y/AppSwitch$Switch;", "adoptTargetTask", "ok", "Lcom/mibot/core/uistate/ActionResult$Ok;", "changed", "verification", "Lcom/mibot/core/uistate/Verification;", "secret", "spill", "inProfile", "(Ljava/lang/Boolean;Ljava/lang/String;Lcom/mibot/core/uistate/Verification;Ljava/lang/String;ZLcom/mibot/cap/phone/a11y/AndroidScreen$Spill;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestedUser", "Ljava/lang/Integer;", "shownCopy", "resolve", "unchanged", "entry", "Lcom/mibot/cap/phone/a11y/NodeEntry;", "findField", "Lcom/mibot/cap/phone/a11y/AndroidScreen$Field;", "tapToFocus", "sameField", "n", "looksLikeInputEntry", "somethingHoldsInputFocus", "focusedInput", "focusedEditable", "click", "(Landroid/view/accessibility/AccessibilityNodeInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tapAt", "touch", "drag", "points", "bow", "(Ljava/util/List;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "injectStroke", "Lcom/mibot/core/cap/phone/GesturePacing$Point;", "pathOf", "Landroid/graphics/Path;", "inWebView", "inputText", "(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)Ljava/lang/Integer;", "withClipboardText", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Integer;", "setText", "ancestorOrSelf", "test", "descendant", "frameSignature", "frameBlack", "()Ljava/lang/Boolean;", "withEventClock", ExifInterface.GPS_DIRECTION_TRUE, "block", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TargetApp", "Watch", "Spill", "UserPick", "PickResult", "Field", "FieldShape", "EventClock", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidScreen implements ScreenPort {

    @Deprecated
    public static final long ALARM_POLL_MS = 150;

    @Deprecated
    public static final long ALARM_WAIT_MS = 3000;

    @Deprecated
    public static final long CHECK_CAP_MS = 1500;

    @Deprecated
    public static final String COPY_NOT_FOUND = "copy_not_found";

    @Deprecated
    public static final String COPY_NOT_OPENED = "copy_not_opened";

    @Deprecated
    public static final long FOCUS_WAIT_MS = 2000;

    @Deprecated
    public static final float FULL_SCREEN_SHARE = 0.8f;

    @Deprecated
    public static final String HINT_COLD_IGNORED = "coldIgnored: app has a task outside Omega's screen, so it was not restarted (that would wipe the user's state there). It was opened as-is; navigate back to its start screen yourself if needed.";

    @Deprecated
    public static final String HINT_FOCUS_UNCONFIRMED = "The field did not confirm input focus after both focus and tap, so the text was written directly. Trust the readback verification, not the focus state.";

    @Deprecated
    public static final String HINT_PASTE_BLOCKED = "The clipboard could not be used safely right now. Call hand_to_user so the user can type in this field.";

    @Deprecated
    public static final String HINT_PASTE_UNAVAILABLE = "This field only receives real input (it needs a paste), but the clipboard could not be used safely, so the text may only be displayed and the app may not have received it. Check that the app reacted (e.g. its save button became enabled) before relying on it; if it did not, call hand_to_user so the user can type it.";

    @Deprecated
    public static final String HINT_READBACK_FROZEN = "The field keeps reporting the same text, so what was typed could not be read back; but new text containing it appeared on the screen after typing (e.g. suggestions), so the app seems to have received it. Observe to check before submitting.";

    @Deprecated
    public static final String HINT_SHARE_PICKER = "The system is asking which of the app's share screens to use (the screen lists them). Tap the one the task needs (for a message, the one that sends to a contact or chat); do not share again.";

    @Deprecated
    public static final String HINT_TAPPED_TO_FOCUS = "The element you gave is not a text field itself, so it was tapped first and the text went into the field that got focus after the tap (often a separate search page). Check which field holds your text before submitting.";

    @Deprecated
    public static final double IDLE_MIN_AREA = 0.5d;

    @Deprecated
    public static final int IDLE_MIN_PX = 8;

    @Deprecated
    public static final long IDLE_SCROLL_MS = 900;

    @Deprecated
    public static final int IGNORED_EVENTS = 4032384;

    @Deprecated
    public static final String INPUT_NOT_SENT = "input_not_sent";

    @Deprecated
    public static final long IN_USE_POLL_MS = 500;

    @Deprecated
    public static final long IN_USE_RETRY_MS = 3000;

    @Deprecated
    public static final long LAUNCH_WAIT_MS = 5000;

    @Deprecated
    public static final int MAX_ANCESTORS = 8;

    @Deprecated
    public static final int MAX_USER_TAPS = 32;

    @Deprecated
    public static final String NO_FOCUS = "no_focus";

    @Deprecated
    public static final long PASTE_MENU_MIN_HOLD_MS = 800;

    @Deprecated
    public static final long PASTE_MENU_WAIT_MS = 3000;

    @Deprecated
    public static final String PASTE_UNAVAILABLE = "paste_unavailable";

    @Deprecated
    public static final long PASTE_WAIT_MS = 1500;

    @Deprecated
    public static final int PER_USER_RANGE = 100000;

    @Deprecated
    public static final long PICK_POLL_MS = 300;

    @Deprecated
    public static final long PICK_READ_MS = 2000;

    @Deprecated
    public static final long PICK_SLACK_MS = 1000;

    @Deprecated
    public static final long PICK_WAIT_MS = 3000;

    @Deprecated
    public static final long POLL_MS = 100;

    @Deprecated
    public static final long POPUP_SETTLE_MS = 300;

    @Deprecated
    public static final long QUIET_MS = 500;

    @Deprecated
    public static final long READBACK_CAP_MS = 800;

    @Deprecated
    public static final long READBACK_QUIET_MS = 200;

    @Deprecated
    public static final double SAME_FIELD_SIZE = 0.03d;

    @Deprecated
    public static final long SECOND_LOOK_CAP_MS = 800;

    @Deprecated
    public static final long SECOND_LOOK_QUIET_MS = 300;

    @Deprecated
    public static final long SETTLE_CAP_MS = 2000;

    @Deprecated
    public static final long SPILL_WINDOW_MS = 6000;

    @Deprecated
    public static final int SYSTEM_ACTION_REQUEST = 90;

    @Deprecated
    public static final String TAG = "MikaScreen";

    @Deprecated
    public static final int TYPE_ATTEMPTS = 2;

    @Deprecated
    public static final String WEB_VIEW = "android.webkit.WebView";

    @Deprecated
    public static final long WHEEL_DRAG_MS = 1000;

    @Deprecated
    public static final long WHEEL_SWIPE_MS = 400;
    private final MutableStateFlow<TargetApp> _target;
    private final MutableStateFlow<UserPick> _userPick;
    private final ScreenAccessibility a11y;
    private final Set<Integer> adopted;
    private final AppAccessPolicy appAccess;
    private final Function2<String, Integer, Boolean> appFree;
    private final Function5<String, Integer, Long, Function1<? super Continuation<? super Boolean>, ? extends Object>, Continuation<? super AppWait>, Object> awaitApp;
    private final Function2<String, Integer, Unit> beforeOpen;
    private final boolean checkOtherTasks;
    private volatile String chooserPackage;
    private final Function1<Boolean, Unit> clipHeld;
    private final Lock clipLock;
    private final Function2<String, String, Unit> clipSaved;
    private volatile long consumed;
    private volatile Set<String> copiedPackages;
    private final LazyDisplay<AgentDisplay> display;
    private volatile Long frameGuardSince;
    private final Function0<Boolean> handedOver;

    /* JADX INFO: renamed from: homeApps$delegate, reason: from kotlin metadata */
    private final Lazy homeApps;
    private final NodeIds ids;
    private final Function2<String, Integer, Unit> notOpened;

    /* JADX INFO: renamed from: notSpills$delegate, reason: from kotlin metadata */
    private final Lazy notSpills;
    private final GesturePacing pacing;
    private volatile Spill pendingReport;
    private volatile Map<String, ? extends List<String>> profiles;
    private volatile Integer requestedUser;
    private final Function1<String, Boolean> reserve;
    private final Function2<String, Integer, Boolean> reserveCopy;

    /* JADX INFO: renamed from: settingsPackage$delegate, reason: from kotlin metadata */
    private final Lazy settingsPackage;
    private final IMikaShell shell;
    private final CoroutineScope spillScope;
    private final ConcurrentHashMap<String, Boolean> systemPackages;

    /* JADX INFO: renamed from: systemPickers$delegate, reason: from kotlin metadata */
    private final Lazy systemPickers;
    private volatile Job tapWatch;
    private volatile long tapWatchUntil;
    private final StateFlow<TargetApp> target;
    private volatile String targetPackage;
    private final Function1<String, TypingPacing> typing;
    private final StateFlow<UserPick> userPick;
    private final ConcurrentLinkedDeque<MainScreenSpill.Tap> userTaps;
    private volatile Watch watch;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final ActionResult.Failed NO_APP_OPEN = new ActionResult.Failed("no_app_open", null, 2, null);
    private static final ActionResult.Failed IN_USE_BY_OTHER = new ActionResult.Failed(ScreenPortKt.APP_IN_USE_BY_OTHER_TASK, null, 2, null);
    private static final List<String> SEARCH_WORDS = CollectionsKt.listOf((Object[]) new String[]{"搜索", "搜一搜", "查找", "search"});

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FrameFreshness.Serve.values().length];
            try {
                iArr[FrameFreshness.Serve.Guarded.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FrameFreshness.Serve.Fresh.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitFrameAfter$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0}, l = {261}, m = "awaitFrameAfter", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.awaitFrameAfter(0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitOpened$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 6, 6, 6, 7}, l = {1085, 1086, 1092, 1102, 1105, 1110, 1122, 1125}, m = "awaitOpened", n = {"this", "packageName", "before", "hint", "user", "sharing", "launchedAt", "beforeTree", "deadline", "this", "packageName", "before", "hint", "user", "sharing", "launchedAt", "beforeTree", "this", "before", "beforeTree", "this", "packageName", "before", "first", "choice", "this", "packageName", "hint", "cover"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "J$0", "J$1", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1", "L$2", "L$0"})
    static final class C08321 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08321(Continuation<? super C08321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.awaitOpened(null, null, null, false, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$clearUnseen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {2, 2}, l = {918, 923, 927}, m = "clearUnseen", n = {"atPoint", "keyboardUp"}, s = {"Z$0", "I$0"})
    static final class C08401 extends ContinuationImpl {
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08401(Continuation<? super C08401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.clearUnseen(false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$doubleTapAt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0}, l = {439, 440}, m = "doubleTapAt", n = {"this", MainScreenWatch.KEY_AT}, s = {"L$0", "L$1"})
    static final class C08421 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08421(Continuation<? super C08421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.doubleTapAt(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$drag$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {1, 1, 1, 1}, l = {2057, 2058, 2061}, m = "drag", n = {"this", "points", "durationMs", "bow"}, s = {"L$0", "L$1", "J$0", "Z$0"})
    static final class C08451 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08451(Continuation<? super C08451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.drag(null, 0L, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$findField$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0}, l = {1971}, m = "findField", n = {"this", "relocatedTo", "focusedBefore"}, s = {"L$0", "L$1", "L$2"})
    static final class C08461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08461(Continuation<? super C08461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.findField(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$inProfileOf$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0}, l = {1802}, m = "inProfileOf", n = {"pkg", "userId"}, s = {"L$0", "I$0"})
    static final class C08511 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08511(Continuation<? super C08511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.inProfileOf(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$lateSpill$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0}, l = {1601}, m = "lateSpill", n = {"this", "w"}, s = {"L$0", "L$1"})
    static final class C08521 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08521(Continuation<? super C08521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.lateSpill(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$leaveForUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0}, l = {1673}, m = "leaveForUser", n = {"this", "a", "pkg", "w", "system"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0"})
    static final class C08531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08531(Continuation<? super C08531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.leaveForUser(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$leavePopup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0}, l = {1613, 1613}, m = "leavePopup", n = {"this", "a", "pkg"}, s = {"L$0", "L$1", "L$2"})
    static final class C08541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08541(Continuation<? super C08541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.leavePopup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$mainChooser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0}, l = {1703}, m = "mainChooser", n = {"this", "pkg", "elements"}, s = {"L$0", "L$1", "L$2"})
    static final class C08561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08561(Continuation<? super C08561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.mainChooser(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$needsUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {1, 1, 1}, l = {1779, 1783}, m = "needsUser", n = {"this", "pkg", "deadline"}, s = {"L$0", "L$1", "J$0"})
    static final class C08571 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08571(Continuation<? super C08571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.needsUser(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$needsUserWindow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 1, 1, 1}, l = {1626, 1630}, m = "needsUserWindow", n = {"this", "pkg", "metrics", "this", "pkg", "metrics"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C08581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C08581(Continuation<? super C08581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.needsUserWindow(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$ok$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {1896}, m = "ok", n = {"this", "changed", "relocatedTo", "verification", "hint", "spill", "inProfile", "secret"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0"})
    static final class C08601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08601(Continuation<? super C08601> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.ok(null, null, null, null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$popup$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {}, l = {1665}, m = UntilOutcome.POPUP, n = {}, s = {})
    static final class C08651 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08651(Continuation<? super C08651> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.popup(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$pullBack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, l = {1690, 1691, 1692}, m = "pullBack", n = {"this", "a", "pkg", "byUser", "deadline", "this", "a", "pkg", "byUser", "this", "pkg", "byUser"}, s = {"L$0", "L$1", "L$2", "Z$0", "J$0", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "Z$0"})
    static final class C08671 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08671(Continuation<? super C08671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.pullBack(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$resolveCopyChooser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5}, l = {1150, 1151, 1153, 1157, 1163, 1164}, m = "resolveCopyChooser", n = {"this", "packageName", "before", "hint", "shown", "targets", "user", "tried", "deadline", "this", "packageName", "before", "hint", "shown", "targets", "user", "tried", "this", "packageName", "before", "hint", "targets", "user", "tried", "this", "packageName", "before", "hint", "shown", "targets", "user", "tried", "this", "packageName", "before", "hint", "shown", "user", "tried", "until", "this", "packageName", "before", "hint", "shown", "user", "tried", "until"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "J$0"})
    static final class C08691 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C08691(Continuation<? super C08691> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.resolveCopyChooser(null, 0, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$takeSpill$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 3, 3}, l = {1586, 1586, 1586, 1587}, m = "takeSpill", n = {"this", "w", "last", "a", "pkg", "this", "w", "last", "a", "pkg", "this", "w", "last", "this", "w"}, s = {"L$0", "L$1", "L$2", "L$4", "L$5", "L$0", "L$1", "L$2", "L$4", "L$5", "L$0", "L$1", "L$2", "L$0", "L$1"})
    static final class C08771 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C08771(Continuation<? super C08771> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.takeSpill(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$touch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {2045, 2047}, m = "touch", n = {"this", "x", "y", "this", "x", "y", "press"}, s = {"L$0", "I$0", "I$1", "L$0", "I$0", "I$1", "J$0"})
    static final class C08801 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08801(Continuation<? super C08801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.touch(null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$typeUnseen$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 3, 3, 3, 3, 3, 3}, l = {742, 746, 756, 761, 763}, m = "typeUnseen", n = {"this", "text", "ime", "atPoint", "this", "text", "ime", "before", "pasted", "atPoint", "this", "text", "ime", "before", "atPoint", "changed"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "Z$1"})
    static final class C08831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C08831(Continuation<? super C08831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.typeUnseen(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$verified$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen", f = "AndroidScreen.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {1465, 1469, 1474, 1475, 1476}, m = "verified", n = {"this", "relocatedTo", "action", "this", "relocatedTo", "w", "this", "relocatedTo", "w", "changed", "this", "relocatedTo", Scopes.PROFILE, "changed"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class C08841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08841(Continuation<? super C08841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidScreen.this.verified(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidScreen(ScreenAccessibility a11y, IMikaShell shell, LazyDisplay<AgentDisplay> display, Function1<? super Boolean, Unit> clipHeld, Lock clipLock, boolean checkOtherTasks, Function1<? super String, Boolean> reserve, Function2<? super String, ? super Integer, Boolean> reserveCopy, Function2<? super String, ? super String, Unit> clipSaved, Function0<Boolean> handedOver, GesturePacing pacing, Function1<? super String, TypingPacing> typing, Function2<? super String, ? super Integer, Unit> beforeOpen, Function2<? super String, ? super Integer, Unit> notOpened, AppAccessPolicy appAccess, Function2<? super String, ? super Integer, Boolean> appFree, Function5<? super String, ? super Integer, ? super Long, ? super Function1<? super Continuation<? super Boolean>, ? extends Object>, ? super Continuation<? super AppWait>, ? extends Object> awaitApp) {
        Intrinsics.checkNotNullParameter(a11y, "a11y");
        Intrinsics.checkNotNullParameter(shell, "shell");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(clipHeld, "clipHeld");
        Intrinsics.checkNotNullParameter(clipLock, "clipLock");
        Intrinsics.checkNotNullParameter(reserve, "reserve");
        Intrinsics.checkNotNullParameter(reserveCopy, "reserveCopy");
        Intrinsics.checkNotNullParameter(clipSaved, "clipSaved");
        Intrinsics.checkNotNullParameter(handedOver, "handedOver");
        Intrinsics.checkNotNullParameter(pacing, "pacing");
        Intrinsics.checkNotNullParameter(typing, "typing");
        Intrinsics.checkNotNullParameter(beforeOpen, "beforeOpen");
        Intrinsics.checkNotNullParameter(notOpened, "notOpened");
        Intrinsics.checkNotNullParameter(appAccess, "appAccess");
        Intrinsics.checkNotNullParameter(appFree, "appFree");
        Intrinsics.checkNotNullParameter(awaitApp, "awaitApp");
        this.a11y = a11y;
        this.shell = shell;
        this.display = display;
        this.clipHeld = clipHeld;
        this.clipLock = clipLock;
        this.checkOtherTasks = checkOtherTasks;
        this.reserve = reserve;
        this.reserveCopy = reserveCopy;
        this.clipSaved = clipSaved;
        this.handedOver = handedOver;
        this.pacing = pacing;
        this.typing = typing;
        this.beforeOpen = beforeOpen;
        this.notOpened = notOpened;
        this.appAccess = appAccess;
        this.appFree = appFree;
        this.awaitApp = awaitApp;
        this.ids = new NodeIds(0, 1, null);
        this._target = StateFlowKt.MutableStateFlow(null);
        this.target = FlowKt.asStateFlow(this._target);
        this.systemPickers = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidScreen.systemPickers_delegate$lambda$9(this.f$0);
            }
        });
        this.settingsPackage = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidScreen.settingsPackage_delegate$lambda$10(this.f$0);
            }
        });
        this.systemPackages = new ConcurrentHashMap<>();
        this.copiedPackages = SetsKt.emptySet();
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        this.adopted = keySetViewNewKeySet;
        this._userPick = StateFlowKt.MutableStateFlow(null);
        this.userPick = FlowKt.asStateFlow(this._userPick);
        this.userTaps = new ConcurrentLinkedDeque<>();
        this.spillScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.homeApps = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidScreen.homeApps_delegate$lambda$104(this.f$0);
            }
        });
        this.notSpills = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidScreen.notSpills_delegate$lambda$105(this.f$0);
            }
        });
    }

    public /* synthetic */ AndroidScreen(ScreenAccessibility screenAccessibility, IMikaShell iMikaShell, LazyDisplay lazyDisplay, Function1 function1, Lock lock, boolean z, Function1 function2, Function2 function3, Function2 function4, Function0 function0, GesturePacing gesturePacing, Function1 function5, Function2 function6, Function2 function7, AppAccessPolicy appAccessPolicy, Function2 function8, Function5 function9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(screenAccessibility, iMikaShell, lazyDisplay, (i & 8) != 0 ? new Function1() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda24
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidScreen._init_$lambda$0(((Boolean) obj).booleanValue());
            }
        } : function1, (i & 16) != 0 ? new ReentrantLock() : lock, (i & 32) != 0 ? false : z, (i & 64) != 0 ? new Function1() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AndroidScreen._init_$lambda$1((String) obj));
            }
        } : function2, (i & 128) != 0 ? new Function2() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AndroidScreen._init_$lambda$2((String) obj, ((Integer) obj2).intValue()));
            }
        } : function3, (i & 256) != 0 ? new Function2() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AndroidScreen._init_$lambda$3((String) obj, (String) obj2);
            }
        } : function4, (i & 512) != 0 ? new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidScreen._init_$lambda$4());
            }
        } : function0, (i & 1024) != 0 ? GesturePacing.Companion.human$default(GesturePacing.INSTANCE, null, null, 3, null) : gesturePacing, (i & 2048) != 0 ? new Function1() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AndroidScreen._init_$lambda$5((String) obj);
            }
        } : function5, (i & 4096) != 0 ? new Function2() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AndroidScreen._init_$lambda$6((String) obj, (Integer) obj2);
            }
        } : function6, (i & 8192) != 0 ? new Function2() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AndroidScreen._init_$lambda$7((String) obj, (Integer) obj2);
            }
        } : function7, (i & 16384) != 0 ? AppAccessPolicy.INSTANCE.getALLOW() : appAccessPolicy, (32768 & i) != 0 ? new Function2() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AndroidScreen._init_$lambda$8((String) obj, (Integer) obj2));
            }
        } : function8, (i & 65536) != 0 ? new AnonymousClass10(null) : function9);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object checkAppAccess(Continuation<? super Unit> continuation) {
        return ScreenPort.DefaultImpls.checkAppAccess(this, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public AfterTaskMarks getAfterTask() {
        return ScreenPort.DefaultImpls.getAfterTask(this);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object isProtected(Continuation<? super Boolean> continuation) {
        return ScreenPort.DefaultImpls.isProtected(this, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(boolean it) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$2(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$4() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TypingPacing _init_$lambda$5(String it) {
        return TypingPacing.INSTANCE.getInstant();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$6(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$7(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public AppAccessPolicy getAppAccess() {
        return this.appAccess;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$8(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return true;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0002\u001a\u00020\u00052\u001c\u0010\u0002\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/AppWait;", "<unused var>", "", "", "", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$10", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass10 extends SuspendLambda implements Function5<String, Integer, Long, Function1<? super Continuation<? super Boolean>, ? extends Object>, Continuation<? super AppWait>, Object> {
        int label;

        AnonymousClass10(Continuation<? super AnonymousClass10> continuation) {
            super(5, continuation);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Object invoke(String str, Integer num, Long l, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AppWait> continuation) {
            return invoke(str, num, l.longValue(), function1, continuation);
        }

        public final Object invoke(String str, Integer num, long j, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super AppWait> continuation) {
            return new AnonymousClass10(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return AppWait.Unsupported;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDisplayId() {
        AgentDisplay current = this.display.getCurrent();
        if (current != null) {
            return current.getDisplayId();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getHasDisplay() {
        return this.display.getCurrent() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getScreenWidth() {
        AgentDisplay current = this.display.getCurrent();
        return current != null ? current.getWidth() : this.display.getWidth();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getScreenHeight() {
        AgentDisplay current = this.display.getCurrent();
        return current != null ? current.getHeight() : this.display.getHeight();
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$TargetApp;", "", "packageName", "", "taskId", "", "userId", "<init>", "(Ljava/lang/String;II)V", "getPackageName", "()Ljava/lang/String;", "getTaskId", "()I", "getUserId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TargetApp {
        public static final int $stable = 0;
        private final String packageName;
        private final int taskId;
        private final int userId;

        public static /* synthetic */ TargetApp copy$default(TargetApp targetApp, String str, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = targetApp.packageName;
            }
            if ((i3 & 2) != 0) {
                i = targetApp.taskId;
            }
            if ((i3 & 4) != 0) {
                i2 = targetApp.userId;
            }
            return targetApp.copy(str, i, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUserId() {
            return this.userId;
        }

        public final TargetApp copy(String packageName, int taskId, int userId) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            return new TargetApp(packageName, taskId, userId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TargetApp)) {
                return false;
            }
            TargetApp targetApp = (TargetApp) other;
            return Intrinsics.areEqual(this.packageName, targetApp.packageName) && this.taskId == targetApp.taskId && this.userId == targetApp.userId;
        }

        public int hashCode() {
            return (((this.packageName.hashCode() * 31) + Integer.hashCode(this.taskId)) * 31) + Integer.hashCode(this.userId);
        }

        public String toString() {
            return "TargetApp(packageName=" + this.packageName + ", taskId=" + this.taskId + ", userId=" + this.userId + ")";
        }

        public TargetApp(String packageName, int taskId, int userId) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.packageName = packageName;
            this.taskId = taskId;
            this.userId = userId;
        }

        public /* synthetic */ TargetApp(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i3 & 4) != 0 ? -1 : i2);
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int getUserId() {
            return this.userId;
        }
    }

    public final StateFlow<TargetApp> getTarget() {
        return this.target;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> getSystemPickers() {
        return (Set) this.systemPickers.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set systemPickers_delegate$lambda$9(AndroidScreen this$0) {
        SystemPickers systemPickers = SystemPickers.INSTANCE;
        PackageManager packageManager = this$0.a11y.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return systemPickers.resolve(packageManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getSettingsPackage() {
        return (String) this.settingsPackage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String settingsPackage_delegate$lambda$10(AndroidScreen this$0) {
        SystemPickers systemPickers = SystemPickers.INSTANCE;
        PackageManager packageManager = this$0.a11y.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return systemPickers.settingsPackage(packageManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AccessibilityWindowInfo> windows() {
        return this.a11y.windowsOn(getDisplayId());
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$accessPackages$2, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$accessPackages$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CharSequence packageName;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return CollectionsKt.emptyList();
                    }
                    Iterable $this$filterTo$iv$iv = AndroidScreen.this.windows();
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        AccessibilityWindowInfo it = (AccessibilityWindowInfo) element$iv$iv;
                        if (it.getType() == 1) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterable $this$map$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) item$iv$iv;
                        AccessibilityNodeInfo root = it2.getRoot();
                        destination$iv$iv2.add((root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString());
                    }
                    List packages = (List) destination$iv$iv2;
                    List list = packages;
                    return list.isEmpty() ? CollectionsKt.listOfNotNull(AndroidScreen.this.foregroundTaskPackage()) : list;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object accessPackages(Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ScreenRead read() {
        return ScreenReader.INSTANCE.read(windows(), getScreenWidth(), getScreenHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long treeHash() {
        return ScreenReader.INSTANCE.hash(windows());
    }

    public final Object ensureDisplay(Continuation<? super Unit> continuation) throws Throwable {
        Object obj = this.display.get(continuation);
        return obj == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object snapshot(Continuation<? super ScreenSnapshot> continuation) {
        return capture(true, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object peek(Continuation<? super ScreenSnapshot> continuation) {
        return capture(false, continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$capture$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenSnapshot;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$capture$2", f = "AndroidScreen.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
    static final class C08362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenSnapshot>, Object> {
        final /* synthetic */ boolean $register;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08362(boolean z, Continuation<? super C08362> continuation) {
            super(2, continuation);
            this.$register = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08362(this.$register, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenSnapshot> continuation) {
            return ((C08362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x007e  */
        /* JADX WARN: Code duplicated, block: B:22:0x0085  */
        /* JADX WARN: Code duplicated, block: B:25:0x0099  */
        /* JADX WARN: Code duplicated, block: B:29:0x00ca A[LOOP:0: B:27:0x00c4->B:29:0x00ca, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:32:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:33:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:40:0x010e  */
        /* JADX WARN: Code duplicated, block: B:42:0x011c  */
        /* JADX WARN: Code duplicated, block: B:43:0x013d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Spill late;
            Object $result;
            ScreenRead r;
            long after;
            String strForegroundTaskPackage;
            NodeSnapshot snap;
            Collection destination$iv$iv;
            boolean z;
            UserPick it;
            OpenedElsewhere openedElsewhere;
            OpenedElsewhere opened;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String str = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return new ScreenSnapshot(NodeIdsKt.snapshotId(), null, CollectionsKt.emptyList(), AndroidScreen.this.getScreenWidth(), AndroidScreen.this.getScreenHeight(), false, false, false, null, null, null, null, null, 8032, null);
                    }
                    if (this.$register) {
                        this.label = 1;
                        Object objLateSpill = AndroidScreen.this.lateSpill(this);
                        if (objLateSpill == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objLateSpill;
                        late = (Spill) $result;
                    } else {
                        late = null;
                    }
                    r = AndroidScreen.this.read();
                    after = AndroidScreen.this.treeHash();
                    if (r.getTopPackage() == null) {
                        strForegroundTaskPackage = AndroidScreen.this.foregroundTaskPackage();
                    } else {
                        strForegroundTaskPackage = null;
                    }
                    String foreground = strForegroundTaskPackage;
                    snap = new NodeSnapshot(NodeIdsKt.snapshotId(), r.getEntries());
                    if (this.$register) {
                        AndroidScreen.this.ids.put(snap);
                    }
                    String id = snap.getId();
                    String topPackage = r.getTopPackage();
                    Iterable $this$map$iv = r.getEntries();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        destination$iv$iv.add(((NodeEntry) item$iv$iv).getElement());
                    }
                    ArrayList arrayList = (List) destination$iv$iv;
                    int screenWidth = AndroidScreen.this.getScreenWidth();
                    int screenHeight = AndroidScreen.this.getScreenHeight();
                    if (after != r.getHash()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean anyAppWindow = r.getAnyAppWindow();
                    List<UiWindowTree> windows = r.getWindows();
                    if (late != null || (opened = late.getOpened()) == null) {
                        it = (UserPick) AndroidScreen.this._userPick.getValue();
                        if (it != null) {
                            openedElsewhere = new OpenedElsewhere(it.getPackageName(), it.getApp(), false, null, true, false, false, false, 232, null);
                        } else {
                            openedElsewhere = null;
                        }
                    } else {
                        openedElsewhere = opened;
                    }
                    if ((!r.getAnyAppWindow() || foreground != null) && AndroidScreen.this.frameServable() && Intrinsics.areEqual(AndroidScreen.this.frameBlack(), Boxing.boxBoolean(true))) {
                    }
                    return new ScreenSnapshot(id, topPackage, arrayList, screenWidth, screenHeight, z, false, anyAppWindow, null, foreground, windows, openedElsewhere, str, 320, null);
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    late = (Spill) $result;
                    r = AndroidScreen.this.read();
                    after = AndroidScreen.this.treeHash();
                    if (r.getTopPackage() == null) {
                        strForegroundTaskPackage = AndroidScreen.this.foregroundTaskPackage();
                    } else {
                        strForegroundTaskPackage = null;
                    }
                    String foreground2 = strForegroundTaskPackage;
                    snap = new NodeSnapshot(NodeIdsKt.snapshotId(), r.getEntries());
                    if (this.$register) {
                        AndroidScreen.this.ids.put(snap);
                    }
                    String id2 = snap.getId();
                    String topPackage2 = r.getTopPackage();
                    Iterable $this$map$iv2 = r.getEntries();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    while (r14.hasNext()) {
                        destination$iv$iv.add(((NodeEntry) item$iv$iv).getElement());
                    }
                    ArrayList arrayList2 = (List) destination$iv$iv;
                    int screenWidth2 = AndroidScreen.this.getScreenWidth();
                    int screenHeight2 = AndroidScreen.this.getScreenHeight();
                    if (after != r.getHash()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean anyAppWindow2 = r.getAnyAppWindow();
                    List<UiWindowTree> windows2 = r.getWindows();
                    if (late != null) {
                        it = (UserPick) AndroidScreen.this._userPick.getValue();
                        if (it != null) {
                            openedElsewhere = new OpenedElsewhere(it.getPackageName(), it.getApp(), false, null, true, false, false, false, 232, null);
                        } else {
                            openedElsewhere = null;
                        }
                    } else {
                        it = (UserPick) AndroidScreen.this._userPick.getValue();
                        if (it != null) {
                            openedElsewhere = new OpenedElsewhere(it.getPackageName(), it.getApp(), false, null, true, false, false, false, 232, null);
                        } else {
                            openedElsewhere = null;
                        }
                    }
                    str = !r.getAnyAppWindow() ? ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE : ScreenDiagnosis.DISPLAY_CAPTURE_UNAVAILABLE;
                    return new ScreenSnapshot(id2, topPackage2, arrayList2, screenWidth2, screenHeight2, z, false, anyAppWindow2, null, foreground2, windows2, openedElsewhere, str, 320, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object capture(boolean register, Continuation<? super ScreenSnapshot> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08362(register, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String foregroundTaskPackage() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        if (!getHasDisplay()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$foregroundTaskPackage_u24lambda_u2411 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf($this$foregroundTaskPackage_u24lambda_u2411.shell.topTaskId($this$foregroundTaskPackage_u24lambda_u2411.getDisplayId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        int task = ((Number) objM13175constructorimpl).intValue();
        if (task < 0) {
            return null;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            AndroidScreen $this$foregroundTaskPackage_u24lambda_u2412 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl($this$foregroundTaskPackage_u24lambda_u2412.shell.packageOfTask(task));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        String it = (String) objM13175constructorimpl2;
        if (it == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$foregroundApps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$foregroundApps$1", f = "AndroidScreen.kt", i = {0}, l = {230, 231}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
    static final class C08471 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C08471(Continuation<? super C08471> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08471 c08471 = AndroidScreen.this.new C08471(continuation);
            c08471.L$0 = obj;
            return c08471;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
            return ((C08471) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004e A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            FlowCollector $this$flow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$flow = (FlowCollector) this.L$0;
                    this.L$0 = $this$flow;
                    this.label = 1;
                    if ($this$flow.emit(Unit.INSTANCE, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = null;
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, AndroidScreen.this.a11y.windowChanges(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    $this$flow = (FlowCollector) this.L$0;
                    ResultKt.throwOnFailure($result);
                    this.L$0 = null;
                    this.label = 2;
                    if (FlowKt.emitAll($this$flow, AndroidScreen.this.a11y.windowChanges(), this) == coroutine_suspended) {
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
    }

    public final Flow<TargetApp> foregroundApps() {
        final Flow $this$mapNotNull$iv = FlowKt.conflate(FlowKt.flow(new C08471(null)));
        return FlowKt.distinctUntilChanged(new Flow<TargetApp>() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$foregroundApps$$inlined$mapNotNull$1

            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$foregroundApps$$inlined$mapNotNull$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ AndroidScreen this$0;

                /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$foregroundApps$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$foregroundApps$$inlined$mapNotNull$1$2", f = "AndroidScreen.kt", i = {}, l = {57}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, AndroidScreen androidScreen) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = androidScreen;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    Object objM13175constructorimpl;
                    Object objM13175constructorimpl2;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector $this$mapNotNull_u24lambda_u246 = this.$this_unsafeFlow;
                            AndroidScreen.TargetApp targetApp = null;
                            if (this.this$0.getHasDisplay()) {
                                AndroidScreen $this$foregroundApps_u24lambda_u2417_u24lambda_u2414 = this.this$0;
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt($this$foregroundApps_u24lambda_u2417_u24lambda_u2414.shell.topTaskId($this$foregroundApps_u24lambda_u2417_u24lambda_u2414.getDisplayId())));
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                Integer numBoxInt = Boxing.boxInt(-1);
                                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                    objM13175constructorimpl = numBoxInt;
                                }
                                int task = ((Number) objM13175constructorimpl).intValue();
                                if (task >= 0) {
                                    AndroidScreen $this$foregroundApps_u24lambda_u2417_u24lambda_u2415 = this.this$0;
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        objM13175constructorimpl2 = Result.m13175constructorimpl($this$foregroundApps_u24lambda_u2417_u24lambda_u2415.shell.packageOfTask(task));
                                    } catch (Throwable th2) {
                                        Result.Companion companion4 = Result.INSTANCE;
                                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                        objM13175constructorimpl2 = null;
                                    }
                                    String it = (String) objM13175constructorimpl2;
                                    if (it != null) {
                                        if (!(!StringsKt.isBlank(it))) {
                                            it = null;
                                        }
                                        if (it != null) {
                                            String pkg = it;
                                            targetApp = new AndroidScreen.TargetApp(pkg, task, this.this$0.userOf(task));
                                        }
                                    }
                                }
                            }
                            if (targetApp != null) {
                                anonymousClass1.label = 1;
                                Object transformed = $this$mapNotNull_u24lambda_u246.emit(targetApp, anonymousClass1);
                                if (transformed == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super AndroidScreen.TargetApp> flowCollector, Continuation $completion) {
                Object objCollect = $this$mapNotNull$iv.collect(new AnonymousClass2(flowCollector, this), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, new Function2() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(AndroidScreen.foregroundApps$lambda$18((AndroidScreen.TargetApp) obj, (AndroidScreen.TargetApp) obj2));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean foregroundApps$lambda$18(TargetApp a, TargetApp b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return Intrinsics.areEqual(a.getPackageName(), b.getPackageName()) && a.getUserId() == b.getUserId();
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$screenshotPng$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$screenshotPng$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08702 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        int label;

        C08702(Continuation<? super C08702> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08702(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super byte[]> continuation) {
            return ((C08702) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AgentDisplay agentDisplay;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!AndroidScreen.this.frameServable() || Intrinsics.areEqual(AndroidScreen.this.frameBlack(), Boxing.boxBoolean(true)) || (agentDisplay = (AgentDisplay) AndroidScreen.this.display.getCurrent()) == null) {
                        return null;
                    }
                    return agentDisplay.latestFramePng();
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object screenshotPng(Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08702(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean frameServable() {
        switch (WhenMappings.$EnumSwitchMapping$0[FrameFreshness.INSTANCE.serve(new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidScreen.frameServable$lambda$19(this.f$0);
            }
        }, this.frameGuardSince).ordinal()]) {
            case 1:
                return false;
            case 2:
                this.frameGuardSince = null;
                return true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long frameServable$lambda$19(AndroidScreen this$0) {
        AgentDisplay current = this$0.display.getCurrent();
        if (current != null) {
            return current.lastFrameAt();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object awaitFrameAfter(long startedAt, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objAwaitNewFrame$default;
        AndroidScreen androidScreen;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.frameGuardSince = Boxing.boxLong(startedAt);
                FrameFreshness frameFreshness = FrameFreshness.INSTANCE;
                Function0 function0 = new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Long.valueOf(SystemClock.uptimeMillis());
                    }
                };
                AnonymousClass3 anonymousClass3 = AnonymousClass3.INSTANCE;
                Function0 function1 = new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AndroidScreen.awaitFrameAfter$lambda$21(this.f$0);
                    }
                };
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objAwaitNewFrame$default = FrameFreshness.awaitNewFrame$default(frameFreshness, function0, anonymousClass3, function1, startedAt, 0L, anonymousClass1, 16, null);
                if (objAwaitNewFrame$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen = this;
                break;
            case 1:
                AndroidScreen androidScreen2 = (AndroidScreen) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                androidScreen = androidScreen2;
                objAwaitNewFrame$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) objAwaitNewFrame$default).booleanValue()) {
            androidScreen.frameGuardSince = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitFrameAfter$3, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<Long, Continuation<? super Unit>, Object>, SuspendFunction {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        AnonymousClass3() {
            super(2, DelayKt.class, "delay", "delay(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        public final Object invoke(long p0, Continuation<? super Unit> continuation) {
            return DelayKt.delay(p0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long awaitFrameAfter$lambda$21(AndroidScreen this$0) {
        AgentDisplay current = this$0.display.getCurrent();
        if (current != null) {
            return current.lastFrameAt();
        }
        return null;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$readVisibleText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/VisibleTextLine;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$readVisibleText$2", f = "AndroidScreen.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, s = {})
    static final class C08682 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends VisibleTextLine>>, Object> {
        int label;

        C08682(Continuation<? super C08682> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08682(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends VisibleTextLine>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<VisibleTextLine>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<VisibleTextLine>> continuation) {
            return ((C08682) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay() || !AndroidScreen.this.frameServable() || Intrinsics.areEqual(AndroidScreen.this.frameBlack(), Boxing.boxBoolean(true))) {
                        return null;
                    }
                    this.label = 1;
                    Object obj = StillFrameRead.INSTANCE.read(AnonymousClass1.INSTANCE, new C01552(null), new AnonymousClass3(AndroidScreen.this), new AnonymousClass4(AndroidScreen.this, null), this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return obj;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$readVisibleText$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            AnonymousClass1() {
                super(0, SystemClock.class, "uptimeMillis", "uptimeMillis()J", 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Long invoke() {
                return Long.valueOf(SystemClock.uptimeMillis());
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$readVisibleText$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$readVisibleText$2$2", f = "AndroidScreen.kt", i = {}, l = {276}, m = "invokeSuspend", n = {}, s = {})
        static final class C01552 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
            /* synthetic */ long J$0;
            int label;

            C01552(Continuation<? super C01552> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01552 c01552 = new C01552(continuation);
                c01552.J$0 = ((Number) obj).longValue();
                return c01552;
            }

            public final Object invoke(long j, Continuation<? super Unit> continuation) {
                return ((C01552) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
                return invoke(l.longValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        long it = this.J$0;
                        this.label = 1;
                        if (DelayKt.delay(it, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$readVisibleText$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<int[]> {
            AnonymousClass3(Object obj) {
                super(0, obj, AndroidScreen.class, "frameSignature", "frameSignature()[I", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final int[] invoke() {
                return ((AndroidScreen) this.receiver).frameSignature();
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$readVisibleText$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/VisibleTextLine;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$readVisibleText$2$4", f = "AndroidScreen.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super List<? extends VisibleTextLine>>, Object> {
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(AndroidScreen androidScreen, Continuation<? super AnonymousClass4> continuation) {
                super(1, continuation);
                this.this$0 = androidScreen;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends VisibleTextLine>> continuation) {
                return invoke2((Continuation<? super List<VisibleTextLine>>) continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Continuation<? super List<VisibleTextLine>> continuation) {
                return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) throws Exception {
                Bitmap it;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        AgentDisplay agentDisplay = (AgentDisplay) this.this$0.display.getCurrent();
                        if (agentDisplay == null || (it = agentDisplay.latestFrameBitmap()) == null) {
                            return null;
                        }
                        PhoneOcr phoneOcr = PhoneOcr.INSTANCE;
                        this.label = 1;
                        Object obj = phoneOcr.read(it, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = obj;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return (List) $result;
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object readVisibleText(Continuation<? super List<VisibleTextLine>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08682(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$frameGrid$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/visual/FrameGrid;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$frameGrid$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08482 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FrameGrid>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C08482(Continuation<? super C08482> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08482 c08482 = AndroidScreen.this.new C08482(continuation);
            c08482.L$0 = obj;
            return c08482;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FrameGrid> continuation) {
            return ((C08482) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AgentDisplay agentDisplay;
            StateFlow<Bitmap> frames;
            Bitmap bmp;
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!AndroidScreen.this.frameServable() || (agentDisplay = (AgentDisplay) AndroidScreen.this.display.getCurrent()) == null || (frames = agentDisplay.getFrames()) == null || (bmp = frames.getValue()) == null) {
                        return null;
                    }
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(FrameGrid.INSTANCE.sample(bmp.getWidth(), bmp.getHeight(), new AndroidScreen$frameGrid$2$1$1(bmp)));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        return null;
                    }
                    return objM13175constructorimpl;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object frameGrid(Continuation<? super FrameGrid> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08482(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$checkScreen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenCheck;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$checkScreen$2", f = "AndroidScreen.kt", i = {1, 1}, l = {292, 297}, m = "invokeSuspend", n = {"black", "quiet"}, s = {"L$0", "Z$0"})
    static final class C08372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenCheck>, Object> {
        Object L$0;
        boolean Z$0;
        int label;

        C08372(Continuation<? super C08372> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08372(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenCheck> continuation) {
            return ((C08372) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0080  */
        /* JADX WARN: Code duplicated, block: B:19:0x0087  */
        /* JADX WARN: Code duplicated, block: B:20:0x0089  */
        /* JADX WARN: Code duplicated, block: B:23:0x0097  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:29:0x00bc  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:32:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:41:0x0100  */
        /* JADX WARN: Code duplicated, block: B:44:0x010b  */
        /* JADX WARN: Code duplicated, block: B:52:0x012a  */
        /* JADX WARN: Code duplicated, block: B:53:0x012c  */
        /* JADX WARN: Code duplicated, block: B:56:0x013b  */
        /* JADX WARN: Code duplicated, block: B:60:0x011e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x0105 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            Object objWithEventClock;
            boolean quiet;
            List black;
            Boolean boolFrameBlack;
            List black2;
            Object $result2;
            boolean quiet2;
            List black3;
            boolean p0;
            boolean p1;
            Iterable $this$count$iv;
            int $i$f$count;
            NodeEntry it;
            boolean z;
            Boolean boolFrameBlack2;
            boolean p2;
            boolean p3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return ScreenDiagnosis.INSTANCE.classify(new ScreenFacts(null, false, 0, false, CollectionsKt.emptyList(), CollectionsKt.emptyList(), false, false, null, 384, null));
                    }
                    this.label = 1;
                    objWithEventClock = AndroidScreen.this.withEventClock(new AndroidScreen$checkScreen$2$quiet$1(null), this);
                    if (objWithEventClock == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    quiet = ((Boolean) objWithEventClock).booleanValue();
                    black = new ArrayList();
                    boolFrameBlack = AndroidScreen.this.frameBlack();
                    if (boolFrameBlack != null) {
                        p0 = boolFrameBlack.booleanValue();
                        if (p0) {
                            p1 = true;
                        } else {
                            p1 = false;
                        }
                        Boxing.boxBoolean(black.add(Boxing.boxBoolean(p1)));
                    }
                    if (quiet) {
                        this.L$0 = black;
                        this.Z$0 = quiet;
                        this.label = 2;
                        if (AndroidScreen.this.withEventClock(new C01512(null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        quiet2 = quiet;
                        black3 = black;
                        boolFrameBlack2 = AndroidScreen.this.frameBlack();
                        if (boolFrameBlack2 != null) {
                            p2 = boolFrameBlack2.booleanValue();
                            if (p2) {
                                p3 = true;
                            } else {
                                p3 = false;
                            }
                            Boxing.boxBoolean(black3.add(Boxing.boxBoolean(p3)));
                        }
                        black2 = black3;
                        quiet = quiet2;
                    } else {
                        black2 = black;
                    }
                    ScreenRead r = AndroidScreen.this.read();
                    ScreenDiagnosis screenDiagnosis = ScreenDiagnosis.INSTANCE;
                    String topPackage = r.getTopPackage();
                    boolean hasAppWindow = r.getHasAppWindow();
                    boolean anyAppWindow = r.getAnyAppWindow();
                    $this$count$iv = r.getEntries();
                    if (($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                        int count$iv = 0;
                        for (Object element$iv : $this$count$iv) {
                            it = (NodeEntry) element$iv;
                            if (!it.getElement().getMeaningful() && (count$iv = count$iv + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                        $i$f$count = count$iv;
                    } else {
                        $i$f$count = 0;
                    }
                    if (quiet) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return screenDiagnosis.classify(new ScreenFacts(topPackage, hasAppWindow, $i$f$count, z, black2, r.getTexts(), r.getPasswordField(), anyAppWindow, r.getTopPackage() == null ? AndroidScreen.this.foregroundTaskPackage() : null));
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    objWithEventClock = $result;
                    quiet = ((Boolean) objWithEventClock).booleanValue();
                    black = new ArrayList();
                    boolFrameBlack = AndroidScreen.this.frameBlack();
                    if (boolFrameBlack != null) {
                        p0 = boolFrameBlack.booleanValue();
                        if (p0) {
                            p1 = true;
                        } else {
                            p1 = false;
                        }
                        Boxing.boxBoolean(black.add(Boxing.boxBoolean(p1)));
                    }
                    if (quiet) {
                        this.L$0 = black;
                        this.Z$0 = quiet;
                        this.label = 2;
                        if (AndroidScreen.this.withEventClock(new C01512(null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        quiet2 = quiet;
                        black3 = black;
                        boolFrameBlack2 = AndroidScreen.this.frameBlack();
                        if (boolFrameBlack2 != null) {
                            p2 = boolFrameBlack2.booleanValue();
                            if (p2) {
                                p3 = true;
                            } else {
                                p3 = false;
                            }
                            Boxing.boxBoolean(black3.add(Boxing.boxBoolean(p3)));
                        }
                        black2 = black3;
                        quiet = quiet2;
                    } else {
                        black2 = black;
                    }
                    ScreenRead r2 = AndroidScreen.this.read();
                    ScreenDiagnosis screenDiagnosis2 = ScreenDiagnosis.INSTANCE;
                    String topPackage2 = r2.getTopPackage();
                    boolean hasAppWindow2 = r2.getHasAppWindow();
                    boolean anyAppWindow2 = r2.getAnyAppWindow();
                    $this$count$iv = r2.getEntries();
                    if ($this$count$iv instanceof Collection) {
                        int count$iv2 = 0;
                        while (r13.hasNext()) {
                            it = (NodeEntry) element$iv;
                            if (!it.getElement().getMeaningful()) {
                            }
                        }
                        $i$f$count = count$iv2;
                    } else {
                        int count$iv3 = 0;
                        while (r13.hasNext()) {
                            it = (NodeEntry) element$iv;
                            if (!it.getElement().getMeaningful()) {
                            }
                        }
                        $i$f$count = count$iv3;
                    }
                    if (quiet) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return screenDiagnosis2.classify(new ScreenFacts(topPackage2, hasAppWindow2, $i$f$count, z, black2, r2.getTexts(), r2.getPasswordField(), anyAppWindow2, r2.getTopPackage() == null ? AndroidScreen.this.foregroundTaskPackage() : null));
                case 2:
                    $result2 = obj;
                    quiet2 = this.Z$0;
                    black3 = (List) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    boolFrameBlack2 = AndroidScreen.this.frameBlack();
                    if (boolFrameBlack2 != null) {
                        p2 = boolFrameBlack2.booleanValue();
                        if (p2) {
                            p3 = true;
                        } else {
                            p3 = false;
                        }
                        Boxing.boxBoolean(black3.add(Boxing.boxBoolean(p3)));
                    }
                    black2 = black3;
                    quiet = quiet2;
                    ScreenRead r3 = AndroidScreen.this.read();
                    ScreenDiagnosis screenDiagnosis3 = ScreenDiagnosis.INSTANCE;
                    String topPackage3 = r3.getTopPackage();
                    boolean hasAppWindow3 = r3.getHasAppWindow();
                    boolean anyAppWindow3 = r3.getAnyAppWindow();
                    $this$count$iv = r3.getEntries();
                    if ($this$count$iv instanceof Collection) {
                        int count$iv4 = 0;
                        while (r13.hasNext()) {
                            it = (NodeEntry) element$iv;
                            if (!it.getElement().getMeaningful()) {
                            }
                        }
                        $i$f$count = count$iv4;
                    } else {
                        int count$iv5 = 0;
                        while (r13.hasNext()) {
                            it = (NodeEntry) element$iv;
                            if (!it.getElement().getMeaningful()) {
                            }
                        }
                        $i$f$count = count$iv5;
                    }
                    if (quiet) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return screenDiagnosis3.classify(new ScreenFacts(topPackage3, hasAppWindow3, $i$f$count, z, black2, r3.getTexts(), r3.getPasswordField(), anyAppWindow3, r3.getTopPackage() == null ? AndroidScreen.this.foregroundTaskPackage() : null));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$checkScreen$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$checkScreen$2$2", f = "AndroidScreen.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
        static final class C01512 extends SuspendLambda implements Function2<EventClock, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C01512(Continuation<? super C01512> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01512 c01512 = new C01512(continuation);
                c01512.L$0 = obj;
                return c01512;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(EventClock eventClock, Continuation<? super Boolean> continuation) {
                return ((C01512) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        EventClock clock = (EventClock) this.L$0;
                        this.label = 1;
                        Object objAwaitQuiet = clock.awaitQuiet(300L, 800L, this);
                        return objAwaitQuiet == coroutine_suspended ? coroutine_suspended : objAwaitQuiet;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object checkScreen(Continuation<? super ScreenCheck> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08372(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$waitStable$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$waitStable$2", f = "AndroidScreen.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
    static final class C08862 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08862(long j, Continuation<? super C08862> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08862(this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08862) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return Boxing.boxBoolean(true);
                    }
                    this.label = 1;
                    Object objWithEventClock = AndroidScreen.this.withEventClock(new AnonymousClass1(this.$timeoutMs, null), this);
                    if (objWithEventClock == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithEventClock;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$waitStable$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$waitStable$2$1", f = "AndroidScreen.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<EventClock, Continuation<? super Boolean>, Object> {
            final /* synthetic */ long $timeoutMs;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$timeoutMs = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMs, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(EventClock eventClock, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        EventClock clock = (EventClock) this.L$0;
                        this.label = 1;
                        Object objAwaitQuiet = clock.awaitQuiet(500L, this.$timeoutMs, this);
                        return objAwaitQuiet == coroutine_suspended ? coroutine_suspended : objAwaitQuiet;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object waitStable(long timeoutMs, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08862(timeoutMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$2", f = "AndroidScreen.kt", i = {}, l = {323, 324}, m = "invokeSuspend", n = {}, s = {})
    static final class C08302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ long $timeoutMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08302(long j, Continuation<? super C08302> continuation) {
            super(2, continuation);
            this.$timeoutMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08302(this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/view/accessibility/AccessibilityEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$2$1", f = "AndroidScreen.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AccessibilityEvent>, Object> {
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidScreen;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AccessibilityEvent> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: AndroidScreen.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroid/view/accessibility/AccessibilityEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$2$1$1", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01501 extends SuspendLambda implements Function2<AccessibilityEvent, Continuation<? super Boolean>, Object> {
                /* synthetic */ Object L$0;
                int label;

                C01501(Continuation<? super C01501> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C01501 c01501 = new C01501(continuation);
                    c01501.L$0 = obj;
                    return c01501;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(AccessibilityEvent accessibilityEvent, Continuation<? super Boolean> continuation) {
                    return ((C01501) create(accessibilityEvent, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            AccessibilityEvent it = (AccessibilityEvent) this.L$0;
                            return Boxing.boxBoolean((it.getEventType() & AndroidScreen.IGNORED_EVENTS) == 0);
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objFirst = FlowKt.first(this.this$0.a11y.eventsFor(this.this$0.getDisplayId()), new C01501(null), this);
                        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0061  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        this.label = 1;
                        if (DelayKt.delay(RangesKt.coerceAtLeast(this.$timeoutMs, 0L), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Boxing.boxBoolean(false);
                    }
                    this.label = 2;
                    Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(RangesKt.coerceAtLeast(this.$timeoutMs, 0L), new AnonymousClass1(AndroidScreen.this, null), this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithTimeoutOrNull;
                    return Boxing.boxBoolean($result != null);
                case 1:
                    ResultKt.throwOnFailure($result);
                    return Boxing.boxBoolean(false);
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Boxing.boxBoolean($result != null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object awaitChange(long timeoutMs, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08302(timeoutMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$waitFor$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$waitFor$2", f = "AndroidScreen.kt", i = {}, l = {329, 331}, m = "invokeSuspend", n = {}, s = {})
    static final class C08852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $condition;
        final /* synthetic */ long $timeoutMs;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08852(String str, long j, String str2, Continuation<? super C08852> continuation) {
            super(2, continuation);
            this.$condition = str;
            this.$timeoutMs = j;
            this.$value = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08852(this.$condition, this.$timeoutMs, this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return Boxing.boxBoolean(false);
                    }
                    boolean z = true;
                    if (Intrinsics.areEqual(this.$condition, BuildConfig.UPDATE_CHANNEL)) {
                        this.label = 1;
                        Object objWaitStable = AndroidScreen.this.waitStable(this.$timeoutMs, this);
                        if (objWaitStable == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objWaitStable;
                    }
                    if (SetsKt.setOf((Object[]) new String[]{"appear", "disappear", MainScreenWatch.KEY_ACTIVITY}).contains(this.$condition)) {
                        String str = this.$value;
                        if (str != null && !StringsKt.isBlank(str)) {
                            z = false;
                        }
                        if (!z) {
                            this.label = 2;
                            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass1(this.$timeoutMs, AndroidScreen.this, this.$condition, this.$value, null), this);
                            if (objCoroutineScope == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objCoroutineScope;
                        }
                    }
                    return Boxing.boxBoolean(false);
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$waitFor$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$waitFor$2$1", f = "AndroidScreen.kt", i = {0, 0}, l = {352}, m = "invokeSuspend", n = {"changed", "job"}, s = {"L$0", "L$1"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $condition;
            final /* synthetic */ long $timeoutMs;
            final /* synthetic */ String $value;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(long j, AndroidScreen androidScreen, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$timeoutMs = j;
                this.this$0 = androidScreen;
                this.$condition = str;
                this.$value = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMs, this.this$0, this.$condition, this.$value, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00ae A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #0 {all -> 0x00c3, blocks: (B:21:0x00aa, B:23:0x00ae), top: B:34:0x00aa }] */
            /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) throws Throwable {
                Job job;
                Channel changed;
                Object $result2;
                Object $result3;
                Boolean bool;
                boolean zBooleanValue;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                        Channel changed2 = ChannelKt.Channel$default(-1, null, null, 6, null);
                        Job job2 = BuildersKt__Builders_commonKt.launch$default($this$coroutineScope, null, CoroutineStart.UNDISPATCHED, new AndroidScreen$waitFor$2$1$job$1(this.this$0, this.$condition, this.$value, changed2, null), 1, null);
                        try {
                            if (!invokeSuspend$matched(this.$condition, $this$coroutineScope, this.this$0, this.$value)) {
                                this.L$0 = changed2;
                                this.L$1 = job2;
                                this.label = 1;
                                Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(RangesKt.coerceAtLeast(this.$timeoutMs, 0L), new C01561(changed2, this.$condition, $this$coroutineScope, this.this$0, this.$value, null), this);
                                if (objWithTimeoutOrNull == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                job = job2;
                                changed = changed2;
                                $result2 = $result;
                                $result3 = objWithTimeoutOrNull;
                                try {
                                    bool = (Boolean) $result3;
                                    if (bool != null) {
                                        zBooleanValue = bool.booleanValue();
                                        break;
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                    SendChannel.DefaultImpls.close$default(changed, null, 1, null);
                                    return Boxing.boxBoolean(zBooleanValue);
                                } catch (Throwable th) {
                                    th = th;
                                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                                    SendChannel.DefaultImpls.close$default(changed, null, 1, null);
                                    throw th;
                                }
                            }
                            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                            SendChannel.DefaultImpls.close$default(changed2, null, 1, null);
                            return boolBoxBoolean;
                        } catch (Throwable th2) {
                            th = th2;
                            job = job2;
                            changed = changed2;
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            SendChannel.DefaultImpls.close$default(changed, null, 1, null);
                            throw th;
                        }
                    case 1:
                        $result3 = $result;
                        job = (Job) this.L$1;
                        changed = (Channel) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result3);
                            $result2 = $result3;
                            bool = (Boolean) $result3;
                            if (bool != null) {
                                zBooleanValue = bool.booleanValue();
                                break;
                            } else {
                                zBooleanValue = false;
                            }
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            SendChannel.DefaultImpls.close$default(changed, null, 1, null);
                            return Boxing.boxBoolean(zBooleanValue);
                        } catch (Throwable th3) {
                            th = th3;
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                            SendChannel.DefaultImpls.close$default(changed, null, 1, null);
                            throw th;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:53:0x00e2 A[LOOP:1: B:24:0x0078->B:53:0x00e2, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:71:0x0125  */
            /* JADX WARN: Code duplicated, block: B:83:0x00e0 A[SYNTHETIC] */
            public static final boolean invokeSuspend$matched(String $condition, CoroutineScope $this$coroutineScope, AndroidScreen this$0, String $value) {
                Object objM13175constructorimpl;
                boolean z;
                boolean z2;
                boolean z3;
                boolean exists;
                boolean z4;
                boolean z5 = true;
                boolean z6 = false;
                if (Intrinsics.areEqual($condition, MainScreenWatch.KEY_ACTIVITY)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String str = this$0.shell.topActivity(this$0.getDisplayId());
                        if (str == null || !StringsKt.contains((CharSequence) str, (CharSequence) $value, true)) {
                            z5 = false;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z5));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = false;
                    }
                    return ((Boolean) objM13175constructorimpl).booleanValue();
                }
                ScreenRead r = this$0.read();
                Iterable $this$any$iv = r.getWindows();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        Object element$iv = it.next();
                        UiWindowTree w = (UiWindowTree) element$iv;
                        String title = w.getTitle();
                        if (!((title == null || !StringsKt.contains((CharSequence) title, (CharSequence) $value, true)) ? z6 : true)) {
                            Iterable $this$any$iv2 = w.getNodes();
                            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                                Iterator it2 = $this$any$iv2.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    Object element$iv2 = it2.next();
                                    UiTreeNode n = (UiTreeNode) element$iv2;
                                    if (this$0.containsText(n, $value)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            } else {
                                z3 = z6;
                            }
                            if (!z3) {
                                z2 = false;
                            }
                            if (z2) {
                                z = true;
                                break;
                            }
                            z6 = false;
                        }
                        z2 = true;
                        if (z2) {
                            z = true;
                            break;
                        }
                        z6 = false;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    exists = true;
                } else {
                    Iterable $this$any$iv3 = r.getTexts();
                    if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
                        Iterator it3 = $this$any$iv3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                Object element$iv3 = it3.next();
                                String it4 = (String) element$iv3;
                                if (StringsKt.contains((CharSequence) it4, (CharSequence) $value, true)) {
                                    z4 = true;
                                    break;
                                }
                            } else {
                                z4 = false;
                                break;
                            }
                        }
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        exists = true;
                    } else {
                        exists = false;
                    }
                }
                return exists == Intrinsics.areEqual($condition, "appear");
            }

            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$waitFor$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: AndroidScreen.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$waitFor$2$1$1", f = "AndroidScreen.kt", i = {}, l = {354}, m = "invokeSuspend", n = {}, s = {})
            static final class C01561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
                final /* synthetic */ CoroutineScope $$this$coroutineScope;
                final /* synthetic */ Channel<Boolean> $changed;
                final /* synthetic */ String $condition;
                final /* synthetic */ String $value;
                int label;
                final /* synthetic */ AndroidScreen this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01561(Channel<Boolean> channel, String str, CoroutineScope coroutineScope, AndroidScreen androidScreen, String str2, Continuation<? super C01561> continuation) {
                    super(2, continuation);
                    this.$changed = channel;
                    this.$condition = str;
                    this.$$this$coroutineScope = coroutineScope;
                    this.this$0 = androidScreen;
                    this.$value = str2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C01561(this.$changed, this.$condition, this.$$this$coroutineScope, this.this$0, this.$value, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                    return ((C01561) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:10:0x002b A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:11:0x002c  */
                /* JADX WARN: Code duplicated, block: B:14:0x0041 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:15:0x0043  */
                /* JADX WARN: Code duplicated, block: B:17:0x0048  */
                /* JADX WARN: Code duplicated, block: B:19:0x0056  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002c -> B:12:0x0031). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0043
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                    /*
                        r8 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r8.label
                        r2 = 1
                        switch(r1) {
                            case 0: goto L19;
                            case 1: goto L12;
                            default: goto La;
                        }
                    La:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r0)
                        throw r9
                    L12:
                        kotlin.ResultKt.throwOnFailure(r9)
                        r3 = r8
                        r1 = r0
                        r0 = r9
                        goto L31
                    L19:
                        kotlin.ResultKt.throwOnFailure(r9)
                        r1 = r8
                    L1d:
                        kotlinx.coroutines.channels.Channel<java.lang.Boolean> r3 = r1.$changed
                        r4 = r1
                        kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                        r1.label = r2
                        java.lang.Object r3 = r3.receive(r4)
                        if (r3 != r0) goto L2c
                        return r0
                    L2c:
                        r7 = r0
                        r0 = r9
                        r9 = r3
                        r3 = r1
                        r1 = r7
                    L31:
                        java.lang.Boolean r9 = (java.lang.Boolean) r9
                        boolean r9 = r9.booleanValue()
                        java.lang.String r4 = r3.$condition
                        java.lang.String r5 = "activity"
                        boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
                        if (r4 == 0) goto L48
                        if (r9 == 0) goto L5b
                        java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                        return r1
                    L48:
                        java.lang.String r9 = r3.$condition
                        kotlinx.coroutines.CoroutineScope r4 = r3.$$this$coroutineScope
                        com.mibot.cap.phone.a11y.AndroidScreen r5 = r3.this$0
                        java.lang.String r6 = r3.$value
                        boolean r9 = com.mibot.cap.phone.a11y.AndroidScreen.C08852.AnonymousClass1.access$invokeSuspend$matched(r9, r4, r5, r6)
                        if (r9 == 0) goto L5b
                        java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                        return r9
                    L5b:
                        r9 = r0
                        r0 = r1
                        r1 = r3
                        goto L1d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.C08852.AnonymousClass1.C01561.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object waitFor(String condition, String value, long timeoutMs, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08852(condition, timeoutMs, value, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:? A[LOOP:0: B:24:0x004e->B:35:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public final boolean containsText(UiTreeNode node, String text) {
        Iterable $this$any$iv;
        Iterator it;
        boolean z;
        UiTreeNode it2;
        if (node.getSecret()) {
            $this$any$iv = node.getChildren();
            if (($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        it2 = (UiTreeNode) element$iv;
                        if (containsText(it2, text)) {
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
            if (!z) {
                return false;
            }
        } else {
            String text2 = node.getText();
            if (!(text2 != null && StringsKt.contains((CharSequence) text2, (CharSequence) text, true))) {
                String description = node.getDescription();
                if (!(description != null && StringsKt.contains((CharSequence) description, (CharSequence) text, true))) {
                    $this$any$iv = node.getChildren();
                    if ($this$any$iv instanceof Collection) {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv2 = it.next();
                                it2 = (UiTreeNode) element$iv2;
                                if (containsText(it2, text)) {
                                    z = true;
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                    } else {
                        it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv3 = it.next();
                                it2 = (UiTreeNode) element$iv3;
                                if (containsText(it2, text)) {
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
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2", f = "AndroidScreen.kt", i = {}, l = {370, 374}, m = "invokeSuspend", n = {}, s = {})
    static final class C08592 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenEvent>, Object> {
        final /* synthetic */ String $kind;
        final /* synthetic */ String $packageName;
        final /* synthetic */ long $timeoutMs;
        int label;
        final /* synthetic */ AndroidScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08592(String str, long j, AndroidScreen androidScreen, String str2, Continuation<? super C08592> continuation) {
            super(2, continuation);
            this.$kind = str;
            this.$timeoutMs = j;
            this.this$0 = androidScreen;
            this.$packageName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08592(this.$kind, this.$timeoutMs, this.this$0, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenEvent> continuation) {
            return ((C08592) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2$1", f = "AndroidScreen.kt", i = {}, l = {371}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenEvent>, Object> {
            final /* synthetic */ String $packageName;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidScreen;
                this.$packageName = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$packageName, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenEvent> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: AndroidScreen.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/mibot/core/uistate/ScreenEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2$1$1", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            static final class C01531 extends SuspendLambda implements Function2<ScreenEvent, Continuation<? super Boolean>, Object> {
                final /* synthetic */ String $packageName;
                /* synthetic */ Object L$0;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C01531(String str, Continuation<? super C01531> continuation) {
                    super(2, continuation);
                    this.$packageName = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C01531 c01531 = new C01531(this.$packageName, continuation);
                    c01531.L$0 = obj;
                    return c01531;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(ScreenEvent screenEvent, Continuation<? super Boolean> continuation) {
                    return ((C01531) create(screenEvent, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            ScreenEvent it = (ScreenEvent) this.L$0;
                            return Boxing.boxBoolean(this.$packageName == null || Intrinsics.areEqual(it.getPackageName(), this.$packageName));
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objFirst = FlowKt.first(this.this$0.a11y.notificationEvents(), new C01531(this.$packageName, null), this);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objFirst;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (Intrinsics.areEqual(this.$kind, "notification")) {
                        this.label = 1;
                        Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new AnonymousClass1(this.this$0, this.$packageName, null), this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objWithTimeoutOrNull;
                    }
                    if (!this.this$0.getHasDisplay()) {
                        return null;
                    }
                    this.label = 2;
                    Object objWithTimeoutOrNull2 = TimeoutKt.withTimeoutOrNull(this.$timeoutMs, new C01542(this.this$0, this.$packageName, this.$kind, null), this);
                    if (objWithTimeoutOrNull2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithTimeoutOrNull2;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ScreenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$nextEvent$2$2", f = "AndroidScreen.kt", i = {}, l = {375}, m = "invokeSuspend", n = {}, s = {})
        static final class C01542 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScreenEvent>, Object> {
            final /* synthetic */ String $kind;
            final /* synthetic */ String $packageName;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01542(AndroidScreen androidScreen, String str, String str2, Continuation<? super C01542> continuation) {
                super(2, continuation);
                this.this$0 = androidScreen;
                this.$packageName = str;
                this.$kind = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C01542(this.this$0, this.$packageName, this.$kind, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScreenEvent> continuation) {
                return ((C01542) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object $result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        Object objFirst = FlowKt.first(this.this$0.a11y.eventsFor(this.this$0.getDisplayId()), new AndroidScreen$nextEvent$2$2$event$1(this.$packageName, this.$kind, null), this);
                        if (objFirst == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objFirst;
                        break;
                        break;
                    case 1:
                        $result = obj;
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AccessibilityEvent event = (AccessibilityEvent) $result;
                String strEventTypeToString = AccessibilityEvent.eventTypeToString(event.getEventType());
                Intrinsics.checkNotNullExpressionValue(strEventTypeToString, "eventTypeToString(...)");
                CharSequence packageName = event.getPackageName();
                String string = packageName != null ? packageName.toString() : null;
                List<CharSequence> text = event.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                return new ScreenEvent(strEventTypeToString, string, StringsKt.take(CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, null, 62, null), 2000));
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object nextEvent(String kind, String packageName, long timeoutMs, Continuation<? super ScreenEvent> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08592(kind, timeoutMs, this, packageName, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/ScreenEvent;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2", f = "AndroidScreen.kt", i = {0}, l = {400}, m = "invokeSuspend", n = {"collected"}, s = {"L$0"})
    static final class C08872 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ScreenEvent>>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ String $kind;
        final /* synthetic */ int $maxEvents;
        final /* synthetic */ String $packageName;
        Object L$0;
        int label;
        final /* synthetic */ AndroidScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08872(String str, AndroidScreen androidScreen, long j, String str2, int i, Continuation<? super C08872> continuation) {
            super(2, continuation);
            this.$kind = str;
            this.this$0 = androidScreen;
            this.$durationMs = j;
            this.$packageName = str2;
            this.$maxEvents = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08872(this.$kind, this.this$0, this.$durationMs, this.$packageName, this.$maxEvents, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ScreenEvent>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<ScreenEvent>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ScreenEvent>> continuation) {
            return ((C08872) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Flow<ScreenEvent> flow;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!Intrinsics.areEqual(this.$kind, "notification") && !this.this$0.getHasDisplay()) {
                        return CollectionsKt.emptyList();
                    }
                    List collected = new ArrayList();
                    if (Intrinsics.areEqual(this.$kind, "notification")) {
                        final Flow<ScreenEvent> flowNotificationEvents = this.this$0.a11y.notificationEvents();
                        final String str = this.$packageName;
                        flow = new Flow<ScreenEvent>() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$filter$1

                            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: Emitters.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ String $packageName$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$filter$1$2", f = "AndroidScreen.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.result = obj;
                                        this.label |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$packageName$inlined = str;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object value, Continuation $completion) {
                                    AnonymousClass1 anonymousClass1;
                                    if ($completion instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) $completion;
                                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.label -= Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1($completion);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1($completion);
                                    }
                                    Object $result = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (anonymousClass1.label) {
                                        case 0:
                                            ResultKt.throwOnFailure($result);
                                            FlowCollector $this$filter_u24lambda_u240 = this.$this_unsafeFlow;
                                            ScreenEvent it = (ScreenEvent) value;
                                            if (this.$packageName$inlined == null || Intrinsics.areEqual(it.getPackageName(), this.$packageName$inlined)) {
                                                anonymousClass1.label = 1;
                                                if ($this$filter_u24lambda_u240.emit(value, anonymousClass1) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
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

                            @Override // kotlinx.coroutines.flow.Flow
                            public Object collect(FlowCollector<? super ScreenEvent> flowCollector, Continuation $completion) {
                                Object objCollect = flowNotificationEvents.collect(new AnonymousClass2(flowCollector, str), $completion);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                    } else {
                        final Flow<AccessibilityEvent> flowEventsFor = this.this$0.a11y.eventsFor(this.this$0.getDisplayId());
                        final String str2 = this.$packageName;
                        final String str3 = this.$kind;
                        final Flow<AccessibilityEvent> flow2 = new Flow<AccessibilityEvent>() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$filter$2

                            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$filter$2$2, reason: invalid class name */
                            /* JADX INFO: compiled from: Emitters.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ String $kind$inlined;
                                final /* synthetic */ String $packageName$inlined;
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$filter$2$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$filter$2$2", f = "AndroidScreen.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    Object L$0;
                                    Object L$1;
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.result = obj;
                                        this.label |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector, String str, String str2) {
                                    this.$this_unsafeFlow = flowCollector;
                                    this.$packageName$inlined = str;
                                    this.$kind$inlined = str2;
                                }

                                /* JADX WARN: Code duplicated, block: B:21:0x005a  */
                                /* JADX WARN: Code duplicated, block: B:23:0x0064  */
                                /* JADX WARN: Code duplicated, block: B:29:0x0077  */
                                /* JADX WARN: Code duplicated, block: B:30:0x0079  */
                                /* JADX WARN: Code duplicated, block: B:41:0x0099  */
                                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object value, Continuation $completion) {
                                    AnonymousClass1 anonymousClass1;
                                    String str;
                                    boolean z;
                                    if ($completion instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) $completion;
                                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.label -= Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1($completion);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1($completion);
                                    }
                                    Object $result = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (anonymousClass1.label) {
                                        case 0:
                                            ResultKt.throwOnFailure($result);
                                            FlowCollector $this$filter_u24lambda_u240 = this.$this_unsafeFlow;
                                            AccessibilityEvent event = (AccessibilityEvent) value;
                                            boolean z2 = false;
                                            if (this.$packageName$inlined == null) {
                                                str = this.$kind$inlined;
                                                if (!Intrinsics.areEqual(str, "window")) {
                                                    z = !Intrinsics.areEqual(str, "content") || event.getEventType() == 2048 || event.getEventType() == 16;
                                                } else if (event.getEventType() != 32 || event.getEventType() == 4194304) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                if (z) {
                                                    z2 = true;
                                                }
                                            } else {
                                                CharSequence packageName = event.getPackageName();
                                                if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, this.$packageName$inlined)) {
                                                    str = this.$kind$inlined;
                                                    if (!Intrinsics.areEqual(str, "window")) {
                                                        if (event.getEventType() != 32) {
                                                            z = true;
                                                        } else {
                                                            z = true;
                                                        }
                                                    } else if (Intrinsics.areEqual(str, "content")) {
                                                        z = true;
                                                    }
                                                    if (z) {
                                                        z2 = true;
                                                    }
                                                }
                                            }
                                            if (z2) {
                                                anonymousClass1.label = 1;
                                                if ($this$filter_u24lambda_u240.emit(value, anonymousClass1) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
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

                            @Override // kotlinx.coroutines.flow.Flow
                            public Object collect(FlowCollector<? super AccessibilityEvent> flowCollector, Continuation $completion) {
                                Object objCollect = flowEventsFor.collect(new AnonymousClass2(flowCollector, str2, str3), $completion);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                        flow = new Flow<ScreenEvent>() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$map$1

                            /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                            /* JADX INFO: compiled from: Emitters.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            public static final class AnonymousClass2<T> implements FlowCollector {
                                final /* synthetic */ FlowCollector $this_unsafeFlow;

                                /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                                @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$invokeSuspend$$inlined$map$1$2", f = "AndroidScreen.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                                public static final class AnonymousClass1 extends ContinuationImpl {
                                    Object L$0;
                                    int label;
                                    /* synthetic */ Object result;

                                    public AnonymousClass1(Continuation continuation) {
                                        super(continuation);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object obj) {
                                        this.result = obj;
                                        this.label |= Integer.MIN_VALUE;
                                        return AnonymousClass2.this.emit(null, this);
                                    }
                                }

                                public AnonymousClass2(FlowCollector flowCollector) {
                                    this.$this_unsafeFlow = flowCollector;
                                }

                                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                                @Override // kotlinx.coroutines.flow.FlowCollector
                                public final Object emit(Object value, Continuation $completion) {
                                    AnonymousClass1 anonymousClass1;
                                    if ($completion instanceof AnonymousClass1) {
                                        anonymousClass1 = (AnonymousClass1) $completion;
                                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                            anonymousClass1.label -= Integer.MIN_VALUE;
                                        } else {
                                            anonymousClass1 = new AnonymousClass1($completion);
                                        }
                                    } else {
                                        anonymousClass1 = new AnonymousClass1($completion);
                                    }
                                    Object $result = anonymousClass1.result;
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (anonymousClass1.label) {
                                        case 0:
                                            ResultKt.throwOnFailure($result);
                                            FlowCollector flowCollector = this.$this_unsafeFlow;
                                            AccessibilityEvent event = (AccessibilityEvent) value;
                                            String strEventTypeToString = AccessibilityEvent.eventTypeToString(event.getEventType());
                                            Intrinsics.checkNotNullExpressionValue(strEventTypeToString, "eventTypeToString(...)");
                                            CharSequence packageName = event.getPackageName();
                                            String string = packageName != null ? packageName.toString() : null;
                                            List<CharSequence> text = event.getText();
                                            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                                            String strJoinToString$default = CollectionsKt.joinToString$default(text, StringUtils.SPACE, null, null, 0, null, null, 62, null);
                                            if (StringsKt.isBlank(strJoinToString$default)) {
                                                CharSequence className = event.getClassName();
                                                String string2 = className != null ? className.toString() : null;
                                                strJoinToString$default = string2 == null ? "" : string2;
                                            }
                                            ScreenEvent screenEvent = new ScreenEvent(strEventTypeToString, string, StringsKt.take(strJoinToString$default, 2000));
                                            anonymousClass1.label = 1;
                                            if (flowCollector.emit(screenEvent, anonymousClass1) == coroutine_suspended) {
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

                            @Override // kotlinx.coroutines.flow.Flow
                            public Object collect(FlowCollector<? super ScreenEvent> flowCollector, Continuation $completion) {
                                Object objCollect = flow2.collect(new AnonymousClass2(flowCollector), $completion);
                                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                            }
                        };
                    }
                    this.L$0 = collected;
                    this.label = 1;
                    if (TimeoutKt.withTimeoutOrNull(this.$durationMs, new AnonymousClass1(flow, this.$maxEvents, collected, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return collected;
                case 1:
                    List collected2 = (List) this.L$0;
                    ResultKt.throwOnFailure($result);
                    return collected2;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$watchEvents$2$1", f = "AndroidScreen.kt", i = {}, l = {400}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<ScreenEvent> $collected;
            final /* synthetic */ int $maxEvents;
            final /* synthetic */ Flow<ScreenEvent> $stream;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Flow<ScreenEvent> flow, int i, List<ScreenEvent> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$stream = flow;
                this.$maxEvents = i;
                this.$collected = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$stream, this.$maxEvents, this.$collected, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Flow flowTake = FlowKt.take(this.$stream, this.$maxEvents);
                        final List<ScreenEvent> list = this.$collected;
                        this.label = 1;
                        if (flowTake.collect(new FlowCollector() { // from class: com.mibot.cap.phone.a11y.AndroidScreen.watchEvents.2.1.1
                            public final Object emit(ScreenEvent it, Continuation<? super Unit> continuation) {
                                list.add(it);
                                return Unit.INSTANCE;
                            }

                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                                return emit((ScreenEvent) value, (Continuation<? super Unit>) $completion);
                            }
                        }, this) == coroutine_suspended) {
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

    @Override // com.mibot.core.uistate.ScreenPort
    public Object watchEvents(String kind, String packageName, long durationMs, int maxEvents, Continuation<? super List<ScreenEvent>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08872(kind, this, durationMs, packageName, maxEvents, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$systemCommand$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/SystemCommandResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$systemCommand$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SystemCommandResult>, Object> {
        final /* synthetic */ String $command;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08762(String str, Continuation<? super C08762> continuation) {
            super(2, continuation);
            this.$command = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08762(this.$command, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SystemCommandResult> continuation) {
            return ((C08762) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws RemoteException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return null;
                    }
                    Bundle result = AndroidScreen.this.shell.runSystemCommand(AndroidScreen.this.getDisplayId(), this.$command);
                    int i = result.getInt("exitCode", -1);
                    String string = result.getString("output");
                    if (string == null) {
                        string = "";
                    }
                    return new SystemCommandResult(i, string);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object systemCommand(String command, Continuation<? super SystemCommandResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08762(command, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$tapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$tapRef$2", f = "AndroidScreen.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {})
    static final class C08782 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08782(String str, String str2, Continuation<? super C08782> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08782(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08782) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    Pair target = AndroidScreen.this.resolve(this.$ref, this.$snapshotId);
                    if (target != null) {
                        this.label = 1;
                        Object objVerified = AndroidScreen.this.verified((String) target.getSecond(), new AnonymousClass1(AndroidScreen.this, target, null), this);
                        if (objVerified == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objVerified;
                    } else {
                        return (ActionResult) new ActionResult.Failed("ref_expired", null, 2, null);
                    }
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (ActionResult) $result;
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$tapRef$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$tapRef$2$1", f = "AndroidScreen.kt", i = {}, l = {416}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ Pair<AccessibilityNodeInfo, String> $target;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(AndroidScreen androidScreen, Pair<? extends AccessibilityNodeInfo, String> pair, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidScreen;
                this.$target = pair;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$target, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objClick = this.this$0.click(this.$target.getFirst(), this);
                        return objClick == coroutine_suspended ? coroutine_suspended : objClick;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object tapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08782(ref, snapshotId, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$tapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$tapXY$2", f = "AndroidScreen.kt", i = {}, l = {422}, m = "invokeSuspend", n = {}, s = {})
    static final class C08792 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08792(int i, int i2, Continuation<? super C08792> continuation) {
            super(2, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08792(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08792) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    this.label = 1;
                    Object objVerified$default = AndroidScreen.verified$default(AndroidScreen.this, null, new AnonymousClass1(AndroidScreen.this, this.$x, this.$y, null), this, 1, null);
                    if (objVerified$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objVerified$default;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$tapXY$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$tapXY$2$1", f = "AndroidScreen.kt", i = {}, l = {422}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $x;
            final /* synthetic */ int $y;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidScreen;
                this.$x = i;
                this.$y = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$x, this.$y, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objTapAt = this.this$0.tapAt(this.$x, this.$y, this);
                        return objTapAt == coroutine_suspended ? coroutine_suspended : objTapAt;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object tapXY(int x, int y, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08792(x, y, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$doubleTapRef$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$doubleTapRef$2", f = "AndroidScreen.kt", i = {}, l = {429}, m = "invokeSuspend", n = {}, s = {})
    static final class C08432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08432(String str, String str2, Continuation<? super C08432> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08432(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    Pair target = AndroidScreen.this.resolve(this.$ref, this.$snapshotId);
                    if (target == null) {
                        return new ActionResult.Failed("ref_expired", null, 2, null);
                    }
                    Rect it = new Rect();
                    ((AccessibilityNodeInfo) target.getFirst()).getBoundsInScreen(it);
                    this.label = 1;
                    Object objVerified = AndroidScreen.this.verified((String) target.getSecond(), new AnonymousClass1(AndroidScreen.this, it, null), this);
                    if (objVerified == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objVerified;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$doubleTapRef$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$doubleTapRef$2$1", f = "AndroidScreen.kt", i = {}, l = {429}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ Rect $rect;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, Rect rect, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidScreen;
                this.$rect = rect;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$rect, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objDoubleTapAt = this.this$0.doubleTapAt(this.this$0.pacing.within(this.$rect.left, this.$rect.top, this.$rect.right, this.$rect.bottom), this);
                        return objDoubleTapAt == coroutine_suspended ? coroutine_suspended : objDoubleTapAt;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object doubleTapRef(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08432(ref, snapshotId, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$doubleTapXY$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$doubleTapXY$2", f = "AndroidScreen.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {})
    static final class C08442 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08442(int i, int i2, Continuation<? super C08442> continuation) {
            super(2, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08442(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08442) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    this.label = 1;
                    Object objVerified$default = AndroidScreen.verified$default(AndroidScreen.this, null, new AnonymousClass1(AndroidScreen.this, this.$x, this.$y, null), this, 1, null);
                    if (objVerified$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objVerified$default;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$doubleTapXY$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$doubleTapXY$2$1", f = "AndroidScreen.kt", i = {}, l = {434}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $x;
            final /* synthetic */ int $y;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, int i, int i2, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidScreen;
                this.$x = i;
                this.$y = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$x, this.$y, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objDoubleTapAt = this.this$0.doubleTapAt(this.this$0.pacing.near(this.$x, this.$y), this);
                        return objDoubleTapAt == coroutine_suspended ? coroutine_suspended : objDoubleTapAt;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object doubleTapXY(int x, int y, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08442(x, y, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object doubleTapAt(Pair<Integer, Integer> pair, Continuation<? super Boolean> continuation) {
        C08421 c08421;
        Pair<Integer, Integer> pair2;
        AndroidScreen androidScreen;
        if (continuation instanceof C08421) {
            c08421 = (C08421) continuation;
            if ((c08421.label & Integer.MIN_VALUE) != 0) {
                c08421.label -= Integer.MIN_VALUE;
            } else {
                c08421 = new C08421(continuation);
            }
        } else {
            c08421 = new C08421(continuation);
        }
        Object $result = c08421.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08421.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                long jApproach = this.pacing.approach();
                c08421.L$0 = this;
                c08421.L$1 = pair;
                c08421.label = 1;
                if (DelayKt.delay(jApproach, c08421) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair2 = pair;
                androidScreen = this;
                break;
                break;
            case 1:
                Pair<Integer, Integer> pair3 = (Pair) c08421.L$1;
                AndroidScreen androidScreen2 = (AndroidScreen) c08421.L$0;
                ResultKt.throwOnFailure($result);
                pair2 = pair3;
                androidScreen = androidScreen2;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ScreenAccessibility screenAccessibility = androidScreen.a11y;
        int displayId = androidScreen.getDisplayId();
        float fIntValue = pair2.getFirst().intValue();
        float fIntValue2 = pair2.getSecond().intValue();
        long jDoublePress = androidScreen.pacing.doublePress();
        long jDoubleGap = androidScreen.pacing.doubleGap();
        c08421.L$0 = null;
        c08421.L$1 = null;
        c08421.label = 2;
        Object objTaps = screenAccessibility.taps(displayId, fIntValue, fIntValue2, 2, jDoublePress, jDoubleGap, c08421);
        if (objTaps == coroutine_suspended) {
            return coroutine_suspended;
        }
        return objTaps;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$swipe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$swipe$2", f = "AndroidScreen.kt", i = {}, l = {445}, m = "invokeSuspend", n = {}, s = {})
    static final class C08742 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ int $x1;
        final /* synthetic */ int $x2;
        final /* synthetic */ int $y1;
        final /* synthetic */ int $y2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08742(int i, int i2, int i3, int i4, long j, Continuation<? super C08742> continuation) {
            super(2, continuation);
            this.$x1 = i;
            this.$y1 = i2;
            this.$x2 = i3;
            this.$y2 = i4;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08742(this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08742) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    this.label = 1;
                    Object objVerified$default = AndroidScreen.verified$default(AndroidScreen.this, null, new AnonymousClass1(AndroidScreen.this, this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, null), this, 1, null);
                    if (objVerified$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objVerified$default;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$swipe$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$swipe$2$1", f = "AndroidScreen.kt", i = {}, l = {445}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ long $durationMs;
            final /* synthetic */ int $x1;
            final /* synthetic */ int $x2;
            final /* synthetic */ int $y1;
            final /* synthetic */ int $y2;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, int i, int i2, int i3, int i4, long j, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidScreen;
                this.$x1 = i;
                this.$y1 = i2;
                this.$x2 = i3;
                this.$y2 = i4;
                this.$durationMs = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$x1, this.$y1, this.$x2, this.$y2, this.$durationMs, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        AndroidScreen androidScreen = this.this$0;
                        Pair[] pairArr = {TuplesKt.to(Boxing.boxInt(this.$x1), Boxing.boxInt(this.$y1)), TuplesKt.to(Boxing.boxInt(this.$x2), Boxing.boxInt(this.$y2))};
                        this.label = 1;
                        Object objDrag = androidScreen.drag(CollectionsKt.listOf((Object[]) pairArr), this.$durationMs, true, this);
                        return objDrag == coroutine_suspended ? coroutine_suspended : objDrag;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object swipe(int x1, int y1, int x2, int y2, long durationMs, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08742(x1, y1, x2, y2, durationMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$gesture$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$gesture$2", f = "AndroidScreen.kt", i = {}, l = {451}, m = "invokeSuspend", n = {}, s = {})
    static final class C08492 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ long $durationMs;
        final /* synthetic */ List<List<Pair<Integer, Integer>>> $paths;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C08492(List<? extends List<Pair<Integer, Integer>>> list, long j, Continuation<? super C08492> continuation) {
            super(2, continuation);
            this.$paths = list;
            this.$durationMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08492(this.$paths, this.$durationMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08492) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    if (!this.$paths.isEmpty() && this.$paths.size() <= 2) {
                        Iterable $this$any$iv = this.$paths;
                        boolean z = false;
                        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                            for (Object element$iv : $this$any$iv) {
                                List it = (List) element$iv;
                                if (it.size() < 2 || it.size() > 32) {
                                    z = true;
                                }
                            }
                        }
                        if (!z) {
                            this.label = 1;
                            Object objVerified$default = AndroidScreen.verified$default(AndroidScreen.this, null, new C01522(this.$paths, AndroidScreen.this, this.$durationMs, null), this, 1, null);
                            return objVerified$default == coroutine_suspended ? coroutine_suspended : objVerified$default;
                        }
                    }
                    return new ActionResult.Failed("invalid_gesture", null, 2, null);
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$gesture$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$gesture$2$2", f = "AndroidScreen.kt", i = {}, l = {453, 454, 455}, m = "invokeSuspend", n = {}, s = {})
        static final class C01522 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ long $durationMs;
            final /* synthetic */ List<List<Pair<Integer, Integer>>> $paths;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01522(List<? extends List<Pair<Integer, Integer>>> list, AndroidScreen androidScreen, long j, Continuation<? super C01522> continuation) {
                super(1, continuation);
                this.$paths = list;
                this.this$0 = androidScreen;
                this.$durationMs = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01522(this.$paths, this.this$0, this.$durationMs, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((C01522) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        if (this.$paths.size() == 1) {
                            this.label = 1;
                            Object objDrag = this.this$0.drag((List) CollectionsKt.single((List) this.$paths), this.$durationMs, false, this);
                            return objDrag == coroutine_suspended ? coroutine_suspended : objDrag;
                        }
                        this.label = 2;
                        if (DelayKt.delay(this.this$0.pacing.approach(), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        break;
                    case 3:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ScreenAccessibility screenAccessibility = this.this$0.a11y;
                int displayId = this.this$0.getDisplayId();
                Iterable $this$map$iv = this.$paths;
                AndroidScreen androidScreen = this.this$0;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    List p0 = (List) item$iv$iv;
                    destination$iv$iv.add(androidScreen.pathOf(p0));
                }
                this.label = 3;
                Object objGesture = screenAccessibility.gesture(displayId, (List<? extends Path>) destination$iv$iv, this.this$0.pacing.duration(this.$durationMs), this);
                return objGesture == coroutine_suspended ? coroutine_suspended : objGesture;
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object gesture(List<? extends List<Pair<Integer, Integer>>> list, long durationMs, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08492(list, durationMs, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$scroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$scroll$2", f = "AndroidScreen.kt", i = {0}, l = {474, 478}, m = "invokeSuspend", n = {"relocatedTo"}, s = {"L$0"})
    static final class C08712 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ boolean $down;
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08712(String str, String str2, boolean z, Continuation<? super C08712> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$down = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08712(this.$ref, this.$snapshotId, this.$down, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08712) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x009f  */
        /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object element$iv;
            NodeEntry nodeEntry;
            AccessibilityNodeInfo n$iv;
            NodeEntry it;
            Integer numBoxInt;
            int screenHeight;
            String relocatedTo;
            Object $result2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    String relocatedTo2 = null;
                    if (this.$ref == null || this.$snapshotId == null) {
                        Iterable $this$firstOrNull$iv = AndroidScreen.this.read().getEntries();
                        Iterator it2 = $this$firstOrNull$iv.iterator();
                        do {
                            if (it2.hasNext()) {
                                element$iv = it2.next();
                                it = (NodeEntry) element$iv;
                            } else {
                                element$iv = null;
                            }
                            nodeEntry = (NodeEntry) element$iv;
                            if (nodeEntry != null) {
                                n$iv = nodeEntry.getNode();
                            } else {
                                n$iv = null;
                            }
                        } while (!it.getElement().getScrollable());
                        nodeEntry = (NodeEntry) element$iv;
                        if (nodeEntry != null) {
                            n$iv = nodeEntry.getNode();
                        } else {
                            n$iv = null;
                        }
                    } else {
                        Pair target = AndroidScreen.this.resolve(this.$ref, this.$snapshotId);
                        if (target == null) {
                            return new ActionResult.Failed("ref_expired", null, 2, null);
                        }
                        String relocatedTo3 = (String) target.getSecond();
                        n$iv = (AccessibilityNodeInfo) target.getFirst();
                        relocatedTo2 = relocatedTo3;
                    }
                    if (n$iv != null) {
                        int depth$iv = 0;
                        while (true) {
                            if (n$iv == null || depth$iv > 8) {
                                n$iv = null;
                            } else {
                                AccessibilityNodeInfo n = n$iv;
                                if (!n.isScrollable()) {
                                    n$iv = n$iv.getParent();
                                    depth$iv++;
                                }
                            }
                        }
                    } else {
                        n$iv = null;
                    }
                    if (n$iv != null) {
                        int action = this.$down ? 4096 : 8192;
                        this.label = 2;
                        Object objVerified = AndroidScreen.this.verified(relocatedTo2, new AnonymousClass1(n$iv, action, null), this);
                        return objVerified == coroutine_suspended ? coroutine_suspended : objVerified;
                    }
                    int cx = AndroidScreen.this.getScreenWidth() / 2;
                    if (this.$down) {
                        numBoxInt = Boxing.boxInt((AndroidScreen.this.getScreenHeight() * 3) / 4);
                        screenHeight = AndroidScreen.this.getScreenHeight();
                    } else {
                        numBoxInt = Boxing.boxInt(AndroidScreen.this.getScreenHeight() / 4);
                        screenHeight = AndroidScreen.this.getScreenHeight() * 3;
                    }
                    Pair pair = TuplesKt.to(numBoxInt, Boxing.boxInt(screenHeight / 4));
                    int from = ((Number) pair.component1()).intValue();
                    int to = ((Number) pair.component2()).intValue();
                    this.L$0 = relocatedTo2;
                    this.label = 1;
                    Object objSwipe$default = ScreenPort.DefaultImpls.swipe$default(AndroidScreen.this, cx, from, cx, to, 0L, this, 16, null);
                    if (objSwipe$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    relocatedTo = relocatedTo2;
                    $result2 = objSwipe$default;
                    break;
                    break;
                case 1:
                    $result2 = $result;
                    String relocatedTo4 = (String) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    relocatedTo = relocatedTo4;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ActionResult r = (ActionResult) $result2;
            if (!(r instanceof ActionResult.Ok) || relocatedTo == null) {
                return r;
            }
            ActionResult.Ok ok = (ActionResult.Ok) r;
            return ok.copy((32703 & 1) != 0 ? ok.changed : null, (32703 & 2) != 0 ? ok.appSwitched : null, (32703 & 4) != 0 ? ok.relocated : true, (32703 & 8) != 0 ? ok.relocatedTo : relocatedTo, (32703 & 16) != 0 ? ok.switchedByTarget : false, (32703 & 32) != 0 ? ok.verification : null, (32703 & 64) != 0 ? ok.hint : null, (32703 & 128) != 0 ? ok.secret : false, (32703 & 256) != 0 ? ok.settled : null, (32703 & 512) != 0 ? ok.coveredBy : null, (32703 & 1024) != 0 ? ok.chooser : null, (32703 & 2048) != 0 ? ok.opened : null, (32703 & 4096) != 0 ? ok.inProfile : null, (32703 & 8192) != 0 ? ok.profileUser : null, (32703 & 16384) != 0 ? ok.requestedUser : null);
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$scroll$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$scroll$2$1", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $action;
            final /* synthetic */ AccessibilityNodeInfo $node;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AccessibilityNodeInfo accessibilityNodeInfo, int i, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.$node = accessibilityNodeInfo;
                this.$action = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.$node, this.$action, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(this.$node.performAction(this.$action));
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object scroll(String ref, String snapshotId, boolean down, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08712(ref, snapshotId, down, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$idleScroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$idleScroll$2", f = "AndroidScreen.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {})
    static final class C08502 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ double $fraction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08502(double d, Continuation<? super C08502> continuation) {
            super(2, continuation);
            this.$fraction = d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08502(this.$fraction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08502) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            int count$iv;
            Object maxElem$iv;
            int dist;
            Integer numBoxInt;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay() || AndroidScreen.this.imeBox() != null || AndroidScreen.this.focusedEditable() != null) {
                        return Boxing.boxBoolean(false);
                    }
                    Iterable $this$count$iv = ScreenReader.INSTANCE.contentWindows(AndroidScreen.this.windows());
                    if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                        count$iv = 0;
                    } else {
                        count$iv = 0;
                        for (Object element$iv : $this$count$iv) {
                            if ((((AccessibilityWindowInfo) element$iv).getType() == 1) && (count$iv = count$iv + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    if (count$iv > 1) {
                        return Boxing.boxBoolean(false);
                    }
                    Iterable $this$filterTo$iv$iv = AndroidScreen.this.read().getEntries();
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        if (((NodeEntry) element$iv$iv).getElement().getScrollable()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterable $this$map$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        NodeEntry e = (NodeEntry) item$iv$iv;
                        Rect it = new Rect();
                        e.getNode().getBoundsInScreen(it);
                        destination$iv$iv2.add(it);
                    }
                    Iterable $this$maxByOrNull$iv = (List) destination$iv$iv2;
                    int $i$f$maxByOrNull = 0;
                    Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
                    if (iterator$iv.hasNext()) {
                        maxElem$iv = iterator$iv.next();
                        if (iterator$iv.hasNext()) {
                            Rect it2 = (Rect) maxElem$iv;
                            long maxValue$iv = ((long) it2.width()) * ((long) it2.height());
                            while (true) {
                                Object e$iv = iterator$iv.next();
                                Rect it3 = (Rect) e$iv;
                                int $i$f$maxByOrNull2 = $i$f$maxByOrNull;
                                long v$iv = ((long) it3.width()) * ((long) it3.height());
                                if (maxValue$iv < v$iv) {
                                    maxElem$iv = e$iv;
                                    maxValue$iv = v$iv;
                                }
                                if (iterator$iv.hasNext()) {
                                    $i$f$maxByOrNull = $i$f$maxByOrNull2;
                                }
                            }
                        }
                    } else {
                        maxElem$iv = null;
                    }
                    Rect area = (Rect) maxElem$iv;
                    if (area == null) {
                        return Boxing.boxBoolean(false);
                    }
                    if (((long) area.width()) * ((long) area.height()) >= ((long) AndroidScreen.this.getScreenWidth()) * ((long) AndroidScreen.this.getScreenHeight()) * 0.5d && (dist = RangesKt.coerceAtMost(MathKt.roundToInt(((double) AndroidScreen.this.getScreenHeight()) * Math.abs(this.$fraction)), area.height() / 2)) >= 8) {
                        int cx = area.centerX();
                        int mid = area.centerY();
                        if (this.$fraction > 0.0d) {
                            numBoxInt = Boxing.boxInt((dist / 2) + mid);
                            i = mid - (dist / 2);
                        } else {
                            numBoxInt = Boxing.boxInt(mid - (dist / 2));
                            i = (dist / 2) + mid;
                        }
                        Pair pair = TuplesKt.to(numBoxInt, Boxing.boxInt(i));
                        int from = ((Number) pair.component1()).intValue();
                        int to = ((Number) pair.component2()).intValue();
                        AndroidScreen androidScreen = AndroidScreen.this;
                        Pair[] pairArr = {TuplesKt.to(Boxing.boxInt(cx), Boxing.boxInt(from)), TuplesKt.to(Boxing.boxInt(cx), Boxing.boxInt(to))};
                        this.label = 1;
                        Object objDrag = androidScreen.drag(CollectionsKt.listOf((Object[]) pairArr), 900L, true, this);
                        return objDrag == coroutine_suspended ? coroutine_suspended : objDrag;
                    }
                    return Boxing.boxBoolean(false);
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object idleScroll(double fraction, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08502(fraction, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$back$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$back$2", f = "AndroidScreen.kt", i = {}, l = {503}, m = "invokeSuspend", n = {}, s = {})
    static final class C08342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        int label;

        C08342(Continuation<? super C08342> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08342(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    this.label = 1;
                    Object objVerified$default = AndroidScreen.verified$default(AndroidScreen.this, null, new AnonymousClass1(AndroidScreen.this, null), this, 1, null);
                    if (objVerified$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objVerified$default;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$back$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$back$2$1", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidScreen;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(this.this$0.shell.injectKey(this.this$0.getDisplayId(), 4));
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object back(Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08342(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$pressKey$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$pressKey$2", f = "AndroidScreen.kt", i = {}, l = {TarConstants.XSTAR_MAGIC_OFFSET}, m = "invokeSuspend", n = {}, s = {})
    static final class C08662 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $keyCode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08662(int i, Continuation<? super C08662> continuation) {
            super(2, continuation);
            this.$keyCode = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08662(this.$keyCode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08662) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    this.label = 1;
                    Object objVerified$default = AndroidScreen.verified$default(AndroidScreen.this, null, new AnonymousClass1(AndroidScreen.this, this.$keyCode, null), this, 1, null);
                    if (objVerified$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objVerified$default;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$pressKey$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$pressKey$2$1", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
            final /* synthetic */ int $keyCode;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, int i, Continuation<? super AnonymousClass1> continuation) {
                super(1, continuation);
                this.this$0 = androidScreen;
                this.$keyCode = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$keyCode, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(this.this$0.shell.injectKey(this.this$0.getDisplayId(), this.$keyCode));
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object pressKey(int keyCode, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08662(keyCode, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$typeText$2", f = "AndroidScreen.kt", i = {2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4}, l = {InputDeviceCompat.SOURCE_DPAD, 520, 531, 578, 580, 598}, m = "invokeSuspend", n = {"found", "field", "original", "focusUncertain", "found", "field", "focusUncertain", "pasteUnavailable", "io", "textsBefore", "found", "field", "focusUncertain", "pasteUnavailable", "frozen"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C08822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        final /* synthetic */ String $text;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08822(String str, String str2, String str3, Continuation<? super C08822> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$text = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08822(this.$ref, this.$snapshotId, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08822) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x030b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:102:0x030c  */
        /* JADX WARN: Code duplicated, block: B:104:0x030e  */
        /* JADX WARN: Code duplicated, block: B:106:0x0312  */
        /* JADX WARN: Code duplicated, block: B:108:0x0321  */
        /* JADX WARN: Code duplicated, block: B:109:0x0332  */
        /* JADX WARN: Code duplicated, block: B:111:0x0341  */
        /* JADX WARN: Code duplicated, block: B:112:0x0351  */
        /* JADX WARN: Code duplicated, block: B:114:0x035a  */
        /* JADX WARN: Code duplicated, block: B:115:0x0362  */
        /* JADX WARN: Code duplicated, block: B:117:0x0377 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:118:0x0378  */
        /* JADX WARN: Code duplicated, block: B:121:0x037c  */
        /* JADX WARN: Code duplicated, block: B:22:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:24:0x00e1  */
        /* JADX WARN: Code duplicated, block: B:26:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:28:0x0117 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x0118  */
        /* JADX WARN: Code duplicated, block: B:32:0x0125  */
        /* JADX WARN: Code duplicated, block: B:35:0x0131  */
        /* JADX WARN: Code duplicated, block: B:37:0x0134  */
        /* JADX WARN: Code duplicated, block: B:40:0x014c  */
        /* JADX WARN: Code duplicated, block: B:43:0x0162  */
        /* JADX WARN: Code duplicated, block: B:46:0x016e  */
        /* JADX WARN: Code duplicated, block: B:49:0x0188  */
        /* JADX WARN: Code duplicated, block: B:50:0x018b  */
        /* JADX WARN: Code duplicated, block: B:53:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:54:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:57:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:58:0x01d5  */
        /* JADX WARN: Code duplicated, block: B:61:0x020a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:62:0x020b  */
        /* JADX WARN: Code duplicated, block: B:65:0x0253 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:66:0x0254  */
        /* JADX WARN: Code duplicated, block: B:69:0x0264  */
        /* JADX WARN: Code duplicated, block: B:70:0x0267  */
        /* JADX WARN: Code duplicated, block: B:73:0x0271  */
        /* JADX WARN: Code duplicated, block: B:74:0x0274  */
        /* JADX WARN: Code duplicated, block: B:77:0x027f  */
        /* JADX WARN: Code duplicated, block: B:78:0x0282  */
        /* JADX WARN: Code duplicated, block: B:81:0x028d  */
        /* JADX WARN: Code duplicated, block: B:82:0x0290  */
        /* JADX WARN: Code duplicated, block: B:85:0x02bb  */
        /* JADX WARN: Code duplicated, block: B:86:0x02bd  */
        /* JADX WARN: Code duplicated, block: B:88:0x02c0  */
        /* JADX WARN: Code duplicated, block: B:91:0x02cb  */
        /* JADX WARN: Code duplicated, block: B:94:0x02d4  */
        /* JADX WARN: Code duplicated, block: B:97:0x02e6  */
        /* JADX WARN: Code duplicated, block: B:98:0x02e9  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v10, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            Object obj2;
            Object obj3;
            Field field;
            Object objTypeUnseen$default;
            Object obj4;
            Field.Found found;
            Ref.ObjectRef objectRef;
            FieldShape fieldShapeOf;
            Ref.BooleanRef booleanRef;
            final FieldShape fieldShape;
            Ref.ObjectRef objectRef2;
            Field.Found found2;
            Ref.BooleanRef booleanRef2;
            Object obj5;
            boolean zInWebView;
            final Ref.BooleanRef booleanRef3;
            boolean z;
            boolean z2;
            TextField textField;
            Field.Found found3;
            Ref.ObjectRef objectRef3;
            Set set;
            CharSequence packageName;
            String string;
            TypingPacing typingPacing;
            boolean z3;
            Ref.BooleanRef booleanRef4;
            Object obj6;
            final Set set2;
            Ref.BooleanRef booleanRef5;
            Field.Found found4;
            AccessibilityNodeInfo accessibilityNodeInfoFocusedEditable;
            T t;
            final Ref.BooleanRef booleanRef6;
            Object objTypeAndVerify;
            Ref.BooleanRef booleanRef7;
            Ref.BooleanRef booleanRef8;
            Ref.BooleanRef booleanRef9;
            Ref.ObjectRef objectRef4;
            Verification verification;
            String str;
            String str2;
            String str3;
            String str4;
            String strJoinToString$default;
            boolean z4;
            Verification verification2;
            boolean zIsPassword;
            boolean z5;
            Object objOk$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    this.label = 1;
                    Object objFindField$default = AndroidScreen.findField$default(AndroidScreen.this, this.$ref, this.$snapshotId, false, this, 4, null);
                    if (objFindField$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj2 = obj;
                    obj3 = objFindField$default;
                    field = (Field) obj3;
                    if (field instanceof Field.Found) {
                        if (field instanceof Field.Missing) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (Intrinsics.areEqual(((Field.Missing) field).getReason(), WebScreen.NOT_EDITABLE)) {
                            return new ActionResult.Failed(((Field.Missing) field).getReason(), "If this is a visible input box, give its point instead.");
                        }
                        if (!Intrinsics.areEqual(((Field.Missing) field).getReason(), "no_focus")) {
                            return new ActionResult.Failed(((Field.Missing) field).getReason(), null, 2, null);
                        }
                        if (!AndroidScreen.this.somethingHoldsInputFocus()) {
                            return new ActionResult.Failed("no_focus", null, 2, null);
                        }
                        this.label = 2;
                        objTypeUnseen$default = AndroidScreen.typeUnseen$default(AndroidScreen.this, this.$text, false, this, 2, null);
                        if (objTypeUnseen$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objTypeUnseen$default;
                        return (ActionResult) obj4;
                    }
                    found = (Field.Found) field;
                    objectRef = new Ref.ObjectRef();
                    objectRef.element = found.getNode();
                    fieldShapeOf = FieldShape.INSTANCE.of((AccessibilityNodeInfo) objectRef.element);
                    booleanRef = new Ref.BooleanRef();
                    if (((AccessibilityNodeInfo) objectRef.element).isFocused()) {
                        fieldShape = fieldShapeOf;
                        objectRef2 = objectRef;
                        found2 = found;
                    } else {
                        ((AccessibilityNodeInfo) objectRef.element).performAction(1);
                        ((AccessibilityNodeInfo) objectRef.element).refresh();
                        if (!((AccessibilityNodeInfo) objectRef.element).isFocused()) {
                            this.L$0 = found;
                            this.L$1 = objectRef;
                            this.L$2 = fieldShapeOf;
                            this.L$3 = booleanRef;
                            this.label = 3;
                            if (AndroidScreen.this.withEventClock(new AnonymousClass1(AndroidScreen.this, objectRef, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Object obj7 = obj2;
                            booleanRef2 = booleanRef;
                            obj5 = obj7;
                            accessibilityNodeInfoFocusedEditable = AndroidScreen.this.focusedEditable();
                            if (accessibilityNodeInfoFocusedEditable != null) {
                                if (!AndroidScreen.this.sameField(fieldShapeOf, accessibilityNodeInfoFocusedEditable)) {
                                    t = accessibilityNodeInfoFocusedEditable;
                                    t = 0;
                                }
                                if (t != 0) {
                                    objectRef.element = t;
                                }
                            }
                            Ref.BooleanRef booleanRef10 = booleanRef2;
                            obj2 = obj5;
                            booleanRef = booleanRef10;
                        }
                        booleanRef.element = !((AccessibilityNodeInfo) objectRef.element).isFocused();
                        fieldShape = fieldShapeOf;
                        objectRef2 = objectRef;
                        found2 = found;
                    }
                    zInWebView = AndroidScreen.this.inWebView((AccessibilityNodeInfo) objectRef2.element);
                    booleanRef3 = new Ref.BooleanRef();
                    if (zInWebView || !((AccessibilityNodeInfo) objectRef2.element).isPassword()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    booleanRef3.element = z;
                    final Ref.BooleanRef booleanRef11 = new Ref.BooleanRef();
                    final String strPlaceholderOf = ScreenReader.INSTANCE.placeholderOf((AccessibilityNodeInfo) objectRef2.element);
                    final String str5 = this.$text;
                    final AndroidScreen androidScreen = AndroidScreen.this;
                    if (zInWebView) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    final Ref.ObjectRef objectRef5 = objectRef2;
                    found3 = found2;
                    objectRef3 = objectRef2;
                    final boolean z6 = z2;
                    textField = new TextField() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$io$1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v12 */
                        /* JADX WARN: Type inference failed for: r0v8, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
                        /* JADX WARN: Type inference failed for: r0v9 */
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
                        @Override // com.mibot.core.uistate.TextField
                        public String read() {
                            ?? r0;
                            if (booleanRef11.element) {
                                return null;
                            }
                            if (objectRef5.element.refresh()) {
                                return ScreenReader.INSTANCE.fieldText(objectRef5.element, strPlaceholderOf, str5);
                            }
                            AccessibilityNodeInfo accessibilityNodeInfoFocusedEditable2 = androidScreen.focusedEditable();
                            if (accessibilityNodeInfoFocusedEditable2 != null) {
                                if (!androidScreen.sameField(fieldShape, accessibilityNodeInfoFocusedEditable2)) {
                                    r0 = accessibilityNodeInfoFocusedEditable2;
                                    r0 = 0;
                                }
                                if (r0 != 0) {
                                    objectRef5.element = r0;
                                    return ScreenReader.INSTANCE.fieldText(r0, strPlaceholderOf, str5);
                                }
                            }
                            return null;
                        }

                        @Override // com.mibot.core.uistate.TextField
                        public boolean write(String text) {
                            Intrinsics.checkNotNullParameter(text, "text");
                            if (!z6 || booleanRef3.element) {
                                return androidScreen.setText(objectRef5.element, text);
                            }
                            return AndroidScreen.C08822.invokeSuspend$writeByInput(androidScreen, objectRef5, booleanRef3, booleanRef11, text);
                        }

                        @Override // com.mibot.core.uistate.TextField
                        public boolean retry(String text) {
                            Intrinsics.checkNotNullParameter(text, "text");
                            if (z6 || booleanRef3.element) {
                                return write(text);
                            }
                            return AndroidScreen.C08822.invokeSuspend$writeByInput(androidScreen, objectRef5, booleanRef3, booleanRef11, text);
                        }
                    };
                    set = CollectionsKt.toSet(AndroidScreen.this.read().getTexts());
                    Function1 function1 = AndroidScreen.this.typing;
                    packageName = ((AccessibilityNodeInfo) objectRef3.element).getPackageName();
                    if (packageName != null) {
                        string = packageName.toString();
                    } else {
                        string = null;
                    }
                    typingPacing = (TypingPacing) function1.invoke(string);
                    if (zInWebView) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.L$0 = found3;
                    this.L$1 = objectRef3;
                    this.L$2 = booleanRef;
                    this.L$3 = booleanRef3;
                    this.L$4 = textField;
                    this.L$5 = set;
                    this.label = 4;
                    if (TypingPacing.leadIn$default(typingPacing.forField(z3, ((AccessibilityNodeInfo) objectRef3.element).isPassword()), textField, this.$text, null, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef4 = booleanRef;
                    obj6 = obj2;
                    set2 = set;
                    booleanRef5 = booleanRef3;
                    found4 = found3;
                    booleanRef6 = new Ref.BooleanRef();
                    TextField textField2 = textField;
                    String str6 = this.$text;
                    AndroidScreen$typeText$2$verification$1 androidScreen$typeText$2$verification$1 = new AndroidScreen$typeText$2$verification$1(AndroidScreen.this, null);
                    final String str7 = this.$text;
                    final AndroidScreen androidScreen2 = AndroidScreen.this;
                    this.L$0 = found4;
                    this.L$1 = objectRef3;
                    this.L$2 = booleanRef4;
                    this.L$3 = booleanRef5;
                    this.L$4 = booleanRef6;
                    this.L$5 = null;
                    this.label = 5;
                    objTypeAndVerify = AccuracyKt.typeAndVerify(textField2, str6, 2, androidScreen$typeText$2$verification$1, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndroidScreen.C08822.invokeSuspend$lambda$6(str7, androidScreen2, set2, booleanRef6));
                        }
                    }, ((AccessibilityNodeInfo) objectRef3.element).isPassword(), this);
                    if (objTypeAndVerify == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef7 = booleanRef6;
                    booleanRef8 = booleanRef5;
                    booleanRef9 = booleanRef4;
                    objectRef4 = objectRef3;
                    verification = (Verification) objTypeAndVerify;
                    String[] strArr = new String[4];
                    if (found4.getTapped()) {
                        str = AndroidScreen.HINT_TAPPED_TO_FOCUS;
                    } else {
                        str = null;
                    }
                    strArr[0] = str;
                    if (booleanRef9.element) {
                        str2 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
                    } else {
                        str2 = null;
                    }
                    strArr[1] = str2;
                    if (booleanRef7.element) {
                        str3 = AndroidScreen.HINT_READBACK_FROZEN;
                    } else {
                        str3 = null;
                    }
                    strArr[2] = str3;
                    if (booleanRef8.element) {
                        str4 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
                    } else {
                        str4 = null;
                    }
                    strArr[3] = str4;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), StringUtils.SPACE, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        strJoinToString$default = null;
                    }
                    String str8 = strJoinToString$default;
                    if (booleanRef8.element || verification == Verification.MISMATCH) {
                        verification2 = verification;
                    } else {
                        verification2 = Verification.UNKNOWN;
                    }
                    zIsPassword = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
                    String relocatedTo = found4.getRelocatedTo();
                    AndroidScreen androidScreen3 = AndroidScreen.this;
                    if (zIsPassword) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    objOk$default = AndroidScreen.ok$default(androidScreen3, null, relocatedTo, verification2, str8, z5, null, null, this, 97, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 1:
                    obj3 = obj;
                    ResultKt.throwOnFailure(obj3);
                    obj2 = obj3;
                    field = (Field) obj3;
                    if (field instanceof Field.Found) {
                        if (field instanceof Field.Missing) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (Intrinsics.areEqual(((Field.Missing) field).getReason(), WebScreen.NOT_EDITABLE)) {
                            return new ActionResult.Failed(((Field.Missing) field).getReason(), "If this is a visible input box, give its point instead.");
                        }
                        if (!Intrinsics.areEqual(((Field.Missing) field).getReason(), "no_focus")) {
                            return new ActionResult.Failed(((Field.Missing) field).getReason(), null, 2, null);
                        }
                        if (!AndroidScreen.this.somethingHoldsInputFocus()) {
                            return new ActionResult.Failed("no_focus", null, 2, null);
                        }
                        this.label = 2;
                        objTypeUnseen$default = AndroidScreen.typeUnseen$default(AndroidScreen.this, this.$text, false, this, 2, null);
                        if (objTypeUnseen$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj4 = objTypeUnseen$default;
                        return (ActionResult) obj4;
                    }
                    found = (Field.Found) field;
                    objectRef = new Ref.ObjectRef();
                    objectRef.element = found.getNode();
                    fieldShapeOf = FieldShape.INSTANCE.of((AccessibilityNodeInfo) objectRef.element);
                    booleanRef = new Ref.BooleanRef();
                    if (((AccessibilityNodeInfo) objectRef.element).isFocused()) {
                        ((AccessibilityNodeInfo) objectRef.element).performAction(1);
                        ((AccessibilityNodeInfo) objectRef.element).refresh();
                        if (!((AccessibilityNodeInfo) objectRef.element).isFocused()) {
                            this.L$0 = found;
                            this.L$1 = objectRef;
                            this.L$2 = fieldShapeOf;
                            this.L$3 = booleanRef;
                            this.label = 3;
                            if (AndroidScreen.this.withEventClock(new AnonymousClass1(AndroidScreen.this, objectRef, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            Object obj8 = obj2;
                            booleanRef2 = booleanRef;
                            obj5 = obj8;
                            accessibilityNodeInfoFocusedEditable = AndroidScreen.this.focusedEditable();
                            if (accessibilityNodeInfoFocusedEditable != null) {
                                if (!AndroidScreen.this.sameField(fieldShapeOf, accessibilityNodeInfoFocusedEditable)) {
                                    t = accessibilityNodeInfoFocusedEditable;
                                    t = 0;
                                }
                                if (t != 0) {
                                    objectRef.element = t;
                                }
                            }
                            Ref.BooleanRef booleanRef12 = booleanRef2;
                            obj2 = obj5;
                            booleanRef = booleanRef12;
                        }
                        booleanRef.element = !((AccessibilityNodeInfo) objectRef.element).isFocused();
                        fieldShape = fieldShapeOf;
                        objectRef2 = objectRef;
                        found2 = found;
                    } else {
                        fieldShape = fieldShapeOf;
                        objectRef2 = objectRef;
                        found2 = found;
                    }
                    zInWebView = AndroidScreen.this.inWebView((AccessibilityNodeInfo) objectRef2.element);
                    booleanRef3 = new Ref.BooleanRef();
                    if (zInWebView) {
                        z = false;
                    } else {
                        z = false;
                    }
                    booleanRef3.element = z;
                    final Ref.BooleanRef booleanRef13 = new Ref.BooleanRef();
                    final String strPlaceholderOf2 = ScreenReader.INSTANCE.placeholderOf((AccessibilityNodeInfo) objectRef2.element);
                    final String str9 = this.$text;
                    final AndroidScreen androidScreen4 = AndroidScreen.this;
                    if (zInWebView) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    final Ref.ObjectRef<AccessibilityNodeInfo> objectRef6 = objectRef2;
                    found3 = found2;
                    objectRef3 = objectRef2;
                    final boolean z7 = z2;
                    textField = new TextField() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$io$1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v12 */
                        /* JADX WARN: Type inference failed for: r0v8, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
                        /* JADX WARN: Type inference failed for: r0v9 */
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
                        @Override // com.mibot.core.uistate.TextField
                        public String read() {
                            ?? r0;
                            if (booleanRef13.element) {
                                return null;
                            }
                            if (objectRef6.element.refresh()) {
                                return ScreenReader.INSTANCE.fieldText(objectRef6.element, strPlaceholderOf2, str9);
                            }
                            AccessibilityNodeInfo accessibilityNodeInfoFocusedEditable2 = androidScreen4.focusedEditable();
                            if (accessibilityNodeInfoFocusedEditable2 != null) {
                                if (!androidScreen4.sameField(fieldShape, accessibilityNodeInfoFocusedEditable2)) {
                                    r0 = accessibilityNodeInfoFocusedEditable2;
                                    r0 = 0;
                                }
                                if (r0 != 0) {
                                    objectRef6.element = r0;
                                    return ScreenReader.INSTANCE.fieldText(r0, strPlaceholderOf2, str9);
                                }
                            }
                            return null;
                        }

                        @Override // com.mibot.core.uistate.TextField
                        public boolean write(String text) {
                            Intrinsics.checkNotNullParameter(text, "text");
                            if (!z7 || booleanRef3.element) {
                                return androidScreen4.setText(objectRef6.element, text);
                            }
                            return AndroidScreen.C08822.invokeSuspend$writeByInput(androidScreen4, objectRef6, booleanRef3, booleanRef13, text);
                        }

                        @Override // com.mibot.core.uistate.TextField
                        public boolean retry(String text) {
                            Intrinsics.checkNotNullParameter(text, "text");
                            if (z7 || booleanRef3.element) {
                                return write(text);
                            }
                            return AndroidScreen.C08822.invokeSuspend$writeByInput(androidScreen4, objectRef6, booleanRef3, booleanRef13, text);
                        }
                    };
                    set = CollectionsKt.toSet(AndroidScreen.this.read().getTexts());
                    Function1 function2 = AndroidScreen.this.typing;
                    packageName = ((AccessibilityNodeInfo) objectRef3.element).getPackageName();
                    if (packageName != null) {
                        string = packageName.toString();
                    } else {
                        string = null;
                    }
                    typingPacing = (TypingPacing) function2.invoke(string);
                    if (zInWebView) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.L$0 = found3;
                    this.L$1 = objectRef3;
                    this.L$2 = booleanRef;
                    this.L$3 = booleanRef3;
                    this.L$4 = textField;
                    this.L$5 = set;
                    this.label = 4;
                    if (TypingPacing.leadIn$default(typingPacing.forField(z3, ((AccessibilityNodeInfo) objectRef3.element).isPassword()), textField, this.$text, null, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef4 = booleanRef;
                    obj6 = obj2;
                    set2 = set;
                    booleanRef5 = booleanRef3;
                    found4 = found3;
                    booleanRef6 = new Ref.BooleanRef();
                    TextField textField3 = textField;
                    String str10 = this.$text;
                    AndroidScreen$typeText$2$verification$1 androidScreen$typeText$2$verification$2 = new AndroidScreen$typeText$2$verification$1(AndroidScreen.this, null);
                    final String str11 = this.$text;
                    final AndroidScreen androidScreen5 = AndroidScreen.this;
                    this.L$0 = found4;
                    this.L$1 = objectRef3;
                    this.L$2 = booleanRef4;
                    this.L$3 = booleanRef5;
                    this.L$4 = booleanRef6;
                    this.L$5 = null;
                    this.label = 5;
                    objTypeAndVerify = AccuracyKt.typeAndVerify(textField3, str10, 2, androidScreen$typeText$2$verification$2, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndroidScreen.C08822.invokeSuspend$lambda$6(str11, androidScreen5, set2, booleanRef6));
                        }
                    }, ((AccessibilityNodeInfo) objectRef3.element).isPassword(), this);
                    if (objTypeAndVerify == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef7 = booleanRef6;
                    booleanRef8 = booleanRef5;
                    booleanRef9 = booleanRef4;
                    objectRef4 = objectRef3;
                    verification = (Verification) objTypeAndVerify;
                    String[] strArr2 = new String[4];
                    if (found4.getTapped()) {
                        str = AndroidScreen.HINT_TAPPED_TO_FOCUS;
                    } else {
                        str = null;
                    }
                    strArr2[0] = str;
                    if (booleanRef9.element) {
                        str2 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
                    } else {
                        str2 = null;
                    }
                    strArr2[1] = str2;
                    if (booleanRef7.element) {
                        str3 = AndroidScreen.HINT_READBACK_FROZEN;
                    } else {
                        str3 = null;
                    }
                    strArr2[2] = str3;
                    if (booleanRef8.element) {
                        str4 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
                    } else {
                        str4 = null;
                    }
                    strArr2[3] = str4;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr2), StringUtils.SPACE, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        strJoinToString$default = null;
                    }
                    String str12 = strJoinToString$default;
                    if (booleanRef8.element) {
                        verification2 = verification;
                    } else {
                        verification2 = verification;
                    }
                    zIsPassword = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
                    String relocatedTo2 = found4.getRelocatedTo();
                    AndroidScreen androidScreen6 = AndroidScreen.this;
                    if (zIsPassword) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    objOk$default = AndroidScreen.ok$default(androidScreen6, null, relocatedTo2, verification2, str12, z5, null, null, this, 97, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 2:
                    obj4 = obj;
                    ResultKt.throwOnFailure(obj4);
                    return (ActionResult) obj4;
                case 3:
                    obj5 = obj;
                    booleanRef2 = (Ref.BooleanRef) this.L$3;
                    fieldShapeOf = (FieldShape) this.L$2;
                    objectRef = (Ref.ObjectRef) this.L$1;
                    found = (Field.Found) this.L$0;
                    ResultKt.throwOnFailure(obj5);
                    accessibilityNodeInfoFocusedEditable = AndroidScreen.this.focusedEditable();
                    if (accessibilityNodeInfoFocusedEditable != null) {
                        if (!AndroidScreen.this.sameField(fieldShapeOf, accessibilityNodeInfoFocusedEditable)) {
                            t = accessibilityNodeInfoFocusedEditable;
                            t = 0;
                        }
                        if (t != 0) {
                            objectRef.element = t;
                        }
                    }
                    Ref.BooleanRef booleanRef14 = booleanRef2;
                    obj2 = obj5;
                    booleanRef = booleanRef14;
                    booleanRef.element = !((AccessibilityNodeInfo) objectRef.element).isFocused();
                    fieldShape = fieldShapeOf;
                    objectRef2 = objectRef;
                    found2 = found;
                    zInWebView = AndroidScreen.this.inWebView((AccessibilityNodeInfo) objectRef2.element);
                    booleanRef3 = new Ref.BooleanRef();
                    if (zInWebView) {
                        z = false;
                    } else {
                        z = false;
                    }
                    booleanRef3.element = z;
                    final Ref.BooleanRef booleanRef15 = new Ref.BooleanRef();
                    final String strPlaceholderOf3 = ScreenReader.INSTANCE.placeholderOf((AccessibilityNodeInfo) objectRef2.element);
                    final String str13 = this.$text;
                    final AndroidScreen androidScreen7 = AndroidScreen.this;
                    if (zInWebView) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    final Ref.ObjectRef<AccessibilityNodeInfo> objectRef7 = objectRef2;
                    found3 = found2;
                    objectRef3 = objectRef2;
                    final boolean z8 = z2;
                    textField = new TextField() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$io$1
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r0v12 */
                        /* JADX WARN: Type inference failed for: r0v8, types: [T, android.view.accessibility.AccessibilityNodeInfo] */
                        /* JADX WARN: Type inference failed for: r0v9 */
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
                        @Override // com.mibot.core.uistate.TextField
                        public String read() {
                            ?? r0;
                            if (booleanRef15.element) {
                                return null;
                            }
                            if (objectRef7.element.refresh()) {
                                return ScreenReader.INSTANCE.fieldText(objectRef7.element, strPlaceholderOf3, str13);
                            }
                            AccessibilityNodeInfo accessibilityNodeInfoFocusedEditable2 = androidScreen7.focusedEditable();
                            if (accessibilityNodeInfoFocusedEditable2 != null) {
                                if (!androidScreen7.sameField(fieldShape, accessibilityNodeInfoFocusedEditable2)) {
                                    r0 = accessibilityNodeInfoFocusedEditable2;
                                    r0 = 0;
                                }
                                if (r0 != 0) {
                                    objectRef7.element = r0;
                                    return ScreenReader.INSTANCE.fieldText(r0, strPlaceholderOf3, str13);
                                }
                            }
                            return null;
                        }

                        @Override // com.mibot.core.uistate.TextField
                        public boolean write(String text) {
                            Intrinsics.checkNotNullParameter(text, "text");
                            if (!z8 || booleanRef3.element) {
                                return androidScreen7.setText(objectRef7.element, text);
                            }
                            return AndroidScreen.C08822.invokeSuspend$writeByInput(androidScreen7, objectRef7, booleanRef3, booleanRef15, text);
                        }

                        @Override // com.mibot.core.uistate.TextField
                        public boolean retry(String text) {
                            Intrinsics.checkNotNullParameter(text, "text");
                            if (z8 || booleanRef3.element) {
                                return write(text);
                            }
                            return AndroidScreen.C08822.invokeSuspend$writeByInput(androidScreen7, objectRef7, booleanRef3, booleanRef15, text);
                        }
                    };
                    set = CollectionsKt.toSet(AndroidScreen.this.read().getTexts());
                    Function1 function3 = AndroidScreen.this.typing;
                    packageName = ((AccessibilityNodeInfo) objectRef3.element).getPackageName();
                    if (packageName != null) {
                        string = packageName.toString();
                    } else {
                        string = null;
                    }
                    typingPacing = (TypingPacing) function3.invoke(string);
                    if (zInWebView) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    this.L$0 = found3;
                    this.L$1 = objectRef3;
                    this.L$2 = booleanRef;
                    this.L$3 = booleanRef3;
                    this.L$4 = textField;
                    this.L$5 = set;
                    this.label = 4;
                    if (TypingPacing.leadIn$default(typingPacing.forField(z3, ((AccessibilityNodeInfo) objectRef3.element).isPassword()), textField, this.$text, null, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef4 = booleanRef;
                    obj6 = obj2;
                    set2 = set;
                    booleanRef5 = booleanRef3;
                    found4 = found3;
                    booleanRef6 = new Ref.BooleanRef();
                    TextField textField4 = textField;
                    String str14 = this.$text;
                    AndroidScreen$typeText$2$verification$1 androidScreen$typeText$2$verification$3 = new AndroidScreen$typeText$2$verification$1(AndroidScreen.this, null);
                    final String str15 = this.$text;
                    final AndroidScreen androidScreen8 = AndroidScreen.this;
                    this.L$0 = found4;
                    this.L$1 = objectRef3;
                    this.L$2 = booleanRef4;
                    this.L$3 = booleanRef5;
                    this.L$4 = booleanRef6;
                    this.L$5 = null;
                    this.label = 5;
                    objTypeAndVerify = AccuracyKt.typeAndVerify(textField4, str14, 2, androidScreen$typeText$2$verification$3, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndroidScreen.C08822.invokeSuspend$lambda$6(str15, androidScreen8, set2, booleanRef6));
                        }
                    }, ((AccessibilityNodeInfo) objectRef3.element).isPassword(), this);
                    if (objTypeAndVerify == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef7 = booleanRef6;
                    booleanRef8 = booleanRef5;
                    booleanRef9 = booleanRef4;
                    objectRef4 = objectRef3;
                    verification = (Verification) objTypeAndVerify;
                    String[] strArr3 = new String[4];
                    if (found4.getTapped()) {
                        str = AndroidScreen.HINT_TAPPED_TO_FOCUS;
                    } else {
                        str = null;
                    }
                    strArr3[0] = str;
                    if (booleanRef9.element) {
                        str2 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
                    } else {
                        str2 = null;
                    }
                    strArr3[1] = str2;
                    if (booleanRef7.element) {
                        str3 = AndroidScreen.HINT_READBACK_FROZEN;
                    } else {
                        str3 = null;
                    }
                    strArr3[2] = str3;
                    if (booleanRef8.element) {
                        str4 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
                    } else {
                        str4 = null;
                    }
                    strArr3[3] = str4;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr3), StringUtils.SPACE, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        strJoinToString$default = null;
                    }
                    String str16 = strJoinToString$default;
                    if (booleanRef8.element) {
                        verification2 = verification;
                    } else {
                        verification2 = verification;
                    }
                    zIsPassword = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
                    String relocatedTo3 = found4.getRelocatedTo();
                    AndroidScreen androidScreen9 = AndroidScreen.this;
                    if (zIsPassword) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    objOk$default = AndroidScreen.ok$default(androidScreen9, null, relocatedTo3, verification2, str16, z5, null, null, this, 97, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 4:
                    obj6 = obj;
                    set2 = (Set) this.L$5;
                    textField = (AndroidScreen$typeText$2$io$1) this.L$4;
                    booleanRef5 = (Ref.BooleanRef) this.L$3;
                    booleanRef4 = (Ref.BooleanRef) this.L$2;
                    Ref.ObjectRef objectRef8 = (Ref.ObjectRef) this.L$1;
                    Field.Found found5 = (Field.Found) this.L$0;
                    ResultKt.throwOnFailure(obj6);
                    objectRef3 = objectRef8;
                    found4 = found5;
                    booleanRef6 = new Ref.BooleanRef();
                    TextField textField5 = textField;
                    String str17 = this.$text;
                    AndroidScreen$typeText$2$verification$1 androidScreen$typeText$2$verification$4 = new AndroidScreen$typeText$2$verification$1(AndroidScreen.this, null);
                    final String str18 = this.$text;
                    final AndroidScreen androidScreen10 = AndroidScreen.this;
                    this.L$0 = found4;
                    this.L$1 = objectRef3;
                    this.L$2 = booleanRef4;
                    this.L$3 = booleanRef5;
                    this.L$4 = booleanRef6;
                    this.L$5 = null;
                    this.label = 5;
                    objTypeAndVerify = AccuracyKt.typeAndVerify(textField5, str17, 2, androidScreen$typeText$2$verification$4, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndroidScreen.C08822.invokeSuspend$lambda$6(str18, androidScreen10, set2, booleanRef6));
                        }
                    }, ((AccessibilityNodeInfo) objectRef3.element).isPassword(), this);
                    if (objTypeAndVerify == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    booleanRef7 = booleanRef6;
                    booleanRef8 = booleanRef5;
                    booleanRef9 = booleanRef4;
                    objectRef4 = objectRef3;
                    verification = (Verification) objTypeAndVerify;
                    String[] strArr4 = new String[4];
                    if (found4.getTapped()) {
                        str = AndroidScreen.HINT_TAPPED_TO_FOCUS;
                    } else {
                        str = null;
                    }
                    strArr4[0] = str;
                    if (booleanRef9.element) {
                        str2 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
                    } else {
                        str2 = null;
                    }
                    strArr4[1] = str2;
                    if (booleanRef7.element) {
                        str3 = AndroidScreen.HINT_READBACK_FROZEN;
                    } else {
                        str3 = null;
                    }
                    strArr4[2] = str3;
                    if (booleanRef8.element) {
                        str4 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
                    } else {
                        str4 = null;
                    }
                    strArr4[3] = str4;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr4), StringUtils.SPACE, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        strJoinToString$default = null;
                    }
                    String str19 = strJoinToString$default;
                    if (booleanRef8.element) {
                        verification2 = verification;
                    } else {
                        verification2 = verification;
                    }
                    zIsPassword = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
                    String relocatedTo4 = found4.getRelocatedTo();
                    AndroidScreen androidScreen11 = AndroidScreen.this;
                    if (zIsPassword) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    objOk$default = AndroidScreen.ok$default(androidScreen11, null, relocatedTo4, verification2, str19, z5, null, null, this, 97, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 5:
                    obj6 = obj;
                    booleanRef7 = (Ref.BooleanRef) this.L$4;
                    booleanRef8 = (Ref.BooleanRef) this.L$3;
                    booleanRef9 = (Ref.BooleanRef) this.L$2;
                    objectRef4 = (Ref.ObjectRef) this.L$1;
                    found4 = (Field.Found) this.L$0;
                    ResultKt.throwOnFailure(obj6);
                    objTypeAndVerify = obj6;
                    verification = (Verification) objTypeAndVerify;
                    String[] strArr5 = new String[4];
                    if (found4.getTapped()) {
                        str = AndroidScreen.HINT_TAPPED_TO_FOCUS;
                    } else {
                        str = null;
                    }
                    strArr5[0] = str;
                    if (booleanRef9.element) {
                        str2 = AndroidScreen.HINT_FOCUS_UNCONFIRMED;
                    } else {
                        str2 = null;
                    }
                    strArr5[1] = str2;
                    if (booleanRef7.element) {
                        str3 = AndroidScreen.HINT_READBACK_FROZEN;
                    } else {
                        str3 = null;
                    }
                    strArr5[2] = str3;
                    if (booleanRef8.element) {
                        str4 = AndroidScreen.HINT_PASTE_UNAVAILABLE;
                    } else {
                        str4 = null;
                    }
                    strArr5[3] = str4;
                    strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr5), StringUtils.SPACE, null, null, 0, null, null, 62, null);
                    if (strJoinToString$default.length() == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        strJoinToString$default = null;
                    }
                    String str110 = strJoinToString$default;
                    if (booleanRef8.element) {
                        verification2 = verification;
                    } else {
                        verification2 = verification;
                    }
                    zIsPassword = ((AccessibilityNodeInfo) objectRef4.element).isPassword();
                    String relocatedTo5 = found4.getRelocatedTo();
                    AndroidScreen androidScreen12 = AndroidScreen.this;
                    if (zIsPassword) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 6;
                    objOk$default = AndroidScreen.ok$default(androidScreen12, null, relocatedTo5, verification2, str110, z5, null, null, this, 97, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    return obj;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "clock", "Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$typeText$2$1", f = "AndroidScreen.kt", i = {0}, l = {533, 533}, m = "invokeSuspend", n = {"clock"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<EventClock, Continuation<? super Boolean>, Object> {
            final /* synthetic */ Ref.ObjectRef<AccessibilityNodeInfo> $field;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, Ref.ObjectRef<AccessibilityNodeInfo> objectRef, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidScreen;
                this.$field = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$field, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(EventClock eventClock, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(eventClock, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                EventClock clock;
                Object obj;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        EventClock clock2 = (EventClock) this.L$0;
                        clock2.mark();
                        this.L$0 = clock2;
                        this.label = 1;
                        Object objClick = this.this$0.click(this.$field.element, this);
                        if (objClick == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        clock = clock2;
                        obj = objClick;
                        break;
                    case 1:
                        EventClock clock3 = (EventClock) this.L$0;
                        ResultKt.throwOnFailure($result);
                        clock = clock3;
                        obj = $result;
                        break;
                    case 2:
                        Object obj2 = this.L$0;
                        ResultKt.throwOnFailure($result);
                        return obj2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean it = ((Boolean) obj).booleanValue();
                if (!it) {
                    return obj;
                }
                this.L$0 = obj;
                this.label = 2;
                return clock.awaitQuiet(500L, 2000L, this) == coroutine_suspended ? coroutine_suspended : obj;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$writeByInput(AndroidScreen this$0, Ref.ObjectRef<AccessibilityNodeInfo> objectRef, Ref.BooleanRef pasteUnavailable, Ref.BooleanRef inputUncertain, String value) {
            Integer r = this$0.inputText(objectRef.element, value);
            if (r == null) {
                pasteUnavailable.element = true;
                return this$0.setText(objectRef.element, value);
            }
            if (r.intValue() == 0) {
                return false;
            }
            if (r.intValue() == 1) {
                return true;
            }
            inputUncertain.element = true;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$6(String $text, AndroidScreen this$0, Set $textsBefore, Ref.BooleanRef $frozen) throws IOException {
            String $this$filterNotTo$iv$iv = $text;
            Appendable destination$iv$iv = new StringBuilder();
            boolean z = false;
            for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
                char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
                if (!CharsKt.isWhitespace(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
            Iterable $this$any$iv = SetsKt.minus(CollectionsKt.toSet(this$0.read().getTexts()), (Iterable) $textsBefore);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    CharSequence it = (String) element$iv;
                    CharSequence $this$filterNotTo$iv$iv2 = it;
                    Appendable destination$iv$iv2 = new StringBuilder();
                    for (int i2 = 0; i2 < $this$filterNotTo$iv$iv2.length(); i2++) {
                        char element$iv$iv2 = $this$filterNotTo$iv$iv2.charAt(i2);
                        if (!CharsKt.isWhitespace(element$iv$iv2)) {
                            destination$iv$iv2.append(element$iv$iv2);
                        }
                    }
                    String $this$filterNot$iv2 = ((StringBuilder) destination$iv$iv2).toString();
                    if (StringsKt.contains$default((CharSequence) $this$filterNot$iv2, (CharSequence) $this$filterNot$iv, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            }
            boolean it2 = z;
            $frozen.element = it2;
            return z;
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object typeText(String ref, String snapshotId, String text, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08822(ref, snapshotId, text, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$clearText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$clearText$2", f = "AndroidScreen.kt", i = {2}, l = {603, 608, 619}, m = "invokeSuspend", n = {"cleared"}, s = {"L$0"})
    static final class C08392 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08392(String str, String str2, Continuation<? super C08392> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08392(this.$ref, this.$snapshotId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08392) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0061  */
        /* JADX WARN: Code duplicated, block: B:20:0x0073  */
        /* JADX WARN: Code duplicated, block: B:21:0x007a  */
        /* JADX WARN: Code duplicated, block: B:24:0x0083  */
        /* JADX WARN: Code duplicated, block: B:28:0x008c  */
        /* JADX WARN: Code duplicated, block: B:29:0x0098  */
        /* JADX WARN: Code duplicated, block: B:31:0x009e  */
        /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:34:0x00c3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:48:0x00fe  */
        /* JADX WARN: Code duplicated, block: B:50:0x010d  */
        /* JADX WARN: Code duplicated, block: B:51:0x011c  */
        /* JADX WARN: Code duplicated, block: B:53:0x0124  */
        /* JADX WARN: Code duplicated, block: B:54:0x012c  */
        /* JADX WARN: Code duplicated, block: B:56:0x0139 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:57:0x013a  */
        /* JADX WARN: Code duplicated, block: B:60:0x013e  */
        /* JADX WARN: Code duplicated, block: B:66:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objFindField;
            Field f;
            Object objClearUnseen$default;
            Object $result2;
            Field.Found found;
            AccessibilityNodeInfo field;
            Integer cleared;
            Object objVerified;
            Object $result3;
            ActionResult result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    this.label = 1;
                    objFindField = AndroidScreen.this.findField(this.$ref, this.$snapshotId, false, this);
                    if (objFindField == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    f = (Field) objFindField;
                    if (f instanceof Field.Found) {
                        if (f instanceof Field.Missing) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!Intrinsics.areEqual(((Field.Missing) f).getReason(), "no_focus")) {
                            return new ActionResult.Failed(((Field.Missing) f).getReason(), null, 2, null);
                        }
                        if (!AndroidScreen.this.somethingHoldsInputFocus()) {
                            return new ActionResult.Failed("no_focus", null, 2, null);
                        }
                        this.label = 2;
                        objClearUnseen$default = AndroidScreen.clearUnseen$default(AndroidScreen.this, false, this, 1, null);
                        if (objClearUnseen$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = objClearUnseen$default;
                        return (ActionResult) $result2;
                    }
                    found = (Field.Found) f;
                    field = found.getNode();
                    if (AndroidScreen.this.inWebView(field)) {
                        cleared = AndroidScreen.this.inputText(field, "");
                    } else {
                        cleared = Boxing.boxInt(AndroidScreen.this.setText(field, "") ? 1 : 0);
                    }
                    if (cleared == null) {
                        ActionResult result2 = new ActionResult.Failed(AndroidScreen.PASTE_UNAVAILABLE, AndroidScreen.HINT_PASTE_BLOCKED);
                        return result2;
                    }
                    if (cleared.intValue() == 0) {
                        ActionResult result3 = new ActionResult.Failed("action_failed", null, 2, null);
                        return result3;
                    }
                    this.L$0 = cleared;
                    this.label = 3;
                    objVerified = AndroidScreen.this.verified(found.getRelocatedTo(), new AndroidScreen$clearText$2$result$1(null), this);
                    if (objVerified == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result3 = objVerified;
                    result = (ActionResult) $result3;
                    if (cleared != null || cleared.intValue() != 2 || !(result instanceof ActionResult.Ok)) {
                        return result;
                    }
                    ActionResult.Ok ok = (ActionResult.Ok) result;
                    ActionResult result4 = ok.copy((32703 & 1) != 0 ? ok.changed : null, (32703 & 2) != 0 ? ok.appSwitched : null, (32703 & 4) != 0 ? ok.relocated : false, (32703 & 8) != 0 ? ok.relocatedTo : null, (32703 & 16) != 0 ? ok.switchedByTarget : false, (32703 & 32) != 0 ? ok.verification : Verification.UNKNOWN, (32703 & 64) != 0 ? ok.hint : "The clear action did not confirm delivery. Read the field before trying again.", (32703 & 128) != 0 ? ok.secret : false, (32703 & 256) != 0 ? ok.settled : null, (32703 & 512) != 0 ? ok.coveredBy : null, (32703 & 1024) != 0 ? ok.chooser : null, (32703 & 2048) != 0 ? ok.opened : null, (32703 & 4096) != 0 ? ok.inProfile : null, (32703 & 8192) != 0 ? ok.profileUser : null, (32703 & 16384) != 0 ? ok.requestedUser : null);
                    return result4;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objFindField = $result;
                    f = (Field) objFindField;
                    if (f instanceof Field.Found) {
                        if (f instanceof Field.Missing) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!Intrinsics.areEqual(((Field.Missing) f).getReason(), "no_focus")) {
                            return new ActionResult.Failed(((Field.Missing) f).getReason(), null, 2, null);
                        }
                        if (!AndroidScreen.this.somethingHoldsInputFocus()) {
                            return new ActionResult.Failed("no_focus", null, 2, null);
                        }
                        this.label = 2;
                        objClearUnseen$default = AndroidScreen.clearUnseen$default(AndroidScreen.this, false, this, 1, null);
                        if (objClearUnseen$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = objClearUnseen$default;
                        return (ActionResult) $result2;
                    }
                    found = (Field.Found) f;
                    field = found.getNode();
                    if (AndroidScreen.this.inWebView(field)) {
                        cleared = AndroidScreen.this.inputText(field, "");
                    } else {
                        cleared = Boxing.boxInt(AndroidScreen.this.setText(field, "") ? 1 : 0);
                    }
                    if (cleared == null) {
                        ActionResult result5 = new ActionResult.Failed(AndroidScreen.PASTE_UNAVAILABLE, AndroidScreen.HINT_PASTE_BLOCKED);
                        return result5;
                    }
                    if (cleared.intValue() == 0) {
                        ActionResult result6 = new ActionResult.Failed("action_failed", null, 2, null);
                        return result6;
                    }
                    this.L$0 = cleared;
                    this.label = 3;
                    objVerified = AndroidScreen.this.verified(found.getRelocatedTo(), new AndroidScreen$clearText$2$result$1(null), this);
                    if (objVerified == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result3 = objVerified;
                    result = (ActionResult) $result3;
                    if (cleared != null) {
                        return result;
                    }
                    ActionResult.Ok ok2 = (ActionResult.Ok) result;
                    ActionResult result7 = ok2.copy((32703 & 1) != 0 ? ok2.changed : null, (32703 & 2) != 0 ? ok2.appSwitched : null, (32703 & 4) != 0 ? ok2.relocated : false, (32703 & 8) != 0 ? ok2.relocatedTo : null, (32703 & 16) != 0 ? ok2.switchedByTarget : false, (32703 & 32) != 0 ? ok2.verification : Verification.UNKNOWN, (32703 & 64) != 0 ? ok2.hint : "The clear action did not confirm delivery. Read the field before trying again.", (32703 & 128) != 0 ? ok2.secret : false, (32703 & 256) != 0 ? ok2.settled : null, (32703 & 512) != 0 ? ok2.coveredBy : null, (32703 & 1024) != 0 ? ok2.chooser : null, (32703 & 2048) != 0 ? ok2.opened : null, (32703 & 4096) != 0 ? ok2.inProfile : null, (32703 & 8192) != 0 ? ok2.profileUser : null, (32703 & 16384) != 0 ? ok2.requestedUser : null);
                    return result7;
                case 2:
                    $result2 = $result;
                    ResultKt.throwOnFailure($result2);
                    return (ActionResult) $result2;
                case 3:
                    $result3 = $result;
                    Integer cleared2 = (Integer) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    cleared = cleared2;
                    result = (ActionResult) $result3;
                    if (cleared != null) {
                        return result;
                    }
                    ActionResult.Ok ok3 = (ActionResult.Ok) result;
                    ActionResult result8 = ok3.copy((32703 & 1) != 0 ? ok3.changed : null, (32703 & 2) != 0 ? ok3.appSwitched : null, (32703 & 4) != 0 ? ok3.relocated : false, (32703 & 8) != 0 ? ok3.relocatedTo : null, (32703 & 16) != 0 ? ok3.switchedByTarget : false, (32703 & 32) != 0 ? ok3.verification : Verification.UNKNOWN, (32703 & 64) != 0 ? ok3.hint : "The clear action did not confirm delivery. Read the field before trying again.", (32703 & 128) != 0 ? ok3.secret : false, (32703 & 256) != 0 ? ok3.settled : null, (32703 & 512) != 0 ? ok3.coveredBy : null, (32703 & 1024) != 0 ? ok3.chooser : null, (32703 & 2048) != 0 ? ok3.opened : null, (32703 & 4096) != 0 ? ok3.inProfile : null, (32703 & 8192) != 0 ? ok3.profileUser : null, (32703 & 16384) != 0 ? ok3.requestedUser : null);
                    return result8;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object clearText(String ref, String snapshotId, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08392(ref, snapshotId, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$typeAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$typeAt$2", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4}, l = {643, 648, 653, 659, 665}, m = "invokeSuspend", n = {"anchor", "original", "keyTask", "keyboardBefore", "anchor", "original", "tapped", "keyTask", "keyboardBefore", "anchor", "original", "tapped", "typed", "keyTask", "keyboardBefore", "typed", "keyTask", "sameEditorFocused"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "I$0", "Z$0"})
    static final class C08812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $text;
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08812(int i, int i2, String str, Continuation<? super C08812> continuation) {
            super(2, continuation);
            this.$x = i;
            this.$y = i2;
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08812 c08812 = AndroidScreen.this.new C08812(this.$x, this.$y, this.$text, continuation);
            c08812.L$0 = obj;
            return c08812;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:101:0x0275 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:109:0x02a0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:110:0x02a1  */
        /* JADX WARN: Code duplicated, block: B:113:0x02a8  */
        /* JADX WARN: Code duplicated, block: B:115:0x02aa  */
        /* JADX WARN: Code duplicated, block: B:117:0x02af A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:120:0x02bb  */
        /* JADX WARN: Code duplicated, block: B:126:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x014a  */
        /* JADX WARN: Code duplicated, block: B:52:0x0155  */
        /* JADX WARN: Code duplicated, block: B:54:0x0158  */
        /* JADX WARN: Code duplicated, block: B:58:0x0169  */
        /* JADX WARN: Code duplicated, block: B:60:0x017d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:61:0x017e  */
        /* JADX WARN: Code duplicated, block: B:63:0x0181  */
        /* JADX WARN: Code duplicated, block: B:70:0x01b6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:71:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:75:0x01cc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:92:0x023d  */
        /* JADX WARN: Code duplicated, block: B:94:0x023f  */
        /* JADX WARN: Code duplicated, block: B:99:0x025e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws IOException {
            Object $result2;
            FieldShape original;
            int i;
            int keyTask;
            Object $result3;
            AccessibilityNodeInfo anchor;
            Object objM13175constructorimpl;
            ActionResult tapped;
            String it;
            Object objTypeUnseen;
            ActionResult tapped2;
            Object $result4;
            AccessibilityNodeInfo anchor2;
            FieldShape original2;
            ActionResult.Failed typed;
            ActionResult tapped3;
            Object $result5;
            int keyTask2;
            FieldShape original3;
            int i2;
            Object objTypeText;
            FieldShape original4;
            AccessibilityNodeInfo anchor3;
            ActionResult typed2;
            ActionResult tapped4;
            FieldShape original5;
            AccessibilityNodeInfo anchor4;
            Object $result6;
            Object $result7;
            int keyTask3;
            boolean sameEditorFocused;
            Object objPasteFromContextMenu;
            Object $result8;
            Object $result9;
            int keyTask4;
            ActionResult typed3;
            ActionResult it2;
            ActionResult it3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    AccessibilityNodeInfo anchor5 = AndroidScreen.this.contextPasteAnchor(this.$x, this.$y);
                    original = anchor5 != null ? FieldShape.INSTANCE.of(anchor5) : null;
                    int iIntValue = -1;
                    if (anchor5 != null && AsciiTextKeys.INSTANCE.supports(this.$text)) {
                        AndroidScreen androidScreen = AndroidScreen.this;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt(androidScreen.shell.topTaskId(androidScreen.getDisplayId())));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        Integer numBoxInt = Boxing.boxInt(-1);
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = numBoxInt;
                        }
                        iIntValue = ((Number) objM13175constructorimpl).intValue();
                    }
                    int keyTask5 = iIntValue;
                    i = AndroidScreen.this.imeBounds() != null ? 1 : 0;
                    this.L$0 = anchor5;
                    this.L$1 = original;
                    this.I$0 = keyTask5;
                    this.I$1 = i;
                    this.label = 1;
                    Object objVerified$default = AndroidScreen.verified$default(AndroidScreen.this, null, new AndroidScreen$typeAt$2$tapped$1(AndroidScreen.this, this.$x, this.$y, null), this, 1, null);
                    if (objVerified$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    keyTask = keyTask5;
                    $result3 = objVerified$default;
                    anchor = anchor5;
                    tapped = (ActionResult) $result3;
                    if ((tapped instanceof ActionResult.Ok) || ((ActionResult.Ok) tapped).getOpened() != null) {
                        return tapped;
                    }
                    it = ((ActionResult.Ok) tapped).getAppSwitched();
                    if (it != null) {
                        if (((ActionResult.Ok) tapped).getSwitchedByTarget()) {
                            it = null;
                        }
                        if (it != null) {
                            return UnseenField.INSTANCE.tapSwitched(it);
                        }
                    }
                    if (AndroidScreen.this.focusedEditable() != null) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        objTypeText = AndroidScreen.this.typeText(null, null, this.$text, this);
                        if (objTypeText == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objTypeText;
                    }
                    if (anchor == null && original != null && AndroidScreen.this.pointEditorFocusMismatch(anchor)) {
                        typed = new ActionResult.Failed(AndroidScreen.INPUT_NOT_SENT, "The tapped editor did not take input focus; no text was sent.");
                        tapped3 = tapped;
                        $result5 = $result2;
                        keyTask2 = keyTask;
                        original3 = original;
                        i2 = i;
                    } else {
                        this.L$0 = anchor;
                        this.L$1 = original;
                        this.L$2 = tapped;
                        this.I$0 = keyTask;
                        this.I$1 = i;
                        this.label = 3;
                        objTypeUnseen = AndroidScreen.this.typeUnseen(this.$text, true, this);
                        if (objTypeUnseen == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        FieldShape fieldShape = original;
                        tapped2 = tapped;
                        $result4 = objTypeUnseen;
                        anchor2 = anchor;
                        original2 = fieldShape;
                        keyTask2 = keyTask;
                        tapped3 = tapped2;
                        original3 = original2;
                        anchor = anchor2;
                        typed = (ActionResult) $result4;
                        $result5 = $result2;
                        i2 = i;
                    }
                    if ((typed instanceof ActionResult.Failed) || anchor == null || original3 == null || ((ActionResult.Ok) tapped3).getAppSwitched() != null) {
                        return typed;
                    }
                    if (keyTask2 < 0 || !(Intrinsics.areEqual(((ActionResult.Failed) typed).getReason(), AndroidScreen.INPUT_NOT_SENT) || Intrinsics.areEqual(((ActionResult.Failed) typed).getReason(), AndroidScreen.PASTE_UNAVAILABLE))) {
                        original4 = original3;
                        anchor3 = anchor;
                        typed2 = typed;
                        if (!Intrinsics.areEqual(((ActionResult.Failed) typed2).getReason(), AndroidScreen.INPUT_NOT_SENT)) {
                            return typed2;
                        }
                        sameEditorFocused = AndroidScreen.this.pointEditorHasFocus(anchor3, original4);
                        if (!Intrinsics.areEqual(((ActionResult.Ok) tapped3).getChanged(), Boxing.boxBoolean(false)) || ((i2 == 0 && AndroidScreen.this.imeBounds() != null) || sameEditorFocused)) {
                            this.L$0 = typed2;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.I$0 = keyTask2;
                            this.Z$0 = sameEditorFocused;
                            this.label = 5;
                            objPasteFromContextMenu = AndroidScreen.this.pasteFromContextMenu(anchor3, this.$text, this);
                            if (objPasteFromContextMenu == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result8 = $result5;
                            $result9 = objPasteFromContextMenu;
                            keyTask4 = keyTask2;
                            it3 = (ActionResult) $result9;
                            if (it3 != null) {
                                return it3;
                            }
                            keyTask2 = keyTask4;
                            typed3 = typed2;
                        } else {
                            typed3 = typed2;
                        }
                        return (!sameEditorFocused || keyTask2 >= 0) ? typed3 : ActionResult.Failed.copy$default((ActionResult.Failed) typed3, null, "The editor did not accept clipboard input. Call hand_to_user to enter the text.", 1, null);
                    }
                    this.L$0 = anchor;
                    this.L$1 = original3;
                    this.L$2 = tapped3;
                    this.L$3 = typed;
                    this.I$0 = keyTask2;
                    this.I$1 = i2;
                    this.label = 4;
                    AccessibilityNodeInfo anchor6 = anchor;
                    ActionResult typed4 = typed;
                    FieldShape original6 = original3;
                    Object objTypeWithKeys = AndroidScreen.this.typeWithKeys(anchor, original3, keyTask2, this.$text, this);
                    if (objTypeWithKeys == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tapped4 = tapped3;
                    original5 = original6;
                    anchor4 = anchor6;
                    typed2 = typed4;
                    int i3 = i2;
                    $result6 = $result5;
                    $result7 = objTypeWithKeys;
                    keyTask3 = i3;
                    it2 = (ActionResult) $result7;
                    if (it2 != null) {
                        return it2;
                    }
                    $result5 = $result6;
                    i2 = keyTask3;
                    tapped3 = tapped4;
                    original4 = original5;
                    anchor3 = anchor4;
                    if (!Intrinsics.areEqual(((ActionResult.Failed) typed2).getReason(), AndroidScreen.INPUT_NOT_SENT)) {
                        return typed2;
                    }
                    sameEditorFocused = AndroidScreen.this.pointEditorHasFocus(anchor3, original4);
                    if (Intrinsics.areEqual(((ActionResult.Ok) tapped3).getChanged(), Boxing.boxBoolean(false))) {
                    }
                    this.L$0 = typed2;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.I$0 = keyTask2;
                    this.Z$0 = sameEditorFocused;
                    this.label = 5;
                    objPasteFromContextMenu = AndroidScreen.this.pasteFromContextMenu(anchor3, this.$text, this);
                    if (objPasteFromContextMenu == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result8 = $result5;
                    $result9 = objPasteFromContextMenu;
                    keyTask4 = keyTask2;
                    it3 = (ActionResult) $result9;
                    if (it3 != null) {
                        return it3;
                    }
                    keyTask2 = keyTask4;
                    typed3 = typed2;
                    if (sameEditorFocused) {
                        return typed3;
                    }
                    break;
                case 1:
                    $result3 = $result;
                    int i4 = this.I$1;
                    keyTask = this.I$0;
                    original = (FieldShape) this.L$1;
                    AccessibilityNodeInfo anchor7 = (AccessibilityNodeInfo) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    anchor = anchor7;
                    i = i4;
                    $result2 = $result3;
                    tapped = (ActionResult) $result3;
                    if (tapped instanceof ActionResult.Ok) {
                        return tapped;
                    }
                    it = ((ActionResult.Ok) tapped).getAppSwitched();
                    if (it != null) {
                        if (((ActionResult.Ok) tapped).getSwitchedByTarget()) {
                            it = null;
                        }
                        if (it != null) {
                            return UnseenField.INSTANCE.tapSwitched(it);
                        }
                    }
                    if (AndroidScreen.this.focusedEditable() != null) {
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        objTypeText = AndroidScreen.this.typeText(null, null, this.$text, this);
                        if (objTypeText == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objTypeText;
                    }
                    if (anchor == null) {
                    }
                    this.L$0 = anchor;
                    this.L$1 = original;
                    this.L$2 = tapped;
                    this.I$0 = keyTask;
                    this.I$1 = i;
                    this.label = 3;
                    objTypeUnseen = AndroidScreen.this.typeUnseen(this.$text, true, this);
                    if (objTypeUnseen == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    FieldShape fieldShape2 = original;
                    tapped2 = tapped;
                    $result4 = objTypeUnseen;
                    anchor2 = anchor;
                    original2 = fieldShape2;
                    keyTask2 = keyTask;
                    tapped3 = tapped2;
                    original3 = original2;
                    anchor = anchor2;
                    typed = (ActionResult) $result4;
                    $result5 = $result2;
                    i2 = i;
                    if (typed instanceof ActionResult.Failed) {
                    }
                    return typed;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                case 3:
                    $result4 = $result;
                    int i5 = this.I$1;
                    keyTask = this.I$0;
                    tapped2 = (ActionResult) this.L$2;
                    FieldShape original7 = (FieldShape) this.L$1;
                    AccessibilityNodeInfo anchor8 = (AccessibilityNodeInfo) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    anchor2 = anchor8;
                    original2 = original7;
                    i = i5;
                    $result2 = $result4;
                    keyTask2 = keyTask;
                    tapped3 = tapped2;
                    original3 = original2;
                    anchor = anchor2;
                    typed = (ActionResult) $result4;
                    $result5 = $result2;
                    i2 = i;
                    if (typed instanceof ActionResult.Failed) {
                    }
                    return typed;
                case 4:
                    $result7 = $result;
                    int i6 = this.I$1;
                    int keyTask6 = this.I$0;
                    typed2 = (ActionResult) this.L$3;
                    tapped4 = (ActionResult) this.L$2;
                    original5 = (FieldShape) this.L$1;
                    anchor4 = (AccessibilityNodeInfo) this.L$0;
                    ResultKt.throwOnFailure($result7);
                    keyTask2 = keyTask6;
                    keyTask3 = i6;
                    $result6 = $result7;
                    it2 = (ActionResult) $result7;
                    if (it2 != null) {
                        return it2;
                    }
                    $result5 = $result6;
                    i2 = keyTask3;
                    tapped3 = tapped4;
                    original4 = original5;
                    anchor3 = anchor4;
                    if (!Intrinsics.areEqual(((ActionResult.Failed) typed2).getReason(), AndroidScreen.INPUT_NOT_SENT)) {
                        return typed2;
                    }
                    sameEditorFocused = AndroidScreen.this.pointEditorHasFocus(anchor3, original4);
                    if (Intrinsics.areEqual(((ActionResult.Ok) tapped3).getChanged(), Boxing.boxBoolean(false))) {
                    }
                    this.L$0 = typed2;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.I$0 = keyTask2;
                    this.Z$0 = sameEditorFocused;
                    this.label = 5;
                    objPasteFromContextMenu = AndroidScreen.this.pasteFromContextMenu(anchor3, this.$text, this);
                    if (objPasteFromContextMenu == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result8 = $result5;
                    $result9 = objPasteFromContextMenu;
                    keyTask4 = keyTask2;
                    it3 = (ActionResult) $result9;
                    if (it3 != null) {
                        return it3;
                    }
                    keyTask2 = keyTask4;
                    typed3 = typed2;
                    if (sameEditorFocused) {
                        return typed3;
                    }
                    break;
                case 5:
                    $result9 = $result;
                    boolean sameEditorFocused2 = this.Z$0;
                    keyTask4 = this.I$0;
                    ActionResult typed5 = (ActionResult) this.L$0;
                    ResultKt.throwOnFailure($result9);
                    typed2 = typed5;
                    sameEditorFocused = sameEditorFocused2;
                    $result8 = $result9;
                    it3 = (ActionResult) $result9;
                    if (it3 != null) {
                        return it3;
                    }
                    keyTask2 = keyTask4;
                    typed3 = typed2;
                    if (sameEditorFocused) {
                        return typed3;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object typeAt(int x, int y, String text, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08812(x, y, text, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object typeWithKeys(AccessibilityNodeInfo anchor, FieldShape original, int taskId, String text, Continuation<? super ActionResult> continuation) {
        CharSequence packageName;
        String pkg;
        Object objM13175constructorimpl;
        if (imeBounds() == null && focusedEditable() == null && pointEditorHasFocus(anchor, original) && (packageName = anchor.getPackageName()) != null && (pkg = packageName.toString()) != null) {
            JobKt.ensureActive(continuation.get$context());
            switch (ctrlKey(29)) {
                case 0:
                    return null;
                case 1:
                default:
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AndroidScreen $this$typeWithKeys_u24lambda_u2423 = this;
                        try {
                            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt($this$typeWithKeys_u24lambda_u2423.shell.injectAsciiText($this$typeWithKeys_u24lambda_u2423.getDisplayId(), taskId, pkg, text)));
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    Integer numBoxInt = Boxing.boxInt(2);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = numBoxInt;
                    }
                    int sent = ((Number) objM13175constructorimpl).intValue();
                    switch (sent) {
                        case 0:
                            return null;
                        case 1:
                            Object objOk$default = ok$default(this, null, null, Verification.UNKNOWN, "Sent keyboard events after select-all. Check the field before retrying or submitting.", false, null, null, continuation, 115, null);
                            return objOk$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOk$default : (ActionResult) objOk$default;
                        default:
                            return new ActionResult.Failed("key_input_unconfirmed", "Some keys may have reached the field. Check it before retrying.");
                    }
                    break;
                case 2:
                    return new ActionResult.Failed("key_input_unconfirmed", "Select-all may have reached the field. Check it before entering text again.");
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean pointEditorFocusMismatch(AccessibilityNodeInfo anchor) {
        Object element$iv;
        AccessibilityNodeInfo focus;
        AccessibilityWindowInfo it;
        Iterable $this$firstOrNull$iv = ScreenReader.INSTANCE.contentWindows(windows());
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (AccessibilityWindowInfo) element$iv;
        } while (!(it.getType() == 1 && it.isFocused()));
        AccessibilityWindowInfo window = (AccessibilityWindowInfo) element$iv;
        if (window == null) {
            return false;
        }
        if (window.getId() != anchor.getWindowId()) {
            return true;
        }
        AccessibilityNodeInfo root = window.getRoot();
        return (root == null || (focus = root.findFocus(1)) == null || within(anchor, focus) || within(focus, anchor)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean pointEditorHasFocus(AccessibilityNodeInfo anchor, FieldShape original) {
        Pair<Rect, List<AccessibilityWindowInfo>> pairContextPasteScope;
        List<AccessibilityWindowInfo> second;
        AccessibilityWindowInfo window;
        AccessibilityNodeInfo focus;
        if (!anchor.isCheckable() && !anchor.isScrollable() && (pairContextPasteScope = contextPasteScope(anchor, original)) != null && (second = pairContextPasteScope.getSecond()) != null && (window = (AccessibilityWindowInfo) CollectionsKt.singleOrNull((List) second)) != null) {
            if (!window.isFocused()) {
                window = null;
            }
            if (window != null) {
                if (anchor.isFocused()) {
                    return true;
                }
                AccessibilityNodeInfo root = window.getRoot();
                if (root == null || (focus = root.findFocus(1)) == null || focus.isPassword()) {
                    return false;
                }
                return within(anchor, focus) || within(focus, anchor);
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[ORIG_RETURN, RETURN] */
    private final boolean within(AccessibilityNodeInfo node, AccessibilityNodeInfo possibleAncestor) {
        AccessibilityNodeInfo n$iv = node;
        for (int depth$iv = 0; n$iv != null && depth$iv <= 8; depth$iv++) {
            AccessibilityNodeInfo it = n$iv;
            if (Intrinsics.areEqual(it, possibleAncestor)) {
                if (n$iv != null) {
                    return true;
                }
                return false;
            }
            n$iv = n$iv.getParent();
        }
        n$iv = null;
        if (n$iv != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$clearAt$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$clearAt$2", f = "AndroidScreen.kt", i = {}, l = {725, 730, 731}, m = "invokeSuspend", n = {}, s = {})
    static final class C08382 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ int $x;
        final /* synthetic */ int $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08382(int i, int i2, Continuation<? super C08382> continuation) {
            super(2, continuation);
            this.$x = i;
            this.$y = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08382(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08382) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return AndroidScreen.Companion.getNO_APP_OPEN();
                    }
                    this.label = 1;
                    Object objVerified$default = AndroidScreen.verified$default(AndroidScreen.this, null, new AndroidScreen$clearAt$2$tapped$1(AndroidScreen.this, this.$x, this.$y, null), this, 1, null);
                    if (objVerified$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objVerified$default;
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ActionResult tapped = (ActionResult) $result;
            if (!(tapped instanceof ActionResult.Ok) || ((ActionResult.Ok) tapped).getOpened() != null) {
                return tapped;
            }
            String appSwitched = ((ActionResult.Ok) tapped).getAppSwitched();
            if (appSwitched != null) {
                if (!(!((ActionResult.Ok) tapped).getSwitchedByTarget())) {
                    appSwitched = null;
                }
                if (appSwitched != null) {
                    String it = appSwitched;
                    return UnseenField.INSTANCE.tapSwitched(it);
                }
            }
            if (AndroidScreen.this.focusedEditable() != null) {
                this.label = 2;
                Object $result2 = AndroidScreen.this.clearText(null, null, this);
                return $result2 == coroutine_suspended ? coroutine_suspended : $result2;
            }
            this.label = 3;
            Object $result3 = AndroidScreen.this.clearUnseen(true, this);
            return $result3 == coroutine_suspended ? coroutine_suspended : $result3;
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object clearAt(int x, int y, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08382(x, y, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:26:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:30:0x0114  */
    /* JADX WARN: Code duplicated, block: B:32:0x011e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0124  */
    /* JADX WARN: Code duplicated, block: B:36:0x012f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0137  */
    /* JADX WARN: Code duplicated, block: B:40:0x0139  */
    /* JADX WARN: Code duplicated, block: B:43:0x015f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x0161  */
    /* JADX WARN: Code duplicated, block: B:47:0x0178 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0179  */
    /* JADX WARN: Code duplicated, block: B:51:0x0185  */
    /* JADX WARN: Code duplicated, block: B:53:0x018e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0196  */
    /* JADX WARN: Code duplicated, block: B:58:0x019c  */
    /* JADX WARN: Code duplicated, block: B:59:0x019f  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object typeUnseen(String str, boolean z, Continuation<? super ActionResult> continuation) throws IOException {
        C08831 c08831;
        AndroidScreen androidScreen;
        boolean atPoint;
        String text;
        List<Integer> listImeBox;
        Object visibleText;
        List<VisibleTextLine> list;
        List<VisibleTextLine> listOutside;
        Ref.ObjectRef pasted;
        Object objWithEventClock;
        boolean atPoint2;
        AndroidScreen androidScreen2;
        List<Integer> list2;
        Ref.ObjectRef pasted2;
        Object obj;
        String text2;
        List<VisibleTextLine> list3;
        boolean changed;
        Integer num;
        Object visibleText2;
        AndroidScreen androidScreen3;
        boolean changed2;
        List<VisibleTextLine> list4;
        List<Integer> list5;
        String text3;
        boolean z2;
        Object objOk$default;
        List<VisibleTextLine> list6;
        List<VisibleTextLine> listOutside2;
        boolean z3;
        boolean z4;
        boolean z5;
        ActionResult r;
        Object objOk$default2;
        List<Integer> listImeBox2;
        if (continuation instanceof C08831) {
            c08831 = (C08831) continuation;
            if ((c08831.label & Integer.MIN_VALUE) != 0) {
                c08831.label -= Integer.MIN_VALUE;
            } else {
                c08831 = new C08831(continuation);
            }
        } else {
            c08831 = new C08831(continuation);
        }
        Object $result = c08831.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08831.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                atPoint = z;
                text = str;
                listImeBox = androidScreen.imeBox();
                c08831.L$0 = androidScreen;
                c08831.L$1 = text;
                c08831.L$2 = listImeBox;
                c08831.Z$0 = atPoint;
                c08831.label = 1;
                visibleText = androidScreen.readVisibleText(c08831);
                if (visibleText == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = (List) visibleText;
                if (list != null) {
                    listOutside = UnseenField.INSTANCE.outside(list, listImeBox);
                } else {
                    listOutside = null;
                }
                long beforeTree = androidScreen.treeHash();
                int[] beforeFrame = androidScreen.frameSignature();
                pasted = new Ref.ObjectRef();
                AndroidScreen$typeUnseen$changed$1 androidScreen$typeUnseen$changed$1 = new AndroidScreen$typeUnseen$changed$1(pasted, androidScreen, text, beforeTree, beforeFrame, null);
                c08831.L$0 = androidScreen;
                c08831.L$1 = text;
                c08831.L$2 = listImeBox;
                c08831.L$3 = listOutside;
                c08831.L$4 = pasted;
                c08831.Z$0 = atPoint;
                c08831.label = 2;
                objWithEventClock = androidScreen.withEventClock(androidScreen$typeUnseen$changed$1, c08831);
                if (objWithEventClock == coroutine_suspended) {
                    return coroutine_suspended;
                }
                atPoint2 = atPoint;
                androidScreen2 = androidScreen;
                list2 = listImeBox;
                pasted2 = pasted;
                obj = objWithEventClock;
                List<VisibleTextLine> list7 = listOutside;
                text2 = text;
                list3 = list7;
                changed = ((Boolean) obj).booleanValue();
                num = (Integer) pasted2.element;
                if (num == null) {
                    return new ActionResult.Failed(PASTE_UNAVAILABLE, HINT_PASTE_BLOCKED);
                }
                if (num.intValue() == 0) {
                    return new ActionResult.Failed(INPUT_NOT_SENT, "The input shortcut was not delivered; no text was sent by this attempt.");
                }
                if (num.intValue() == 2) {
                    if (changed) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(z2);
                    Verification verification = Verification.UNKNOWN;
                    c08831.L$0 = null;
                    c08831.L$1 = null;
                    c08831.L$2 = null;
                    c08831.L$3 = null;
                    c08831.L$4 = null;
                    c08831.label = 3;
                    objOk$default = ok$default(androidScreen2, boolBoxBoolean, null, verification, "The paste shortcut may have been partially delivered. Check the field before retrying.", false, null, null, c08831, 114, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                }
                c08831.L$0 = androidScreen2;
                c08831.L$1 = text2;
                c08831.L$2 = list2;
                c08831.L$3 = list3;
                c08831.L$4 = null;
                c08831.Z$0 = atPoint2;
                c08831.Z$1 = changed;
                c08831.label = 4;
                visibleText2 = androidScreen2.readVisibleText(c08831);
                if (visibleText2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen3 = androidScreen2;
                changed2 = changed;
                list4 = list3;
                list5 = list2;
                text3 = text2;
                list6 = (List) visibleText2;
                if (list6 != null) {
                    UnseenField unseenField = UnseenField.INSTANCE;
                    listImeBox2 = androidScreen3.imeBox();
                    if (listImeBox2 == null) {
                        listImeBox2 = list5;
                    }
                    listOutside2 = unseenField.outside(list6, listImeBox2);
                } else {
                    listOutside2 = null;
                }
                UnseenField unseenField2 = UnseenField.INSTANCE;
                if (changed2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (list5 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (atPoint2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                r = unseenField2.typed(text3, list4, listOutside2, z3, z4, z5);
                if (r instanceof ActionResult.Ok) {
                    return r;
                }
                Boolean changed3 = ((ActionResult.Ok) r).getChanged();
                Verification verification2 = ((ActionResult.Ok) r).getVerification();
                String hint = ((ActionResult.Ok) r).getHint();
                c08831.L$0 = null;
                c08831.L$1 = null;
                c08831.L$2 = null;
                c08831.L$3 = null;
                c08831.label = 5;
                objOk$default2 = ok$default(androidScreen3, changed3, null, verification2, hint, false, null, null, c08831, 114, null);
                if (objOk$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (ActionResult) objOk$default2;
            case 1:
                atPoint = c08831.Z$0;
                listImeBox = (List) c08831.L$2;
                text = (String) c08831.L$1;
                androidScreen = (AndroidScreen) c08831.L$0;
                ResultKt.throwOnFailure($result);
                visibleText = $result;
                list = (List) visibleText;
                if (list != null) {
                    listOutside = UnseenField.INSTANCE.outside(list, listImeBox);
                } else {
                    listOutside = null;
                }
                long beforeTree2 = androidScreen.treeHash();
                int[] beforeFrame2 = androidScreen.frameSignature();
                pasted = new Ref.ObjectRef();
                AndroidScreen$typeUnseen$changed$1 androidScreen$typeUnseen$changed$2 = new AndroidScreen$typeUnseen$changed$1(pasted, androidScreen, text, beforeTree2, beforeFrame2, null);
                c08831.L$0 = androidScreen;
                c08831.L$1 = text;
                c08831.L$2 = listImeBox;
                c08831.L$3 = listOutside;
                c08831.L$4 = pasted;
                c08831.Z$0 = atPoint;
                c08831.label = 2;
                objWithEventClock = androidScreen.withEventClock(androidScreen$typeUnseen$changed$2, c08831);
                if (objWithEventClock == coroutine_suspended) {
                    return coroutine_suspended;
                }
                atPoint2 = atPoint;
                androidScreen2 = androidScreen;
                list2 = listImeBox;
                pasted2 = pasted;
                obj = objWithEventClock;
                List<VisibleTextLine> list8 = listOutside;
                text2 = text;
                list3 = list8;
                changed = ((Boolean) obj).booleanValue();
                num = (Integer) pasted2.element;
                if (num == null) {
                    return new ActionResult.Failed(PASTE_UNAVAILABLE, HINT_PASTE_BLOCKED);
                }
                if (num.intValue() == 0) {
                    return new ActionResult.Failed(INPUT_NOT_SENT, "The input shortcut was not delivered; no text was sent by this attempt.");
                }
                if (num.intValue() == 2) {
                    if (changed) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(z2);
                    Verification verification3 = Verification.UNKNOWN;
                    c08831.L$0 = null;
                    c08831.L$1 = null;
                    c08831.L$2 = null;
                    c08831.L$3 = null;
                    c08831.L$4 = null;
                    c08831.label = 3;
                    objOk$default = ok$default(androidScreen2, boolBoxBoolean2, null, verification3, "The paste shortcut may have been partially delivered. Check the field before retrying.", false, null, null, c08831, 114, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                }
                c08831.L$0 = androidScreen2;
                c08831.L$1 = text2;
                c08831.L$2 = list2;
                c08831.L$3 = list3;
                c08831.L$4 = null;
                c08831.Z$0 = atPoint2;
                c08831.Z$1 = changed;
                c08831.label = 4;
                visibleText2 = androidScreen2.readVisibleText(c08831);
                if (visibleText2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen3 = androidScreen2;
                changed2 = changed;
                list4 = list3;
                list5 = list2;
                text3 = text2;
                list6 = (List) visibleText2;
                if (list6 != null) {
                    UnseenField unseenField3 = UnseenField.INSTANCE;
                    listImeBox2 = androidScreen3.imeBox();
                    if (listImeBox2 == null) {
                        listImeBox2 = list5;
                    }
                    listOutside2 = unseenField3.outside(list6, listImeBox2);
                } else {
                    listOutside2 = null;
                }
                UnseenField unseenField4 = UnseenField.INSTANCE;
                if (changed2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (list5 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (atPoint2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                r = unseenField4.typed(text3, list4, listOutside2, z3, z4, z5);
                if (r instanceof ActionResult.Ok) {
                    return r;
                }
                Boolean changed4 = ((ActionResult.Ok) r).getChanged();
                Verification verification4 = ((ActionResult.Ok) r).getVerification();
                String hint2 = ((ActionResult.Ok) r).getHint();
                c08831.L$0 = null;
                c08831.L$1 = null;
                c08831.L$2 = null;
                c08831.L$3 = null;
                c08831.label = 5;
                objOk$default2 = ok$default(androidScreen3, changed4, null, verification4, hint2, false, null, null, c08831, 114, null);
                if (objOk$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (ActionResult) objOk$default2;
            case 2:
                boolean atPoint3 = c08831.Z$0;
                pasted2 = (Ref.ObjectRef) c08831.L$4;
                list3 = (List) c08831.L$3;
                list2 = (List) c08831.L$2;
                text2 = (String) c08831.L$1;
                AndroidScreen androidScreen4 = (AndroidScreen) c08831.L$0;
                ResultKt.throwOnFailure($result);
                atPoint2 = atPoint3;
                androidScreen2 = androidScreen4;
                obj = $result;
                changed = ((Boolean) obj).booleanValue();
                num = (Integer) pasted2.element;
                if (num == null) {
                    return new ActionResult.Failed(PASTE_UNAVAILABLE, HINT_PASTE_BLOCKED);
                }
                if (num.intValue() == 0) {
                    return new ActionResult.Failed(INPUT_NOT_SENT, "The input shortcut was not delivered; no text was sent by this attempt.");
                }
                if (num.intValue() == 2) {
                    if (changed) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Boolean boolBoxBoolean3 = Boxing.boxBoolean(z2);
                    Verification verification5 = Verification.UNKNOWN;
                    c08831.L$0 = null;
                    c08831.L$1 = null;
                    c08831.L$2 = null;
                    c08831.L$3 = null;
                    c08831.L$4 = null;
                    c08831.label = 3;
                    objOk$default = ok$default(androidScreen2, boolBoxBoolean3, null, verification5, "The paste shortcut may have been partially delivered. Check the field before retrying.", false, null, null, c08831, 114, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                }
                c08831.L$0 = androidScreen2;
                c08831.L$1 = text2;
                c08831.L$2 = list2;
                c08831.L$3 = list3;
                c08831.L$4 = null;
                c08831.Z$0 = atPoint2;
                c08831.Z$1 = changed;
                c08831.label = 4;
                visibleText2 = androidScreen2.readVisibleText(c08831);
                if (visibleText2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen3 = androidScreen2;
                changed2 = changed;
                list4 = list3;
                list5 = list2;
                text3 = text2;
                list6 = (List) visibleText2;
                if (list6 != null) {
                    UnseenField unseenField5 = UnseenField.INSTANCE;
                    listImeBox2 = androidScreen3.imeBox();
                    if (listImeBox2 == null) {
                        listImeBox2 = list5;
                    }
                    listOutside2 = unseenField5.outside(list6, listImeBox2);
                } else {
                    listOutside2 = null;
                }
                UnseenField unseenField6 = UnseenField.INSTANCE;
                if (changed2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (list5 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (atPoint2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                r = unseenField6.typed(text3, list4, listOutside2, z3, z4, z5);
                if (r instanceof ActionResult.Ok) {
                    return r;
                }
                Boolean changed5 = ((ActionResult.Ok) r).getChanged();
                Verification verification6 = ((ActionResult.Ok) r).getVerification();
                String hint3 = ((ActionResult.Ok) r).getHint();
                c08831.L$0 = null;
                c08831.L$1 = null;
                c08831.L$2 = null;
                c08831.L$3 = null;
                c08831.label = 5;
                objOk$default2 = ok$default(androidScreen3, changed5, null, verification6, hint3, false, null, null, c08831, 114, null);
                if (objOk$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (ActionResult) objOk$default2;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            case 4:
                changed2 = c08831.Z$1;
                boolean atPoint4 = c08831.Z$0;
                List<VisibleTextLine> list9 = (List) c08831.L$3;
                list5 = (List) c08831.L$2;
                String text4 = (String) c08831.L$1;
                AndroidScreen androidScreen5 = (AndroidScreen) c08831.L$0;
                ResultKt.throwOnFailure($result);
                atPoint2 = atPoint4;
                list4 = list9;
                text3 = text4;
                androidScreen3 = androidScreen5;
                visibleText2 = $result;
                list6 = (List) visibleText2;
                if (list6 != null) {
                    UnseenField unseenField7 = UnseenField.INSTANCE;
                    listImeBox2 = androidScreen3.imeBox();
                    if (listImeBox2 == null) {
                        listImeBox2 = list5;
                    }
                    listOutside2 = unseenField7.outside(list6, listImeBox2);
                } else {
                    listOutside2 = null;
                }
                UnseenField unseenField8 = UnseenField.INSTANCE;
                if (changed2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (list5 != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (atPoint2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                r = unseenField8.typed(text3, list4, listOutside2, z3, z4, z5);
                if (r instanceof ActionResult.Ok) {
                    return r;
                }
                Boolean changed6 = ((ActionResult.Ok) r).getChanged();
                Verification verification7 = ((ActionResult.Ok) r).getVerification();
                String hint4 = ((ActionResult.Ok) r).getHint();
                c08831.L$0 = null;
                c08831.L$1 = null;
                c08831.L$2 = null;
                c08831.L$3 = null;
                c08831.label = 5;
                objOk$default2 = ok$default(androidScreen3, changed6, null, verification7, hint4, false, null, null, c08831, 114, null);
                if (objOk$default2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (ActionResult) objOk$default2;
            case 5:
                ResultKt.throwOnFailure($result);
                objOk$default2 = $result;
                return (ActionResult) objOk$default2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object typeUnseen$default(AndroidScreen androidScreen, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return androidScreen.typeUnseen(str, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer pasteUnseen(String text) {
        return withClipboardText(text, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AndroidScreen.pasteUnseen$lambda$32(this.f$0));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x008f  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d  */
    /* JADX WARN: Code duplicated, block: B:46:0x009f  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:? A[LOOP:1: B:41:0x0089->B:66:?, LOOP_END, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v11 'element$iv'  java.lang.Object, still in use, count: 2, list:
          (r5v11 'element$iv' java.lang.Object) from 0x0038: PHI (r5 I:??) = (r5v1 'element$iv' java.lang.Object), (r5v11 'element$iv' java.lang.Object) binds: [B:13:0x0037, B:60:0x0038] A[DONT_GENERATE, DONT_INLINE]
          (r5v11 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x002d: CHECK_CAST (android.view.accessibility.AccessibilityWindowInfo) (r5v11 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static final int pasteUnseen$lambda$32(com.mibot.cap.phone.a11y.AndroidScreen r12) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.pasteUnseen$lambda$32(com.mibot.cap.phone.a11y.AndroidScreen):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:63:0x0168 A[ORIG_RETURN, RETURN] */
    public final AccessibilityNodeInfo contextPasteAnchor(int x, int y) {
        AccessibilityWindowInfo window;
        Object minElem$iv;
        NodeEntry hit;
        boolean z;
        boolean z2;
        int i = x;
        int i2 = y;
        if (this.handedOver.invoke().booleanValue()) {
            return null;
        }
        Rect rectImeBounds = imeBounds();
        if ((rectImeBounds != null && rectImeBounds.contains(i, i2)) || (window = (AccessibilityWindowInfo) CollectionsKt.firstOrNull((List) ScreenReader.INSTANCE.contentWindows(windows()))) == null) {
            return null;
        }
        if (!(window.getType() == 1)) {
            window = null;
        }
        if (window == null) {
            return null;
        }
        Iterable $this$mapNotNull$iv = ScreenReader.INSTANCE.read(CollectionsKt.listOf(window), getScreenWidth(), getScreenHeight()).getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            NodeEntry entry = (NodeEntry) element$iv$iv$iv;
            Rect p0 = new Rect();
            entry.getNode().getBoundsInScreen(p0);
            Pair pair = p0.contains(i, i2) ? TuplesKt.to(entry, Long.valueOf(((long) p0.width()) * ((long) p0.height()))) : null;
            if (pair != null) {
                destination$iv$iv.add(pair);
            }
            i = x;
            i2 = y;
            window = window;
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Pair it = (Pair) minElem$iv;
                long minValue$iv = ((Number) it.getSecond()).longValue();
                do {
                    Object e$iv = iterator$iv.next();
                    Pair it2 = (Pair) e$iv;
                    long v$iv = ((Number) it2.getSecond()).longValue();
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        Pair pair2 = (Pair) minElem$iv;
        if (pair2 == null || (hit = (NodeEntry) pair2.getFirst()) == null) {
            return null;
        }
        AccessibilityNodeInfo it3 = hit.getNode();
        if (it3.isEnabled() && !it3.isPassword() && !it3.isLongClickable() && !hit.getLocator().getInList()) {
            z = false;
            if (!StringsKt.endsWith$default(hit.getElement().getRole(), "Button", false, 2, (Object) null)) {
                z2 = true;
            }
            if (z2) {
                return it3;
            }
            return null;
        }
        z = false;
        z2 = z;
        if (z2) {
            return it3;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0177  */
    private final Pair<Rect, List<AccessibilityWindowInfo>> contextPasteScope(AccessibilityNodeInfo anchor, FieldShape original) {
        CharSequence packageName;
        String pkg;
        boolean z;
        boolean z2;
        CharSequence packageName2;
        if (getHasDisplay() && !this.handedOver.invoke().booleanValue() && anchor.refresh() && anchor.isEnabled() && anchor.isVisibleToUser()) {
            if (!anchor.isPassword()) {
                if (anchor.getTextSelectionStart() >= 0 && anchor.getTextSelectionEnd() >= 0 && anchor.getTextSelectionStart() != anchor.getTextSelectionEnd()) {
                    return null;
                }
                FieldShape current = FieldShape.INSTANCE.of(anchor);
                Rect bounds = current.getRect();
                Rect ime = imeBounds();
                boolean sameSize = bounds.width() == original.getRect().width() && bounds.height() == original.getRect().height();
                if (!Intrinsics.areEqual(current.getCls(), original.getCls()) || !Intrinsics.areEqual(current.getRid(), original.getRid())) {
                    return null;
                }
                if (!Intrinsics.areEqual(bounds, original.getRect()) && !anchor.isFocused() && (ime == null || !sameSize)) {
                    return null;
                }
                if (!(ime != null && ime.contains(bounds.centerX(), bounds.centerY())) && new Rect(0, 0, getScreenWidth(), getScreenHeight()).contains(bounds) && (packageName = anchor.getPackageName()) != null && (pkg = packageName.toString()) != null) {
                    List<AccessibilityWindowInfo> listContentWindows = ScreenReader.INSTANCE.contentWindows(windows());
                    int index$iv = 0;
                    Iterator<AccessibilityWindowInfo> it = listContentWindows.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object item$iv = it.next();
                            if (((AccessibilityWindowInfo) item$iv).getId() == anchor.getWindowId()) {
                                break;
                            }
                            index$iv++;
                        } else {
                            index$iv = -1;
                            break;
                        }
                    }
                    int index = index$iv;
                    if (index < 0) {
                        return null;
                    }
                    Iterable scoped = CollectionsKt.take(listContentWindows, index + 1);
                    Iterable $this$any$iv = scoped;
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        z = false;
                    } else {
                        for (Object element$iv : $this$any$iv) {
                            AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) element$iv;
                            if (it2.getType() != 1) {
                                z2 = true;
                            } else {
                                AccessibilityNodeInfo root = it2.getRoot();
                                if (Intrinsics.areEqual((root == null || (packageName2 = root.getPackageName()) == null) ? null : packageName2.toString(), pkg)) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                            }
                            if (z2) {
                                z = true;
                            }
                        }
                        z = false;
                    }
                    if (z) {
                        return null;
                    }
                    return TuplesKt.to(bounds, scoped);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object pasteFromContextMenu(final AccessibilityNodeInfo anchor, String text, Continuation<? super ActionResult> continuation) {
        if (!anchor.refresh()) {
            return null;
        }
        final FieldShape original = FieldShape.INSTANCE.of(anchor);
        if (contextPasteScope(anchor, original) == null) {
            return null;
        }
        String string = Resources.getSystem().getString(R.string.paste);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final ContextEditMenu menu = new ContextEditMenu(string);
        final CoroutineContext context = continuation.get$context();
        Integer pasted = withClipboardText(text, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AndroidScreen.pasteFromContextMenu$lambda$47(context, this, anchor, original, menu));
            }
        });
        if (pasted == null) {
            return new ActionResult.Failed(PASTE_UNAVAILABLE, HINT_PASTE_BLOCKED);
        }
        if (pasted.intValue() == 0) {
            return null;
        }
        if (pasted.intValue() == 1) {
            Object objOk$default = ok$default(this, null, null, Verification.UNKNOWN, "Used the editor's Paste menu.", false, null, null, continuation, 115, null);
            return objOk$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOk$default : (ActionResult) objOk$default;
        }
        Object objOk$default2 = ok$default(this, null, null, Verification.UNKNOWN, "The Paste menu click did not confirm delivery. Check the field before retrying.", false, null, null, continuation, 115, null);
        return objOk$default2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOk$default2 : (ActionResult) objOk$default2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean pasteFromContextMenu$isPaste(ContextEditMenu menu, AccessibilityNodeInfo node) {
        String string;
        String label = ScreenReader.INSTANCE.ownLabel(node);
        String viewIdResourceName = node.getViewIdResourceName();
        CharSequence className = node.getClassName();
        String strSubstringAfterLast$default = null;
        if (className != null && (string = className.toString()) != null) {
            strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string, '.', (String) null, 2, (Object) null);
        }
        return menu.isPaste(viewIdResourceName, strSubstringAfterLast$default, label);
    }

    private static final List<NodeEntry> pasteFromContextMenu$controls(AndroidScreen this$0, List<AccessibilityWindowInfo> list) {
        Iterable $this$filter$iv = ScreenReader.INSTANCE.read(list, this$0.getScreenWidth(), this$0.getScreenHeight()).getEntries();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            NodeEntry it = (NodeEntry) element$iv$iv;
            if (it.getNode().isClickable() && it.getNode().isEnabled()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x006b  */
    private static final List<AccessibilityNodeInfo> pasteFromContextMenu$near(AndroidScreen this$0, Rect bounds, List<NodeEntry> list) {
        int margin;
        int margin2;
        int margin3 = Math.min(this$0.getScreenWidth(), this$0.getScreenHeight()) / 5;
        Rect vicinity = new Rect(bounds);
        vicinity.inset(-margin3, -margin3);
        Rect ime = this$0.imeBounds();
        List<NodeEntry> $this$filter$iv = list;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            NodeEntry entry = (NodeEntry) element$iv$iv;
            int x = entry.getElement().getCenterX();
            int y = entry.getElement().getCenterY();
            boolean z = false;
            if (vicinity.contains(x, y)) {
                if (ime != null) {
                    margin = margin3;
                    margin2 = ime.contains(x, y) ? 1 : 0;
                    if (margin2 == 0) {
                        z = true;
                    }
                } else {
                    margin = margin3;
                }
                if (margin2 == 0) {
                    z = true;
                }
            } else {
                margin = margin3;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            margin3 = margin;
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            NodeEntry it = (NodeEntry) item$iv$iv;
            destination$iv$iv2.add(it.getNode());
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:115:0x0241 A[LOOP:3: B:60:0x0156->B:115:0x0241, LOOP_END] */
    public static final int pasteFromContextMenu$lambda$47(CoroutineContext $context, AndroidScreen this$0, AccessibilityNodeInfo $anchor, FieldShape $original, ContextEditMenu $menu) throws InterruptedException {
        boolean z;
        List<AccessibilityWindowInfo> list;
        GesturePacing.Point point;
        List<NodeEntry> list2;
        boolean z2;
        AccessibilityNodeInfo paste;
        boolean z3;
        int i;
        JobKt.ensureActive($context);
        Pair<Rect, List<AccessibilityWindowInfo>> pairContextPasteScope = this$0.contextPasteScope($anchor, $original);
        int i2 = 0;
        if (pairContextPasteScope == null) {
            return 0;
        }
        Rect startBounds = pairContextPasteScope.component1();
        List<AccessibilityWindowInfo> listComponent2 = pairContextPasteScope.component2();
        List<NodeEntry> listPasteFromContextMenu$controls = pasteFromContextMenu$controls(this$0, listComponent2);
        Iterable $this$any$iv = pasteFromContextMenu$near(this$0, startBounds, listPasteFromContextMenu$controls);
        int i3 = 1;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    AccessibilityNodeInfo p0 = (AccessibilityNodeInfo) element$iv;
                    if (pasteFromContextMenu$isPaste($menu, p0)) {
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
            return 0;
        }
        List<NodeEntry> $this$map$iv = listPasteFromContextMenu$controls;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            NodeEntry it2 = (NodeEntry) item$iv$iv;
            destination$iv$iv.add(it2.getNode());
        }
        Set existing = CollectionsKt.toSet((List) destination$iv$iv);
        long hold = Math.max(800L, ((long) ViewConfiguration.getLongPressTimeout()) + 200);
        int attempt = 0;
        while (attempt < 2) {
            JobKt.ensureActive($context);
            Pair<Rect, List<AccessibilityWindowInfo>> pairContextPasteScope2 = this$0.contextPasteScope($anchor, $original);
            if (pairContextPasteScope2 == null) {
                return i2;
            }
            Rect bounds = pairContextPasteScope2.component1();
            List<AccessibilityWindowInfo> listComponent3 = pairContextPasteScope2.component2();
            if (attempt > 0) {
                if ($anchor.isFocused()) {
                    AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) CollectionsKt.singleOrNull((List) listComponent3);
                    if (((accessibilityWindowInfo == null || accessibilityWindowInfo.isFocused() != i3) ? i2 : i3) != 0) {
                        Iterable $this$any$iv2 = pasteFromContextMenu$controls(this$0, listComponent3);
                        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                            Iterator it3 = $this$any$iv2.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    Object element$iv2 = it3.next();
                                    NodeEntry it4 = (NodeEntry) element$iv2;
                                    if (!existing.contains(it4.getNode())) {
                                        i = 1;
                                        break;
                                    }
                                } else {
                                    i = i2;
                                    break;
                                }
                            }
                        } else {
                            i = i2;
                        }
                        if (i != 0) {
                        }
                    }
                }
                return i2;
            }
            Rect startBounds2 = startBounds;
            GesturePacing.Point point2 = new GesturePacing.Point(bounds.centerX(), bounds.centerY(), 0L);
            if (!this$0.injectStroke(CollectionsKt.listOf((Object[]) new GesturePacing.Point[]{point2, GesturePacing.Point.copy$default(point2, 0.0d, 0.0d, hold, 3, null)}))) {
                return 0;
            }
            long deadline = SystemClock.uptimeMillis() + 3000;
            AccessibilityNodeInfo previous = null;
            boolean sawNewControl = false;
            while (true) {
                JobKt.ensureActive($context);
                Pair<Rect, List<AccessibilityWindowInfo>> pairContextPasteScope3 = this$0.contextPasteScope($anchor, $original);
                if (pairContextPasteScope3 == null) {
                    return 0;
                }
                Rect currentBounds = pairContextPasteScope3.component1();
                list = listComponent2;
                List<NodeEntry> listPasteFromContextMenu$controls2 = pasteFromContextMenu$controls(this$0, pairContextPasteScope3.component2());
                if (sawNewControl) {
                    point = point2;
                    list2 = listPasteFromContextMenu$controls;
                } else {
                    point = point2;
                    List<NodeEntry> $this$any$iv3 = listPasteFromContextMenu$controls2;
                    list2 = listPasteFromContextMenu$controls;
                    if (($this$any$iv3 instanceof Collection) && $this$any$iv3.isEmpty()) {
                        z3 = false;
                    } else {
                        Iterator it5 = $this$any$iv3.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z3 = false;
                                break;
                            }
                            Object element$iv3 = it5.next();
                            NodeEntry it6 = (NodeEntry) element$iv3;
                            Iterable $this$any$iv4 = $this$any$iv3;
                            if (!existing.contains(it6.getNode())) {
                                z3 = true;
                                break;
                            }
                            $this$any$iv3 = $this$any$iv4;
                        }
                    }
                    if (!z3) {
                        z2 = false;
                    }
                    sawNewControl = z2;
                    paste = (AccessibilityNodeInfo) $menu.freshPaste(existing, pasteFromContextMenu$near(this$0, currentBounds, listPasteFromContextMenu$controls2), new AndroidScreen$pasteFromContextMenu$pasted$1$paste$1($menu));
                    if (paste == null && Intrinsics.areEqual(paste, previous)) {
                        if (!paste.refresh() || !paste.isVisibleToUser() || !paste.isEnabled() || !paste.isClickable() || !pasteFromContextMenu$isPaste($menu, paste) || this$0.handedOver.invoke().booleanValue()) {
                            return 0;
                        }
                        JobKt.ensureActive($context);
                        if (!paste.performAction(16)) {
                            return 2;
                        }
                        Thread.sleep(1500L);
                        return 1;
                    }
                    previous = paste;
                    Thread.sleep(100L);
                    if (SystemClock.uptimeMillis() >= deadline) {
                        break;
                    }
                    listComponent2 = list;
                    point2 = point;
                    listPasteFromContextMenu$controls = list2;
                }
                z2 = true;
                sawNewControl = z2;
                paste = (AccessibilityNodeInfo) $menu.freshPaste(existing, pasteFromContextMenu$near(this$0, currentBounds, listPasteFromContextMenu$controls2), new AndroidScreen$pasteFromContextMenu$pasted$1$paste$1($menu));
                if (paste == null) {
                }
                previous = paste;
                Thread.sleep(100L);
                if (SystemClock.uptimeMillis() >= deadline) {
                    break;
                }
                listComponent2 = list;
                point2 = point;
                listPasteFromContextMenu$controls = list2;
            }
            if (sawNewControl) {
                return 0;
            }
            attempt++;
            listComponent2 = list;
            i3 = 1;
            listPasteFromContextMenu$controls = list2;
            startBounds = startBounds2;
            i2 = 0;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object clearUnseen(boolean atPoint, Continuation<? super ActionResult> continuation) {
        C08401 c08401;
        int i;
        Object objVerified$default;
        boolean atPoint2;
        UnseenField unseenField;
        if (continuation instanceof C08401) {
            c08401 = (C08401) continuation;
            if ((c08401.label & Integer.MIN_VALUE) != 0) {
                c08401.label -= Integer.MIN_VALUE;
            } else {
                c08401 = new C08401(continuation);
            }
        } else {
            c08401 = new C08401(continuation);
        }
        Object $result = c08401.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08401.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                i = imeBox() != null ? 1 : 0;
                switch (ctrlKey(29)) {
                    case 0:
                        return new ActionResult.Failed(INPUT_NOT_SENT, "The select-all key-down was not delivered; delete was not sent.");
                    case 1:
                    default:
                        if (!this.shell.injectKey(getDisplayId(), 67)) {
                            Verification verification = Verification.UNKNOWN;
                            c08401.label = 2;
                            Object objOk$default = ok$default(this, null, null, verification, "Delete did not confirm delivery. Check the field before trying to clear it again.", false, null, null, c08401, 115, null);
                            return objOk$default == coroutine_suspended ? coroutine_suspended : objOk$default;
                        }
                        UnseenField unseenField2 = UnseenField.INSTANCE;
                        C08412 c08412 = new C08412(null);
                        c08401.L$0 = unseenField2;
                        c08401.Z$0 = atPoint;
                        c08401.I$0 = i;
                        c08401.label = 3;
                        objVerified$default = verified$default(this, null, c08412, c08401, 1, null);
                        if (objVerified$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        atPoint2 = atPoint;
                        unseenField = unseenField2;
                        break;
                        break;
                    case 2:
                        Verification verification2 = Verification.UNKNOWN;
                        c08401.label = 1;
                        Object objOk$default2 = ok$default(this, null, null, verification2, "Select-all may have been partially delivered; delete was not sent. Check the field before retrying.", false, null, null, c08401, 115, null);
                        return objOk$default2 == coroutine_suspended ? coroutine_suspended : objOk$default2;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            case 3:
                int i2 = c08401.I$0;
                atPoint2 = c08401.Z$0;
                unseenField = (UnseenField) c08401.L$0;
                ResultKt.throwOnFailure($result);
                i = i2;
                objVerified$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return unseenField.cleared((ActionResult) objVerified$default, i != 0, atPoint2);
    }

    static /* synthetic */ Object clearUnseen$default(AndroidScreen androidScreen, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return androidScreen.clearUnseen(z, continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$clearUnseen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$clearUnseen$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08412 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        int label;

        C08412(Continuation<? super C08412> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C08412(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C08412) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(true);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final int ctrlKey(int keyCode) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$ctrlKey_u24lambda_u2448 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf($this$ctrlKey_u24lambda_u2448.shell.injectCtrlKey($this$ctrlKey_u24lambda_u2448.getDisplayId(), keyCode)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = 2;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    public final boolean keyboardUp() {
        return getHasDisplay() && imeBox() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Integer> imeBox() {
        Rect r = imeBounds();
        if (r == null) {
            return null;
        }
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ScreenPortKt.normalize(r.left, getScreenWidth())), Integer.valueOf(ScreenPortKt.normalize(r.top, getScreenHeight())), Integer.valueOf(ScreenPortKt.normalize(r.right, getScreenWidth())), Integer.valueOf(ScreenPortKt.normalize(r.bottom, getScreenHeight()))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect imeBounds() {
        Object element$iv;
        AccessibilityWindowInfo it;
        Iterable $this$firstOrNull$iv = windows();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (AccessibilityWindowInfo) element$iv;
        } while (!(it.getType() == 2));
        AccessibilityWindowInfo w = (AccessibilityWindowInfo) element$iv;
        if (w == null) {
            return null;
        }
        Rect p0 = new Rect();
        w.getBoundsInScreen(p0);
        if (p0.isEmpty()) {
            return null;
        }
        return p0;
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object openApp(String packageName, boolean cold, Continuation<? super ActionResult> continuation) {
        return open(packageName, null, cold, continuation);
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object openAppCopy(String packageName, int userId, boolean cold, Continuation<? super ActionResult> continuation) {
        Integer numBoxInt = Boxing.boxInt(userId);
        int it = numBoxInt.intValue();
        if (!(it != Companion.getMyUser())) {
            numBoxInt = null;
        }
        return open(packageName, numBoxInt, cold, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    @Override // com.mibot.core.uistate.ScreenPort
    public Object awaitAppFree(String packageName, Integer userId, long timeoutMs, Continuation<? super AppWait> continuation) {
        Integer user;
        if (!this.checkOtherTasks) {
            return AppWait.Unsupported;
        }
        if (userId != null) {
            int it = userId.intValue();
            if (it != Companion.getMyUser()) {
                user = userId;
            } else {
                user = null;
            }
        } else {
            user = null;
        }
        return this.awaitApp.invoke(packageName, user, Boxing.boxLong(timeoutMs), new C08292(packageName, user, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitAppFree$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$awaitAppFree$2", f = "AndroidScreen.kt", i = {}, l = {968}, m = "invokeSuspend", n = {}, s = {})
    static final class C08292 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ Integer $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08292(String str, Integer num, Continuation<? super C08292> continuation) {
            super(1, continuation);
            this.$packageName = str;
            this.$user = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return AndroidScreen.this.new C08292(this.$packageName, this.$user, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((C08292) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitAppFree$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$awaitAppFree$2$1", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $packageName;
            final /* synthetic */ Integer $user;
            int label;
            final /* synthetic */ AndroidScreen this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AndroidScreen androidScreen, String str, Integer num, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = androidScreen;
                this.$packageName = str;
                this.$user = num;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$packageName, this.$user, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(!this.this$0.onOtherDisplay(this.$packageName, this.$user) && ((Boolean) this.this$0.appFree.invoke(this.$packageName, this.$user)).booleanValue());
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(AndroidScreen.this, this.$packageName, this.$user, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objWithContext;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean onOtherDisplay(String packageName, Integer user) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$onOtherDisplay_u24lambda_u2454 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(user == null ? $this$onOtherDisplay_u24lambda_u2454.shell.displayOfPackage(packageName) : $this$onOtherDisplay_u24lambda_u2454.shell.displayOfPackageInUser(packageName, user.intValue())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        int other = ((Number) objM13175constructorimpl).intValue();
        if (other < 0) {
            return false;
        }
        AgentDisplay current = this.display.getCurrent();
        return !(current != null && other == current.getDisplayId());
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$open$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$open$2", f = "AndroidScreen.kt", i = {0, 1, 1, 1, 1}, l = {987, 999, PointerIconCompat.TYPE_ALL_SCROLL}, m = "invokeSuspend", n = {"before", "before", "id", "startedAt", "retryUntil"}, s = {"L$0", "L$0", "I$0", "J$0", "J$1"})
    static final class C08612 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ boolean $cold;
        final /* synthetic */ String $packageName;
        final /* synthetic */ Integer $user;
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08612(String str, Integer num, boolean z, Continuation<? super C08612> continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$user = num;
            this.$cold = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08612(this.$packageName, this.$user, this.$cold, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08612) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:39:0x00ff  */
        /* JADX WARN: Code duplicated, block: B:47:0x012d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:50:0x013f  */
        /* JADX WARN: Code duplicated, block: B:52:0x0147  */
        /* JADX WARN: Code duplicated, block: B:54:0x014f  */
        /* JADX WARN: Code duplicated, block: B:56:0x0158  */
        /* JADX WARN: Code duplicated, block: B:58:0x0160  */
        /* JADX WARN: Code duplicated, block: B:60:0x0168  */
        /* JADX WARN: Code duplicated, block: B:62:0x016d  */
        /* JADX WARN: Code duplicated, block: B:68:0x017c  */
        /* JADX WARN: Code duplicated, block: B:71:0x0183  */
        /* JADX WARN: Code duplicated, block: B:72:0x0188  */
        /* JADX WARN: Code duplicated, block: B:75:0x018e  */
        /* JADX WARN: Code duplicated, block: B:76:0x0191  */
        /* JADX WARN: Code duplicated, block: B:79:0x01ac A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:80:0x01ad  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x011a -> B:44:0x011d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            String it;
            Object $result2;
            Object $result3;
            String before;
            int id;
            long startedAt;
            int code;
            long retryUntil;
            String before2;
            C08612 c08612;
            boolean needsNewFrame;
            String str;
            long j;
            Object objAwaitOpened$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (AndroidScreen.this.checkOtherTasks) {
                        if (AndroidScreen.this.onOtherDisplay(this.$packageName, this.$user)) {
                            return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                        }
                        if (!((Boolean) (this.$user == null ? AndroidScreen.this.reserve.invoke(this.$packageName) : AndroidScreen.this.reserveCopy.invoke(this.$packageName, this.$user))).booleanValue()) {
                            return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                        }
                    }
                    if (AndroidScreen.this.getHasDisplay()) {
                        it = AndroidScreen.this.topWindowPackage();
                        if (!(!Intrinsics.areEqual(it, AndroidScreen.this.chooserPackage))) {
                            it = null;
                        }
                    } else {
                        it = null;
                    }
                    this.L$0 = it;
                    this.label = 1;
                    Object obj = AndroidScreen.this.display.get(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str2 = it;
                    $result2 = $result;
                    $result3 = obj;
                    before = str2;
                    id = ((AgentDisplay) $result3).getDisplayId();
                    startedAt = System.nanoTime();
                    AndroidScreen.this.beforeOpen.invoke(this.$packageName, this.$user);
                    code = invokeSuspend$launch(this.$user, AndroidScreen.this, id, this.$packageName, this.$cold);
                    retryUntil = SystemClock.uptimeMillis() + 3000;
                    before2 = before;
                    c08612 = this;
                    if (code == 1 || SystemClock.uptimeMillis() >= retryUntil) {
                        if (code != 0 && code != 4) {
                            AndroidScreen.this.notOpened.invoke(c08612.$packageName, c08612.$user);
                        }
                        switch (code) {
                            case 0:
                            case 4:
                                if (c08612.$cold && c08612.$user == null && Intrinsics.areEqual(before2, c08612.$packageName)) {
                                    needsNewFrame = false;
                                } else {
                                    needsNewFrame = true;
                                }
                                AndroidScreen androidScreen = AndroidScreen.this;
                                String str3 = c08612.$packageName;
                                if (code == 4) {
                                    str = AndroidScreen.HINT_COLD_IGNORED;
                                } else {
                                    str = null;
                                }
                                Integer num = c08612.$user;
                                if (needsNewFrame) {
                                    j = startedAt;
                                } else {
                                    j = 0;
                                }
                                c08612.L$0 = null;
                                c08612.label = 3;
                                objAwaitOpened$default = AndroidScreen.awaitOpened$default(androidScreen, str3, before2, str, false, num, j, c08612, 8, null);
                                if (objAwaitOpened$default == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return objAwaitOpened$default;
                            case 1:
                                return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                            case 2:
                                return new ActionResult.Failed("app_not_found", null, 2, null);
                            case 3:
                            case 5:
                            case 6:
                            default:
                                return new ActionResult.Failed("launch_failed", null, 2, null);
                            case 7:
                                return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                            case 8:
                                return new ActionResult.Failed("copy_not_found", null, 2, null);
                        }
                    }
                    c08612.L$0 = before2;
                    c08612.I$0 = id;
                    c08612.J$0 = startedAt;
                    c08612.J$1 = retryUntil;
                    c08612.label = 2;
                    if (DelayKt.delay(500L, c08612) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    code = invokeSuspend$launch(c08612.$user, AndroidScreen.this, id, c08612.$packageName, c08612.$cold);
                    if (code == 1) {
                    }
                    if (code != 0) {
                        AndroidScreen.this.notOpened.invoke(c08612.$packageName, c08612.$user);
                    }
                    switch (code) {
                        case 0:
                        case 4:
                            if (c08612.$cold) {
                                needsNewFrame = true;
                            } else {
                                needsNewFrame = true;
                            }
                            AndroidScreen androidScreen2 = AndroidScreen.this;
                            String str4 = c08612.$packageName;
                            if (code == 4) {
                                str = AndroidScreen.HINT_COLD_IGNORED;
                            } else {
                                str = null;
                            }
                            Integer num2 = c08612.$user;
                            if (needsNewFrame) {
                                j = startedAt;
                            } else {
                                j = 0;
                            }
                            c08612.L$0 = null;
                            c08612.label = 3;
                            objAwaitOpened$default = AndroidScreen.awaitOpened$default(androidScreen2, str4, before2, str, false, num2, j, c08612, 8, null);
                            if (objAwaitOpened$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAwaitOpened$default;
                        case 1:
                            return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                        case 2:
                            return new ActionResult.Failed("app_not_found", null, 2, null);
                        case 3:
                        case 5:
                        case 6:
                        default:
                            return new ActionResult.Failed("launch_failed", null, 2, null);
                        case 7:
                            return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                        case 8:
                            return new ActionResult.Failed("copy_not_found", null, 2, null);
                    }
                case 1:
                    $result3 = $result;
                    String before3 = (String) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    before = before3;
                    $result2 = $result3;
                    id = ((AgentDisplay) $result3).getDisplayId();
                    startedAt = System.nanoTime();
                    AndroidScreen.this.beforeOpen.invoke(this.$packageName, this.$user);
                    code = invokeSuspend$launch(this.$user, AndroidScreen.this, id, this.$packageName, this.$cold);
                    retryUntil = SystemClock.uptimeMillis() + 3000;
                    before2 = before;
                    c08612 = this;
                    if (code == 1) {
                    }
                    if (code != 0) {
                        AndroidScreen.this.notOpened.invoke(c08612.$packageName, c08612.$user);
                    }
                    switch (code) {
                        case 0:
                        case 4:
                            if (c08612.$cold) {
                                needsNewFrame = true;
                            } else {
                                needsNewFrame = true;
                            }
                            AndroidScreen androidScreen3 = AndroidScreen.this;
                            String str5 = c08612.$packageName;
                            if (code == 4) {
                                str = AndroidScreen.HINT_COLD_IGNORED;
                            } else {
                                str = null;
                            }
                            Integer num3 = c08612.$user;
                            if (needsNewFrame) {
                                j = startedAt;
                            } else {
                                j = 0;
                            }
                            c08612.L$0 = null;
                            c08612.label = 3;
                            objAwaitOpened$default = AndroidScreen.awaitOpened$default(androidScreen3, str5, before2, str, false, num3, j, c08612, 8, null);
                            if (objAwaitOpened$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAwaitOpened$default;
                        case 1:
                            return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                        case 2:
                            return new ActionResult.Failed("app_not_found", null, 2, null);
                        case 3:
                        case 5:
                        case 6:
                        default:
                            return new ActionResult.Failed("launch_failed", null, 2, null);
                        case 7:
                            return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                        case 8:
                            return new ActionResult.Failed("copy_not_found", null, 2, null);
                    }
                    break;
                case 2:
                    long retryUntil2 = this.J$1;
                    startedAt = this.J$0;
                    int id2 = this.I$0;
                    String before4 = (String) this.L$0;
                    ResultKt.throwOnFailure($result);
                    before2 = before4;
                    retryUntil = retryUntil2;
                    c08612 = this;
                    $result2 = $result;
                    id = id2;
                    code = invokeSuspend$launch(c08612.$user, AndroidScreen.this, id, c08612.$packageName, c08612.$cold);
                    if (code == 1) {
                    }
                    if (code != 0) {
                        AndroidScreen.this.notOpened.invoke(c08612.$packageName, c08612.$user);
                    }
                    switch (code) {
                        case 0:
                        case 4:
                            if (c08612.$cold) {
                                needsNewFrame = true;
                            } else {
                                needsNewFrame = true;
                            }
                            AndroidScreen androidScreen4 = AndroidScreen.this;
                            String str6 = c08612.$packageName;
                            if (code == 4) {
                                str = AndroidScreen.HINT_COLD_IGNORED;
                            } else {
                                str = null;
                            }
                            Integer num4 = c08612.$user;
                            if (needsNewFrame) {
                                j = startedAt;
                            } else {
                                j = 0;
                            }
                            c08612.L$0 = null;
                            c08612.label = 3;
                            objAwaitOpened$default = AndroidScreen.awaitOpened$default(androidScreen4, str6, before2, str, false, num4, j, c08612, 8, null);
                            if (objAwaitOpened$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objAwaitOpened$default;
                        case 1:
                            return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                        case 2:
                            return new ActionResult.Failed("app_not_found", null, 2, null);
                        case 3:
                        case 5:
                        case 6:
                        default:
                            return new ActionResult.Failed("launch_failed", null, 2, null);
                        case 7:
                            return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                        case 8:
                            return new ActionResult.Failed("copy_not_found", null, 2, null);
                    }
                    break;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private static final int invokeSuspend$launch(Integer $user, AndroidScreen this$0, int id, String $packageName, boolean $cold) {
            if ($user != null) {
                return this$0.shell.startAppInUser(id, $packageName, $user.intValue(), $cold);
            }
            return $cold ? this$0.shell.restartApp(id, $packageName) : this$0.shell.startApp(id, $packageName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object open(String packageName, Integer user, boolean cold, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08612(packageName, user, cold, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$shareText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$shareText$2", f = "AndroidScreen.kt", i = {0, 0}, l = {1028, 1040}, m = "invokeSuspend", n = {"$this$withContext", "before"}, s = {"L$0", "L$1"})
    static final class C08732 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $text;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08732(String str, String str2, Continuation<? super C08732> continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$text = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08732 c08732 = AndroidScreen.this.new C08732(this.$packageName, this.$text, continuation);
            c08732.L$0 = obj;
            return c08732;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08732) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Object $result2;
            String it;
            String before;
            Object $result3;
            Object objM13175constructorimpl;
            Object objM13175constructorimpl2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $result2 = $result;
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    if (AndroidScreen.this.checkOtherTasks) {
                        AndroidScreen androidScreen = AndroidScreen.this;
                        String str = this.$packageName;
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt(androidScreen.shell.displayOfPackage(str)));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        Integer numBoxInt = Boxing.boxInt(-1);
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = numBoxInt;
                        }
                        int other = ((Number) objM13175constructorimpl).intValue();
                        if (other >= 0) {
                            AgentDisplay agentDisplay = (AgentDisplay) AndroidScreen.this.display.getCurrent();
                            if (((agentDisplay == null || other != agentDisplay.getDisplayId()) ? 0 : 1) == 0) {
                                return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                            }
                        }
                        if (!((Boolean) AndroidScreen.this.reserve.invoke(this.$packageName)).booleanValue()) {
                            return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                        }
                    }
                    if (AndroidScreen.this.getHasDisplay()) {
                        it = AndroidScreen.this.topWindowPackage();
                        if (!(Intrinsics.areEqual(it, AndroidScreen.this.chooserPackage) ? false : true)) {
                            it = null;
                        }
                    } else {
                        it = null;
                    }
                    this.L$0 = $this$withContext;
                    this.L$1 = it;
                    this.label = 1;
                    Object obj = AndroidScreen.this.display.get(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    before = it;
                    $result3 = obj;
                    break;
                    break;
                case 1:
                    $result3 = $result;
                    String before2 = (String) this.L$1;
                    ResultKt.throwOnFailure($result3);
                    before = before2;
                    $result2 = $result3;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int id = ((AgentDisplay) $result3).getDisplayId();
            long startedAt = System.nanoTime();
            AndroidScreen.this.beforeOpen.invoke(this.$packageName, null);
            AndroidScreen androidScreen2 = AndroidScreen.this;
            String str2 = this.$packageName;
            String str3 = this.$text;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(Boxing.boxInt(androidScreen2.shell.startShare(id, str2, str3)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Integer numBoxInt2 = Boxing.boxInt(3);
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = numBoxInt2;
            }
            int code = ((Number) objM13175constructorimpl2).intValue();
            if (code != 0) {
                AndroidScreen.this.notOpened.invoke(this.$packageName, null);
            }
            switch (code) {
                case 0:
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    Object $result4 = AndroidScreen.awaitOpened$default(AndroidScreen.this, this.$packageName, before, null, true, null, startedAt, this, 16, null);
                    if ($result4 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return $result4;
                case 1:
                    return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                case 5:
                    return new ActionResult.Failed("cannot_share", null, 2, null);
                case 7:
                    return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                default:
                    return new ActionResult.Failed("launch_failed", null, 2, null);
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object shareText(String packageName, String text, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08732(packageName, text, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$openOwnPage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$openOwnPage$2", f = "AndroidScreen.kt", i = {0, 0}, l = {1050, 1057}, m = "invokeSuspend", n = {"$this$withContext", "before"}, s = {"L$0", "L$1"})
    static final class C08632 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ Intent $intent;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08632(Intent intent, Continuation<? super C08632> continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08632 c08632 = AndroidScreen.this.new C08632(this.$intent, continuation);
            c08632.L$0 = obj;
            return c08632;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08632) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0051  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            String it;
            String before;
            Object objM13175constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    if (AndroidScreen.this.getHasDisplay()) {
                        it = AndroidScreen.this.topWindowPackage();
                        if (!(!Intrinsics.areEqual(it, AndroidScreen.this.chooserPackage))) {
                            it = null;
                        }
                    } else {
                        it = null;
                    }
                    this.L$0 = $this$withContext;
                    this.L$1 = it;
                    this.label = 1;
                    Object obj = AndroidScreen.this.display.get(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    before = it;
                    $result = obj;
                    break;
                    break;
                case 1:
                    String before2 = (String) this.L$1;
                    ResultKt.throwOnFailure($result);
                    before = before2;
                    break;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int id = ((AgentDisplay) $result).getDisplayId();
            long startedAt = System.nanoTime();
            AndroidScreen androidScreen = AndroidScreen.this;
            Intent intent = this.$intent;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt(androidScreen.shell.startSystemAction(id, intent, null)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Integer numBoxInt = Boxing.boxInt(3);
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = numBoxInt;
            }
            switch (((Number) objM13175constructorimpl).intValue()) {
                case 0:
                    AndroidScreen androidScreen2 = AndroidScreen.this;
                    String packageName = AndroidScreen.this.a11y.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    long j = !Intrinsics.areEqual(before, AndroidScreen.this.a11y.getPackageName()) ? startedAt : 0L;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    Object $result2 = AndroidScreen.awaitOpened$default(androidScreen2, packageName, before, null, false, null, j, this, 24, null);
                    if ($result2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return $result2;
                case 6:
                    return new ActionResult.Failed("own_page_not_allowed", null, 2, null);
                default:
                    return new ActionResult.Failed("launch_failed", null, 2, null);
            }
        }
    }

    public final Object openOwnPage(Intent intent, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08632(intent, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0133  */
    /* JADX WARN: Code duplicated, block: B:29:0x013b  */
    /* JADX WARN: Code duplicated, block: B:30:0x013d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0144  */
    /* JADX WARN: Code duplicated, block: B:37:0x016b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x016c -> B:39:0x0171). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitOpened(java.lang.String r29, java.lang.String r30, java.lang.String r31, boolean r32, java.lang.Integer r33, long r34, kotlin.coroutines.Continuation<? super com.mibot.core.uistate.ActionResult> r36) {
        /*
            Method dump skipped, instruction units count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.awaitOpened(java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.Integer, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object awaitOpened$default(AndroidScreen androidScreen, String str, String str2, String str3, boolean z, Integer num, long j, Continuation continuation, int i, Object obj) {
        return androidScreen.awaitOpened(str, str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : num, (i & 32) != 0 ? 0L : j, continuation);
    }

    private static final void awaitOpened$clearGuardIfUnchanged(AndroidScreen this$0, String $before, long beforeTree) {
        String now = this$0.foregroundTaskPackage();
        if (now == null) {
            now = ScreenReader.INSTANCE.topPackage(this$0.windows());
        }
        if (!Intrinsics.areEqual(now, $before) || this$0.treeHash() != beforeTree) {
            return;
        }
        this$0.frameGuardSince = null;
    }

    private static final boolean awaitOpened$launched(AndroidScreen this$0, String $packageName, Integer $user) {
        Object objM13175constructorimpl;
        String it = this$0.foregroundTaskPackage();
        if (!(it != null ? Intrinsics.areEqual(it, $packageName) : Intrinsics.areEqual(ScreenReader.INSTANCE.topPackage(this$0.windows()), $packageName))) {
            return false;
        }
        if ($user != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(this$0.shell.topTaskId(this$0.getDisplayId())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = -1;
            }
            int it2 = this$0.userOf(((Number) objM13175constructorimpl).intValue());
            if (((it2 < 0 || it2 == $user.intValue()) ? 1 : 0) == 0) {
                return false;
            }
        }
        return true;
    }

    private static final String awaitOpened$picker(boolean $sharing, AndroidScreen this$0, String $packageName, String $before) {
        if ($sharing) {
            return this$0.systemPickerOf($packageName, $before);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x01be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0388 -> B:105:0x0397). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x031c -> B:89:0x032c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:41:0x01de
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final java.lang.Object resolveCopyChooser(java.lang.String r27, int r28, java.lang.String r29, java.lang.String r30, kotlin.coroutines.Continuation<? super com.mibot.core.uistate.ActionResult> r31) {
        /*
            Method dump skipped, instruction units count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.resolveCopyChooser(java.lang.String, int, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final int resolveCopyChooser$topTask(AndroidScreen this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(this$0.shell.topTaskId(this$0.getDisplayId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object resolveCopyChooser$opened(AndroidScreen this$0, String $packageName, int $user, String $hint, Continuation<? super ActionResult> continuation) {
        if (!Intrinsics.areEqual(this$0.foregroundTaskPackage(), $packageName)) {
            return null;
        }
        int task = resolveCopyChooser$topTask(this$0);
        if (this$0.userOf(task) != $user) {
            return null;
        }
        this$0._target.setValue(new TargetApp($packageName, task, $user));
        return ok$default(this$0, null, null, null, $hint, false, null, null, continuation, 119, null);
    }

    private final ActionResult.Failed copyNotOpened(int user, Integer shown) {
        String what;
        if (shown == null || shown.intValue() < 0) {
            what = "Nothing from the app came to the front.";
        } else {
            what = shown.intValue() == Companion.getMyUser() ? "The main app opened instead (user " + shown + ")." : "The copy in user " + shown + " opened instead.";
        }
        return new ActionResult.Failed(COPY_NOT_OPENED, what + " Requested: the copy in user " + user + ".");
    }

    private final List<Pair<Integer, Integer>> chooserTargets(String packageName, String before) throws IOException {
        Object element$iv;
        CharSequence packageName2;
        String pkg;
        String label;
        AccessibilityWindowInfo it;
        Iterable $this$firstOrNull$iv = ScreenReader.INSTANCE.contentWindows(windows());
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (AccessibilityWindowInfo) element$iv;
        } while (!(it.getRoot() != null));
        AccessibilityWindowInfo accessibilityWindowInfo = (AccessibilityWindowInfo) element$iv;
        if (accessibilityWindowInfo == null) {
            return null;
        }
        AccessibilityWindowInfo w = accessibilityWindowInfo;
        AccessibilityNodeInfo root = w.getRoot();
        if (root == null || (packageName2 = root.getPackageName()) == null || (pkg = packageName2.toString()) == null) {
            return null;
        }
        if (!Intrinsics.areEqual(pkg, packageName) && !Intrinsics.areEqual(pkg, before)) {
            if (!isSystemPackage(pkg) || (label = appLabel(packageName)) == null) {
                return null;
            }
            List<NodeEntry> entries = ScreenReader.INSTANCE.read(CollectionsKt.listOf(w), getScreenWidth(), getScreenHeight()).getEntries();
            LaunchChooser launchChooser = LaunchChooser.INSTANCE;
            List<NodeEntry> $this$map$iv = entries;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                NodeEntry it3 = (NodeEntry) item$iv$iv;
                destination$iv$iv.add(it3.getElement());
            }
            Iterable iterableOptionIndices = launchChooser.optionIndices(label, (List) destination$iv$iv);
            if (iterableOptionIndices == null) {
                return null;
            }
            Iterable $this$map$iv2 = iterableOptionIndices;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                int i = ((Number) item$iv$iv2).intValue();
                Rect p0 = new Rect();
                entries.get(i).getNode().getBoundsInScreen(p0);
                destination$iv$iv2.add(TuplesKt.to(Integer.valueOf(p0.centerX()), Integer.valueOf(p0.centerY())));
                w = w;
                pkg = pkg;
            }
            return (List) destination$iv$iv2;
        }
        return null;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$openLink$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/ActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$openLink$2", f = "AndroidScreen.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3}, l = {1198, 1224, 1225, 1228, 1239}, m = "invokeSuspend", n = {"pinned", "expected", "before", "beforeTree", "startedAt", "deadline", "expected", "before", "beforeTree", "startedAt", "expected", "top"}, s = {"L$0", "L$0", "L$1", "J$0", "J$1", "J$2", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1"})
    static final class C08622 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ActionResult>, Object> {
        final /* synthetic */ String $action;
        final /* synthetic */ String $packageName;
        final /* synthetic */ String $uri;
        long J$0;
        long J$1;
        long J$2;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ AndroidScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08622(String str, AndroidScreen androidScreen, String str2, String str3, Continuation<? super C08622> continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.this$0 = androidScreen;
            this.$action = str2;
            this.$uri = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08622(this.$packageName, this.this$0, this.$action, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ActionResult> continuation) {
            return ((C08622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:103:0x0266  */
        /* JADX WARN: Code duplicated, block: B:106:0x0275  */
        /* JADX WARN: Code duplicated, block: B:109:0x029b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:110:0x029c  */
        /* JADX WARN: Code duplicated, block: B:20:0x009e  */
        /* JADX WARN: Code duplicated, block: B:22:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:23:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:26:0x00af  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:40:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:47:0x012a  */
        /* JADX WARN: Code duplicated, block: B:49:0x0134  */
        /* JADX WARN: Code duplicated, block: B:51:0x013d  */
        /* JADX WARN: Code duplicated, block: B:53:0x0146  */
        /* JADX WARN: Code duplicated, block: B:55:0x014f  */
        /* JADX WARN: Code duplicated, block: B:57:0x0158  */
        /* JADX WARN: Code duplicated, block: B:60:0x017a  */
        /* JADX WARN: Code duplicated, block: B:69:0x01bb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:70:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:73:0x01cf  */
        /* JADX WARN: Code duplicated, block: B:77:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:79:0x01df  */
        /* JADX WARN: Code duplicated, block: B:81:0x01f1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:82:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:84:0x01f7  */
        /* JADX WARN: Code duplicated, block: B:86:0x01ff  */
        /* JADX WARN: Code duplicated, block: B:88:0x0205  */
        /* JADX WARN: Code duplicated, block: B:89:0x020c  */
        /* JADX WARN: Code duplicated, block: B:91:0x0216  */
        /* JADX WARN: Code duplicated, block: B:92:0x0219  */
        /* JADX WARN: Code duplicated, block: B:94:0x021d  */
        /* JADX WARN: Code duplicated, block: B:95:0x021f  */
        /* JADX WARN: Code duplicated, block: B:97:0x0222  */
        /* JADX WARN: Code duplicated, block: B:99:0x022a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x019d -> B:66:0x019f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Object $result2;
            Object $result3;
            String pinned;
            String expected;
            String before;
            long beforeTree;
            long startedAt;
            String early;
            int id;
            C08622 c08622;
            String before2;
            Object $result4;
            long deadline;
            String expected2;
            long beforeTree2;
            boolean z;
            long startedAt2;
            String top;
            boolean changed;
            String expected3;
            String top2;
            String opened;
            String strHintLinkElsewhere;
            Object objOk$default;
            AndroidScreen androidScreen;
            String it;
            boolean zAreEqual;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    String pinned2 = this.$packageName;
                    if (pinned2 == null) {
                        pinned2 = this.this$0.allowedLinkHandler(this.$action, this.$uri);
                    }
                    this.L$0 = pinned2;
                    this.label = 1;
                    Object obj = this.this$0.display.get(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String str = pinned2;
                    $result2 = $result;
                    $result3 = obj;
                    pinned = str;
                    int id2 = ((AgentDisplay) $result3).getDisplayId();
                    if (pinned == null) {
                        expected = this.this$0.getSettingsPackage();
                        if (this.$action != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            expected = null;
                        }
                    } else {
                        expected = pinned;
                    }
                    if (!this.this$0.checkOtherTasks && expected != null && !((Boolean) this.this$0.reserve.invoke(expected)).booleanValue()) {
                        return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                    }
                    before = ScreenReader.INSTANCE.topPackage(this.this$0.windows());
                    beforeTree = this.this$0.treeHash();
                    startedAt = System.nanoTime();
                    if (expected == null) {
                        early = this.this$0.linkHandler(this.$action, this.$uri);
                    } else {
                        early = expected;
                    }
                    if (early != null) {
                        this.this$0.beforeOpen.invoke(early, null);
                    }
                    id = this.this$0.shell.startView(id2, this.$action, this.$uri, pinned);
                    if (id != 0 && early != null) {
                        this.this$0.notOpened.invoke(early, null);
                    }
                    switch (id) {
                        case 0:
                            this.this$0.frameGuardSince = Boxing.boxLong(startedAt);
                            c08622 = this;
                            before2 = before;
                            $result4 = $result2;
                            deadline = SystemClock.uptimeMillis() + 5000;
                            expected2 = expected;
                            beforeTree2 = beforeTree;
                            break;
                        case 1:
                            return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                        case 2:
                        case 3:
                        case 4:
                        default:
                            return new ActionResult.Failed("launch_failed", null, 2, null);
                        case 5:
                            return new ActionResult.Failed("link_unresolved", null, 2, null);
                        case 6:
                            return new ActionResult.Failed("invalid_link", null, 2, null);
                        case 7:
                            return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                    }
                    if (!invokeSuspend$landed(c08622.this$0, expected2, before2, beforeTree2) || SystemClock.uptimeMillis() >= deadline) {
                        c08622.L$0 = expected2;
                        c08622.L$1 = before2;
                        c08622.J$0 = beforeTree2;
                        c08622.J$1 = startedAt;
                        c08622.label = 3;
                        if (c08622.this$0.waitStable(2000L, c08622) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        startedAt2 = startedAt;
                        top = ScreenReader.INSTANCE.topPackage(c08622.this$0.windows());
                        if (Intrinsics.areEqual(top, before2) || c08622.this$0.treeHash() != beforeTree2) {
                            changed = true;
                        } else {
                            changed = false;
                        }
                        if (changed) {
                            c08622.L$0 = expected2;
                            c08622.L$1 = top;
                            c08622.label = 4;
                            if (c08622.this$0.awaitFrameAfter(startedAt2, c08622) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            expected3 = expected2;
                            top2 = top;
                            top = top2;
                            expected2 = expected3;
                        } else {
                            c08622.this$0.frameGuardSince = null;
                        }
                        if (top != null) {
                            androidScreen = c08622.this$0;
                            it = top;
                            if (expected2 != null) {
                                zAreEqual = Intrinsics.areEqual(it, expected2);
                            } else if (androidScreen.getSystemPickers().contains(it)) {
                                zAreEqual = false;
                            } else {
                                zAreEqual = true;
                            }
                            if (zAreEqual) {
                                opened = top;
                            } else {
                                opened = null;
                            }
                        } else {
                            opened = null;
                        }
                        if (opened != null) {
                            if (c08622.this$0.checkOtherTasks) {
                                c08622.this$0.reserve.invoke(opened);
                            }
                            c08622.this$0.targetPackage = opened;
                            c08622.this$0.requestedUser = null;
                            int task = c08622.this$0.shell.topTaskId(c08622.this$0.getDisplayId());
                            c08622.this$0._target.setValue(new TargetApp(opened, task, c08622.this$0.userOf(task)));
                        }
                        AndroidScreen androidScreen2 = c08622.this$0;
                        if (expected2 != null || Intrinsics.areEqual(top, expected2)) {
                            strHintLinkElsewhere = null;
                        } else {
                            strHintLinkElsewhere = c08622.this$0.hintLinkElsewhere(top, expected2);
                        }
                        c08622.L$0 = null;
                        c08622.L$1 = null;
                        c08622.label = 5;
                        objOk$default = AndroidScreen.ok$default(androidScreen2, null, null, null, strHintLinkElsewhere, false, null, null, c08622, 119, null);
                        if (objOk$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objOk$default;
                    }
                    c08622.L$0 = expected2;
                    c08622.L$1 = before2;
                    c08622.J$0 = beforeTree2;
                    c08622.J$1 = startedAt;
                    c08622.J$2 = deadline;
                    c08622.label = 2;
                    long deadline2 = deadline;
                    if (DelayKt.delay(100L, c08622) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    deadline = deadline2;
                    if (invokeSuspend$landed(c08622.this$0, expected2, before2, beforeTree2)) {
                    }
                    c08622.L$0 = expected2;
                    c08622.L$1 = before2;
                    c08622.J$0 = beforeTree2;
                    c08622.J$1 = startedAt;
                    c08622.label = 3;
                    if (c08622.this$0.waitStable(2000L, c08622) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    startedAt2 = startedAt;
                    top = ScreenReader.INSTANCE.topPackage(c08622.this$0.windows());
                    if (Intrinsics.areEqual(top, before2)) {
                        changed = true;
                    } else {
                        changed = true;
                    }
                    if (changed) {
                        c08622.L$0 = expected2;
                        c08622.L$1 = top;
                        c08622.label = 4;
                        if (c08622.this$0.awaitFrameAfter(startedAt2, c08622) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        expected3 = expected2;
                        top2 = top;
                        top = top2;
                        expected2 = expected3;
                    } else {
                        c08622.this$0.frameGuardSince = null;
                    }
                    if (top != null) {
                        androidScreen = c08622.this$0;
                        it = top;
                        if (expected2 != null) {
                            zAreEqual = Intrinsics.areEqual(it, expected2);
                        } else if (androidScreen.getSystemPickers().contains(it)) {
                            zAreEqual = true;
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            opened = top;
                        } else {
                            opened = null;
                        }
                    } else {
                        opened = null;
                    }
                    if (opened != null) {
                        if (c08622.this$0.checkOtherTasks) {
                            c08622.this$0.reserve.invoke(opened);
                        }
                        c08622.this$0.targetPackage = opened;
                        c08622.this$0.requestedUser = null;
                        int task2 = c08622.this$0.shell.topTaskId(c08622.this$0.getDisplayId());
                        c08622.this$0._target.setValue(new TargetApp(opened, task2, c08622.this$0.userOf(task2)));
                    }
                    AndroidScreen androidScreen3 = c08622.this$0;
                    if (expected2 != null) {
                        strHintLinkElsewhere = null;
                    } else {
                        strHintLinkElsewhere = null;
                    }
                    c08622.L$0 = null;
                    c08622.L$1 = null;
                    c08622.label = 5;
                    objOk$default = AndroidScreen.ok$default(androidScreen3, null, null, null, strHintLinkElsewhere, false, null, null, c08622, 119, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 1:
                    $result3 = $result;
                    String pinned3 = (String) this.L$0;
                    ResultKt.throwOnFailure($result3);
                    pinned = pinned3;
                    $result2 = $result3;
                    int id3 = ((AgentDisplay) $result3).getDisplayId();
                    if (pinned == null) {
                        expected = this.this$0.getSettingsPackage();
                        if (this.$action != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            expected = null;
                        }
                    } else {
                        expected = pinned;
                    }
                    if (!this.this$0.checkOtherTasks) {
                    }
                    before = ScreenReader.INSTANCE.topPackage(this.this$0.windows());
                    beforeTree = this.this$0.treeHash();
                    startedAt = System.nanoTime();
                    if (expected == null) {
                        early = this.this$0.linkHandler(this.$action, this.$uri);
                    } else {
                        early = expected;
                    }
                    if (early != null) {
                        this.this$0.beforeOpen.invoke(early, null);
                    }
                    id = this.this$0.shell.startView(id3, this.$action, this.$uri, pinned);
                    if (id != 0) {
                        this.this$0.notOpened.invoke(early, null);
                    }
                    switch (id) {
                        case 0:
                            this.this$0.frameGuardSince = Boxing.boxLong(startedAt);
                            c08622 = this;
                            before2 = before;
                            $result4 = $result2;
                            deadline = SystemClock.uptimeMillis() + 5000;
                            expected2 = expected;
                            beforeTree2 = beforeTree;
                            break;
                        case 1:
                            return new ActionResult.Failed("app_in_use_by_user", null, 2, null);
                        case 2:
                        case 3:
                        case 4:
                        default:
                            return new ActionResult.Failed("launch_failed", null, 2, null);
                        case 5:
                            return new ActionResult.Failed("link_unresolved", null, 2, null);
                        case 6:
                            return new ActionResult.Failed("invalid_link", null, 2, null);
                        case 7:
                            return AndroidScreen.Companion.getIN_USE_BY_OTHER();
                    }
                    if (invokeSuspend$landed(c08622.this$0, expected2, before2, beforeTree2)) {
                        break;
                    }
                    c08622.L$0 = expected2;
                    c08622.L$1 = before2;
                    c08622.J$0 = beforeTree2;
                    c08622.J$1 = startedAt;
                    c08622.label = 3;
                    if (c08622.this$0.waitStable(2000L, c08622) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    startedAt2 = startedAt;
                    top = ScreenReader.INSTANCE.topPackage(c08622.this$0.windows());
                    if (Intrinsics.areEqual(top, before2)) {
                        changed = true;
                    } else {
                        changed = true;
                    }
                    if (changed) {
                        c08622.L$0 = expected2;
                        c08622.L$1 = top;
                        c08622.label = 4;
                        if (c08622.this$0.awaitFrameAfter(startedAt2, c08622) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        expected3 = expected2;
                        top2 = top;
                        top = top2;
                        expected2 = expected3;
                    } else {
                        c08622.this$0.frameGuardSince = null;
                    }
                    if (top != null) {
                        androidScreen = c08622.this$0;
                        it = top;
                        if (expected2 != null) {
                            zAreEqual = Intrinsics.areEqual(it, expected2);
                        } else if (androidScreen.getSystemPickers().contains(it)) {
                            zAreEqual = true;
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            opened = top;
                        } else {
                            opened = null;
                        }
                    } else {
                        opened = null;
                    }
                    if (opened != null) {
                        if (c08622.this$0.checkOtherTasks) {
                            c08622.this$0.reserve.invoke(opened);
                        }
                        c08622.this$0.targetPackage = opened;
                        c08622.this$0.requestedUser = null;
                        int task3 = c08622.this$0.shell.topTaskId(c08622.this$0.getDisplayId());
                        c08622.this$0._target.setValue(new TargetApp(opened, task3, c08622.this$0.userOf(task3)));
                    }
                    AndroidScreen androidScreen4 = c08622.this$0;
                    if (expected2 != null) {
                        strHintLinkElsewhere = null;
                    } else {
                        strHintLinkElsewhere = null;
                    }
                    c08622.L$0 = null;
                    c08622.L$1 = null;
                    c08622.label = 5;
                    objOk$default = AndroidScreen.ok$default(androidScreen4, null, null, null, strHintLinkElsewhere, false, null, null, c08622, 119, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 2:
                    $result4 = $result;
                    deadline = this.J$2;
                    long startedAt3 = this.J$1;
                    long beforeTree3 = this.J$0;
                    String before3 = (String) this.L$1;
                    String expected4 = (String) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    c08622 = this;
                    before2 = before3;
                    expected2 = expected4;
                    startedAt = startedAt3;
                    beforeTree2 = beforeTree3;
                    if (invokeSuspend$landed(c08622.this$0, expected2, before2, beforeTree2)) {
                        break;
                    }
                    c08622.L$0 = expected2;
                    c08622.L$1 = before2;
                    c08622.J$0 = beforeTree2;
                    c08622.J$1 = startedAt;
                    c08622.label = 3;
                    if (c08622.this$0.waitStable(2000L, c08622) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    startedAt2 = startedAt;
                    top = ScreenReader.INSTANCE.topPackage(c08622.this$0.windows());
                    if (Intrinsics.areEqual(top, before2)) {
                        changed = true;
                    } else {
                        changed = true;
                    }
                    if (changed) {
                        c08622.L$0 = expected2;
                        c08622.L$1 = top;
                        c08622.label = 4;
                        if (c08622.this$0.awaitFrameAfter(startedAt2, c08622) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        expected3 = expected2;
                        top2 = top;
                        top = top2;
                        expected2 = expected3;
                    } else {
                        c08622.this$0.frameGuardSince = null;
                    }
                    if (top != null) {
                        androidScreen = c08622.this$0;
                        it = top;
                        if (expected2 != null) {
                            zAreEqual = Intrinsics.areEqual(it, expected2);
                        } else if (androidScreen.getSystemPickers().contains(it)) {
                            zAreEqual = true;
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            opened = top;
                        } else {
                            opened = null;
                        }
                    } else {
                        opened = null;
                    }
                    if (opened != null) {
                        if (c08622.this$0.checkOtherTasks) {
                            c08622.this$0.reserve.invoke(opened);
                        }
                        c08622.this$0.targetPackage = opened;
                        c08622.this$0.requestedUser = null;
                        int task4 = c08622.this$0.shell.topTaskId(c08622.this$0.getDisplayId());
                        c08622.this$0._target.setValue(new TargetApp(opened, task4, c08622.this$0.userOf(task4)));
                    }
                    AndroidScreen androidScreen5 = c08622.this$0;
                    if (expected2 != null) {
                        strHintLinkElsewhere = null;
                    } else {
                        strHintLinkElsewhere = null;
                    }
                    c08622.L$0 = null;
                    c08622.L$1 = null;
                    c08622.label = 5;
                    objOk$default = AndroidScreen.ok$default(androidScreen5, null, null, null, strHintLinkElsewhere, false, null, null, c08622, 119, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 3:
                    $result4 = $result;
                    startedAt2 = this.J$1;
                    beforeTree2 = this.J$0;
                    before2 = (String) this.L$1;
                    String expected5 = (String) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    c08622 = this;
                    expected2 = expected5;
                    top = ScreenReader.INSTANCE.topPackage(c08622.this$0.windows());
                    if (Intrinsics.areEqual(top, before2)) {
                        changed = true;
                    } else {
                        changed = true;
                    }
                    if (changed) {
                        c08622.L$0 = expected2;
                        c08622.L$1 = top;
                        c08622.label = 4;
                        if (c08622.this$0.awaitFrameAfter(startedAt2, c08622) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        expected3 = expected2;
                        top2 = top;
                        top = top2;
                        expected2 = expected3;
                    } else {
                        c08622.this$0.frameGuardSince = null;
                    }
                    if (top != null) {
                        androidScreen = c08622.this$0;
                        it = top;
                        if (expected2 != null) {
                            zAreEqual = Intrinsics.areEqual(it, expected2);
                        } else if (androidScreen.getSystemPickers().contains(it)) {
                            zAreEqual = true;
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            opened = top;
                        } else {
                            opened = null;
                        }
                    } else {
                        opened = null;
                    }
                    if (opened != null) {
                        if (c08622.this$0.checkOtherTasks) {
                            c08622.this$0.reserve.invoke(opened);
                        }
                        c08622.this$0.targetPackage = opened;
                        c08622.this$0.requestedUser = null;
                        int task5 = c08622.this$0.shell.topTaskId(c08622.this$0.getDisplayId());
                        c08622.this$0._target.setValue(new TargetApp(opened, task5, c08622.this$0.userOf(task5)));
                    }
                    AndroidScreen androidScreen6 = c08622.this$0;
                    if (expected2 != null) {
                        strHintLinkElsewhere = null;
                    } else {
                        strHintLinkElsewhere = null;
                    }
                    c08622.L$0 = null;
                    c08622.L$1 = null;
                    c08622.label = 5;
                    objOk$default = AndroidScreen.ok$default(androidScreen6, null, null, null, strHintLinkElsewhere, false, null, null, c08622, 119, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 4:
                    $result4 = $result;
                    top2 = (String) this.L$1;
                    expected3 = (String) this.L$0;
                    ResultKt.throwOnFailure($result4);
                    c08622 = this;
                    top = top2;
                    expected2 = expected3;
                    if (top != null) {
                        androidScreen = c08622.this$0;
                        it = top;
                        if (expected2 != null) {
                            zAreEqual = Intrinsics.areEqual(it, expected2);
                        } else if (androidScreen.getSystemPickers().contains(it)) {
                            zAreEqual = true;
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            opened = top;
                        } else {
                            opened = null;
                        }
                    } else {
                        opened = null;
                    }
                    if (opened != null) {
                        if (c08622.this$0.checkOtherTasks) {
                            c08622.this$0.reserve.invoke(opened);
                        }
                        c08622.this$0.targetPackage = opened;
                        c08622.this$0.requestedUser = null;
                        int task6 = c08622.this$0.shell.topTaskId(c08622.this$0.getDisplayId());
                        c08622.this$0._target.setValue(new TargetApp(opened, task6, c08622.this$0.userOf(task6)));
                    }
                    AndroidScreen androidScreen7 = c08622.this$0;
                    if (expected2 != null) {
                        strHintLinkElsewhere = null;
                    } else {
                        strHintLinkElsewhere = null;
                    }
                    c08622.L$0 = null;
                    c08622.L$1 = null;
                    c08622.label = 5;
                    objOk$default = AndroidScreen.ok$default(androidScreen7, null, null, null, strHintLinkElsewhere, false, null, null, c08622, 119, null);
                    if (objOk$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objOk$default;
                case 5:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private static final boolean invokeSuspend$landed(AndroidScreen this$0, String expected, String before, long beforeTree) {
            String top = ScreenReader.INSTANCE.topPackage(this$0.windows());
            if (expected != null) {
                return Intrinsics.areEqual(top, expected);
            }
            return (top == null || (Intrinsics.areEqual(top, before) && this$0.treeHash() == beforeTree)) ? false : true;
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object openLink(String action, String uri, String packageName, Continuation<? super ActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08622(packageName, this, action, uri, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String allowedLinkHandler(String action, String uri) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        ActivityInfo activityInfo;
        AppAccessDenied it;
        AppAccessState access = getAppAccess().current();
        if (access.getBlocked().isEmpty()) {
            return null;
        }
        Intent $this$allowedLinkHandler_u24lambda_u2478 = new Intent(action == null ? "android.intent.action.VIEW" : action);
        if (uri != null) {
            $this$allowedLinkHandler_u24lambda_u2478.setData(Uri.parse(uri));
        }
        $this$allowedLinkHandler_u24lambda_u2478.addCategory("android.intent.category.DEFAULT");
        PackageManager pm = this.a11y.getPackageManager();
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            Iterable iterableQueryIntentActivities = pm.queryIntentActivities($this$allowedLinkHandler_u24lambda_u2478, 65536);
            Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
            Iterable $this$map$iv = iterableQueryIntentActivities;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                destination$iv$iv.add(((ResolveInfo) item$iv$iv).activityInfo.packageName);
            }
            objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.distinct((List) destination$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        List candidates = (List) objM13175constructorimpl;
        if (candidates.isEmpty()) {
            return null;
        }
        List $this$filter$iv = candidates;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (access.denial((String) element$iv$iv) == null) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        List allowed = (List) destination$iv$iv2;
        if (allowed.isEmpty() && (it = access.denial((String) CollectionsKt.first(candidates))) != null) {
            throw it;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            AndroidScreen androidScreen2 = this;
            ResolveInfo resolveInfoResolveActivity = pm.resolveActivity($this$allowedLinkHandler_u24lambda_u2478, 65536);
            objM13175constructorimpl2 = Result.m13175constructorimpl((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        String str = (String) objM13175constructorimpl2;
        if (str != null) {
            String str2 = allowed.contains(str) ? str : null;
            if (str2 != null) {
                return str2;
            }
        }
        return (String) CollectionsKt.first(allowed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String linkHandler(String action, String uri) {
        Object objM13175constructorimpl;
        ActivityInfo activityInfo;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$linkHandler_u24lambda_u2485 = this;
            if (action == null && uri != null) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(uri)).addCategory("android.intent.category.BROWSABLE");
                Intrinsics.checkNotNullExpressionValue(intent, "addCategory(...)");
                ResolveInfo resolveInfoResolveActivity = $this$linkHandler_u24lambda_u2485.a11y.getPackageManager().resolveActivity(intent, 65536);
                objM13175constructorimpl = Result.m13175constructorimpl((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName);
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                String it = (String) objM13175constructorimpl;
                if (it == null || getSystemPickers().contains(it)) {
                    return null;
                }
                return it;
            }
            return null;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String hintLinkElsewhere(String top, String expected) {
        return "The link opened, but the screen shows " + (top == null ? "no app yet" : top) + " instead of " + expected + ": a system chooser or a redirect page may have taken it. Observe before acting.";
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitContent$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$awaitContent$2", f = "AndroidScreen.kt", i = {0}, l = {1280, 1281}, m = "invokeSuspend", n = {"deadline"}, s = {"J$0"})
    static final class C08312 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        long J$0;
        int label;

        C08312(Continuation<? super C08312> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08312(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C08312) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x0043
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 1
                r3 = 0
                switch(r1) {
                    case 0: goto L1f;
                    case 1: goto L18;
                    case 2: goto L13;
                    default: goto Lb;
                }
            Lb:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L13:
                kotlin.ResultKt.throwOnFailure(r10)
                r1 = r9
                goto L6f
            L18:
                long r4 = r9.J$0
                kotlin.ResultKt.throwOnFailure(r10)
                r1 = r9
                goto L5d
            L1f:
                kotlin.ResultKt.throwOnFailure(r10)
                com.mibot.cap.phone.a11y.AndroidScreen r1 = com.mibot.cap.phone.a11y.AndroidScreen.this
                boolean r1 = com.mibot.cap.phone.a11y.AndroidScreen.access$getHasDisplay(r1)
                if (r1 != 0) goto L2f
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
                return r0
            L2f:
                long r4 = android.os.SystemClock.uptimeMillis()
                r6 = 5000(0x1388, double:2.4703E-320)
                long r4 = r4 + r6
                r1 = r9
            L37:
                com.mibot.cap.phone.a11y.ScreenReader r6 = com.mibot.cap.phone.a11y.ScreenReader.INSTANCE
                com.mibot.cap.phone.a11y.AndroidScreen r7 = com.mibot.cap.phone.a11y.AndroidScreen.this
                java.util.List r7 = com.mibot.cap.phone.a11y.AndroidScreen.access$windows(r7)
                java.lang.String r6 = r6.topPackage(r7)
                if (r6 != 0) goto L5e
                long r6 = android.os.SystemClock.uptimeMillis()
                int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                if (r6 >= 0) goto L5e
                r6 = r1
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                r1.J$0 = r4
                r1.label = r2
                r7 = 100
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r7, r6)
                if (r6 != r0) goto L5d
                return r0
            L5d:
                goto L37
            L5e:
                com.mibot.cap.phone.a11y.AndroidScreen r4 = com.mibot.cap.phone.a11y.AndroidScreen.this
                r5 = r1
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                r6 = 2
                r1.label = r6
                r6 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r4 = r4.waitStable(r6, r5)
                if (r4 != r0) goto L6f
                return r0
            L6f:
                com.mibot.cap.phone.a11y.ScreenReader r0 = com.mibot.cap.phone.a11y.ScreenReader.INSTANCE
                com.mibot.cap.phone.a11y.AndroidScreen r4 = com.mibot.cap.phone.a11y.AndroidScreen.this
                java.util.List r4 = com.mibot.cap.phone.a11y.AndroidScreen.access$windows(r4)
                java.lang.String r0 = r0.topPackage(r4)
                if (r0 == 0) goto L7e
                goto L7f
            L7e:
                r2 = r3
            L7f:
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.C08312.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object awaitContent(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08312(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$listApps$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$listApps$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08552 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends String>>>, Object> {
        int label;

        C08552(Continuation<? super C08552> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08552(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends String, ? extends String>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<Pair<String, String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Pair<String, String>>> continuation) {
            return ((C08552) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    PackageManager packageManager = AndroidScreen.this.a11y.getPackageManager();
                    Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                    String packageName = AndroidScreen.this.a11y.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    return AndroidScreenKt.launchableApps(packageManager, packageName);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object listApps(Continuation<? super List<Pair<String, String>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08552(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$systemAction$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/SystemActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$systemAction$2", f = "AndroidScreen.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6}, l = {1314, 1341, 1345, 1347, 1353, 1363, 1363}, m = "invokeSuspend", n = {"$this$withContext", "intent", "pkg", "alarms", "alarmBefore", "$this$withContext", "pkg", "alarms", "alarmBefore", "topBefore", "w", "alarmAfter", "beforeTree", "startedAt", "deadline", "$this$withContext", "pkg", "alarmBefore", "topBefore", "w", "alarmAfter", "beforeTree", "startedAt", "deadline", "$this$withContext", "pkg", "alarmBefore", "topBefore", "w", "alarmAfter", "beforeTree", "startedAt", "$this$withContext", "pkg", "alarmBefore", "w", "alarmAfter", "landed", "showing", "pkg", "alarmBefore", "alarmAfter", "showing", "pkg", "alarmBefore", "alarmAfter", "showing"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
    static final class C08752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SystemActionResult>, Object> {
        final /* synthetic */ SystemAction $action;
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        long J$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        final /* synthetic */ AndroidScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08752(SystemAction systemAction, AndroidScreen androidScreen, Continuation<? super C08752> continuation) {
            super(2, continuation);
            this.$action = systemAction;
            this.this$0 = androidScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08752 c08752 = new C08752(this.$action, this.this$0, continuation);
            c08752.L$0 = obj;
            return c08752;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SystemActionResult> continuation) {
            return ((C08752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:139:0x0496 A[Catch: all -> 0x04ac, TryCatch #4 {all -> 0x04ac, blocks: (B:137:0x0491, B:139:0x0496, B:141:0x049c, B:143:0x04a7), top: B:253:0x0491 }] */
        /* JADX WARN: Code duplicated, block: B:142:0x04a5  */
        /* JADX WARN: Code duplicated, block: B:149:0x04bd  */
        /* JADX WARN: Code duplicated, block: B:152:0x04c6  */
        /* JADX WARN: Code duplicated, block: B:153:0x04c8  */
        /* JADX WARN: Code duplicated, block: B:156:0x04cf  */
        /* JADX WARN: Code duplicated, block: B:158:0x04f3 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:159:0x04f4  */
        /* JADX WARN: Code duplicated, block: B:253:0x0491 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:159:0x04f4 -> B:160:0x04f6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:173:0x0566 -> B:174:0x056c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r37) {
            /*
                Method dump skipped, instruction units count: 1890
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.C08752.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        private static final String invokeSuspend$top(AndroidScreen this$0) {
            return ScreenReader.INSTANCE.topPackage(this$0.windows());
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object systemAction(SystemAction action, Continuation<? super SystemActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08752(action, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$bulkCalendarInsert$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/SystemActionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$bulkCalendarInsert$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08352 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SystemActionResult>, Object> {
        final /* synthetic */ List<SystemAction.AddCalendarEvent> $events;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08352(List<SystemAction.AddCalendarEvent> list, Continuation<? super C08352> continuation) {
            super(2, continuation);
            this.$events = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08352(this.$events, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SystemActionResult> continuation) {
            return ((C08352) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return CalendarBulkWriter.INSTANCE.insert(AndroidScreen.this.a11y, this.$events);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object bulkCalendarInsert(List<SystemAction.AddCalendarEvent> list, Continuation<? super SystemActionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08352(list, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String hintNotInFront(String top, String expected) {
        return expected + " took the action, but the screen shows " + (top == null ? "no app yet" : top) + ". Observe before acting.";
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$setWheel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/uistate/WheelOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$setWheel$2", f = "AndroidScreen.kt", i = {}, l = {1388}, m = "invokeSuspend", n = {}, s = {})
    static final class C08722 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WheelOutcome>, Object> {
        final /* synthetic */ String $ref;
        final /* synthetic */ String $snapshotId;
        final /* synthetic */ String $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08722(String str, String str2, String str3, Continuation<? super C08722> continuation) {
            super(2, continuation);
            this.$ref = str;
            this.$snapshotId = str2;
            this.$value = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08722 c08722 = AndroidScreen.this.new C08722(this.$ref, this.$snapshotId, this.$value, continuation);
            c08722.L$0 = obj;
            return c08722;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WheelOutcome> continuation) {
            return ((C08722) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    if (!AndroidScreen.this.getHasDisplay()) {
                        return new WheelOutcome(false, null, null, 0, VoiceRole.NONE, "no_app_open", null, 64, null);
                    }
                    Pair pairResolve = AndroidScreen.this.resolve(this.$ref, this.$snapshotId);
                    if (pairResolve == null) {
                        return new WheelOutcome(false, null, null, 0, VoiceRole.NONE, "ref_expired", null, 64, null);
                    }
                    AccessibilityNodeInfo node = (AccessibilityNodeInfo) pairResolve.component1();
                    int screenWidth = AndroidScreen.this.getScreenWidth();
                    int screenHeight = AndroidScreen.this.getScreenHeight();
                    AndroidScreen$setWheel$2$driver$1 androidScreen$setWheel$2$driver$1 = new AndroidScreen$setWheel$2$driver$1(AndroidScreen.this, null);
                    AndroidScreen$setWheel$2$driver$2 androidScreen$setWheel$2$driver$2 = new AndroidScreen$setWheel$2$driver$2(AndroidScreen.this, null);
                    AndroidScreen$setWheel$2$driver$3 androidScreen$setWheel$2$driver$3 = new AndroidScreen$setWheel$2$driver$3(AndroidScreen.this, null);
                    final AndroidScreen androidScreen = AndroidScreen.this;
                    Function0 function0 = new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$setWheel$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndroidScreen.C08722.invokeSuspend$lambda$0(androidScreen));
                        }
                    };
                    final AndroidScreen androidScreen2 = AndroidScreen.this;
                    WheelDriver driver = new WheelDriver(screenWidth, screenHeight, androidScreen$setWheel$2$driver$1, androidScreen$setWheel$2$driver$2, androidScreen$setWheel$2$driver$3, function0, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$setWheel$2$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(AndroidScreen.C08722.invokeSuspend$lambda$2($this$withContext, androidScreen2));
                        }
                    });
                    this.label = 1;
                    Object obj = driver.set(node, this.$value, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return obj;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0(AndroidScreen this$0) {
            return this$0.imeBox() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$2(CoroutineScope $$this$withContext, AndroidScreen this$0) {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(this$0.shell.injectKey(this$0.getDisplayId(), 4)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object setWheel(String ref, String snapshotId, String value, Continuation<? super WheelOutcome> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08722(ref, snapshotId, value, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String topWindowPackage() {
        String string;
        CharSequence packageName;
        Iterator<T> it = ScreenReader.INSTANCE.contentWindows(windows()).iterator();
        do {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) it.next();
            AccessibilityNodeInfo root = it2.getRoot();
            if (root != null && (packageName = root.getPackageName()) != null) {
                string = packageName.toString();
            }
        } while (string == null);
        return string;
    }

    private final LaunchChoice chooserOf(String packageName, String before) throws IOException {
        Object element$iv;
        AccessibilityNodeInfo root;
        CharSequence packageName2;
        String pkg;
        String label;
        AccessibilityWindowInfo it;
        Iterable $this$firstOrNull$iv = ScreenReader.INSTANCE.contentWindows(windows());
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (AccessibilityWindowInfo) element$iv;
        } while (!(it.getRoot() != null));
        AccessibilityWindowInfo w = (AccessibilityWindowInfo) element$iv;
        if (w == null || (root = w.getRoot()) == null || (packageName2 = root.getPackageName()) == null || (pkg = packageName2.toString()) == null || Intrinsics.areEqual(pkg, packageName) || Intrinsics.areEqual(pkg, before) || !isSystemPackage(pkg) || (label = appLabel(packageName)) == null) {
            return null;
        }
        Iterable $this$map$iv = ScreenReader.INSTANCE.read(CollectionsKt.listOf(w), getScreenWidth(), getScreenHeight()).getEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            NodeEntry it3 = (NodeEntry) item$iv$iv;
            destination$iv$iv.add(it3.getElement());
        }
        List elements = (List) destination$iv$iv;
        LaunchChooser launchChooser = LaunchChooser.INSTANCE;
        Map<String, ? extends List<String>> map = this.profiles;
        List<String> listEmptyList = map != null ? map.get(packageName) : null;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<ChoiceOption> listOptions = launchChooser.options(label, elements, listEmptyList);
        if (listOptions == null) {
            return null;
        }
        return new LaunchChoice(pkg, listOptions);
    }

    private final String systemPickerOf(String packageName, String before) {
        String pkg = topWindowPackage();
        if (pkg == null) {
            return null;
        }
        if ((Intrinsics.areEqual(pkg, packageName) || Intrinsics.areEqual(pkg, before) || !isSystemPackage(pkg)) ? false : true) {
            return pkg;
        }
        return null;
    }

    private final boolean isSystemPackage(String pkg) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        boolean zBooleanValue;
        if (getSystemPickers().contains(pkg)) {
            return true;
        }
        ConcurrentMap $this$getOrPut$iv = this.systemPackages;
        Boolean boolValueOf = $this$getOrPut$iv.get(pkg);
        if (boolValueOf == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidScreen $this$isSystemPackage_u24lambda_u2493_u24lambda_u2491 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf($this$isSystemPackage_u24lambda_u2493_u24lambda_u2491.a11y.getPackageManager().getApplicationInfo(pkg, 0).flags));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            Integer flags = (Integer) objM13175constructorimpl;
            if (flags != null) {
                zBooleanValue = (flags.intValue() & 129) != 0;
            } else {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    AndroidScreen $this$isSystemPackage_u24lambda_u2493_u24lambda_u2492 = this;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(Boolean.valueOf($this$isSystemPackage_u24lambda_u2493_u24lambda_u2492.shell.isSystemPackage(pkg)));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = false;
                }
                zBooleanValue = ((Boolean) objM13175constructorimpl2).booleanValue();
            }
            boolValueOf = Boolean.valueOf(zBooleanValue);
            Boolean boolPutIfAbsent = $this$getOrPut$iv.putIfAbsent(pkg, boolValueOf);
            if (boolPutIfAbsent != null) {
                boolValueOf = boolPutIfAbsent;
            }
        }
        return boolValueOf.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String appLabel(String pkg) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$appLabel_u24lambda_u2494 = this;
            PackageManager pm = $this$appLabel_u24lambda_u2494.a11y.getPackageManager();
            objM13175constructorimpl = Result.m13175constructorimpl(pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String it = (String) objM13175constructorimpl;
        if (it == null || StringsKt.isBlank(it)) {
            return null;
        }
        return it;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$otherProfiles$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$otherProfiles$2", f = "AndroidScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C08642 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends List<? extends String>>>, Object> {
        int label;

        C08642(Continuation<? super C08642> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidScreen.this.new C08642(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends List<? extends String>>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Map<String, ? extends List<String>>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends List<String>>> continuation) {
            return ((C08642) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Map map = AndroidScreen.this.profiles;
                    if (map != null) {
                        return map;
                    }
                    Map it = AndroidScreen.this.readProfiles();
                    if (it != null) {
                        AndroidScreen.this.profiles = it;
                    } else {
                        it = null;
                    }
                    return it == null ? MapsKt.emptyMap() : it;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object otherProfiles(Continuation<? super Map<String, ? extends List<String>>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08642(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, List<String>> readProfiles() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        int me = Companion.getMyUser();
        AppProfiles appProfiles = AppProfiles.INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$readProfiles_u24lambda_u2496 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$readProfiles_u24lambda_u2496.shell.listUsers());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String str = (String) objM13175constructorimpl;
        if (str == null) {
            return null;
        }
        Iterable $this$filter$iv = appProfiles.parseUsers(str);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UserProfile it = (UserProfile) element$iv$iv;
            if (it.getId() != me && it.getRunning()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable users = (List) destination$iv$iv;
        AppProfiles appProfiles2 = AppProfiles.INSTANCE;
        Iterable $this$associateWith$iv = users;
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16));
        for (Object element$iv$iv2 : $this$associateWith$iv) {
            LinkedHashMap linkedHashMap = result$iv;
            UserProfile u = (UserProfile) element$iv$iv2;
            AppProfiles appProfiles3 = AppProfiles.INSTANCE;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                AndroidScreen $this$readProfiles_u24lambda_u2499_u24lambda_u2498 = this;
                objM13175constructorimpl2 = Result.m13175constructorimpl($this$readProfiles_u24lambda_u2499_u24lambda_u2498.shell.listPackages(u.getId()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = null;
            }
            String str2 = (String) objM13175constructorimpl2;
            if (str2 == null) {
                return null;
            }
            linkedHashMap.put(element$iv$iv2, appProfiles3.parsePackages(str2));
        }
        return appProfiles2.alsoIn(result$iv);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$appCopies$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/mibot/core/uistate/AppCopy;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$appCopies$2", f = "AndroidScreen.kt", i = {}, l = {1448}, m = "invokeSuspend", n = {}, s = {})
    static final class C08282 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends AppCopy>>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C08282(Continuation<? super C08282> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08282 c08282 = AndroidScreen.this.new C08282(continuation);
            c08282.L$0 = obj;
            return c08282;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends AppCopy>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<AppCopy>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<AppCopy>> continuation) {
            return ((C08282) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            AppCopyReader appCopyReader;
            IMikaShell iMikaShell;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        AndroidScreen androidScreen = AndroidScreen.this;
                        Result.Companion companion = Result.INSTANCE;
                        appCopyReader = AppCopyReader.INSTANCE;
                        IMikaShell iMikaShell2 = androidScreen.shell;
                        this.L$0 = iMikaShell2;
                        this.L$1 = appCopyReader;
                        this.label = 1;
                        Object objListApps = androidScreen.listApps(this);
                        if (objListApps == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objListApps;
                        iMikaShell = iMikaShell2;
                        break;
                        break;
                    case 1:
                        AppCopyReader appCopyReader2 = (AppCopyReader) this.L$1;
                        iMikaShell = (IMikaShell) this.L$0;
                        ResultKt.throwOnFailure($result);
                        appCopyReader = appCopyReader2;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.m13175constructorimpl(appCopyReader.read(iMikaShell, (List) $result));
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m13181isFailureimpl($result)) {
                $result = null;
            }
            Iterable iterableEmptyList = (List) $result;
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            AndroidScreen androidScreen2 = AndroidScreen.this;
            Iterable copies = iterableEmptyList;
            Set set = androidScreen2.copiedPackages;
            Iterable $this$map$iv = copies;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                AppCopy it = (AppCopy) item$iv$iv;
                destination$iv$iv.add(it.getPackageName());
            }
            androidScreen2.copiedPackages = SetsKt.plus(set, destination$iv$iv);
            return iterableEmptyList;
        }
    }

    @Override // com.mibot.core.uistate.ScreenPort
    public Object appCopies(Continuation<? super List<AppCopy>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08282(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int userOf(int task) {
        Object objM13175constructorimpl;
        if (task < 0) {
            return -1;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$userOf_u24lambda_u24100 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf($this$userOf_u24lambda_u24100.shell.userOfTask(task)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        return ((Number) objM13175constructorimpl).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:31:0x0103 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0117 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0118  */
    /* JADX WARN: Code duplicated, block: B:38:0x0124  */
    /* JADX WARN: Code duplicated, block: B:40:0x0127  */
    /* JADX WARN: Code duplicated, block: B:45:0x0135  */
    /* JADX WARN: Code duplicated, block: B:48:0x0139  */
    /* JADX WARN: Code duplicated, block: B:51:0x015a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x015c  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object verified(String str, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, Continuation<? super ActionResult> continuation) {
        C08841 c08841;
        AndroidScreen androidScreen;
        Function1<? super Continuation<? super Boolean>, ? extends Object> function2;
        String relocatedTo;
        Object objLateSpill;
        Spill it;
        Watch w;
        Object objWithEventClock;
        Boolean bool;
        boolean changed;
        Object objAdoptFromAdopted;
        String profile;
        Object objTakeSpill;
        String profile2;
        String relocatedTo2;
        boolean changed2;
        AndroidScreen androidScreen2;
        Spill spill;
        Object objOk$default;
        boolean z;
        OpenedElsewhere opened;
        if (continuation instanceof C08841) {
            c08841 = (C08841) continuation;
            if ((c08841.label & Integer.MIN_VALUE) != 0) {
                c08841.label -= Integer.MIN_VALUE;
            } else {
                c08841 = new C08841(continuation);
            }
        } else {
            c08841 = new C08841(continuation);
        }
        Object $result = c08841.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z2 = true;
        switch (c08841.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                function2 = function1;
                relocatedTo = str;
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = function2;
                c08841.label = 1;
                objLateSpill = androidScreen.lateSpill(c08841);
                if (objLateSpill == coroutine_suspended) {
                    return coroutine_suspended;
                }
                it = (Spill) objLateSpill;
                if (it != null) {
                    return new ActionResult.Failed("opened_elsewhere", androidScreen.hintLateSpill(it.getOpened()));
                }
                long beforeTree = androidScreen.treeHash();
                int[] beforeFrame = androidScreen.frameSignature();
                w = androidScreen.armSpillWatch();
                AndroidScreen$verified$changed$1 androidScreen$verified$changed$1 = new AndroidScreen$verified$changed$1(function2, androidScreen, beforeTree, beforeFrame, null);
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = w;
                c08841.label = 2;
                objWithEventClock = androidScreen.withEventClock(androidScreen$verified$changed$1, c08841);
                if (objWithEventClock == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bool = (Boolean) objWithEventClock;
                if (bool == null) {
                    return new ActionResult.Failed("action_failed", null, 2, null);
                }
                changed = bool.booleanValue();
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = w;
                c08841.Z$0 = changed;
                c08841.label = 3;
                objAdoptFromAdopted = androidScreen.adoptFromAdopted(w, c08841);
                if (objAdoptFromAdopted == coroutine_suspended) {
                    return coroutine_suspended;
                }
                profile = (String) objAdoptFromAdopted;
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = profile;
                c08841.Z$0 = changed;
                c08841.label = 4;
                objTakeSpill = androidScreen.takeSpill(w, c08841);
                if (objTakeSpill == coroutine_suspended) {
                    return coroutine_suspended;
                }
                profile2 = profile;
                relocatedTo2 = relocatedTo;
                changed2 = changed;
                androidScreen2 = androidScreen;
                spill = (Spill) objTakeSpill;
                if (!changed2) {
                    if (spill == null && (opened = spill.getOpened()) != null && opened.getPulledBack()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(z2);
                c08841.L$0 = null;
                c08841.L$1 = null;
                c08841.L$2 = null;
                c08841.label = 5;
                objOk$default = ok$default(androidScreen2, boolBoxBoolean, relocatedTo2, null, null, false, spill, profile2, c08841, 28, null);
                if (objOk$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objOk$default;
            case 1:
                function2 = (Function1) c08841.L$2;
                relocatedTo = (String) c08841.L$1;
                androidScreen = (AndroidScreen) c08841.L$0;
                ResultKt.throwOnFailure($result);
                objLateSpill = $result;
                it = (Spill) objLateSpill;
                if (it != null) {
                    return new ActionResult.Failed("opened_elsewhere", androidScreen.hintLateSpill(it.getOpened()));
                }
                long beforeTree2 = androidScreen.treeHash();
                int[] beforeFrame2 = androidScreen.frameSignature();
                w = androidScreen.armSpillWatch();
                AndroidScreen$verified$changed$1 androidScreen$verified$changed$2 = new AndroidScreen$verified$changed$1(function2, androidScreen, beforeTree2, beforeFrame2, null);
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = w;
                c08841.label = 2;
                objWithEventClock = androidScreen.withEventClock(androidScreen$verified$changed$2, c08841);
                if (objWithEventClock == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bool = (Boolean) objWithEventClock;
                if (bool == null) {
                    return new ActionResult.Failed("action_failed", null, 2, null);
                }
                changed = bool.booleanValue();
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = w;
                c08841.Z$0 = changed;
                c08841.label = 3;
                objAdoptFromAdopted = androidScreen.adoptFromAdopted(w, c08841);
                if (objAdoptFromAdopted == coroutine_suspended) {
                    return coroutine_suspended;
                }
                profile = (String) objAdoptFromAdopted;
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = profile;
                c08841.Z$0 = changed;
                c08841.label = 4;
                objTakeSpill = androidScreen.takeSpill(w, c08841);
                if (objTakeSpill == coroutine_suspended) {
                    return coroutine_suspended;
                }
                profile2 = profile;
                relocatedTo2 = relocatedTo;
                changed2 = changed;
                androidScreen2 = androidScreen;
                spill = (Spill) objTakeSpill;
                if (!changed2) {
                    if (spill == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                Boolean boolBoxBoolean2 = Boxing.boxBoolean(z2);
                c08841.L$0 = null;
                c08841.L$1 = null;
                c08841.L$2 = null;
                c08841.label = 5;
                objOk$default = ok$default(androidScreen2, boolBoxBoolean2, relocatedTo2, null, null, false, spill, profile2, c08841, 28, null);
                if (objOk$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objOk$default;
            case 2:
                Watch w2 = (Watch) c08841.L$2;
                relocatedTo = (String) c08841.L$1;
                androidScreen = (AndroidScreen) c08841.L$0;
                ResultKt.throwOnFailure($result);
                w = w2;
                objWithEventClock = $result;
                bool = (Boolean) objWithEventClock;
                if (bool == null) {
                    return new ActionResult.Failed("action_failed", null, 2, null);
                }
                changed = bool.booleanValue();
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = w;
                c08841.Z$0 = changed;
                c08841.label = 3;
                objAdoptFromAdopted = androidScreen.adoptFromAdopted(w, c08841);
                if (objAdoptFromAdopted == coroutine_suspended) {
                    return coroutine_suspended;
                }
                profile = (String) objAdoptFromAdopted;
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = profile;
                c08841.Z$0 = changed;
                c08841.label = 4;
                objTakeSpill = androidScreen.takeSpill(w, c08841);
                if (objTakeSpill == coroutine_suspended) {
                    return coroutine_suspended;
                }
                profile2 = profile;
                relocatedTo2 = relocatedTo;
                changed2 = changed;
                androidScreen2 = androidScreen;
                spill = (Spill) objTakeSpill;
                if (!changed2) {
                    if (spill == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                Boolean boolBoxBoolean3 = Boxing.boxBoolean(z2);
                c08841.L$0 = null;
                c08841.L$1 = null;
                c08841.L$2 = null;
                c08841.label = 5;
                objOk$default = ok$default(androidScreen2, boolBoxBoolean3, relocatedTo2, null, null, false, spill, profile2, c08841, 28, null);
                if (objOk$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objOk$default;
            case 3:
                changed = c08841.Z$0;
                Watch w3 = (Watch) c08841.L$2;
                relocatedTo = (String) c08841.L$1;
                androidScreen = (AndroidScreen) c08841.L$0;
                ResultKt.throwOnFailure($result);
                w = w3;
                objAdoptFromAdopted = $result;
                profile = (String) objAdoptFromAdopted;
                c08841.L$0 = androidScreen;
                c08841.L$1 = relocatedTo;
                c08841.L$2 = profile;
                c08841.Z$0 = changed;
                c08841.label = 4;
                objTakeSpill = androidScreen.takeSpill(w, c08841);
                if (objTakeSpill == coroutine_suspended) {
                    return coroutine_suspended;
                }
                profile2 = profile;
                relocatedTo2 = relocatedTo;
                changed2 = changed;
                androidScreen2 = androidScreen;
                spill = (Spill) objTakeSpill;
                if (!changed2) {
                    if (spill == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                Boolean boolBoxBoolean4 = Boxing.boxBoolean(z2);
                c08841.L$0 = null;
                c08841.L$1 = null;
                c08841.L$2 = null;
                c08841.label = 5;
                objOk$default = ok$default(androidScreen2, boolBoxBoolean4, relocatedTo2, null, null, false, spill, profile2, c08841, 28, null);
                if (objOk$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objOk$default;
            case 4:
                boolean changed3 = c08841.Z$0;
                String profile3 = (String) c08841.L$2;
                String relocatedTo3 = (String) c08841.L$1;
                AndroidScreen androidScreen3 = (AndroidScreen) c08841.L$0;
                ResultKt.throwOnFailure($result);
                profile2 = profile3;
                relocatedTo2 = relocatedTo3;
                objTakeSpill = $result;
                changed2 = changed3;
                androidScreen2 = androidScreen3;
                spill = (Spill) objTakeSpill;
                if (!changed2) {
                    if (spill == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        z2 = false;
                    }
                }
                Boolean boolBoxBoolean5 = Boxing.boxBoolean(z2);
                c08841.L$0 = null;
                c08841.L$1 = null;
                c08841.L$2 = null;
                c08841.label = 5;
                objOk$default = ok$default(androidScreen2, boolBoxBoolean5, relocatedTo2, null, null, false, spill, profile2, c08841, 28, null);
                if (objOk$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objOk$default;
            case 5:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object verified$default(AndroidScreen androidScreen, String str, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return androidScreen.verified(str, function1, continuation);
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$Watch;", "", "since", "", "topBefore", "", "agentTopBefore", "<init>", "(JII)V", "getSince", "()J", "getTopBefore", "()I", "getAgentTopBefore", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Watch {
        private final int agentTopBefore;
        private final long since;
        private final int topBefore;

        public Watch(long since, int topBefore, int agentTopBefore) {
            this.since = since;
            this.topBefore = topBefore;
            this.agentTopBefore = agentTopBefore;
        }

        public final int getAgentTopBefore() {
            return this.agentTopBefore;
        }

        public final long getSince() {
            return this.since;
        }

        public final int getTopBefore() {
            return this.topBefore;
        }
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$Spill;", "", "opened", "Lcom/mibot/core/uistate/OpenedElsewhere;", "chooser", "Lcom/mibot/core/uistate/LaunchChoice;", "<init>", "(Lcom/mibot/core/uistate/OpenedElsewhere;Lcom/mibot/core/uistate/LaunchChoice;)V", "getOpened", "()Lcom/mibot/core/uistate/OpenedElsewhere;", "getChooser", "()Lcom/mibot/core/uistate/LaunchChoice;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Spill {
        private final LaunchChoice chooser;
        private final OpenedElsewhere opened;

        public Spill(OpenedElsewhere opened, LaunchChoice chooser) {
            Intrinsics.checkNotNullParameter(opened, "opened");
            this.opened = opened;
            this.chooser = chooser;
        }

        public final LaunchChoice getChooser() {
            return this.chooser;
        }

        public final OpenedElsewhere getOpened() {
            return this.opened;
        }
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$UserPick;", "", "taskId", "", "packageName", "", KnowledgeIndex.APP, "topBefore", "agentTop", "since", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIJ)V", "getTaskId", "()I", "getPackageName", "()Ljava/lang/String;", "getApp", "getTopBefore", "getAgentTop", "getSince", "()J", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UserPick {
        public static final int $stable = 0;
        private final int agentTop;
        private final String app;
        private final String packageName;
        private final long since;
        private final int taskId;
        private final int topBefore;

        public UserPick(int taskId, String packageName, String app, int topBefore, int agentTop, long since) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.taskId = taskId;
            this.packageName = packageName;
            this.app = app;
            this.topBefore = topBefore;
            this.agentTop = agentTop;
            this.since = since;
        }

        public final int getAgentTop() {
            return this.agentTop;
        }

        public final String getApp() {
            return this.app;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final long getSince() {
            return this.since;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int getTopBefore() {
            return this.topBefore;
        }
    }

    public final StateFlow<UserPick> getUserPick() {
        return this.userPick;
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult;", "", "Settled", "NeedsUser", "Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;", "Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult$Settled;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PickResult {

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult$Settled;", "Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Settled implements PickResult {
            public static final int $stable = 0;
            public static final Settled INSTANCE = new Settled();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Settled)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1580126810;
            }

            public String toString() {
                return "Settled";
            }

            private Settled() {
            }
        }

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult$NeedsUser;", "Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult;", "taskId", "", "packageName", "", KnowledgeIndex.APP, "userId", "<init>", "(ILjava/lang/String;Ljava/lang/String;I)V", "getTaskId", "()I", "getPackageName", "()Ljava/lang/String;", "getApp", "getUserId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NeedsUser implements PickResult {
            public static final int $stable = 0;
            private final String app;
            private final String packageName;
            private final int taskId;
            private final int userId;

            public NeedsUser(int taskId, String packageName, String app, int userId) {
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                this.taskId = taskId;
                this.packageName = packageName;
                this.app = app;
                this.userId = userId;
            }

            public final String getApp() {
                return this.app;
            }

            public final String getPackageName() {
                return this.packageName;
            }

            public final int getTaskId() {
                return this.taskId;
            }

            public final int getUserId() {
                return this.userId;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> getHomeApps() {
        return (Set) this.homeApps.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set homeApps_delegate$lambda$104(AndroidScreen this$0) {
        Object objM13175constructorimpl;
        Intent home = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
        Intrinsics.checkNotNullExpressionValue(home, "addCategory(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            Iterable iterableQueryIntentActivities = this$0.a11y.getPackageManager().queryIntentActivities(home, 0);
            Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
            Iterable $this$map$iv = iterableQueryIntentActivities;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ResolveInfo it = (ResolveInfo) item$iv$iv;
                destination$iv$iv.add(it.activityInfo.packageName);
            }
            objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        return CollectionsKt.toSet((Iterable) objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> getNotSpills() {
        return (Set) this.notSpills.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set notSpills_delegate$lambda$105(AndroidScreen this$0) {
        return SetsKt.plus(this$0.getHomeApps(), this$0.a11y.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Watch armSpillWatch() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        if (!getHasDisplay() || this.handedOver.invoke().booleanValue()) {
            return null;
        }
        long since = SystemClock.uptimeMillis();
        watchUserTaps(SPILL_WINDOW_MS + since);
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$armSpillWatch_u24lambda_u24106 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf($this$armSpillWatch_u24lambda_u24106.shell.watchMainScreen(6000)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Integer num = (Integer) objM13175constructorimpl;
        if (num == null) {
            return null;
        }
        int top = num.intValue();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            AndroidScreen $this$armSpillWatch_u24lambda_u24107 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(Integer.valueOf($this$armSpillWatch_u24lambda_u24107.shell.topTaskId($this$armSpillWatch_u24lambda_u24107.getDisplayId())));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = -1;
        }
        int agentTop = ((Number) objM13175constructorimpl2).intValue();
        Watch it = new Watch(since, top, agentTop);
        this.watch = it;
        return it;
    }

    private final void watchUserTaps(long until) {
        this.tapWatchUntil = Math.max(this.tapWatchUntil, until);
        Job job = this.tapWatch;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z) {
            return;
        }
        this.tapWatch = BuildersKt__Builders_commonKt.launch$default(this.spillScope, null, CoroutineStart.UNDISPATCHED, new C08881(null), 1, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$watchUserTaps$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$watchUserTaps$1", f = "AndroidScreen.kt", i = {0}, l = {1563}, m = "invokeSuspend", n = {"collecting"}, s = {"L$0"})
    static final class C08881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C08881(Continuation<? super C08881> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08881 c08881 = AndroidScreen.this.new C08881(continuation);
            c08881.L$0 = obj;
            return c08881;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Job collecting;
            long left;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    collecting = BuildersKt__Builders_commonKt.launch$default($this$launch, null, CoroutineStart.UNDISPATCHED, new AndroidScreen$watchUserTaps$1$collecting$1(AndroidScreen.this, null), 1, null);
                    break;
                case 1:
                    collecting = (Job) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            do {
                left = AndroidScreen.this.tapWatchUntil - SystemClock.uptimeMillis();
                if (left <= 0) {
                    Job.DefaultImpls.cancel$default(collecting, (CancellationException) null, 1, (Object) null);
                    return Unit.INSTANCE;
                }
                this.L$0 = collecting;
                this.label = 1;
            } while (DelayKt.delay(left, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x0188  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:59:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:66:0x020d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x020e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0214  */
    /* JADX WARN: Code duplicated, block: B:71:0x0219  */
    /* JADX WARN: Code duplicated, block: B:72:0x021d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:87:0x0280  */
    /* JADX WARN: Code duplicated, block: B:90:0x0285  */
    /* JADX WARN: Code duplicated, block: B:96:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0214 -> B:84:0x0274). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0219 -> B:84:0x0274). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0246 -> B:79:0x0251). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object takeSpill(com.mibot.cap.phone.a11y.AndroidScreen.Watch r29, kotlin.coroutines.Continuation<? super com.mibot.cap.phone.a11y.AndroidScreen.Spill> r30) {
        /*
            Method dump skipped, instruction units count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.takeSpill(com.mibot.cap.phone.a11y.AndroidScreen$Watch, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object lateSpill(Continuation<? super Spill> continuation) {
        C08521 c08521;
        AndroidScreen androidScreen;
        Object objTakeSpill;
        Watch w;
        if (continuation instanceof C08521) {
            c08521 = (C08521) continuation;
            if ((c08521.label & Integer.MIN_VALUE) != 0) {
                c08521.label -= Integer.MIN_VALUE;
            } else {
                c08521 = new C08521(continuation);
            }
        } else {
            c08521 = new C08521(continuation);
        }
        Object $result = c08521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08521.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                Spill it = androidScreen.pendingReport;
                if (it != null) {
                    androidScreen.pendingReport = null;
                    return it;
                }
                Watch w2 = androidScreen.watch;
                if (w2 == null) {
                    return null;
                }
                c08521.L$0 = androidScreen;
                c08521.L$1 = w2;
                c08521.label = 1;
                objTakeSpill = androidScreen.takeSpill(w2, c08521);
                if (objTakeSpill == coroutine_suspended) {
                    return coroutine_suspended;
                }
                w = w2;
                break;
                break;
            case 1:
                w = (Watch) c08521.L$1;
                androidScreen = (AndroidScreen) c08521.L$0;
                ResultKt.throwOnFailure($result);
                objTakeSpill = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Spill spill = (Spill) objTakeSpill;
        if (SystemClock.uptimeMillis() > w.getSince() + SPILL_WINDOW_MS) {
            androidScreen.watch = null;
        }
        return spill;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object leavePopup(MainScreenSpill.Arrival a, String pkg, Continuation<? super Spill> continuation) {
        C08541 c08541;
        AndroidScreen androidScreen;
        Object objNeedsUserWindow;
        MainScreenSpill.Arrival a2;
        String pkg2;
        Object objPopup;
        if (continuation instanceof C08541) {
            c08541 = (C08541) continuation;
            if ((c08541.label & Integer.MIN_VALUE) != 0) {
                c08541.label -= Integer.MIN_VALUE;
            } else {
                c08541 = new C08541(continuation);
            }
        } else {
            c08541 = new C08541(continuation);
        }
        Object $result = c08541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08541.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                c08541.L$0 = androidScreen;
                c08541.L$1 = a;
                c08541.L$2 = pkg;
                c08541.label = 1;
                objNeedsUserWindow = androidScreen.needsUserWindow(a, pkg, c08541);
                if (objNeedsUserWindow == coroutine_suspended) {
                    return coroutine_suspended;
                }
                a2 = a;
                pkg2 = pkg;
                if (((Boolean) objNeedsUserWindow).booleanValue()) {
                    return null;
                }
                c08541.L$0 = null;
                c08541.L$1 = null;
                c08541.L$2 = null;
                c08541.label = 2;
                objPopup = androidScreen.popup(a2, pkg2, c08541);
                if (objPopup == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (Spill) objPopup;
            case 1:
                pkg2 = (String) c08541.L$2;
                a2 = (MainScreenSpill.Arrival) c08541.L$1;
                androidScreen = (AndroidScreen) c08541.L$0;
                ResultKt.throwOnFailure($result);
                objNeedsUserWindow = $result;
                if (((Boolean) objNeedsUserWindow).booleanValue()) {
                    return null;
                }
                c08541.L$0 = null;
                c08541.L$1 = null;
                c08541.L$2 = null;
                c08541.label = 2;
                objPopup = androidScreen.popup(a2, pkg2, c08541);
                if (objPopup == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (Spill) objPopup;
            case 2:
                ResultKt.throwOnFailure($result);
                objPopup = $result;
                return (Spill) objPopup;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:44:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x0105  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0113  */
    /* JADX WARN: Code duplicated, block: B:62:0x0118  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object needsUserWindow(MainScreenSpill.Arrival a, String str, Continuation<? super Boolean> continuation) {
        C08581 c08581;
        AndroidScreen androidScreen;
        String pkg;
        ActivityInfo activityInfo;
        DisplayMetrics metrics;
        AccessibilityWindowInfo window;
        AndroidScreen androidScreen2;
        Object objM13175constructorimpl;
        String pkg2;
        AccessibilityWindowInfo accessibilityWindowInfo;
        AccessibilityWindowInfo settled;
        if (continuation instanceof C08581) {
            c08581 = (C08581) continuation;
            if ((c08581.label & Integer.MIN_VALUE) != 0) {
                c08581.label -= Integer.MIN_VALUE;
            } else {
                c08581 = new C08581(continuation);
            }
        } else {
            c08581 = new C08581(continuation);
        }
        C08581 c08582 = c08581;
        Object $result = c08582.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08582.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                pkg = str;
                if (androidScreen.isAuthenticatorUi(pkg)) {
                    return Boxing.boxBoolean(true);
                }
                String it = a.getTopActivity();
                if (it != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AndroidScreen $this$needsUserWindow_u24lambda_u24115_u24lambda_u24114 = androidScreen;
                        objM13175constructorimpl = Result.m13175constructorimpl($this$needsUserWindow_u24lambda_u24115_u24lambda_u24114.a11y.getPackageManager().getActivityInfo(new ComponentName(pkg, it), 0));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    activityInfo = (ActivityInfo) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                    break;
                } else {
                    activityInfo = null;
                }
                ActivityInfo activity = activityInfo;
                if (activity != null && (activity.flags & 32) != 0) {
                    return Boxing.boxBoolean(true);
                }
                metrics = androidScreen.a11y.getResources().getDisplayMetrics();
                AccessibilityWindowInfo window2 = androidScreen.topWindowOf(pkg);
                if (window2 != null) {
                    window = window2;
                    androidScreen2 = androidScreen;
                } else {
                    c08582.L$0 = androidScreen;
                    c08582.L$1 = pkg;
                    c08582.L$2 = metrics;
                    c08582.label = 1;
                    if (DelayKt.delay(300L, c08582) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    accessibilityWindowInfo = androidScreen.topWindowOf(pkg);
                    if (accessibilityWindowInfo == null) {
                        return Boxing.boxBoolean(false);
                    }
                    window = accessibilityWindowInfo;
                    androidScreen2 = androidScreen;
                }
                Intrinsics.checkNotNull(metrics);
                if (androidScreen2.isNarrow(window, metrics)) {
                    c08582.L$0 = androidScreen2;
                    c08582.L$1 = pkg;
                    c08582.L$2 = metrics;
                    c08582.label = 2;
                    if (DelayKt.delay(300L, c08582) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pkg2 = pkg;
                    settled = androidScreen2.topWindowOf(pkg2);
                    if (settled == null) {
                        return Boxing.boxBoolean(false);
                    }
                    Intrinsics.checkNotNull(metrics);
                    if (androidScreen2.isNarrow(settled, metrics)) {
                        return Boxing.boxBoolean(true);
                    }
                    window = settled;
                }
                return Boxing.boxBoolean(ScreenReader.INSTANCE.read(CollectionsKt.listOf(window), metrics.widthPixels, metrics.heightPixels).getPasswordField());
            case 1:
                metrics = (DisplayMetrics) c08582.L$2;
                pkg = (String) c08582.L$1;
                androidScreen = (AndroidScreen) c08582.L$0;
                ResultKt.throwOnFailure($result);
                accessibilityWindowInfo = androidScreen.topWindowOf(pkg);
                if (accessibilityWindowInfo == null) {
                    return Boxing.boxBoolean(false);
                }
                window = accessibilityWindowInfo;
                androidScreen2 = androidScreen;
                Intrinsics.checkNotNull(metrics);
                if (androidScreen2.isNarrow(window, metrics)) {
                    c08582.L$0 = androidScreen2;
                    c08582.L$1 = pkg;
                    c08582.L$2 = metrics;
                    c08582.label = 2;
                    if (DelayKt.delay(300L, c08582) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pkg2 = pkg;
                    settled = androidScreen2.topWindowOf(pkg2);
                    if (settled == null) {
                        return Boxing.boxBoolean(false);
                    }
                    Intrinsics.checkNotNull(metrics);
                    if (androidScreen2.isNarrow(settled, metrics)) {
                        return Boxing.boxBoolean(true);
                    }
                    window = settled;
                }
                return Boxing.boxBoolean(ScreenReader.INSTANCE.read(CollectionsKt.listOf(window), metrics.widthPixels, metrics.heightPixels).getPasswordField());
            case 2:
                metrics = (DisplayMetrics) c08582.L$2;
                pkg2 = (String) c08582.L$1;
                androidScreen2 = (AndroidScreen) c08582.L$0;
                ResultKt.throwOnFailure($result);
                settled = androidScreen2.topWindowOf(pkg2);
                if (settled == null) {
                    return Boxing.boxBoolean(false);
                }
                Intrinsics.checkNotNull(metrics);
                if (androidScreen2.isNarrow(settled, metrics)) {
                    return Boxing.boxBoolean(true);
                }
                window = settled;
                return Boxing.boxBoolean(ScreenReader.INSTANCE.read(CollectionsKt.listOf(window), metrics.widthPixels, metrics.heightPixels).getPasswordField());
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final AccessibilityWindowInfo topWindowOf(String pkg) {
        Object string;
        Object element$iv;
        CharSequence packageName;
        Iterable $this$firstOrNull$iv = ScreenReader.INSTANCE.contentWindows(this.a11y.windowsOn(0));
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            string = null;
            if (it.hasNext()) {
                element$iv = it.next();
                AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) element$iv;
                AccessibilityNodeInfo root = it2.getRoot();
                if (root != null && (packageName = root.getPackageName()) != null) {
                    string = packageName.toString();
                }
            }
            return (AccessibilityWindowInfo) string;
        } while (!Intrinsics.areEqual(string, pkg));
        string = element$iv;
        return (AccessibilityWindowInfo) string;
    }

    private final boolean isAuthenticatorUi(String pkg) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$isAuthenticatorUi_u24lambda_u24118 = this;
            Object[] authenticatorTypes = AccountManager.get($this$isAuthenticatorUi_u24lambda_u24118.a11y).getAuthenticatorTypes();
            Intrinsics.checkNotNullExpressionValue(authenticatorTypes, "getAuthenticatorTypes(...)");
            Object[] $this$mapNotNull$iv = authenticatorTypes;
            Collection destination$iv$iv = new ArrayList();
            int length = $this$mapNotNull$iv.length;
            int i = 0;
            while (i < length) {
                Object element$iv$iv$iv = $this$mapNotNull$iv[i];
                AuthenticatorDescription it = (AuthenticatorDescription) element$iv$iv$iv;
                AndroidScreen $this$isAuthenticatorUi_u24lambda_u24119 = $this$isAuthenticatorUi_u24lambda_u24118;
                String str = it.packageName;
                if (str != null) {
                    destination$iv$iv.add(str);
                }
                i++;
                $this$isAuthenticatorUi_u24lambda_u24118 = $this$isAuthenticatorUi_u24lambda_u24119;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.toSet((List) destination$iv$iv));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Set setEmptySet = SetsKt.emptySet();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = setEmptySet;
        }
        Set<String> set = (Set) objM13175constructorimpl;
        if (!set.contains(pkg)) {
            return false;
        }
        Intent launcher = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(pkg);
        Intrinsics.checkNotNullExpressionValue(launcher, "setPackage(...)");
        try {
            Result.Companion companion3 = Result.INSTANCE;
            AndroidScreen $this$isAuthenticatorUi_u24lambda_u241110 = this;
            List<ResolveInfo> listQueryIntentActivities = $this$isAuthenticatorUi_u24lambda_u241110.a11y.getPackageManager().queryIntentActivities(launcher, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
            objM13175constructorimpl2 = Result.m13175constructorimpl(Boolean.valueOf(listQueryIntentActivities.isEmpty() ? false : true));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = true;
        }
        boolean hasLauncher = ((Boolean) objM13175constructorimpl2).booleanValue();
        return MainScreenSpill.INSTANCE.authenticatorUi(pkg, set, hasLauncher);
    }

    private final boolean isNarrow(AccessibilityWindowInfo window, DisplayMetrics metrics) {
        Rect bounds = new Rect();
        window.getBoundsInScreen(bounds);
        return ((float) bounds.width()) < ((float) metrics.widthPixels) * 0.8f || ((float) bounds.height()) < ((float) metrics.heightPixels) * 0.8f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object popup(MainScreenSpill.Arrival a, String pkg, Continuation<? super Spill> continuation) {
        C08651 c08651;
        String strAppLabel;
        Object objInProfileOf;
        int i;
        String str;
        if (continuation instanceof C08651) {
            c08651 = (C08651) continuation;
            if ((c08651.label & Integer.MIN_VALUE) != 0) {
                c08651.label -= Integer.MIN_VALUE;
            } else {
                c08651 = new C08651(continuation);
            }
        } else {
            c08651 = new C08651(continuation);
        }
        Object $result = c08651.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08651.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                strAppLabel = appLabel(pkg);
                int userId = a.getUserId();
                c08651.L$0 = pkg;
                c08651.L$1 = strAppLabel;
                c08651.I$0 = 0;
                c08651.label = 1;
                objInProfileOf = inProfileOf(pkg, userId, c08651);
                if (objInProfileOf == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = 0;
                str = pkg;
                break;
                break;
            case 1:
                i = c08651.I$0;
                String str2 = (String) c08651.L$1;
                String str3 = (String) c08651.L$0;
                ResultKt.throwOnFailure($result);
                strAppLabel = str2;
                str = str3;
                objInProfileOf = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return new Spill(new OpenedElsewhere(str, strAppLabel, i != 0, (String) objInProfileOf, false, false, false, true, 112, null), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object leaveForUser(MainScreenSpill.Arrival arrival, String str, Watch watch, Continuation<? super Spill> continuation) {
        C08531 c08531;
        AndroidScreen androidScreen;
        String pkg;
        MainScreenSpill.Arrival a;
        Watch w;
        boolean system;
        LaunchChoice launchChoice;
        String pkg2;
        MainScreenSpill.Arrival a2;
        AndroidScreen androidScreen2;
        Object objMainChooser;
        boolean system2;
        LaunchChoice choice;
        MainScreenSpill mainScreenSpill;
        boolean z;
        String strAppLabel;
        List<ChoiceOption> options;
        ChoiceOption choiceOption;
        if (continuation instanceof C08531) {
            c08531 = (C08531) continuation;
            if ((c08531.label & Integer.MIN_VALUE) != 0) {
                c08531.label -= Integer.MIN_VALUE;
            } else {
                c08531 = new C08531(continuation);
            }
        } else {
            c08531 = new C08531(continuation);
        }
        Object $result = c08531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08531.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                pkg = str;
                a = arrival;
                w = watch;
                system = androidScreen.isSystemPackage(pkg);
                if (system) {
                    c08531.L$0 = androidScreen;
                    c08531.L$1 = a;
                    c08531.L$2 = pkg;
                    c08531.L$3 = w;
                    c08531.Z$0 = system;
                    c08531.label = 1;
                    objMainChooser = androidScreen.mainChooser(pkg, c08531);
                    if (objMainChooser == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    system2 = system;
                    launchChoice = (LaunchChoice) objMainChooser;
                    system = system2;
                    pkg2 = pkg;
                    a2 = a;
                    androidScreen2 = androidScreen;
                } else {
                    launchChoice = null;
                    pkg2 = pkg;
                    a2 = a;
                    androidScreen2 = androidScreen;
                }
                choice = launchChoice;
                mainScreenSpill = MainScreenSpill.INSTANCE;
                if (system) {
                    z = true;
                } else {
                    z = false;
                }
                if (mainScreenSpill.handling(z, androidScreen2.getSystemPickers().contains(pkg2), choice != null) != MainScreenSpill.Handling.LeaveForUser) {
                    return null;
                }
                if (choice != null || (options = choice.getOptions()) == null || (choiceOption = (ChoiceOption) CollectionsKt.firstOrNull((List) options)) == null || (strAppLabel = choiceOption.getLabel()) == null) {
                    strAppLabel = androidScreen2.appLabel(pkg2);
                }
                String app = strAppLabel;
                androidScreen2._userPick.setValue(new UserPick(a2.getTaskId(), pkg2, app, w.getTopBefore(), w.getAgentTopBefore(), a2.getAt()));
                return new Spill(new OpenedElsewhere(pkg2, app, false, null, true, false, false, false, 232, null), choice);
            case 1:
                system2 = c08531.Z$0;
                w = (Watch) c08531.L$3;
                pkg = (String) c08531.L$2;
                a = (MainScreenSpill.Arrival) c08531.L$1;
                androidScreen = (AndroidScreen) c08531.L$0;
                ResultKt.throwOnFailure($result);
                objMainChooser = $result;
                launchChoice = (LaunchChoice) objMainChooser;
                system = system2;
                pkg2 = pkg;
                a2 = a;
                androidScreen2 = androidScreen;
                choice = launchChoice;
                mainScreenSpill = MainScreenSpill.INSTANCE;
                if (system) {
                    z = true;
                } else {
                    z = false;
                }
                if (mainScreenSpill.handling(z, androidScreen2.getSystemPickers().contains(pkg2), choice != null) != MainScreenSpill.Handling.LeaveForUser) {
                    return null;
                }
                if (choice != null) {
                    strAppLabel = androidScreen2.appLabel(pkg2);
                } else {
                    strAppLabel = androidScreen2.appLabel(pkg2);
                }
                String app2 = strAppLabel;
                androidScreen2._userPick.setValue(new UserPick(a2.getTaskId(), pkg2, app2, w.getTopBefore(), w.getAgentTopBefore(), a2.getAt()));
                return new Spill(new OpenedElsewhere(pkg2, app2, false, null, true, false, false, false, 232, null), choice);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:27|(1:29)|30|64|31|35|(1:37)|38|(2:46|(1:48)(7:49|50|(1:52)(2:53|(1:55)(2:56|57))|58|(1:60)(1:61)|62|63))(11:42|(1:44)|45|64|31|35|(1:37)|38|(1:40)|46|(1:48)(7:49|50|(1:52)(2:53|(1:55)(2:56|57))|58|(1:60)(1:61)|62|63))) */
    /* JADX WARN: Code duplicated, block: B:37:0x013f  */
    /* JADX WARN: Code duplicated, block: B:40:0x014c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0180 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0181  */
    /* JADX WARN: Code duplicated, block: B:52:0x018f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0192  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0129, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x012a, code lost:
    
        r7 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m13175constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0167 -> B:45:0x016a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object pullBack(MainScreenSpill.Arrival arrival, String pkg, boolean z, Continuation<? super Spill> continuation) {
        C08671 c08671;
        MainScreenSpill.Arrival a;
        boolean byUser;
        Object objM13175constructorimpl;
        String pkg2;
        AndroidScreen androidScreen;
        long deadline;
        Object objM13175constructorimpl2;
        Integer numBoxInt;
        boolean z2;
        MainScreenSpill.Arrival a2;
        boolean byUser2;
        AndroidScreen androidScreen2;
        String pkg3;
        Object objInProfileOf;
        String pkg4;
        String str;
        boolean z3;
        if (continuation instanceof C08671) {
            c08671 = (C08671) continuation;
            if ((c08671.label & Integer.MIN_VALUE) != 0) {
                c08671.label -= Integer.MIN_VALUE;
            } else {
                c08671 = new C08671(continuation);
            }
        } else {
            c08671 = new C08671(continuation);
        }
        C08671 c08672 = c08671;
        Object $result = c08672.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08672.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                a = arrival;
                byUser = z;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AndroidScreen $this$pullBack_u24lambda_u24120 = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean($this$pullBack_u24lambda_u24120.shell.moveTask(a.getTaskId(), $this$pullBack_u24lambda_u24120.getDisplayId())));
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = boolBoxBoolean;
                }
                if (!((Boolean) objM13175constructorimpl).booleanValue()) {
                    Log.w(TAG, "could not move task " + a.getTaskId() + " (" + pkg + ") from the main screen");
                    return null;
                }
                this.adopted.add(Boxing.boxInt(a.getTaskId()));
                if (this.checkOtherTasks) {
                    this.reserve.invoke(pkg);
                }
                pkg2 = pkg;
                androidScreen = this;
                deadline = SystemClock.uptimeMillis() + 5000;
                Result.Companion companion3 = Result.INSTANCE;
                AndroidScreen $this$pullBack_u24lambda_u24121 = androidScreen;
                objM13175constructorimpl2 = Result.m13175constructorimpl(Boxing.boxInt($this$pullBack_u24lambda_u24121.shell.topTaskId($this$pullBack_u24lambda_u24121.getDisplayId())));
                numBoxInt = Boxing.boxInt(-1);
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = numBoxInt;
                }
                if (((Number) objM13175constructorimpl2).intValue() != a.getTaskId() || SystemClock.uptimeMillis() >= deadline) {
                    z2 = true;
                    c08672.L$0 = androidScreen;
                    c08672.L$1 = a;
                    c08672.L$2 = pkg2;
                    c08672.Z$0 = byUser;
                    c08672.label = 2;
                    if (androidScreen.waitStable(2000L, c08672) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    a2 = a;
                    byUser2 = byUser;
                    androidScreen2 = androidScreen;
                    pkg3 = pkg2;
                    if (androidScreen2.isSystemPackage(pkg3)) {
                        str = null;
                    } else {
                        int userId = a2.getUserId();
                        c08672.L$0 = androidScreen2;
                        c08672.L$1 = pkg3;
                        c08672.L$2 = null;
                        c08672.Z$0 = byUser2;
                        c08672.label = 3;
                        objInProfileOf = androidScreen2.inProfileOf(pkg3, userId, c08672);
                        if (objInProfileOf == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        pkg4 = pkg3;
                        $result = objInProfileOf;
                        str = (String) $result;
                        pkg3 = pkg4;
                    }
                    String strAppLabel = androidScreen2.appLabel(pkg3);
                    if (byUser2) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    return new Spill(new OpenedElsewhere(pkg3, strAppLabel, true, str, false, false, z3, false, 176, null), null);
                }
                c08672.L$0 = androidScreen;
                c08672.L$1 = a;
                c08672.L$2 = pkg2;
                c08672.Z$0 = byUser;
                c08672.J$0 = deadline;
                c08672.label = 1;
                if (DelayKt.delay(100L, c08672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Result.Companion companion4 = Result.INSTANCE;
                AndroidScreen $this$pullBack_u24lambda_u24122 = androidScreen;
                objM13175constructorimpl2 = Result.m13175constructorimpl(Boxing.boxInt($this$pullBack_u24lambda_u24122.shell.topTaskId($this$pullBack_u24lambda_u24122.getDisplayId())));
                numBoxInt = Boxing.boxInt(-1);
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = numBoxInt;
                }
                if (((Number) objM13175constructorimpl2).intValue() != a.getTaskId()) {
                }
                z2 = true;
                c08672.L$0 = androidScreen;
                c08672.L$1 = a;
                c08672.L$2 = pkg2;
                c08672.Z$0 = byUser;
                c08672.label = 2;
                if (androidScreen.waitStable(2000L, c08672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                a2 = a;
                byUser2 = byUser;
                androidScreen2 = androidScreen;
                pkg3 = pkg2;
                if (androidScreen2.isSystemPackage(pkg3)) {
                    str = null;
                } else {
                    int userId2 = a2.getUserId();
                    c08672.L$0 = androidScreen2;
                    c08672.L$1 = pkg3;
                    c08672.L$2 = null;
                    c08672.Z$0 = byUser2;
                    c08672.label = 3;
                    objInProfileOf = androidScreen2.inProfileOf(pkg3, userId2, c08672);
                    if (objInProfileOf == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pkg4 = pkg3;
                    $result = objInProfileOf;
                    str = (String) $result;
                    pkg3 = pkg4;
                }
                String strAppLabel2 = androidScreen2.appLabel(pkg3);
                if (byUser2) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                return new Spill(new OpenedElsewhere(pkg3, strAppLabel2, true, str, false, false, z3, false, 176, null), null);
            case 1:
                deadline = c08672.J$0;
                boolean byUser3 = c08672.Z$0;
                String pkg5 = (String) c08672.L$2;
                MainScreenSpill.Arrival a3 = (MainScreenSpill.Arrival) c08672.L$1;
                androidScreen = (AndroidScreen) c08672.L$0;
                ResultKt.throwOnFailure($result);
                pkg2 = pkg5;
                a = a3;
                byUser = byUser3;
                Result.Companion companion5 = Result.INSTANCE;
                AndroidScreen $this$pullBack_u24lambda_u24123 = androidScreen;
                objM13175constructorimpl2 = Result.m13175constructorimpl(Boxing.boxInt($this$pullBack_u24lambda_u24123.shell.topTaskId($this$pullBack_u24lambda_u24123.getDisplayId())));
                numBoxInt = Boxing.boxInt(-1);
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = numBoxInt;
                }
                if (((Number) objM13175constructorimpl2).intValue() != a.getTaskId()) {
                    break;
                }
                z2 = true;
                c08672.L$0 = androidScreen;
                c08672.L$1 = a;
                c08672.L$2 = pkg2;
                c08672.Z$0 = byUser;
                c08672.label = 2;
                if (androidScreen.waitStable(2000L, c08672) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                a2 = a;
                byUser2 = byUser;
                androidScreen2 = androidScreen;
                pkg3 = pkg2;
                if (androidScreen2.isSystemPackage(pkg3)) {
                    str = null;
                } else {
                    int userId3 = a2.getUserId();
                    c08672.L$0 = androidScreen2;
                    c08672.L$1 = pkg3;
                    c08672.L$2 = null;
                    c08672.Z$0 = byUser2;
                    c08672.label = 3;
                    objInProfileOf = androidScreen2.inProfileOf(pkg3, userId3, c08672);
                    if (objInProfileOf == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pkg4 = pkg3;
                    $result = objInProfileOf;
                    str = (String) $result;
                    pkg3 = pkg4;
                }
                String strAppLabel3 = androidScreen2.appLabel(pkg3);
                if (byUser2) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                return new Spill(new OpenedElsewhere(pkg3, strAppLabel3, true, str, false, false, z3, false, 176, null), null);
            case 2:
                byUser2 = c08672.Z$0;
                String pkg6 = (String) c08672.L$2;
                a2 = (MainScreenSpill.Arrival) c08672.L$1;
                AndroidScreen androidScreen3 = (AndroidScreen) c08672.L$0;
                ResultKt.throwOnFailure($result);
                pkg3 = pkg6;
                androidScreen2 = androidScreen3;
                z2 = true;
                if (androidScreen2.isSystemPackage(pkg3)) {
                    str = null;
                } else {
                    int userId4 = a2.getUserId();
                    c08672.L$0 = androidScreen2;
                    c08672.L$1 = pkg3;
                    c08672.L$2 = null;
                    c08672.Z$0 = byUser2;
                    c08672.label = 3;
                    objInProfileOf = androidScreen2.inProfileOf(pkg3, userId4, c08672);
                    if (objInProfileOf == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pkg4 = pkg3;
                    $result = objInProfileOf;
                    str = (String) $result;
                    pkg3 = pkg4;
                }
                String strAppLabel4 = androidScreen2.appLabel(pkg3);
                if (byUser2) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                return new Spill(new OpenedElsewhere(pkg3, strAppLabel4, true, str, false, false, z3, false, 176, null), null);
            case 3:
                byUser2 = c08672.Z$0;
                String pkg7 = (String) c08672.L$1;
                androidScreen2 = (AndroidScreen) c08672.L$0;
                ResultKt.throwOnFailure($result);
                pkg4 = pkg7;
                z2 = true;
                str = (String) $result;
                pkg3 = pkg4;
                String strAppLabel5 = androidScreen2.appLabel(pkg3);
                if (byUser2) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                return new Spill(new OpenedElsewhere(pkg3, strAppLabel5, true, str, false, false, z3, false, 176, null), null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    static /* synthetic */ Object pullBack$default(AndroidScreen androidScreen, MainScreenSpill.Arrival arrival, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return androidScreen.pullBack(arrival, str, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ba A[LOOP:2: B:30:0x00b4->B:32:0x00ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object mainChooser(String pkg, Continuation<? super LaunchChoice> continuation) {
        C08561 c08561;
        AndroidScreen androidScreen;
        Object element$iv;
        AccessibilityWindowInfo w;
        Collection destination$iv$iv;
        ArrayList arrayList;
        Object objOtherProfiles;
        String pkg2;
        List<UiElement> list;
        AccessibilityNodeInfo root;
        CharSequence packageName;
        List<ChoiceOption> listOptions;
        if (continuation instanceof C08561) {
            c08561 = (C08561) continuation;
            if ((c08561.label & Integer.MIN_VALUE) != 0) {
                c08561.label -= Integer.MIN_VALUE;
            } else {
                c08561 = new C08561(continuation);
            }
        } else {
            c08561 = new C08561(continuation);
        }
        Object $result = c08561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08561.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                Iterable $this$firstOrNull$iv = ScreenReader.INSTANCE.contentWindows(androidScreen.a11y.windowsOn(0));
                Iterator it = $this$firstOrNull$iv.iterator();
                do {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) element$iv;
                        root = it2.getRoot();
                    } else {
                        element$iv = null;
                    }
                    w = (AccessibilityWindowInfo) element$iv;
                    if (w == null) {
                        return null;
                    }
                    Iterable $this$map$iv = ScreenReader.INSTANCE.read(CollectionsKt.listOf(w), androidScreen.display.getWidth(), androidScreen.display.getHeight()).getEntries();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        NodeEntry it3 = (NodeEntry) item$iv$iv;
                        destination$iv$iv.add(it3.getElement());
                    }
                    arrayList = (List) destination$iv$iv;
                    c08561.L$0 = androidScreen;
                    c08561.L$1 = pkg;
                    c08561.L$2 = arrayList;
                    c08561.label = 1;
                    objOtherProfiles = androidScreen.otherProfiles(c08561);
                    if (objOtherProfiles == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pkg2 = pkg;
                    list = arrayList;
                    break;
                } while (!Intrinsics.areEqual((root == null || (packageName = root.getPackageName()) == null) ? null : packageName.toString(), pkg));
                w = (AccessibilityWindowInfo) element$iv;
                if (w == null) {
                    return null;
                }
                Iterable $this$map$iv2 = ScreenReader.INSTANCE.read(CollectionsKt.listOf(w), androidScreen.display.getWidth(), androidScreen.display.getHeight()).getEntries();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                while (r9.hasNext()) {
                    NodeEntry it4 = (NodeEntry) item$iv$iv;
                    destination$iv$iv.add(it4.getElement());
                }
                arrayList = (List) destination$iv$iv;
                c08561.L$0 = androidScreen;
                c08561.L$1 = pkg;
                c08561.L$2 = arrayList;
                c08561.label = 1;
                objOtherProfiles = androidScreen.otherProfiles(c08561);
                if (objOtherProfiles == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pkg2 = pkg;
                list = arrayList;
                break;
                break;
            case 1:
                list = (List) c08561.L$2;
                pkg2 = (String) c08561.L$1;
                androidScreen = (AndroidScreen) c08561.L$0;
                ResultKt.throwOnFailure($result);
                objOtherProfiles = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        for (Map.Entry entry : ((Map) objOtherProfiles).entrySet()) {
            String app = (String) entry.getKey();
            List<String> list2 = (List) entry.getValue();
            String label = androidScreen.appLabel(app);
            if (label != null && (listOptions = LaunchChooser.INSTANCE.options(label, list, list2)) != null) {
                return new LaunchChoice(pkg2, listOptions);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitUserPick$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/cap/phone/a11y/AndroidScreen$PickResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$awaitUserPick$2", f = "AndroidScreen.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 4, 4, 4, 5, 6, 6, 6, 6}, l = {1720, 1731, 1731, 1734, 1741, 1743, 1748}, m = "invokeSuspend", n = {"$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "opened", "pkg", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "opened", "pkg", "$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "top", "pkg", "$this$withContext", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "gone", "deadline"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "I$0", "L$0", "L$0", "L$1", "J$0", "J$1"})
    static final class C08332 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PickResult>, Object> {
        int I$0;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C08332(Continuation<? super C08332> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08332 c08332 = AndroidScreen.this.new C08332(continuation);
            c08332.L$0 = obj;
            return c08332;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PickResult> continuation) {
            return ((C08332) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:43:0x00f5 A[Catch: all -> 0x0442, TRY_LEAVE, TryCatch #1 {all -> 0x0442, blocks: (B:90:0x0232, B:92:0x023a, B:103:0x027d, B:135:0x0335, B:140:0x0352, B:143:0x0359, B:145:0x035d, B:146:0x0361, B:151:0x0385, B:154:0x0391, B:158:0x03ab, B:150:0x037b, B:139:0x0348, B:33:0x00bb, B:38:0x00e0, B:41:0x00eb, B:43:0x00f5, B:48:0x0114, B:47:0x010b, B:52:0x0128, B:56:0x0142, B:37:0x00d6, B:53:0x012e, B:34:0x00bd, B:136:0x0337, B:44:0x00f7, B:147:0x0366), top: B:179:0x00bb, inners: #0, #2, #4, #6, #7 }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0126 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v10 */
        /* JADX WARN: Type inference failed for: r14v11 */
        /* JADX WARN: Type inference failed for: r14v17 */
        /* JADX WARN: Type inference failed for: r14v7, types: [java.lang.Comparable] */
        /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Comparable] */
        /* JADX WARN: Type inference failed for: r14v9 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:165:0x0401 -> B:167:0x0404). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0124 -> B:51:0x0127). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r32) {
            /*
                Method dump skipped, instruction units count: 1124
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.C08332.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object awaitUserPick(Continuation<? super PickResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C08332(null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$afterUserStep$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$afterUserStep$2", f = "AndroidScreen.kt", i = {}, l = {1760}, m = "invokeSuspend", n = {}, s = {})
    static final class C08272 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PickResult.NeedsUser $r;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08272(PickResult.NeedsUser needsUser, Continuation<? super C08272> continuation) {
            super(2, continuation);
            this.$r = needsUser;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08272 c08272 = AndroidScreen.this.new C08272(this.$r, continuation);
            c08272.L$0 = obj;
            return c08272;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08272) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00ae  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            Spill moved;
            Object $result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    AndroidScreen androidScreen = AndroidScreen.this;
                    PickResult.NeedsUser needsUser = this.$r;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt(androidScreen.shell.displayOfTask(needsUser.getTaskId())));
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Integer numBoxInt = Boxing.boxInt(-1);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = numBoxInt;
                    }
                    boolean still = ((Number) objM13175constructorimpl).intValue() == 0;
                    if (still) {
                        this.label = 1;
                        $result = AndroidScreen.this.pullBack(new MainScreenSpill.Arrival(this.$r.getTaskId(), this.$r.getPackageName(), this.$r.getUserId(), 0L, 0, false, true, 0, null, 256, null), this.$r.getPackageName(), true, this);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        moved = (Spill) $result;
                    } else {
                        moved = null;
                    }
                    AndroidScreen androidScreen2 = AndroidScreen.this;
                    if (moved == null) {
                        moved = new Spill(new OpenedElsewhere(this.$r.getPackageName(), this.$r.getApp(), false, null, false, false, true, false, 184, null), null);
                    }
                    androidScreen2.pendingReport = moved;
                    return Unit.INSTANCE;
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    moved = (Spill) $result;
                    AndroidScreen androidScreen3 = AndroidScreen.this;
                    if (moved == null) {
                        moved = new Spill(new OpenedElsewhere(this.$r.getPackageName(), this.$r.getApp(), false, null, false, false, true, false, 184, null), null);
                    }
                    androidScreen3.pendingReport = moved;
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object afterUserStep(PickResult.NeedsUser r, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C08272(r, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:121:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:? A[LOOP:1: B:53:0x010a->B:122:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01ab -> B:97:0x01ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object needsUser(java.lang.String r22, kotlin.coroutines.Continuation<? super java.lang.Boolean> r23) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.needsUser(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object adoptFromAdopted(Watch w, Continuation<? super String> continuation) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        if (w == null || !this.adopted.contains(Boxing.boxInt(w.getAgentTopBefore()))) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$adoptFromAdopted_u24lambda_u24131 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt($this$adoptFromAdopted_u24lambda_u24131.shell.topTaskId($this$adoptFromAdopted_u24lambda_u24131.getDisplayId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Integer numBoxInt = Boxing.boxInt(-1);
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = numBoxInt;
        }
        int top = ((Number) objM13175constructorimpl).intValue();
        if (top >= 0 && top != w.getAgentTopBefore() && !this.adopted.contains(Boxing.boxInt(top))) {
            TargetApp value = this._target.getValue();
            boolean z = false;
            if (value != null && top == value.getTaskId()) {
                z = true;
            }
            if (!z) {
                this.adopted.add(Boxing.boxInt(top));
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    AndroidScreen $this$adoptFromAdopted_u24lambda_u24132 = this;
                    objM13175constructorimpl2 = Result.m13175constructorimpl($this$adoptFromAdopted_u24lambda_u24132.shell.packageOfTask(top));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = null;
                }
                String pkg = (String) objM13175constructorimpl2;
                if (pkg == null) {
                    return null;
                }
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    AndroidScreen $this$adoptFromAdopted_u24lambda_u24133 = this;
                    objM13175constructorimpl3 = Result.m13175constructorimpl(Boxing.boxInt($this$adoptFromAdopted_u24lambda_u24133.shell.userOfTask(top)));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                Integer numBoxInt2 = Boxing.boxInt(-1);
                if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                    objM13175constructorimpl3 = numBoxInt2;
                }
                return inProfileOf(pkg, ((Number) objM13175constructorimpl3).intValue(), continuation);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object inProfileOf(String pkg, int userId, Continuation<? super String> continuation) {
        C08511 c08511;
        Object objOtherProfiles;
        String pkg2;
        int userId2;
        if (continuation instanceof C08511) {
            c08511 = (C08511) continuation;
            if ((c08511.label & Integer.MIN_VALUE) != 0) {
                c08511.label -= Integer.MIN_VALUE;
            } else {
                c08511 = new C08511(continuation);
            }
        } else {
            c08511 = new C08511(continuation);
        }
        Object $result = c08511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08511.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (userId < 0) {
                    return null;
                }
                c08511.L$0 = pkg;
                c08511.I$0 = userId;
                c08511.label = 1;
                objOtherProfiles = otherProfiles(c08511);
                if (objOtherProfiles == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pkg2 = pkg;
                userId2 = userId;
                break;
                break;
            case 1:
                userId2 = c08511.I$0;
                pkg2 = (String) c08511.L$0;
                ResultKt.throwOnFailure($result);
                objOtherProfiles = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Map) objOtherProfiles).containsKey(pkg2)) {
            return userId2 == Companion.getMyUser() ? "main" : "other";
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MainScreenSpill.Arrival> parseArrivals(Bundle b) {
        int[] tasks = b.getIntArray(MainScreenWatch.KEY_TASK);
        if (tasks == null) {
            return CollectionsKt.emptyList();
        }
        String[] packages = b.getStringArray(MainScreenWatch.KEY_PACKAGE);
        int[] users = b.getIntArray("user");
        long[] at = b.getLongArray(MainScreenWatch.KEY_AT);
        int[] from = b.getIntArray(MainScreenWatch.KEY_FROM);
        boolean[] same = b.getBooleanArray(MainScreenWatch.KEY_SAME_TASK);
        boolean[] standard = b.getBooleanArray(MainScreenWatch.KEY_STANDARD);
        String[] activity = b.getStringArray(MainScreenWatch.KEY_ACTIVITY);
        int[] now = b.getIntArray(MainScreenWatch.KEY_NOW);
        if (packages == null || users == null || at == null || from == null || same == null || standard == null || now == null) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = ArraysKt.getIndices(tasks);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            Iterable $this$map$iv2 = $this$map$iv;
            destination$iv$iv.add(new MainScreenSpill.Arrival(tasks[item$iv$iv], packages[item$iv$iv], users[item$iv$iv], at[item$iv$iv], from[item$iv$iv], same[item$iv$iv], standard[item$iv$iv], now[item$iv$iv], activity != null ? (String) ArraysKt.getOrNull(activity, item$iv$iv) : null));
            $this$map$iv = $this$map$iv2;
        }
        return (List) destination$iv$iv;
    }

    private final String hintLateSpill(OpenedElsewhere o) {
        String copy;
        String app = o.getApp();
        if (app == null) {
            app = o.getPackageName();
        }
        String name = app + " (" + o.getPackageName() + ")";
        String inProfile = o.getInProfile();
        if (Intrinsics.areEqual(inProfile, "other")) {
            copy = " It is the other copy of the app (clone or other profile): if the user did not ask for that copy, go back and pick the other option.";
        } else {
            copy = Intrinsics.areEqual(inProfile, "main") ? " It is the main copy of the app." : "";
        }
        if (o.getClosed()) {
            return "The user closed the system's question on their screen without picking, so nothing was opened. Decide what to do next; do not simply repeat the action.";
        }
        if (o.getByUser() && !o.getPulledBack()) {
            return name + " needed the user; they handled it on their own screen and tapped continue, and it has closed. Observe before acting.";
        }
        if (o.getByUser()) {
            return name + " needed the user; they handled it on their own screen and tapped continue. It is now in front on Omega's screen. Observe before acting.";
        }
        if (o.getNeedsUser() && o.getOnUserScreen()) {
            return "It was " + name + ": a popup on the user's screen that needs them (a sign-in, verification or confirmation step). It was left there on purpose; do not repeat the action. Call hand_to_user so they can finish it, then observe before acting.";
        }
        return o.getPulledBack() ? "It was " + name + ", now in front on Omega's screen." + copy + " Observe before acting." : "It was " + name + ", which the user is using on their own screen, so it was left there. Do not repeat the previous action: call hand_to_user with reason other so the user can do that step there, or wait and try again later.";
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$4, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        AnonymousClass4() {
            super(0, SystemClock.class, "uptimeMillis", "uptimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(SystemClock.uptimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitChange(EventClock clock, final long beforeTree, int[] beforeFrame, Continuation<? super Boolean> continuation) {
        return ChangeWait.INSTANCE.awaitStableChange(AnonymousClass4.INSTANCE, new AnonymousClass5(null), new AnonymousClass6(this), new AnonymousClass7(clock), new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidScreen.awaitChange$lambda$135(this.f$0, beforeTree));
            }
        }, beforeFrame, continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$5, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$5", f = "AndroidScreen.kt", i = {}, l = {1845}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass5 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        /* synthetic */ long J$0;
        int label;

        AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(continuation);
            anonymousClass5.J$0 = ((Number) obj).longValue();
            return anonymousClass5;
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((AnonymousClass5) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    long it = this.J$0;
                    this.label = 1;
                    if (DelayKt.delay(it, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$6, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function0<int[]> {
        AnonymousClass6(Object obj) {
            super(0, obj, AndroidScreen.class, "frameSignature", "frameSignature()[I", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final int[] invoke() {
            return ((AndroidScreen) this.receiver).frameSignature();
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$awaitChange$7, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function0<Long> {
        AnonymousClass7(Object obj) {
            super(0, obj, EventClock.class, "quietForMs", "quietForMs()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(((EventClock) this.receiver).quietForMs());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean awaitChange$lambda$135(AndroidScreen this$0, long $beforeTree) {
        return this$0.treeHash() != $beforeTree;
    }

    private final AppSwitch.Switch switchedTo() {
        Set<String> systemPickers;
        final TargetApp target = this._target.getValue();
        AppSwitch appSwitch = AppSwitch.INSTANCE;
        String str = this.targetPackage;
        String str2 = ScreenReader.INSTANCE.topPackage(windows());
        Function0<Boolean> function0 = new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidScreen.switchedTo$lambda$137(this.f$0, target));
            }
        };
        String it = this.chooserPackage;
        if (it == null || (systemPickers = SetsKt.plus(getSystemPickers(), it)) == null) {
            systemPickers = getSystemPickers();
        }
        return appSwitch.switchedTo(str, str2, function0, systemPickers, new Function1() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AndroidScreen.switchedTo$lambda$139(this.f$0, (String) obj));
            }
        }, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(AndroidScreen.switchedTo$lambda$143(target, this));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean switchedTo$lambda$137(AndroidScreen this$0, TargetApp $target) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(this$0.shell.topTaskId(this$0.getDisplayId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        int top = ((Number) objM13175constructorimpl).intValue();
        return top >= 0 && (($target != null && $target.getTaskId() == top) || this$0.adopted.contains(Integer.valueOf(top)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean switchedTo$lambda$139(AndroidScreen this$0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it, this$0.getSettingsPackage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    public static final boolean switchedTo$lambda$143(TargetApp $target, AndroidScreen this$0) {
        Object objM13175constructorimpl;
        boolean z;
        int it;
        if ($target == null || $target.getUserId() < 0) {
            return false;
        }
        if ($target.getUserId() == Companion.getMyUser() && !this$0.copiedPackages.contains($target.getPackageName())) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(this$0.shell.topTaskId(this$0.getDisplayId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        int top = ((Number) objM13175constructorimpl).intValue();
        if (top < 0 || top == $target.getTaskId() || this$0.adopted.contains(Integer.valueOf(top))) {
            z = false;
        } else {
            int it2 = this$0.userOf(top);
            if (it2 < 0 || it2 == $target.getUserId()) {
                it = 0;
            } else {
                it = 1;
            }
            if (it == 0) {
                z = false;
            } else {
                z = true;
            }
        }
        if (!z) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object adoptTargetTask(Continuation<? super String> continuation) {
        Object objM13175constructorimpl;
        TargetApp t = this._target.getValue();
        if (t == null || t.getTaskId() >= 0 || !Intrinsics.areEqual(foregroundTaskPackage(), t.getPackageName())) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$adoptTargetTask_u24lambda_u24144 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxInt($this$adoptTargetTask_u24lambda_u24144.shell.topTaskId($this$adoptTargetTask_u24lambda_u24144.getDisplayId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Integer numBoxInt = Boxing.boxInt(-1);
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = numBoxInt;
        }
        int task = ((Number) objM13175constructorimpl).intValue();
        if (task < 0) {
            return null;
        }
        int user = userOf(task);
        this._target.setValue(new TargetApp(t.getPackageName(), task, user));
        return inProfileOf(t.getPackageName(), user, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object ok(Boolean changed, String relocatedTo, Verification verification, String hint, boolean secret, Spill spill, String str, Continuation<? super ActionResult.Ok> continuation) {
        C08601 c08601;
        AndroidScreen androidScreen;
        Spill spill2;
        String inProfile;
        Object objAdoptTargetTask;
        String hint2;
        Verification verification2;
        Boolean bool;
        boolean secret2;
        String relocatedTo2;
        String profile;
        if (continuation instanceof C08601) {
            c08601 = (C08601) continuation;
            if ((c08601.label & Integer.MIN_VALUE) != 0) {
                c08601.label -= Integer.MIN_VALUE;
            } else {
                c08601 = new C08601(continuation);
            }
        } else {
            c08601 = new C08601(continuation);
        }
        Object $result = c08601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08601.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                spill2 = spill;
                inProfile = str;
                c08601.L$0 = androidScreen;
                c08601.L$1 = changed;
                c08601.L$2 = relocatedTo;
                c08601.L$3 = verification;
                c08601.L$4 = hint;
                c08601.L$5 = spill2;
                c08601.L$6 = inProfile;
                c08601.Z$0 = secret;
                c08601.label = 1;
                objAdoptTargetTask = androidScreen.adoptTargetTask(c08601);
                if (objAdoptTargetTask == coroutine_suspended) {
                    return coroutine_suspended;
                }
                hint2 = hint;
                verification2 = verification;
                bool = changed;
                secret2 = secret;
                relocatedTo2 = relocatedTo;
                break;
                break;
            case 1:
                secret2 = c08601.Z$0;
                inProfile = (String) c08601.L$6;
                spill2 = (Spill) c08601.L$5;
                String hint3 = (String) c08601.L$4;
                Verification verification3 = (Verification) c08601.L$3;
                String relocatedTo3 = (String) c08601.L$2;
                Boolean changed2 = (Boolean) c08601.L$1;
                androidScreen = (AndroidScreen) c08601.L$0;
                ResultKt.throwOnFailure($result);
                objAdoptTargetTask = $result;
                hint2 = hint3;
                verification2 = verification3;
                relocatedTo2 = relocatedTo3;
                bool = changed2;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String adopted = (String) objAdoptTargetTask;
        Pair<String, Integer> pairShownCopy = androidScreen.shownCopy();
        if (adopted != null) {
            profile = adopted;
        } else if (inProfile == null) {
            profile = pairShownCopy != null ? pairShownCopy.getFirst() : null;
        } else {
            profile = inProfile;
        }
        AppSwitch.Switch sw = androidScreen.switchedTo();
        return new ActionResult.Ok(bool, sw != null ? sw.getPackageName() : null, relocatedTo2 != null, relocatedTo2, sw != null && sw.getByTarget(), verification2, hint2, secret2, null, null, spill2 != null ? spill2.getChooser() : null, spill2 != null ? spill2.getOpened() : null, profile, pairShownCopy != null ? pairShownCopy.getSecond() : null, pairShownCopy != null ? androidScreen.requestedUser : null, 768, null);
    }

    static /* synthetic */ Object ok$default(AndroidScreen androidScreen, Boolean bool, String str, Verification verification, String str2, boolean z, Spill spill, String str3, Continuation continuation, int i, Object obj) {
        return androidScreen.ok((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : verification, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : spill, (i & 64) != 0 ? null : str3, continuation);
    }

    private final Pair<String, Integer> shownCopy() {
        Object objM13175constructorimpl;
        TargetApp t = this._target.getValue();
        if (t == null) {
            return null;
        }
        if ((this.requestedUser == null && !this.copiedPackages.contains(t.getPackageName()) && (t.getUserId() < 0 || t.getUserId() == Companion.getMyUser())) || !Intrinsics.areEqual(foregroundTaskPackage(), t.getPackageName())) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$shownCopy_u24lambda_u24146 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf($this$shownCopy_u24lambda_u24146.shell.topTaskId($this$shownCopy_u24lambda_u24146.getDisplayId())));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = -1;
        }
        Integer numValueOf = Integer.valueOf(userOf(((Number) objM13175constructorimpl).intValue()));
        int it = numValueOf.intValue();
        if (!(it >= 0)) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int user = numValueOf.intValue();
        return TuplesKt.to(user == Companion.getMyUser() ? "main" : "other", Integer.valueOf(user));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<AccessibilityNodeInfo, String> resolve(String ref, String snapshotId) {
        Pair pair;
        NodeIds.Lookup l = this.ids.lookup(ref, snapshotId);
        if (l instanceof NodeIds.Lookup.Unknown) {
            return null;
        }
        if (l instanceof NodeIds.Lookup.Current) {
            if (unchanged(((NodeIds.Lookup.Current) l).getEntry())) {
                return TuplesKt.to(((NodeIds.Lookup.Current) l).getEntry().getNode(), null);
            }
            pair = TuplesKt.to(((NodeIds.Lookup.Current) l).getEntry(), ((NodeIds.Lookup.Current) l).getSnapshot());
        } else {
            if (!(l instanceof NodeIds.Lookup.Old)) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(((NodeIds.Lookup.Old) l).getEntry(), ((NodeIds.Lookup.Old) l).getSnapshot());
        }
        NodeEntry entry = (NodeEntry) pair.component1();
        NodeSnapshot snapshot = (NodeSnapshot) pair.component2();
        ScreenRead now = read();
        ElementLocator locator = entry.getLocator();
        List<ElementLocator> locators = snapshot.getLocators();
        Iterable $this$map$iv = now.getEntries();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(((NodeEntry) item$iv$iv).getLocator());
        }
        Relocation r = AccuracyKt.relocate(locator, locators, (List) destination$iv$iv, Math.min(getScreenWidth(), getScreenHeight()));
        if (!(r instanceof Relocation.Found)) {
            return null;
        }
        NodeEntry it = now.getEntries().get(((Relocation.Found) r).getIndex());
        return TuplesKt.to(it.getNode(), it.getElement().getName());
    }

    private final boolean unchanged(NodeEntry entry) {
        ElementLocator now;
        AccessibilityNodeInfo n = entry.getNode();
        if (!n.refresh() || (now = ScreenReader.INSTANCE.locatorOf(n, getScreenWidth(), getScreenHeight())) == null) {
            return false;
        }
        ElementLocator locator = entry.getLocator();
        return Intrinsics.areEqual(now, locator.copy((223 & 1) != 0 ? locator.role : null, (223 & 2) != 0 ? locator.name : null, (223 & 4) != 0 ? locator.resourceId : null, (223 & 8) != 0 ? locator.centerX : 0, (223 & 16) != 0 ? locator.centerY : 0, (223 & 32) != 0 ? locator.context : null, (223 & 64) != 0 ? locator.hint : false, (223 & 128) != 0 ? locator.inList : false));
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$Field;", "", "Found", "Missing", "Lcom/mibot/cap/phone/a11y/AndroidScreen$Field$Found;", "Lcom/mibot/cap/phone/a11y/AndroidScreen$Field$Missing;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private interface Field {

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$Field$Found;", "Lcom/mibot/cap/phone/a11y/AndroidScreen$Field;", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "tapped", "", "relocatedTo", "", "<init>", "(Landroid/view/accessibility/AccessibilityNodeInfo;ZLjava/lang/String;)V", "getNode", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "getTapped", "()Z", "getRelocatedTo", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Found implements Field {
            public static final int $stable = 8;
            private final AccessibilityNodeInfo node;
            private final String relocatedTo;
            private final boolean tapped;

            public Found(AccessibilityNodeInfo node, boolean tapped, String relocatedTo) {
                Intrinsics.checkNotNullParameter(node, "node");
                this.node = node;
                this.tapped = tapped;
                this.relocatedTo = relocatedTo;
            }

            public /* synthetic */ Found(AccessibilityNodeInfo accessibilityNodeInfo, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(accessibilityNodeInfo, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str);
            }

            public final AccessibilityNodeInfo getNode() {
                return this.node;
            }

            public final String getRelocatedTo() {
                return this.relocatedTo;
            }

            public final boolean getTapped() {
                return this.tapped;
            }
        }

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$Field$Missing;", "Lcom/mibot/cap/phone/a11y/AndroidScreen$Field;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Missing implements Field {
            public static final int $stable = 0;
            private final String reason;

            public Missing(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object findField(String ref, String snapshotId, boolean tapToFocus, Continuation<? super Field> continuation) {
        C08461 c08461;
        AndroidScreen androidScreen;
        String relocatedTo;
        Object objWithEventClock;
        AccessibilityNodeInfo focusedBefore;
        if (continuation instanceof C08461) {
            c08461 = (C08461) continuation;
            if ((c08461.label & Integer.MIN_VALUE) != 0) {
                c08461.label -= Integer.MIN_VALUE;
            } else {
                c08461 = new C08461(continuation);
            }
        } else {
            c08461 = new C08461(continuation);
        }
        Object $result = c08461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08461.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                androidScreen = this;
                if (ref != null && snapshotId != null) {
                    Pair<AccessibilityNodeInfo, String> pairResolve = androidScreen.resolve(ref, snapshotId);
                    if (pairResolve == null) {
                        return new Field.Missing("ref_expired");
                    }
                    AccessibilityNodeInfo node = pairResolve.component1();
                    relocatedTo = pairResolve.component2();
                    AccessibilityNodeInfo editable = ScreenReader.INSTANCE.canSetText(node) ? node : androidScreen.descendant(node, new AndroidScreen$findField$editable$1(ScreenReader.INSTANCE));
                    if (editable != null) {
                        return new Field.Found(editable, false, relocatedTo, 2, null);
                    }
                    if (!tapToFocus || !androidScreen.looksLikeInputEntry(node)) {
                        return new Field.Missing(WebScreen.NOT_EDITABLE);
                    }
                    AccessibilityNodeInfo focusedBefore2 = androidScreen.focusedEditable();
                    AndroidScreen$findField$clicked$1 androidScreen$findField$clicked$1 = new AndroidScreen$findField$clicked$1(androidScreen, node, null);
                    c08461.L$0 = androidScreen;
                    c08461.L$1 = relocatedTo;
                    c08461.L$2 = focusedBefore2;
                    c08461.label = 1;
                    objWithEventClock = androidScreen.withEventClock(androidScreen$findField$clicked$1, c08461);
                    if (objWithEventClock == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    focusedBefore = focusedBefore2;
                } else {
                    AccessibilityNodeInfo it = androidScreen.focusedEditable();
                    if (it != null) {
                        return new Field.Found(it, false, null, 6, null);
                    }
                    return new Field.Missing("no_focus");
                }
                break;
            case 1:
                focusedBefore = (AccessibilityNodeInfo) c08461.L$2;
                relocatedTo = (String) c08461.L$1;
                androidScreen = (AndroidScreen) c08461.L$0;
                ResultKt.throwOnFailure($result);
                objWithEventClock = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean clicked = ((Boolean) objWithEventClock).booleanValue();
        AccessibilityNodeInfo now = androidScreen.focusedEditable();
        return (!clicked || now == null || Intrinsics.areEqual(now, focusedBefore)) ? new Field.Missing(WebScreen.NOT_EDITABLE) : new Field.Found(now, true, relocatedTo);
    }

    static /* synthetic */ Object findField$default(AndroidScreen androidScreen, String str, String str2, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return androidScreen.findField(str, str2, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$FieldShape;", "", "cls", "", "rid", "rect", "Landroid/graphics/Rect;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/graphics/Rect;)V", "getCls", "()Ljava/lang/String;", "getRid", "getRect", "()Landroid/graphics/Rect;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class FieldShape {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String cls;
        private final Rect rect;
        private final String rid;

        public static /* synthetic */ FieldShape copy$default(FieldShape fieldShape, String str, String str2, Rect rect, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fieldShape.cls;
            }
            if ((i & 2) != 0) {
                str2 = fieldShape.rid;
            }
            if ((i & 4) != 0) {
                rect = fieldShape.rect;
            }
            return fieldShape.copy(str, str2, rect);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCls() {
            return this.cls;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRid() {
            return this.rid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Rect getRect() {
            return this.rect;
        }

        public final FieldShape copy(String cls, String rid, Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return new FieldShape(cls, rid, rect);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FieldShape)) {
                return false;
            }
            FieldShape fieldShape = (FieldShape) other;
            return Intrinsics.areEqual(this.cls, fieldShape.cls) && Intrinsics.areEqual(this.rid, fieldShape.rid) && Intrinsics.areEqual(this.rect, fieldShape.rect);
        }

        public int hashCode() {
            return ((((this.cls == null ? 0 : this.cls.hashCode()) * 31) + (this.rid != null ? this.rid.hashCode() : 0)) * 31) + this.rect.hashCode();
        }

        public String toString() {
            return "FieldShape(cls=" + this.cls + ", rid=" + this.rid + ", rect=" + this.rect + ")";
        }

        /* JADX INFO: compiled from: AndroidScreen.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$FieldShape$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/cap/phone/a11y/AndroidScreen$FieldShape;", "n", "Landroid/view/accessibility/AccessibilityNodeInfo;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final FieldShape of(AccessibilityNodeInfo n) {
                Intrinsics.checkNotNullParameter(n, "n");
                CharSequence className = n.getClassName();
                String string = className != null ? className.toString() : null;
                String viewIdResourceName = n.getViewIdResourceName();
                Rect it = new Rect();
                n.getBoundsInScreen(it);
                Unit unit = Unit.INSTANCE;
                return new FieldShape(string, viewIdResourceName, it);
            }
        }

        public FieldShape(String cls, String rid, Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            this.cls = cls;
            this.rid = rid;
            this.rect = rect;
        }

        public final String getCls() {
            return this.cls;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public final String getRid() {
            return this.rid;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean sameField(FieldShape a, AccessibilityNodeInfo n) {
        FieldShape b = FieldShape.INSTANCE.of(n);
        if (!Intrinsics.areEqual(a.getCls(), b.getCls()) || !Intrinsics.areEqual(a.getRid(), b.getRid())) {
            return false;
        }
        int iMin = Math.min(getScreenWidth(), getScreenHeight());
        double sizeTol = ((double) iMin) * 0.03d;
        double moveTol = ((double) iMin) * 0.15d;
        return ((double) Math.abs(a.getRect().width() - b.getRect().width())) <= sizeTol && ((double) Math.abs(a.getRect().height() - b.getRect().height())) <= sizeTol && Math.hypot((double) (a.getRect().centerX() - b.getRect().centerX()), (double) (a.getRect().centerY() - b.getRect().centerY())) <= moveTol;
    }

    private final boolean looksLikeInputEntry(AccessibilityNodeInfo n) {
        AccessibilityNodeInfo n$iv = n;
        int depth$iv = 0;
        while (true) {
            if (n$iv != null && depth$iv <= 8) {
                AccessibilityNodeInfo it = n$iv;
                if (it.isClickable()) {
                    break;
                }
                n$iv = n$iv.getParent();
                depth$iv++;
            } else {
                n$iv = null;
                break;
            }
        }
        if (n$iv == null) {
            return false;
        }
        AccessibilityNodeInfo target = n$iv;
        CharSequence className = target.getClassName();
        String cls = className != null ? className.toString() : null;
        if (cls == null) {
            cls = "";
        }
        if (StringsKt.endsWith$default(cls, "Button", false, 2, (Object) null)) {
            return false;
        }
        if (ScreenReader.INSTANCE.placeholderOf(n) == null) {
            CharSequence hintText = n.getHintText();
            if (hintText == null || StringsKt.isBlank(hintText)) {
                String name = ScreenReader.INSTANCE.ownLabel(n);
                if (name == null && (name = ScreenReader.INSTANCE.ownLabel(target)) == null) {
                    return false;
                }
                Iterable $this$any$iv = SEARCH_WORDS;
                if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                    return false;
                }
                for (Object element$iv : $this$any$iv) {
                    String it2 = (String) element$iv;
                    if (StringsKt.contains((CharSequence) name, (CharSequence) it2, true)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean somethingHoldsInputFocus() {
        return (imeBounds() == null && focusedInput() == null) ? false : true;
    }

    private final AccessibilityNodeInfo focusedInput() {
        AccessibilityNodeInfo accessibilityNodeInfoFindFocus;
        Iterator<T> it = ScreenReader.INSTANCE.contentWindows(windows()).iterator();
        do {
            accessibilityNodeInfoFindFocus = null;
            if (!it.hasNext()) {
                break;
            }
            AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) it.next();
            AccessibilityNodeInfo root = it2.getRoot();
            if (root != null) {
                accessibilityNodeInfoFindFocus = root.findFocus(1);
            }
        } while (accessibilityNodeInfoFindFocus == null);
        return accessibilityNodeInfoFindFocus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccessibilityNodeInfo focusedEditable() {
        AccessibilityNodeInfo focused;
        for (AccessibilityWindowInfo w : ScreenReader.INSTANCE.contentWindows(windows())) {
            AccessibilityNodeInfo root = w.getRoot();
            if (root != null && (focused = root.findFocus(1)) != null) {
                if (ScreenReader.INSTANCE.canSetText(focused)) {
                    return focused;
                }
                AccessibilityNodeInfo it = descendant(focused, new Function1() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(AndroidScreen.focusedEditable$lambda$154((AccessibilityNodeInfo) obj));
                    }
                });
                if (it != null) {
                    return it;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean focusedEditable$lambda$154(AccessibilityNodeInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFocused() && ScreenReader.INSTANCE.canSetText(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object click(AccessibilityNodeInfo node, Continuation<? super Boolean> continuation) {
        AccessibilityNodeInfo n$iv = node;
        int depth$iv = 0;
        while (true) {
            if (n$iv != null && depth$iv <= 8) {
                AccessibilityNodeInfo it = n$iv;
                if (it.isClickable() && it.isEnabled()) {
                    break;
                }
                n$iv = n$iv.getParent();
                depth$iv++;
            } else {
                n$iv = null;
                break;
            }
        }
        AccessibilityNodeInfo target = n$iv;
        if (target == null || !target.performAction(16)) {
            Rect rect = new Rect();
            node.getBoundsInScreen(rect);
            return touch(this.pacing.within(rect.left, rect.top, rect.right, rect.bottom), continuation);
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object tapAt(int x, int y, Continuation<? super Boolean> continuation) {
        return touch(this.pacing.near(x, y), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:24:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object touch(Pair<Integer, Integer> pair, Continuation<? super Boolean> continuation) {
        C08801 c08801;
        AndroidScreen androidScreen;
        int y;
        int x;
        long press;
        Object objGesture;
        long press2;
        int x2;
        int x3;
        AndroidScreen androidScreen2;
        if (continuation instanceof C08801) {
            c08801 = (C08801) continuation;
            if ((c08801.label & Integer.MIN_VALUE) != 0) {
                c08801.label -= Integer.MIN_VALUE;
            } else {
                c08801 = new C08801(continuation);
            }
        } else {
            c08801 = new C08801(continuation);
        }
        Object $result = c08801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08801.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                int x4 = pair.component1().intValue();
                int y2 = pair.component2().intValue();
                long jApproach = this.pacing.approach();
                c08801.L$0 = this;
                c08801.I$0 = x4;
                c08801.I$1 = y2;
                c08801.label = 1;
                if (DelayKt.delay(jApproach, c08801) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen = this;
                y = y2;
                x = x4;
                press = androidScreen.pacing.press();
                ScreenAccessibility screenAccessibility = androidScreen.a11y;
                int displayId = androidScreen.getDisplayId();
                Path $this$touch_u24lambda_u24158 = new Path();
                $this$touch_u24lambda_u24158.moveTo(x, y);
                Unit unit = Unit.INSTANCE;
                c08801.L$0 = androidScreen;
                c08801.I$0 = x;
                c08801.I$1 = y;
                c08801.J$0 = press;
                c08801.label = 2;
                objGesture = screenAccessibility.gesture(displayId, $this$touch_u24lambda_u24158, press, c08801);
                if (objGesture == coroutine_suspended) {
                    return coroutine_suspended;
                }
                press2 = press;
                x2 = y;
                x3 = x;
                androidScreen2 = androidScreen;
                if (((Boolean) objGesture).booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                return (androidScreen2.pacing.getPaced() || !androidScreen2.injectStroke(CollectionsKt.listOf((Object[]) new GesturePacing.Point[]{new GesturePacing.Point((double) x3, (double) x2, 0L), new GesturePacing.Point((double) x3, (double) x2, press2)}))) ? Boxing.boxBoolean(androidScreen2.shell.injectTap(androidScreen2.getDisplayId(), x3, x2)) : Boxing.boxBoolean(true);
            case 1:
                int y3 = c08801.I$1;
                int x5 = c08801.I$0;
                AndroidScreen androidScreen3 = (AndroidScreen) c08801.L$0;
                ResultKt.throwOnFailure($result);
                y = y3;
                x = x5;
                androidScreen = androidScreen3;
                press = androidScreen.pacing.press();
                ScreenAccessibility screenAccessibility2 = androidScreen.a11y;
                int displayId2 = androidScreen.getDisplayId();
                Path $this$touch_u24lambda_u24159 = new Path();
                $this$touch_u24lambda_u24159.moveTo(x, y);
                Unit unit2 = Unit.INSTANCE;
                c08801.L$0 = androidScreen;
                c08801.I$0 = x;
                c08801.I$1 = y;
                c08801.J$0 = press;
                c08801.label = 2;
                objGesture = screenAccessibility2.gesture(displayId2, $this$touch_u24lambda_u24159, press, c08801);
                if (objGesture == coroutine_suspended) {
                    return coroutine_suspended;
                }
                press2 = press;
                x2 = y;
                x3 = x;
                androidScreen2 = androidScreen;
                if (((Boolean) objGesture).booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                if (androidScreen2.pacing.getPaced()) {
                }
                break;
            case 2:
                long press3 = c08801.J$0;
                int y4 = c08801.I$1;
                int x6 = c08801.I$0;
                AndroidScreen androidScreen4 = (AndroidScreen) c08801.L$0;
                ResultKt.throwOnFailure($result);
                androidScreen2 = androidScreen4;
                x3 = x6;
                x2 = y4;
                press2 = press3;
                objGesture = $result;
                if (((Boolean) objGesture).booleanValue()) {
                    return Boxing.boxBoolean(true);
                }
                if (androidScreen2.pacing.getPaced()) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object drag(List<Pair<Integer, Integer>> list, long durationMs, boolean bow, Continuation<? super Boolean> continuation) {
        C08451 c08451;
        AndroidScreen androidScreen;
        boolean bow2;
        List points;
        long durationMs2;
        if (continuation instanceof C08451) {
            c08451 = (C08451) continuation;
            if ((c08451.label & Integer.MIN_VALUE) != 0) {
                c08451.label -= Integer.MIN_VALUE;
            } else {
                c08451 = new C08451(continuation);
            }
        } else {
            c08451 = new C08451(continuation);
        }
        Object $result = c08451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c08451.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.pacing.getPaced()) {
                    ScreenAccessibility screenAccessibility = this.a11y;
                    int displayId = getDisplayId();
                    Path pathPathOf = pathOf(list);
                    c08451.label = 1;
                    Object objGesture = screenAccessibility.gesture(displayId, pathPathOf, durationMs, c08451);
                    return objGesture == coroutine_suspended ? coroutine_suspended : objGesture;
                }
                long jApproach = this.pacing.approach();
                c08451.L$0 = this;
                c08451.L$1 = list;
                c08451.J$0 = durationMs;
                c08451.Z$0 = bow;
                c08451.label = 2;
                if (DelayKt.delay(jApproach, c08451) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                androidScreen = this;
                bow2 = bow;
                points = list;
                durationMs2 = durationMs;
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            case 2:
                bow2 = c08451.Z$0;
                long durationMs3 = c08451.J$0;
                points = (List) c08451.L$1;
                androidScreen = (AndroidScreen) c08451.L$0;
                ResultKt.throwOnFailure($result);
                durationMs2 = durationMs3;
                break;
            case 3:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GesturePacing gesturePacing = androidScreen.pacing;
        List $this$map$iv = points;
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair it = (Pair) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(Boxing.boxDouble(((Number) it.getFirst()).intValue()), Boxing.boxDouble(((Number) it.getSecond()).intValue())));
            $i$f$map = $i$f$map;
        }
        GesturePacing.Stroke stroke = gesturePacing.stroke((List) destination$iv$iv, durationMs2, bow2, TuplesKt.to(Boxing.boxInt(androidScreen.getScreenWidth()), Boxing.boxInt(androidScreen.getScreenHeight())));
        if (androidScreen.injectStroke(stroke.getPoints())) {
            return Boxing.boxBoolean(true);
        }
        ScreenAccessibility screenAccessibility2 = androidScreen.a11y;
        int displayId2 = androidScreen.getDisplayId();
        Iterable $this$map$iv2 = stroke.getPoints();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            GesturePacing.Point it2 = (GesturePacing.Point) item$iv$iv2;
            destination$iv$iv2.add(TuplesKt.to(Boxing.boxInt(MathKt.roundToInt(it2.getX())), Boxing.boxInt(MathKt.roundToInt(it2.getY()))));
        }
        Path pathPathOf2 = androidScreen.pathOf((List) destination$iv$iv2);
        long durationMs4 = stroke.getDurationMs();
        c08451.L$0 = null;
        c08451.L$1 = null;
        c08451.label = 3;
        Object objGesture2 = screenAccessibility2.gesture(displayId2, pathPathOf2, durationMs4, c08451);
        return objGesture2 == coroutine_suspended ? coroutine_suspended : objGesture2;
    }

    private final boolean injectStroke(List<GesturePacing.Point> points) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen $this$injectStroke_u24lambda_u24161 = this;
            IMikaShell iMikaShell = $this$injectStroke_u24lambda_u24161.shell;
            int displayId = $this$injectStroke_u24lambda_u24161.getDisplayId();
            int size = points.size();
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = MathKt.roundToInt(points.get(i).getX());
            }
            int size2 = points.size();
            int[] iArr2 = new int[size2];
            for (int i2 = 0; i2 < size2; i2++) {
                iArr2[i2] = MathKt.roundToInt(points.get(i2).getY());
            }
            int size3 = points.size();
            long[] jArr = new long[size3];
            for (int i3 = 0; i3 < size3; i3++) {
                jArr[i3] = points.get(i3).getT();
            }
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(iMikaShell.injectStroke(displayId, iArr, iArr2, jArr)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Path pathOf(List<Pair<Integer, Integer>> points) {
        Path $this$pathOf_u24lambda_u24163 = new Path();
        $this$pathOf_u24lambda_u24163.moveTo(((Number) ((Pair) CollectionsKt.first((List) points)).getFirst()).intValue(), ((Number) ((Pair) CollectionsKt.first((List) points)).getSecond()).intValue());
        Iterable $this$forEach$iv = CollectionsKt.drop(points, 1);
        for (Object element$iv : $this$forEach$iv) {
            Pair it = (Pair) element$iv;
            $this$pathOf_u24lambda_u24163.lineTo(((Number) it.getFirst()).intValue(), ((Number) it.getSecond()).intValue());
        }
        return $this$pathOf_u24lambda_u24163;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:12:0x0024 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0026 A[ORIG_RETURN, RETURN] */
    public final boolean inWebView(AccessibilityNodeInfo node) {
        AccessibilityNodeInfo n$iv = node;
        for (int depth$iv = 0; n$iv != null && depth$iv <= 8; depth$iv++) {
            AccessibilityNodeInfo it = n$iv;
            if (Intrinsics.areEqual(it.getClassName(), WEB_VIEW)) {
                if (n$iv != null) {
                    return true;
                }
                return false;
            }
            n$iv = n$iv.getParent();
        }
        n$iv = null;
        if (n$iv != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer inputText(final AccessibilityNodeInfo node, String text) {
        node.refresh();
        CharSequence text2 = node.getText();
        final String before = text2 != null ? text2.toString() : null;
        if (before == null) {
            before = "";
        }
        if (text.length() == 0) {
            if (before.length() == 0) {
                return 1;
            }
            if (inputText$selectAll(before, node)) {
                return this.shell.injectKey(getDisplayId(), 67) ? 1 : 2;
            }
            return 0;
        }
        return withClipboardText(text, new Function0() { // from class: com.mibot.cap.phone.a11y.AndroidScreen$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(AndroidScreen.inputText$lambda$166(node, before));
            }
        });
    }

    private static final boolean inputText$selectAll(String before, AccessibilityNodeInfo $node) {
        if (before.length() == 0) {
            return true;
        }
        Bundle range = new Bundle();
        range.putInt(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SELECTION_START_INT, 0);
        range.putInt(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SELECTION_END_INT, before.length());
        return $node.performAction(131072, range);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int inputText$lambda$166(AccessibilityNodeInfo $node, String $before) throws InterruptedException {
        if (!inputText$selectAll($before, $node)) {
            return 0;
        }
        if (!$node.performAction(32768)) {
            return 2;
        }
        long deadline = SystemClock.uptimeMillis() + 1500;
        while (SystemClock.uptimeMillis() < deadline) {
            if ($node.refresh()) {
                CharSequence text = $node.getText();
                String string = text != null ? text.toString() : null;
                if (string == null) {
                    string = "";
                }
                if (!Intrinsics.areEqual(string, $before)) {
                    return 1;
                }
            }
            Thread.sleep(100L);
        }
        return 1;
    }

    private final Integer withClipboardText(String text, Function0<Integer> action) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Object objM13175constructorimpl4;
        Object objM13175constructorimpl5;
        this.clipLock.lock();
        try {
            this.clipHeld.invoke(true);
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidScreen $this$withClipboardText_u24lambda_u24167 = this;
                objM13175constructorimpl2 = Result.m13175constructorimpl(Integer.valueOf($this$withClipboardText_u24lambda_u24167.shell.setClipText(text)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = 2;
            }
            int set = ((Number) objM13175constructorimpl2).intValue();
            try {
                Result.Companion companion3 = Result.INSTANCE;
                AndroidScreen $this$withClipboardText_u24lambda_u24168 = this;
                objM13175constructorimpl3 = Result.m13175constructorimpl($this$withClipboardText_u24lambda_u24168.shell.savedClipText());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                objM13175constructorimpl3 = null;
            }
            String it = (String) objM13175constructorimpl3;
            if (it != null) {
                this.clipSaved.invoke(it, text);
            }
            if (set != 0) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    objM13175constructorimpl4 = Result.m13175constructorimpl(Boolean.valueOf(this.shell.restoreClip()));
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl4)) {
                    objM13175constructorimpl4 = false;
                }
                boolean restored = ((Boolean) objM13175constructorimpl4).booleanValue();
                if (restored) {
                    try {
                        this.clipHeld.invoke(false);
                    } finally {
                        this.clipLock.unlock();
                    }
                }
                return null;
            }
            Integer numInvoke = action.invoke();
            try {
                Result.Companion companion7 = Result.INSTANCE;
                objM13175constructorimpl5 = Result.m13175constructorimpl(Boolean.valueOf(this.shell.restoreClip()));
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl5)) {
                objM13175constructorimpl5 = false;
            }
            boolean restored2 = ((Boolean) objM13175constructorimpl5).booleanValue();
            if (restored2) {
                try {
                    this.clipHeld.invoke(false);
                } finally {
                    this.clipLock.unlock();
                }
            }
            return numInvoke;
        } catch (Throwable th5) {
            try {
                Result.Companion companion9 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(this.shell.restoreClip()));
            } catch (Throwable th6) {
                Result.Companion companion10 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            boolean restored3 = ((Boolean) objM13175constructorimpl).booleanValue();
            if (restored3) {
                try {
                    this.clipHeld.invoke(false);
                } finally {
                    this.clipLock.unlock();
                }
            }
            throw th5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean setText(AccessibilityNodeInfo node, String text) {
        Bundle args = new Bundle();
        args.putCharSequence(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text);
        return node.performAction(2097152, args);
    }

    private final AccessibilityNodeInfo ancestorOrSelf(AccessibilityNodeInfo node, Function1<? super AccessibilityNodeInfo, Boolean> test) {
        AccessibilityNodeInfo n = node;
        for (int depth = 0; n != null && depth <= 8; depth++) {
            if (test.invoke(n).booleanValue()) {
                return n;
            }
            n = n.getParent();
        }
        return null;
    }

    private final AccessibilityNodeInfo descendant(AccessibilityNodeInfo node, Function1<? super AccessibilityNodeInfo, Boolean> test) {
        ArrayDeque queue = new ArrayDeque();
        queue.add(node);
        int visited = 0;
        while (!queue.isEmpty()) {
            int visited2 = visited + 1;
            if (visited < 500) {
                AccessibilityNodeInfo n = (AccessibilityNodeInfo) queue.removeFirst();
                if (test.invoke(n).booleanValue()) {
                    return n;
                }
                int childCount = n.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    AccessibilityNodeInfo p0 = n.getChild(i);
                    if (p0 != null) {
                        queue.add(p0);
                    }
                }
                visited = visited2;
            } else {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] frameSignature() {
        StateFlow<Bitmap> frames;
        Bitmap bmp;
        Object objM13175constructorimpl;
        AgentDisplay current = this.display.getCurrent();
        if (current == null || (frames = current.getFrames()) == null || (bmp = frames.getValue()) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            objM13175constructorimpl = Result.m13175constructorimpl(FrameMath.INSTANCE.lumaGrid(bmp.getWidth(), bmp.getHeight(), new AndroidScreen$frameSignature$1$1(bmp)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (int[]) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Boolean frameBlack() {
        StateFlow<Bitmap> frames;
        Bitmap bmp;
        Object objM13175constructorimpl;
        AgentDisplay current = this.display.getCurrent();
        if (current == null || (frames = current.getFrames()) == null || (bmp = frames.getValue()) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AndroidScreen androidScreen = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(FrameMath.INSTANCE.isBlack(bmp.getWidth(), bmp.getHeight(), new AndroidScreen$frameBlack$1$1(bmp))));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Boolean) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$EventClock;", "", "<init>", "()V", "last", "Ljava/util/concurrent/atomic/AtomicLong;", "mark", "", "quietForMs", "", "awaitQuiet", "", "quietMs", "capMs", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class EventClock {
        private final AtomicLong last = new AtomicLong(SystemClock.uptimeMillis());

        public final void mark() {
            this.last.set(SystemClock.uptimeMillis());
        }

        public final long quietForMs() {
            return SystemClock.uptimeMillis() - this.last.get();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x006c  */
        /* JADX WARN: Code duplicated, block: B:20:0x0070  */
        /* JADX WARN: Code duplicated, block: B:22:0x0076  */
        /* JADX WARN: Code duplicated, block: B:24:0x0098 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0099  */
        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0099 -> B:26:0x009b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object awaitQuiet(long r23, long r25, kotlin.coroutines.Continuation<? super java.lang.Boolean> r27) {
            /*
                r22 = this;
                r0 = r27
                boolean r1 = r0 instanceof com.mibot.cap.phone.a11y.AndroidScreen$EventClock$awaitQuiet$1
                if (r1 == 0) goto L18
                r1 = r0
                com.mibot.cap.phone.a11y.AndroidScreen$EventClock$awaitQuiet$1 r1 = (com.mibot.cap.phone.a11y.AndroidScreen$EventClock$awaitQuiet$1) r1
                int r2 = r1.label
                r3 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 & r3
                if (r2 == 0) goto L18
                int r2 = r1.label
                int r2 = r2 - r3
                r1.label = r2
                r2 = r22
                goto L1f
            L18:
                com.mibot.cap.phone.a11y.AndroidScreen$EventClock$awaitQuiet$1 r1 = new com.mibot.cap.phone.a11y.AndroidScreen$EventClock$awaitQuiet$1
                r2 = r22
                r1.<init>(r2, r0)
            L1f:
                java.lang.Object r3 = r1.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r1.label
                switch(r5) {
                    case 0: goto L3e;
                    case 1: goto L32;
                    default: goto L2a;
                }
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L32:
                long r5 = r1.J$1
                long r7 = r1.J$0
                java.lang.Object r9 = r1.L$0
                com.mibot.cap.phone.a11y.AndroidScreen$EventClock r9 = (com.mibot.cap.phone.a11y.AndroidScreen.EventClock) r9
                kotlin.ResultKt.throwOnFailure(r3)
                goto L9b
            L3e:
                kotlin.ResultKt.throwOnFailure(r3)
                r5 = r22
                r6 = r23
                r8 = r25
                long r10 = android.os.SystemClock.uptimeMillis()
                r12 = 0
                long r12 = kotlin.ranges.RangesKt.coerceAtLeast(r8, r12)
                long r10 = r10 + r12
                r9 = r5
                r7 = r6
                r5 = r10
            L55:
                long r10 = android.os.SystemClock.uptimeMillis()
                java.util.concurrent.atomic.AtomicLong r12 = r9.last
                long r12 = r12.get()
                long r12 = r10 - r12
                int r14 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
                r15 = 1
                if (r14 < 0) goto L6c
                java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r15)
                return r4
            L6c:
                int r14 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
                if (r14 < 0) goto L76
                r4 = 0
                java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
                return r4
            L76:
                r23 = r3
                long r2 = r7 - r12
                r24 = r12
                long r12 = r5 - r10
                long r16 = java.lang.Math.min(r2, r12)
                r18 = 10
                r20 = 100
                long r2 = kotlin.ranges.RangesKt.coerceIn(r16, r18, r20)
                r1.L$0 = r9
                r1.J$0 = r7
                r1.J$1 = r5
                r1.label = r15
                java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r2, r1)
                if (r2 != r4) goto L99
                return r4
            L99:
                r3 = r23
            L9b:
                r2 = r22
                goto L55
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.phone.a11y.AndroidScreen.EventClock.awaitQuiet(long, long, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mibot.cap.phone.a11y.AndroidScreen$withEventClock$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.a11y.AndroidScreen$withEventClock$2", f = "AndroidScreen.kt", i = {0}, l = {2206}, m = "invokeSuspend", n = {"job"}, s = {"L$0"})
    static final class C08892<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
        final /* synthetic */ Function2<EventClock, Continuation<? super T>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AndroidScreen this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C08892(Function2<? super EventClock, ? super Continuation<? super T>, ? extends Object> function2, AndroidScreen androidScreen, Continuation<? super C08892> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.this$0 = androidScreen;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08892 c08892 = new C08892(this.$block, this.this$0, continuation);
            c08892.L$0 = obj;
            return c08892;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
            return ((C08892) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Job job;
            Job job2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                    EventClock clock = new EventClock();
                    job = BuildersKt__Builders_commonKt.launch$default($this$coroutineScope, null, CoroutineStart.UNDISPATCHED, new AndroidScreen$withEventClock$2$job$1(this.this$0, clock, null), 1, null);
                    try {
                        Function2<EventClock, Continuation<? super T>, Object> function2 = this.$block;
                        this.L$0 = job;
                        this.label = 1;
                        Object objInvoke = function2.invoke(clock, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objInvoke;
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        return $result;
                    } catch (Throwable th) {
                        th = th;
                        job2 = job;
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                        throw th;
                    }
                case 1:
                    job2 = (Job) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        job = job2;
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        return $result;
                    } catch (Throwable th2) {
                        th = th2;
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <T> Object withEventClock(Function2<? super EventClock, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return CoroutineScopeKt.coroutineScope(new C08892(function2, this, null), continuation);
    }

    /* JADX INFO: compiled from: AndroidScreen.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\b\b\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u000e\u0010!\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020#X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/mibot/cap/phone/a11y/AndroidScreen$Companion;", "", "<init>", "()V", "TAG", "", "SPILL_WINDOW_MS", "", "FULL_SCREEN_SHARE", "", "POPUP_SETTLE_MS", "MAX_USER_TAPS", "", "PICK_WAIT_MS", "PICK_POLL_MS", "PICK_SLACK_MS", "PICK_READ_MS", "NO_APP_OPEN", "Lcom/mibot/core/uistate/ActionResult$Failed;", "getNO_APP_OPEN", "()Lcom/mibot/core/uistate/ActionResult$Failed;", "NO_FOCUS", "PER_USER_RANGE", "myUser", "getMyUser", "()I", "COPY_NOT_FOUND", "COPY_NOT_OPENED", "PASTE_UNAVAILABLE", "INPUT_NOT_SENT", "HINT_PASTE_BLOCKED", "IN_USE_BY_OTHER", "getIN_USE_BY_OTHER", "QUIET_MS", "IDLE_MIN_AREA", "", "IDLE_MIN_PX", "IDLE_SCROLL_MS", "CHECK_CAP_MS", "SECOND_LOOK_QUIET_MS", "SECOND_LOOK_CAP_MS", "SETTLE_CAP_MS", "READBACK_QUIET_MS", "READBACK_CAP_MS", "LAUNCH_WAIT_MS", "IN_USE_RETRY_MS", "IN_USE_POLL_MS", "POLL_MS", "ALARM_WAIT_MS", "ALARM_POLL_MS", "SYSTEM_ACTION_REQUEST", "WHEEL_DRAG_MS", "WHEEL_SWIPE_MS", "TYPE_ATTEMPTS", "WEB_VIEW", "PASTE_WAIT_MS", "PASTE_MENU_MIN_HOLD_MS", "PASTE_MENU_WAIT_MS", "HINT_PASTE_UNAVAILABLE", "HINT_TAPPED_TO_FOCUS", "HINT_FOCUS_UNCONFIRMED", "FOCUS_WAIT_MS", "SAME_FIELD_SIZE", "SEARCH_WORDS", "", "getSEARCH_WORDS", "()Ljava/util/List;", "HINT_READBACK_FROZEN", "HINT_SHARE_PICKER", "HINT_COLD_IGNORED", "MAX_ANCESTORS", "IGNORED_EVENTS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ActionResult.Failed getNO_APP_OPEN() {
            return AndroidScreen.NO_APP_OPEN;
        }

        public final int getMyUser() {
            return AppCopyReader.INSTANCE.getMyUser();
        }

        public final ActionResult.Failed getIN_USE_BY_OTHER() {
            return AndroidScreen.IN_USE_BY_OTHER;
        }

        public final List<String> getSEARCH_WORDS() {
            return AndroidScreen.SEARCH_WORDS;
        }
    }
}
