package com.openminis.app.service;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.openminis.app.R;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.userask.UserAskNotificationPlan;
import com.openminis.app.notification.BackgroundTurnOutcome;
import com.openminis.app.scheduled.ScheduledFiring;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.scheduled.ScheduledWait;
import com.openminis.app.ui.chat.SendReturnMode;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SessionActivityTracker.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002³\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\u001a\u0010N\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010O\u001a\u0004\u0018\u00010\u0005H\u0002J\u0010\u0010P\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u000e\u0010Q\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010R\u001a\u00020\u001bJ\u0006\u0010S\u001a\u00020\u001bJ\u0006\u0010T\u001a\u00020\u001bJ\u001a\u0010U\u001a\u0016\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020D\u0018\u00010VJ\u000e\u0010Z\u001a\u00020\u001b2\u0006\u0010[\u001a\u00020\u0017J\u0006\u0010^\u001a\u00020\u0017J\b\u0010_\u001a\u00020\u0017H\u0002J\u000e\u0010a\u001a\u00020\u001b2\u0006\u0010b\u001a\u00020\u0017J@\u0010o\u001a\u00020\u001b28\u0010p\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bk\u0012\b\bl\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110m¢\u0006\f\bk\u0012\b\bl\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\u001b\u0018\u00010jJ\u0018\u0010q\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010s\u001a\u00020\u001bJ\u000e\u0010t\u001a\u00020\u001b2\u0006\u0010u\u001a\u00020]J\u0014\u0010x\u001a\u00020\u001b2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00050\bJ\u0010\u0010~\u001a\u00020\u001b2\b\u0010\u007f\u001a\u0004\u0018\u00010{J\u0013\u0010\u0084\u0001\u001a\u00020\u001b2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0081\u0001J\u0007\u0010\u0086\u0001\u001a\u00020\u001bJ/\u0010\u0087\u0001\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00052\u0011\b\u0002\u0010\u0088\u0001\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010e2\u000b\b\u0002\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0005J\u000f\u0010\u008a\u0001\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0005J\u000f\u0010\u008b\u0001\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0005J\u000f\u0010\u008c\u0001\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0005J\u000f\u0010\u008d\u0001\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0005J\u000f\u0010\u008e\u0001\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0005J\u0007\u0010\u008f\u0001\u001a\u00020\u001bJ\u0007\u0010\u0090\u0001\u001a\u00020\u001bJ\u000f\u0010\u0091\u0001\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005J\u0010\u0010\u0092\u0001\u001a\u00020\u001b2\u0007\u0010\u0093\u0001\u001a\u00020\u0005J$\u0010\u0092\u0001\u001a\u00020\u001b2\u0007\u0010\u0093\u0001\u001a\u00020\u00052\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u0095\u0001\u001a\u00020\u0017J/\u0010\u0092\u0001\u001a\u00020\u001b2\u0007\u0010\u0093\u0001\u001a\u00020\u00052\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00052\u0007\u0010\u0095\u0001\u001a\u00020\u00172\t\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0005J\u0007\u0010\u009f\u0001\u001a\u00020\u001bJ\u0007\u0010 \u0001\u001a\u00020\u001bJ\u0010\u0010¡\u0001\u001a\u00020\u001b2\u0007\u0010¢\u0001\u001a\u00020\u0017J\u0011\u0010£\u0001\u001a\u00020\u001b2\b\b\u0002\u0010n\u001a\u000201J\u0011\u0010ª\u0001\u001a\u00020\u001b2\u0006\u0010u\u001a\u00020]H\u0002J\u0007\u0010«\u0001\u001a\u00020\u001bJ\t\u0010¬\u0001\u001a\u00020\u001bH\u0002J\t\u0010\u00ad\u0001\u001a\u00020\u001bH\u0002J\u000f\u0010®\u0001\u001a\u00020DH\u0000¢\u0006\u0003\b¯\u0001J\u000f\u0010°\u0001\u001a\u00020\u0005H\u0000¢\u0006\u0003\b±\u0001J\t\u0010²\u0001\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\fR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\fR\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\n¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\fR\u0016\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\n¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\fR\u0016\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\fR\u0016\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\fR\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\fR\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\fR\u0014\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00102\u001a\b\u0012\u0004\u0012\u0002010\n¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\fR\u0016\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\fR\u0016\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\fR\u0016\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\fR\u0016\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\fR\u0016\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\fR\u000e\u0010C\u001a\u00020DX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F0\n¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\fR\u0016\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\fR\u000e\u0010M\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00170\n¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\fR\u0010\u0010\\\u001a\u0004\u0018\u00010]X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00170\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010c\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0e0dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00050gX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00050gX\u0082\u0004¢\u0006\u0002\n\u0000R@\u0010i\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bk\u0012\b\bl\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110m¢\u0006\f\bk\u0012\b\bl\u0012\u0004\b\b(n\u0012\u0004\u0012\u00020\u001b\u0018\u00010jX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020wX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{0\n¢\u0006\b\n\u0000\u001a\u0004\b}\u0010\fR\u0018\u0010\u0080\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0082\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0081\u00010\n¢\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010\fRF\u0010\u0097\u0001\u001a)\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0098\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0010\u0010\u009d\u0001\u001a\u00030\u009e\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¤\u0001\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010¥\u0001\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010§\u0001\u001a\u00020\u00172\u0007\u0010¦\u0001\u001a\u00020\u0017@BX\u0086\u000e¢\u0006\n\n\u0000\u001a\u0006\b¨\u0001\u0010©\u0001¨\u0006´\u0001"}, d2 = {"Lcom/openminis/app/service/SessionActivityTracker;", "", "<init>", "()V", "TAG", "", "_activeSessions", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "activeSessions", "Lkotlinx/coroutines/flow/StateFlow;", "getActiveSessions", "()Lkotlinx/coroutines/flow/StateFlow;", "_presentSessions", "presentSessions", "getPresentSessions", "_scheduledSessions", "scheduledSessions", "getScheduledSessions", "_processingSessions", "processingSessions", "getProcessingSessions", "isProcessing", "", "sessionId", "processingUnion", "publishProcessing", "", "_currentToolStatus", "currentToolStatus", "getCurrentToolStatus", "_lastTaskFinishedAtMs", "", "lastTaskFinishedAtMs", "getLastTaskFinishedAtMs", "_currentRunStartedAtMs", "currentRunStartedAtMs", "getCurrentRunStartedAtMs", "_currentToolName", "currentToolName", "getCurrentToolName", "_currentToolTitle", "currentToolTitle", "getCurrentToolTitle", "_isToolRunning", "isToolRunning", "_isThinking", "isThinking", "_lastToolOutcome", "Lcom/openminis/app/service/ToolOutcome;", "lastToolOutcome", "getLastToolOutcome", "_lastToolName", "lastToolName", "getLastToolName", "_lastToolTitle", "lastToolTitle", "getLastToolTitle", "_lastToolStatus", "lastToolStatus", "getLastToolStatus", "_lastReplyExcerpt", "lastReplyExcerpt", "getLastReplyExcerpt", "_currentSessionId", "currentSessionId", "getCurrentSessionId", "REPLY_EXCERPT_MAX", "", "_overlayTasks", "", "Lcom/openminis/app/service/SessionActivityTracker$OverlayTask;", "overlayTasks", "getOverlayTasks", "_focusedTaskId", "focusedTaskId", "getFocusedTaskId", "taskLock", "upsertTask", "title", "markTaskFinished", "removeOverlayTask", "dropFinishedOverlayTasks", "clearOverlayTasks", "cycleFocusedTask", "focusedTaskSlot", "Lkotlin/Triple;", "_cameraSuppressActive", "cameraSuppressActive", "getCameraSuppressActive", "setCameraSuppressActive", "active", "appContext", "Landroid/content/Context;", "shouldRunServiceNow", "shouldRunService", "_overlayCompletionPending", "setOverlayCompletionPending", "pending", "streamCancellers", "", "Lkotlin/Function0;", "pendingErrorFlag", "", "pendingInterruptFlag", "completionListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lcom/openminis/app/notification/BackgroundTurnOutcome;", "outcome", "setCompletionListener", "listener", "publishLastReply", "fullText", "dismissOverlay", "init", "context", "agentWorkCollectorStarted", "Ljava/util/concurrent/atomic/AtomicBoolean;", "setScheduledSessions", Routes.SESSION_LIST, "_scheduledWait", "Lcom/openminis/app/scheduled/ScheduledWait;", "scheduledWait", "getScheduledWait", "setScheduledWait", "wait", "_scheduledFiring", "Lcom/openminis/app/scheduled/ScheduledFiring;", "scheduledFiring", "getScheduledFiring", "setScheduledFiring", "firing", "stopAllByUser", "setActive", "onStop", "sessionTitle", "setInactive", "markStreamError", "markStreamInterrupted", "setPresent", "setAbsent", "clearPresence", "cancelAllActiveStreams", "isActive", "updateToolStatus", "status", "toolName", "isRunning", "toolTitle", "toolEventListener", "Lkotlin/Function4;", "getToolEventListener", "()Lkotlin/jvm/functions/Function4;", "setToolEventListener", "(Lkotlin/jvm/functions/Function4;)V", "inFlightTools", "Ljava/util/concurrent/atomic/AtomicInteger;", "toolStarted", "toolFinished", "setThinking", "thinking", "clearToolRunning", "serviceLock", "serviceWanted", "value", "startRefused", "getStartRefused", "()Z", "dispatchStart", "onAppForegrounded", "startServiceIfNeeded", "updateService", "sessionCountForNotification", "sessionCountForNotification$app_githubDebug", "statusForNotification", "statusForNotification$app_githubDebug", "stopService", "OverlayTask", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class SessionActivityTracker {
    private static final int REPLY_EXCERPT_MAX = 72;
    private static final String TAG = "SessionTracker";
    private static Context appContext;
    private static Function2<? super String, ? super BackgroundTurnOutcome, Unit> completionListener;
    private static boolean serviceWanted;
    private static volatile boolean startRefused;
    private static volatile Function4<? super String, ? super String, ? super String, ? super ToolOutcome, Unit> toolEventListener;
    public static final SessionActivityTracker INSTANCE = new SessionActivityTracker();
    private static final MutableStateFlow<Set<String>> _activeSessions = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private static final StateFlow<Set<String>> activeSessions = FlowKt.asStateFlow(_activeSessions);
    private static final MutableStateFlow<Set<String>> _presentSessions = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private static final StateFlow<Set<String>> presentSessions = FlowKt.asStateFlow(_presentSessions);
    private static final MutableStateFlow<Set<String>> _scheduledSessions = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private static final StateFlow<Set<String>> scheduledSessions = FlowKt.asStateFlow(_scheduledSessions);
    private static final MutableStateFlow<Set<String>> _processingSessions = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
    private static final StateFlow<Set<String>> processingSessions = FlowKt.asStateFlow(_processingSessions);
    private static final MutableStateFlow<String> _currentToolStatus = StateFlowKt.MutableStateFlow("Idle");
    private static final StateFlow<String> currentToolStatus = FlowKt.asStateFlow(_currentToolStatus);
    private static final MutableStateFlow<Long> _lastTaskFinishedAtMs = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<Long> lastTaskFinishedAtMs = FlowKt.asStateFlow(_lastTaskFinishedAtMs);
    private static final MutableStateFlow<Long> _currentRunStartedAtMs = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<Long> currentRunStartedAtMs = FlowKt.asStateFlow(_currentRunStartedAtMs);
    private static final MutableStateFlow<String> _currentToolName = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> currentToolName = FlowKt.asStateFlow(_currentToolName);
    private static final MutableStateFlow<String> _currentToolTitle = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> currentToolTitle = FlowKt.asStateFlow(_currentToolTitle);
    private static final MutableStateFlow<Boolean> _isToolRunning = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> isToolRunning = FlowKt.asStateFlow(_isToolRunning);
    private static final MutableStateFlow<Boolean> _isThinking = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> isThinking = FlowKt.asStateFlow(_isThinking);
    private static final MutableStateFlow<ToolOutcome> _lastToolOutcome = StateFlowKt.MutableStateFlow(ToolOutcome.Unknown);
    private static final StateFlow<ToolOutcome> lastToolOutcome = FlowKt.asStateFlow(_lastToolOutcome);
    private static final MutableStateFlow<String> _lastToolName = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> lastToolName = FlowKt.asStateFlow(_lastToolName);
    private static final MutableStateFlow<String> _lastToolTitle = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> lastToolTitle = FlowKt.asStateFlow(_lastToolTitle);
    private static final MutableStateFlow<String> _lastToolStatus = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> lastToolStatus = FlowKt.asStateFlow(_lastToolStatus);
    private static final MutableStateFlow<String> _lastReplyExcerpt = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> lastReplyExcerpt = FlowKt.asStateFlow(_lastReplyExcerpt);
    private static final MutableStateFlow<String> _currentSessionId = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> currentSessionId = FlowKt.asStateFlow(_currentSessionId);
    private static final MutableStateFlow<List<OverlayTask>> _overlayTasks = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
    private static final StateFlow<List<OverlayTask>> overlayTasks = FlowKt.asStateFlow(_overlayTasks);
    private static final MutableStateFlow<String> _focusedTaskId = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<String> focusedTaskId = FlowKt.asStateFlow(_focusedTaskId);
    private static final Object taskLock = new Object();
    private static final MutableStateFlow<Boolean> _cameraSuppressActive = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> cameraSuppressActive = FlowKt.asStateFlow(_cameraSuppressActive);
    private static final MutableStateFlow<Boolean> _overlayCompletionPending = StateFlowKt.MutableStateFlow(false);
    private static final Map<String, Function0<Unit>> streamCancellers = new LinkedHashMap();
    private static final Set<String> pendingErrorFlag = new LinkedHashSet();
    private static final Set<String> pendingInterruptFlag = new LinkedHashSet();
    private static final AtomicBoolean agentWorkCollectorStarted = new AtomicBoolean(false);
    private static final MutableStateFlow<ScheduledWait> _scheduledWait = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<ScheduledWait> scheduledWait = FlowKt.asStateFlow(_scheduledWait);
    private static final MutableStateFlow<ScheduledFiring> _scheduledFiring = StateFlowKt.MutableStateFlow((Object) null);
    private static final StateFlow<ScheduledFiring> scheduledFiring = FlowKt.asStateFlow(_scheduledFiring);
    private static final AtomicInteger inFlightTools = new AtomicInteger(0);
    private static final Object serviceLock = new Object();
    public static final int $stable = 8;

    private SessionActivityTracker() {
    }

    public final StateFlow<Set<String>> getActiveSessions() {
        return activeSessions;
    }

    public final StateFlow<Set<String>> getPresentSessions() {
        return presentSessions;
    }

    public final StateFlow<Set<String>> getScheduledSessions() {
        return scheduledSessions;
    }

    public final StateFlow<Set<String>> getProcessingSessions() {
        return processingSessions;
    }

    public final boolean isProcessing(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return ((Set) _activeSessions.getValue()).contains(sessionId) || ((Set) _scheduledSessions.getValue()).contains(sessionId) || AgentJobRegistry.INSTANCE.hasAgentWork(sessionId);
    }

    private final Set<String> processingUnion() {
        return SetsKt.plus(SetsKt.plus((Set) _activeSessions.getValue(), (Iterable) _scheduledSessions.getValue()), (Iterable) AgentJobRegistry.INSTANCE.getParentsWithAgentWork().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishProcessing() {
        _processingSessions.setValue(processingUnion());
    }

    public final StateFlow<String> getCurrentToolStatus() {
        return currentToolStatus;
    }

    public final StateFlow<Long> getLastTaskFinishedAtMs() {
        return lastTaskFinishedAtMs;
    }

    public final StateFlow<Long> getCurrentRunStartedAtMs() {
        return currentRunStartedAtMs;
    }

    public final StateFlow<String> getCurrentToolName() {
        return currentToolName;
    }

    public final StateFlow<String> getCurrentToolTitle() {
        return currentToolTitle;
    }

    public final StateFlow<Boolean> isToolRunning() {
        return isToolRunning;
    }

    public final StateFlow<Boolean> isThinking() {
        return isThinking;
    }

    public final StateFlow<ToolOutcome> getLastToolOutcome() {
        return lastToolOutcome;
    }

    public final StateFlow<String> getLastToolName() {
        return lastToolName;
    }

    public final StateFlow<String> getLastToolTitle() {
        return lastToolTitle;
    }

    public final StateFlow<String> getLastToolStatus() {
        return lastToolStatus;
    }

    public final StateFlow<String> getLastReplyExcerpt() {
        return lastReplyExcerpt;
    }

    public final StateFlow<String> getCurrentSessionId() {
        return currentSessionId;
    }

    /* JADX INFO: compiled from: SessionActivityTracker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/service/SessionActivityTracker$OverlayTask;", "", "sessionId", "", "title", "startedAtMs", "", "finished", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZ)V", "getSessionId", "()Ljava/lang/String;", "getTitle", "getStartedAtMs", "()J", "getFinished", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", UserAskNotificationPlan.ACTION_OTHER, "hashCode", "", "toString", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final /* data */ class OverlayTask {
        public static final int $stable = 0;
        private final boolean finished;
        private final String sessionId;
        private final long startedAtMs;
        private final String title;

        public static /* synthetic */ OverlayTask copy$default(OverlayTask overlayTask, String str, String str2, long j, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = overlayTask.sessionId;
            }
            if ((i & 2) != 0) {
                str2 = overlayTask.title;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                j = overlayTask.startedAtMs;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                z = overlayTask.finished;
            }
            return overlayTask.copy(str, str3, j2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getStartedAtMs() {
            return this.startedAtMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getFinished() {
            return this.finished;
        }

        public final OverlayTask copy(String sessionId, String title, long startedAtMs, boolean finished) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(title, "title");
            return new OverlayTask(sessionId, title, startedAtMs, finished);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OverlayTask)) {
                return false;
            }
            OverlayTask overlayTask = (OverlayTask) other;
            return Intrinsics.areEqual(this.sessionId, overlayTask.sessionId) && Intrinsics.areEqual(this.title, overlayTask.title) && this.startedAtMs == overlayTask.startedAtMs && this.finished == overlayTask.finished;
        }

        public int hashCode() {
            return (((((this.sessionId.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.startedAtMs)) * 31) + Boolean.hashCode(this.finished);
        }

        public String toString() {
            return "OverlayTask(sessionId=" + this.sessionId + ", title=" + this.title + ", startedAtMs=" + this.startedAtMs + ", finished=" + this.finished + ")";
        }

        public OverlayTask(String sessionId, String title, long startedAtMs, boolean finished) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(title, "title");
            this.sessionId = sessionId;
            this.title = title;
            this.startedAtMs = startedAtMs;
            this.finished = finished;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ OverlayTask(String str, String str2, long j, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z2;
            if ((i & 8) == 0) {
                z2 = z;
            } else {
                z2 = false;
            }
            this(str, str2, j, z2);
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getTitle() {
            return this.title;
        }

        public final long getStartedAtMs() {
            return this.startedAtMs;
        }

        public final boolean getFinished() {
            return this.finished;
        }
    }

    public final StateFlow<List<OverlayTask>> getOverlayTasks() {
        return overlayTasks;
    }

    public final StateFlow<String> getFocusedTaskId() {
        return focusedTaskId;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a1 A[Catch: all -> 0x00cb, TryCatch #0 {, blocks: (B:5:0x0006, B:6:0x001b, B:8:0x0021, B:12:0x0035, B:14:0x003c, B:18:0x0049, B:35:0x00c3, B:19:0x0059, B:20:0x0070, B:22:0x0076, B:25:0x008d, B:31:0x00a5, B:33:0x00ba, B:30:0x00a1, B:34:0x00bf), top: B:41:0x0006 }] */
    private final void upsertTask(String sessionId, String title) {
        Object element$iv;
        Iterable $this$map$iv;
        OverlayTask overlayTaskCopy$default;
        String title2;
        synchronized (taskLock) {
            long now = SystemClock.elapsedRealtime();
            Iterable existing = (List) _overlayTasks.getValue();
            Iterable $this$firstOrNull$iv = existing;
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!Intrinsics.areEqual(((OverlayTask) element$iv).getSessionId(), sessionId));
            OverlayTask hit = (OverlayTask) element$iv;
            MutableStateFlow<List<OverlayTask>> mutableStateFlow = _overlayTasks;
            if (hit == null) {
                $this$map$iv = CollectionsKt.plus((Collection) existing, new OverlayTask(sessionId, title == null ? "" : title, now, false, 8, null));
            } else {
                Iterable $this$map$iv2 = existing;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                for (Object item$iv$iv : $this$map$iv2) {
                    OverlayTask it2 = (OverlayTask) item$iv$iv;
                    if (Intrinsics.areEqual(it2.getSessionId(), sessionId)) {
                        if (title == null) {
                            title2 = it2.getTitle();
                        } else {
                            title2 = !StringsKt.isBlank(title) ? title : null;
                            if (title2 == null) {
                                title2 = it2.getTitle();
                            }
                        }
                        overlayTaskCopy$default = OverlayTask.copy$default(it2, null, title2, now, false, 1, null);
                    } else {
                        overlayTaskCopy$default = it2;
                    }
                    destination$iv$iv.add(overlayTaskCopy$default);
                }
                $this$map$iv = (List) destination$iv$iv;
            }
            mutableStateFlow.setValue($this$map$iv);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void markTaskFinished(String sessionId) {
        synchronized (taskLock) {
            MutableStateFlow<List<OverlayTask>> mutableStateFlow = _overlayTasks;
            Iterable $this$map$iv = (Iterable) _overlayTasks.getValue();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                OverlayTask it = (OverlayTask) item$iv$iv;
                destination$iv$iv.add(Intrinsics.areEqual(it.getSessionId(), sessionId) ? OverlayTask.copy$default(it, null, null, 0L, true, 7, null) : it);
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void removeOverlayTask(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        synchronized (taskLock) {
            MutableStateFlow<List<OverlayTask>> mutableStateFlow = _overlayTasks;
            Iterable $this$filterNot$iv = (Iterable) _overlayTasks.getValue();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterNot$iv) {
                OverlayTask it = (OverlayTask) element$iv$iv;
                if (!Intrinsics.areEqual(it.getSessionId(), sessionId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            if (Intrinsics.areEqual(_focusedTaskId.getValue(), sessionId)) {
                _focusedTaskId.setValue((Object) null);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void dropFinishedOverlayTasks() {
        boolean z;
        Object element$iv;
        synchronized (taskLock) {
            Set running = (Set) _activeSessions.getValue();
            Iterable $this$filter$iv = (Iterable) _overlayTasks.getValue();
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$filter$iv.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv = it.next();
                OverlayTask it2 = (OverlayTask) element$iv$iv;
                if (!it2.getFinished() && running.contains(it2.getSessionId())) {
                    z = true;
                }
                if (z) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable kept = (List) destination$iv$iv;
            _overlayTasks.setValue(kept);
            Iterable $this$none$iv = kept;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                Iterator it3 = $this$none$iv.iterator();
                do {
                    if (!it3.hasNext()) {
                        z = true;
                        break;
                    }
                    element$iv = it3.next();
                } while (!Intrinsics.areEqual(((OverlayTask) element$iv).getSessionId(), _focusedTaskId.getValue()));
            } else {
                z = true;
            }
            if (z) {
                _focusedTaskId.setValue((Object) null);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void clearOverlayTasks() {
        synchronized (taskLock) {
            _overlayTasks.setValue(CollectionsKt.emptyList());
            _focusedTaskId.setValue((Object) null);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005a A[Catch: all -> 0x00a7, TryCatch #0 {, blocks: (B:5:0x0004, B:10:0x0015, B:12:0x001f, B:14:0x002a, B:30:0x0064, B:31:0x006c, B:33:0x0072, B:38:0x008b, B:36:0x0085, B:17:0x0034, B:18:0x0038, B:20:0x003e, B:29:0x005a), top: B:44:0x0004 }] */
    public final void cycleFocusedTask() {
        synchronized (taskLock) {
            List tasks = (List) _overlayTasks.getValue();
            if (tasks.size() < 2) {
                return;
            }
            String cur = (String) _focusedTaskId.getValue();
            if (cur != null) {
                List $this$any$iv = tasks;
                boolean z = false;
                if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                    for (Object element$iv : $this$any$iv) {
                        OverlayTask it = (OverlayTask) element$iv;
                        if (Intrinsics.areEqual(it.getSessionId(), cur)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (!z) {
                    cur = null;
                }
                if (cur == null) {
                    cur = ((OverlayTask) CollectionsKt.last(tasks)).getSessionId();
                }
            } else {
                cur = ((OverlayTask) CollectionsKt.last(tasks)).getSessionId();
            }
            int index$iv = 0;
            Iterator it2 = tasks.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    index$iv = -1;
                    break;
                }
                Object item$iv = it2.next();
                OverlayTask it3 = (OverlayTask) item$iv;
                if (Intrinsics.areEqual(it3.getSessionId(), cur)) {
                    break;
                } else {
                    index$iv++;
                }
            }
            int i = index$iv;
            _focusedTaskId.setValue(((OverlayTask) tasks.get((i + 1) % tasks.size())).getSessionId());
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Triple<OverlayTask, Integer, Integer> focusedTaskSlot() {
        List tasks = (List) _overlayTasks.getValue();
        if (tasks.isEmpty()) {
            return null;
        }
        String id = (String) _focusedTaskId.getValue();
        int index$iv = 0;
        Iterator it = tasks.iterator();
        while (true) {
            if (!it.hasNext()) {
                index$iv = -1;
                break;
            }
            Object item$iv = it.next();
            OverlayTask it2 = (OverlayTask) item$iv;
            if (Intrinsics.areEqual(it2.getSessionId(), id)) {
                break;
            }
            index$iv++;
        }
        Integer numValueOf = Integer.valueOf(index$iv);
        int it3 = numValueOf.intValue();
        Integer num = it3 >= 0 ? numValueOf : null;
        int idx = num != null ? num.intValue() : CollectionsKt.getLastIndex(tasks);
        return new Triple<>(tasks.get(idx), Integer.valueOf(idx + 1), Integer.valueOf(tasks.size()));
    }

    public final StateFlow<Boolean> getCameraSuppressActive() {
        return cameraSuppressActive;
    }

    public final void setCameraSuppressActive(boolean active) {
        _cameraSuppressActive.setValue(Boolean.valueOf(active));
    }

    public final boolean shouldRunServiceNow() {
        return shouldRunService();
    }

    private final boolean shouldRunService() {
        return (((Collection) _activeSessions.getValue()).isEmpty() && ((Collection) _presentSessions.getValue()).isEmpty() && !((Boolean) _overlayCompletionPending.getValue()).booleanValue() && ((Collection) _scheduledSessions.getValue()).isEmpty()) ? false : true;
    }

    public final void setOverlayCompletionPending(boolean pending) {
        if (((Boolean) _overlayCompletionPending.getValue()).booleanValue() == pending) {
            return;
        }
        _overlayCompletionPending.setValue(Boolean.valueOf(pending));
        Log.d(TAG, "overlayCompletionPending=" + pending);
        if (pending || shouldRunService()) {
            return;
        }
        stopService();
    }

    public final void setCompletionListener(Function2<? super String, ? super BackgroundTurnOutcome, Unit> listener) {
        completionListener = listener;
    }

    public final void publishLastReply(String sessionId, String fullText) {
        Sequence sequenceLineSequence;
        Sequence map;
        Sequence sequenceFilter;
        String collapsed;
        String excerpt;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (fullText == null || (sequenceLineSequence = StringsKt.lineSequence(fullText)) == null || (map = SequencesKt.map(sequenceLineSequence, new Function1() { // from class: com.openminis.app.service.SessionActivityTracker$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return SessionActivityTracker.publishLastReply$lambda$18((String) obj);
            }
        })) == null || (sequenceFilter = SequencesKt.filter(map, new Function1() { // from class: com.openminis.app.service.SessionActivityTracker$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SessionActivityTracker.publishLastReply$lambda$19((String) obj));
            }
        })) == null || (collapsed = SequencesKt.joinToString$default(sequenceFilter, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)) == null) {
            return;
        }
        if (StringsKt.isBlank(collapsed)) {
            collapsed = null;
        }
        if (collapsed != null) {
            if (collapsed.length() > REPLY_EXCERPT_MAX) {
                String strSubstring = collapsed.substring(0, REPLY_EXCERPT_MAX);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                excerpt = StringsKt.trimEnd(strSubstring).toString() + ToolTextTail.ELLIPSIS;
            } else {
                excerpt = collapsed;
            }
            _currentSessionId.setValue(sessionId);
            _lastReplyExcerpt.setValue(excerpt);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String publishLastReply$lambda$18(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim(it).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean publishLastReply$lambda$19(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    public final void dismissOverlay() {
        setOverlayCompletionPending(false);
        clearOverlayTasks();
        _lastReplyExcerpt.setValue((Object) null);
        _lastToolOutcome.setValue(ToolOutcome.Unknown);
        _lastToolName.setValue((Object) null);
        _lastToolTitle.setValue((Object) null);
        _lastToolStatus.setValue((Object) null);
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
        if (agentWorkCollectorStarted.compareAndSet(false, true)) {
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault())), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.service.SessionActivityTracker$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionActivityTracker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.service.SessionActivityTracker$init$1", f = "SessionActivityTracker.kt", i = {}, l = {596}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object $result) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (AgentJobRegistry.INSTANCE.getParentsWithAgentWork().collect(new FlowCollector() { // from class: com.openminis.app.service.SessionActivityTracker.init.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((Set<String>) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                            SessionActivityTracker.INSTANCE.publishProcessing();
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case SendReturnMode.PREF_SEND /* 1 */:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void setScheduledSessions(Set<String> sessions) {
        Intrinsics.checkNotNullParameter(sessions, Routes.SESSION_LIST);
        if (Intrinsics.areEqual(_scheduledSessions.getValue(), sessions)) {
            return;
        }
        _scheduledSessions.setValue(sessions);
        publishProcessing();
        Log.d(TAG, "Scheduled sessions: " + sessions.size() + " [" + CollectionsKt.joinToString$default(sessions, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.service.SessionActivityTracker$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return SessionActivityTracker.setScheduledSessions$lambda$21((String) obj);
            }
        }, 30, (Object) null) + "]");
        if (!shouldRunService()) {
            if (AgentForegroundService.INSTANCE.isAlive()) {
                stopService();
            }
        } else if (AgentForegroundService.INSTANCE.isAlive()) {
            updateService();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence setScheduledSessions$lambda$21(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.take(it, 8);
    }

    public final StateFlow<ScheduledWait> getScheduledWait() {
        return scheduledWait;
    }

    public final void setScheduledWait(ScheduledWait wait) {
        if (Intrinsics.areEqual(_scheduledWait.getValue(), wait)) {
            return;
        }
        _scheduledWait.setValue(wait);
        if (!AgentForegroundService.INSTANCE.isAlive() || !shouldRunService()) {
            return;
        }
        updateService();
    }

    public final StateFlow<ScheduledFiring> getScheduledFiring() {
        return scheduledFiring;
    }

    public final void setScheduledFiring(ScheduledFiring firing) {
        if (Intrinsics.areEqual(_scheduledFiring.getValue(), firing)) {
            return;
        }
        _scheduledFiring.setValue(firing);
        if (!AgentForegroundService.INSTANCE.isAlive() || !shouldRunService()) {
            return;
        }
        updateService();
    }

    public final void stopAllByUser() {
        cancelAllActiveStreams();
        Context context = appContext;
        if (context == null) {
            return;
        }
        ScheduledTaskManager manager = new ScheduledTaskManager(context);
        for (String sid : (Set) _scheduledSessions.getValue()) {
            manager.disableAllCreatedBy(sid, "user stopped from the notification");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setActive$default(SessionActivityTracker sessionActivityTracker, String str, Function0 function0, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        sessionActivityTracker.setActive(str, function0, str2);
    }

    public final void setActive(String sessionId, Function0<Unit> onStop, String sessionTitle) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        upsertTask(sessionId, sessionTitle);
        boolean wasIdle = !shouldRunService();
        boolean wasRunIdle = ((Set) _activeSessions.getValue()).isEmpty();
        synchronized (pendingErrorFlag) {
            pendingErrorFlag.remove(sessionId);
        }
        synchronized (pendingInterruptFlag) {
            pendingInterruptFlag.remove(sessionId);
        }
        _activeSessions.setValue(SetsKt.plus((Set) _activeSessions.getValue(), sessionId));
        publishProcessing();
        if (onStop != null) {
            synchronized (streamCancellers) {
                streamCancellers.put(sessionId, onStop);
                Unit unit = Unit.INSTANCE;
            }
        }
        _currentSessionId.setValue(sessionId);
        _lastReplyExcerpt.setValue((Object) null);
        _isThinking.setValue(false);
        _lastToolName.setValue((Object) null);
        _lastToolTitle.setValue((Object) null);
        _lastToolStatus.setValue((Object) null);
        if (wasRunIdle) {
            _lastTaskFinishedAtMs.setValue((Object) null);
            _currentRunStartedAtMs.setValue(Long.valueOf(SystemClock.elapsedRealtime()));
        }
        Log.d(TAG, "Session activated: " + sessionId + " (total: " + ((Set) _activeSessions.getValue()).size() + ")");
        if (wasIdle) {
            startServiceIfNeeded();
        } else {
            updateService();
        }
    }

    public final void setInactive(String sessionId) {
        boolean wasError;
        boolean wasInterrupted;
        Function2<? super String, ? super BackgroundTurnOutcome, Unit> function2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        boolean wasActive = ((Set) _activeSessions.getValue()).contains(sessionId);
        _activeSessions.setValue(SetsKt.minus((Set) _activeSessions.getValue(), sessionId));
        publishProcessing();
        markTaskFinished(sessionId);
        synchronized (streamCancellers) {
            streamCancellers.remove(sessionId);
        }
        synchronized (pendingErrorFlag) {
            wasError = pendingErrorFlag.remove(sessionId);
        }
        synchronized (pendingInterruptFlag) {
            wasInterrupted = pendingInterruptFlag.remove(sessionId);
        }
        Log.d(TAG, "Session deactivated: " + sessionId + " (total: " + ((Set) _activeSessions.getValue()).size() + ")");
        if (((Set) _activeSessions.getValue()).isEmpty()) {
            _currentToolStatus.setValue("Idle");
            _currentToolName.setValue((Object) null);
            _currentToolTitle.setValue((Object) null);
            _isToolRunning.setValue(false);
            _isThinking.setValue(false);
            if (wasActive) {
                _lastTaskFinishedAtMs.setValue(Long.valueOf(SystemClock.elapsedRealtime()));
            }
            if (wasError) {
                _lastToolOutcome.setValue(ToolOutcome.Error);
            }
        }
        if (!shouldRunService()) {
            stopService();
        } else {
            updateService();
        }
        if (wasActive && (function2 = completionListener) != null) {
            function2.invoke(sessionId, BackgroundTurnOutcome.Companion.decide(wasError, false, wasInterrupted, false));
        }
    }

    public final void markStreamError(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        synchronized (pendingErrorFlag) {
            pendingErrorFlag.add(sessionId);
        }
    }

    public final void markStreamInterrupted(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (((Set) _activeSessions.getValue()).contains(sessionId)) {
            synchronized (pendingInterruptFlag) {
                pendingInterruptFlag.add(sessionId);
            }
        }
    }

    public final void setPresent(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (((Set) _presentSessions.getValue()).contains(sessionId)) {
            return;
        }
        boolean wasIdle = !shouldRunService();
        _presentSessions.setValue(SetsKt.plus((Set) _presentSessions.getValue(), sessionId));
        Log.d(TAG, "Presence set: " + sessionId + " (present total: " + ((Set) _presentSessions.getValue()).size() + ")");
        if (wasIdle) {
            startServiceIfNeeded();
        } else {
            updateService();
        }
    }

    public final void setAbsent(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (((Set) _presentSessions.getValue()).contains(sessionId)) {
            _presentSessions.setValue(SetsKt.minus((Set) _presentSessions.getValue(), sessionId));
            Log.d(TAG, "Presence cleared: " + sessionId + " (present total: " + ((Set) _presentSessions.getValue()).size() + ")");
            if (!shouldRunService()) {
                stopService();
            } else {
                updateService();
            }
        }
    }

    public final void clearPresence() {
        if (((Set) _presentSessions.getValue()).isEmpty()) {
            return;
        }
        _presentSessions.setValue(SetsKt.emptySet());
        Log.d(TAG, "Presence cleared (all)");
        if (!shouldRunService()) {
            stopService();
        } else {
            updateService();
        }
    }

    public final void cancelAllActiveStreams() {
        List snapshot;
        synchronized (streamCancellers) {
            snapshot = CollectionsKt.toList(streamCancellers.values());
        }
        Log.d(TAG, "cancelAllActiveStreams: dispatching to " + snapshot.size() + " session(s)");
        for (Object obj : snapshot) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            Function0 cancel = (Function0) obj;
            try {
                cancel.invoke();
            } catch (Exception e) {
                Log.w(TAG, "stream canceller threw: " + e.getMessage());
            }
        }
    }

    public final boolean isActive(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return ((Set) _activeSessions.getValue()).contains(sessionId);
    }

    public final void updateToolStatus(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        _currentToolStatus.setValue(status);
        if (!((Collection) _activeSessions.getValue()).isEmpty()) {
            updateService();
        }
    }

    public final void updateToolStatus(String status, String toolName, boolean isRunning) {
        Intrinsics.checkNotNullParameter(status, "status");
        updateToolStatus(status, toolName, isRunning, null);
    }

    public final void updateToolStatus(String status, String toolName, boolean isRunning, String toolTitle) {
        Intrinsics.checkNotNullParameter(status, "status");
        _currentToolStatus.setValue(status);
        _currentToolName.setValue(toolName);
        Unit unit = null;
        _currentToolTitle.setValue((toolTitle == null || StringsKt.isBlank(toolTitle)) ? null : toolTitle);
        _isToolRunning.setValue(Boolean.valueOf(isRunning));
        if (isRunning) {
            _isThinking.setValue(false);
        }
        if (isRunning) {
            _lastToolOutcome.setValue(ToolOutcome.Unknown);
        }
        if (isRunning && toolName != null) {
            try {
                Result.Companion companion = Result.Companion;
                SessionActivityTracker sessionActivityTracker = this;
                Function4<? super String, ? super String, ? super String, ? super ToolOutcome, Unit> function4 = toolEventListener;
                if (function4 != null) {
                    function4.invoke(_currentSessionId.getValue(), toolName, _currentToolTitle.getValue(), (Object) null);
                    unit = Unit.INSTANCE;
                }
                Result.constructor-impl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }
        if (!((Collection) _activeSessions.getValue()).isEmpty()) {
            updateService();
        }
    }

    public final Function4<String, String, String, ToolOutcome, Unit> getToolEventListener() {
        return toolEventListener;
    }

    public final void setToolEventListener(Function4<? super String, ? super String, ? super String, ? super ToolOutcome, Unit> function4) {
        toolEventListener = function4;
    }

    public final void toolStarted() {
        inFlightTools.incrementAndGet();
    }

    public final void toolFinished() {
        if (inFlightTools.decrementAndGet() < 0) {
            inFlightTools.set(0);
        }
    }

    public final void setThinking(boolean thinking) {
        if (((Boolean) _isThinking.getValue()).booleanValue() == thinking) {
            return;
        }
        _isThinking.setValue(Boolean.valueOf(thinking));
        if (!((Collection) _activeSessions.getValue()).isEmpty()) {
            updateService();
        }
    }

    public static /* synthetic */ void clearToolRunning$default(SessionActivityTracker sessionActivityTracker, ToolOutcome toolOutcome, int i, Object obj) {
        if ((i & 1) != 0) {
            toolOutcome = ToolOutcome.Unknown;
        }
        sessionActivityTracker.clearToolRunning(toolOutcome);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    public final void clearToolRunning(ToolOutcome outcome) {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (inFlightTools.get() > 1) {
            return;
        }
        if (((Boolean) _isToolRunning.getValue()).booleanValue() || _currentToolName.getValue() != null) {
            _lastToolName.setValue(_currentToolName.getValue());
            _lastToolTitle.setValue(_currentToolTitle.getValue());
            MutableStateFlow<String> mutableStateFlow = _lastToolStatus;
            String it = (String) _currentToolStatus.getValue();
            if (it == null) {
                it = null;
            } else {
                if (!((StringsKt.isBlank(it) || StringsKt.equals(it, "Idle", true)) ? false : true)) {
                    it = null;
                }
            }
            mutableStateFlow.setValue(it);
            String n = (String) _lastToolName.getValue();
            if (n != null) {
                SessionActivityTracker sessionActivityTracker = INSTANCE;
                try {
                    Result.Companion companion = Result.Companion;
                    Function4<? super String, ? super String, ? super String, ? super ToolOutcome, Unit> function4 = toolEventListener;
                    if (function4 != null) {
                        function4.invoke(_currentSessionId.getValue(), n, _lastToolTitle.getValue(), outcome);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Result.box-impl(obj);
            }
            _currentToolName.setValue((Object) null);
            _currentToolTitle.setValue((Object) null);
            _isToolRunning.setValue(false);
            _lastToolOutcome.setValue(outcome);
            if (((Collection) _activeSessions.getValue()).isEmpty()) {
                return;
            }
            updateService();
        }
    }

    public final boolean getStartRefused() {
        return startRefused;
    }

    private final void dispatchStart(Context context) {
        boolean started = AgentForegroundService.INSTANCE.startService(context, sessionCountForNotification$app_githubDebug(), statusForNotification$app_githubDebug());
        startRefused = !started;
        if (!started) {
            serviceWanted = false;
        }
    }

    public final void onAppForegrounded() {
        if (startRefused) {
            startRefused = false;
            if (shouldRunService() && !AgentForegroundService.INSTANCE.isAlive()) {
                Log.d(TAG, "retrying the foreground service start refused in the background");
                startServiceIfNeeded();
            }
        }
    }

    private final void startServiceIfNeeded() {
        Context context = appContext;
        if (context == null) {
            Log.w(TAG, "Context not initialized, cannot start service");
            return;
        }
        synchronized (serviceLock) {
            if (!INSTANCE.shouldRunService()) {
                Log.d(TAG, "start requested but nothing needs the service — skipped");
                return;
            }
            serviceWanted = true;
            INSTANCE.dispatchStart(context);
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void updateService() {
        Context context = appContext;
        if (context == null) {
            return;
        }
        synchronized (serviceLock) {
            if (!INSTANCE.shouldRunService()) {
                Log.d(TAG, "update requested after the service was stopped — skipped");
                return;
            }
            serviceWanted = true;
            INSTANCE.dispatchStart(context);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final int sessionCountForNotification$app_githubDebug() {
        return !((Collection) _activeSessions.getValue()).isEmpty() ? ((Set) _activeSessions.getValue()).size() : SetsKt.plus((Set) _presentSessions.getValue(), (Iterable) _scheduledSessions.getValue()).size();
    }

    public final String statusForNotification$app_githubDebug() {
        String string;
        String string2;
        Context ctx = appContext;
        int activeCount = ((Set) _activeSessions.getValue()).size();
        if (activeCount > 0) {
            String tool = (String) _currentToolStatus.getValue();
            if (!StringsKt.isBlank(tool) && !Intrinsics.areEqual(tool, "Idle")) {
                return tool;
            }
            if (ctx == null) {
                return activeCount == 1 ? "1 task running" : activeCount + " tasks running";
            }
            if (activeCount == 1) {
                String string3 = ctx.getString(R.string.notif_one_task_running);
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            String string4 = ctx.getString(R.string.notif_n_tasks_running, Integer.valueOf(activeCount));
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        if (!((Collection) _scheduledSessions.getValue()).isEmpty()) {
            return (ctx == null || (string2 = ctx.getString(R.string.notif_scheduled_waiting)) == null) ? "Waiting for scheduled tasks" : string2;
        }
        if (((Collection) _presentSessions.getValue()).isEmpty()) {
            return "Idle";
        }
        return (ctx == null || (string = ctx.getString(R.string.notif_in_session)) == null) ? "In session" : string;
    }

    private final void stopService() {
        Context context = appContext;
        if (context == null) {
            Log.w(TAG, "Context not initialized, cannot stop service");
            return;
        }
        synchronized (serviceLock) {
            serviceWanted = false;
            AgentForegroundService.INSTANCE.stopService(context);
            Log.d(TAG, "All sessions complete, service stopped");
        }
    }
}
