package com.openminis.app.agent.jobs;

import androidx.autofill.HintConstants;
import com.google.common.net.HttpHeaders;
import com.mibot.core.eval.RunFacts;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.module.ModuleCapability;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: AgentJobRegistry.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002¯\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJj\u00100\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00052\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010:\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010>\u001a\u00020?J\u0010\u0010@\u001a\u0004\u0018\u00010\u00122\u0006\u0010A\u001a\u00020\u0005J\u0010\u0010B\u001a\u0004\u0018\u00010\u00122\u0006\u00102\u001a\u00020\u0005J\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00120DJ\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00120D2\u0006\u0010)\u001a\u00020\u0005J\u0010\u0010F\u001a\u0004\u0018\u00010\u00122\u0006\u0010=\u001a\u00020\u0005J\u000e\u0010G\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0005J\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0011J\u000e\u0010K\u001a\u00020?2\u0006\u0010)\u001a\u00020\u0005J\u001e\u0010L\u001a\u00020?2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010M\u001a\u00020NH\u0086@¢\u0006\u0002\u0010OJ\"\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00050X2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\u000e\u0010[\u001a\u00020?2\u0006\u0010)\u001a\u00020\u0005J\"\u0010^\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00052\u0012\u0010_\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020?0$J\u000e\u0010`\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010a\u001a\u00020?2\u0006\u0010b\u001a\u00020SJ\u000e\u0010c\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010d\u001a\u00020?2\u0006\u0010e\u001a\u00020\u0005J\u0016\u0010f\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u0005J\b\u0010h\u001a\u00020!H\u0002J \u0010i\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010j\u001a\u00020\u00052\u0006\u0010k\u001a\u00020\u0007J\u0006\u0010l\u001a\u00020!J&\u0010m\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020\u00052\u0012\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120$H\u0002J\u0016\u0010o\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010p\u001a\u00020\u0005J\u0016\u0010q\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005J\u0016\u0010r\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010s\u001a\u00020\u0005J\u0016\u0010t\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010u\u001a\u00020\u0005J\"\u0010v\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020!0$J\u0016\u0010x\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010:\u001a\u00020;J*\u0010y\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\b\u0010z\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010{\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 J\"\u0010~\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020?0$J$\u0010\u0080\u0001\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0013\u0010\u0081\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050D0 J\u001e\u0010\u0083\u0001\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\r\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020!0 J\u0018\u0010\u0085\u0001\u001a\u00020?2\u0006\u0010+\u001a\u00020\u00052\u0007\u0010\u0086\u0001\u001a\u00020\u0005J\u001e\u0010\u0087\u0001\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050DJ\u0015\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050D2\u0006\u0010+\u001a\u00020\u0005J$\u0010\u008a\u0001\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\b\u0010\u008b\u0001\u001a\u00030\u008c\u00012\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0005J\u0017\u0010\u008e\u0001\u001a\u00020!2\u0006\u0010+\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u0005J\u0017\u0010\u008f\u0001\u001a\u00020!2\u0006\u00102\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u0005J\u0017\u0010\u0090\u0001\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u0005J\u0018\u0010\u0091\u0001\u001a\u00020!2\u0007\u0010\u0092\u0001\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\u0005J\u000f\u0010\u0097\u0001\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0005J\u000f\u0010\u0098\u0001\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0005J\u000f\u0010\u0099\u0001\u001a\u00020?2\u0006\u0010)\u001a\u00020\u0005J\r\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050DJ\u000f\u0010\u009b\u0001\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0005J\u001a\u0010\u009c\u0001\u001a\u00020\u00052\t\b\u0002\u0010\u009d\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b\u009e\u0001J\u0012\u0010 \u0001\u001a\u00020!2\t\b\u0002\u0010¡\u0001\u001a\u00020NJ\u000f\u0010¢\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b£\u0001J\u0011\u0010¤\u0001\u001a\u00020!2\u0006\u0010@\u001a\u00020\u0012H\u0002J\u001e\u0010¦\u0001\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00052\r\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070 J\u000f\u0010¨\u0001\u001a\u00020!2\u0006\u0010)\u001a\u00020\u0005J\u0013\u0010©\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010@\u001a\u00020\u0012H\u0002J\u0019\u0010ª\u0001\u001a\u00030«\u00012\u0006\u0010@\u001a\u00020\u00122\u0007\u0010\u008d\u0001\u001a\u00020\u0005J\u001a\u0010¬\u0001\u001a\u0004\u0018\u00010\u00052\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010N¢\u0006\u0003\u0010®\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00110\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR6\u0010\u001e\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001fj\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 `\"X\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010#\u001a6\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020!0$0\u001fj\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020!0$`\"X\u0082\u0004¢\u0006\u0002\n\u0000Ra\u0010%\u001aI\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(*\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b'\u0012\b\b(\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020!\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0011\u0010H\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bI\u0010\u000bR\u000e\u0010P\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020S0RX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020VX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050X0\u0014¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0016R&\u0010\\\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020?0$0]X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010|\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020?0$0]X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010}\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050R0]X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u007f\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050D0 0]X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0082\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0]X\u0082\u0004¢\u0006\u0002\n\u0000R:\u0010\u0093\u0001\u001a*\u0012\r\u0012\u000b \u0095\u0001*\u0004\u0018\u00010\u00050\u0005 \u0095\u0001*\u0013\u0012\r\u0012\u000b \u0095\u0001*\u0004\u0018\u00010\u00050\u0005\u0018\u00010X0\u0094\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010\u0096\u0001R\u0015\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050XX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010¥\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070 0]X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006°\u0001"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobRegistry;", "", "<init>", "()V", "TAG", "", "MAX_CONCURRENT_CHILD_JOBS_PER_PARENT", "", "value", "maxConcurrentChildJobsPerParent", "getMaxConcurrentChildJobsPerParent", "()I", "debugSetMaxConcurrentChildJobs", "n", "(Ljava/lang/Integer;)I", "_jobs", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/agent/jobs/AgentJob;", "jobs", "Lkotlinx/coroutines/flow/StateFlow;", "getJobs", "()Lkotlinx/coroutines/flow/StateFlow;", "_completions", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/openminis/app/agent/jobs/AgentJobCompletion;", "completions", "Lkotlinx/coroutines/flow/SharedFlow;", "getCompletions", "()Lkotlinx/coroutines/flow/SharedFlow;", "cancelHooks", "Ljava/util/HashMap;", "Lkotlin/Function0;", "", "Lkotlin/collections/HashMap;", "completionHooks", "Lkotlin/Function1;", "followUpDispatcher", "Lkotlin/Function3;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "parentSessionId", "text", "jobId", "getFollowUpDispatcher", "()Lkotlin/jvm/functions/Function3;", "setFollowUpDispatcher", "(Lkotlin/jvm/functions/Function3;)V", ModuleCapability.REGISTER, ChatSearchUnits.TITLE, "label", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/openminis/app/agent/jobs/AgentJobOrigin;", "trigger", "Lcom/openminis/app/agent/jobs/AgentJobTrigger;", "target", "Lcom/openminis/app/agent/jobs/AgentJobTarget;", PageDialog.PROMPT, "then", "Lcom/openminis/app/agent/jobs/AgentJobThen;", "agentName", "runSessionId", "wasResumed", "", "job", "id", "jobByLabel", "list", "", "activeChildren", "jobForSession", "runningChildJobCount", "totalRunningChildJobCount", "getTotalRunningChildJobCount", "runningChildJobCountsByParent", "canStartChildJob", "awaitChildSlot", "timeoutMs", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "MAX_QUEUED_DELEGATIONS_PER_PARENT", "queuedDelegations", "", "Lcom/openminis/app/agent/jobs/AgentJobRegistry$QueuedDelegation;", "queueRevision", "registryScope", "Lkotlinx/coroutines/CoroutineScope;", "parentsWithAgentWork", "", "getParentsWithAgentWork", "computeParentsWithAgentWork", "hasAgentWork", "queuedStarters", "Ljava/util/concurrent/ConcurrentHashMap;", "registerQueuedStarter", "starter", "unregisterQueuedStarter", "enqueueDelegation", "item", "queuedCount", "isQueued", "toolUseId", "dropQueuedDelegations", HelperHandoff.KEY_REASON, "drainQueuedDelegations", "siblingSummary", "excludingJobId", "interruptedCount", "drainIfStalled", "update", "f", "setTierUsed", "tier", "setModelOrigin", "setProgressLevel", "level", "setSummaryLine", "line", "setCompletionHook", "hook", "setThen", "markRunning", "sessionId", "onCancel", "steerHooks", "missedSteers", "registerSteerHook", "missedSteerDrains", "registerMissedSteerDrain", "drain", "tabReleases", "registerTabRelease", "release", "steer", "message", "recordMissedSteers", "messages", "missedSteersFor", RunFacts.LEGACY_FINISH, "state", "Lcom/openminis/app/agent/jobs/AgentJobState;", "result", "cancel", "cancelByLabel", "cancelAll", "cancelSiblings", "ofChildSessionId", "mutedParents", "", "kotlin.jvm.PlatformType", "Ljava/util/Set;", "muteDelegationResults", "clearDelegationMute", "isDelegationMuted", "mutedSnapshot", "activeChildCount", "stopDiagCaller", "frames", "stopDiagCaller$app_githubDebug", "STOP_DIAG_SELF", "pruneFinished", "olderThanMs", "resetForTest", "resetForTest$app_githubDebug", "runThen", "interruptedCounters", "registerInterruptedCounter", "counter", "unregisterInterruptedCounter", "siblingsFor", "completionCallback", "Lcom/openminis/app/agent/jobs/AgentCallback;", "elapsedClock", "ms", "(Ljava/lang/Long;)Ljava/lang/String;", "QueuedDelegation", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AgentJobRegistry {
    public static final int $stable;
    public static final int MAX_CONCURRENT_CHILD_JOBS_PER_PARENT = 3;
    public static final int MAX_QUEUED_DELEGATIONS_PER_PARENT = 10;
    private static final Set<String> STOP_DIAG_SELF;
    private static final String TAG = "AgentJobRegistry";
    private static volatile Function3<? super String, ? super String, ? super String, Unit> followUpDispatcher;
    private static final ConcurrentHashMap<String, Function0<Integer>> interruptedCounters;
    private static final ConcurrentHashMap<String, Function0<List<String>>> missedSteerDrains;
    private static final ConcurrentHashMap<String, List<String>> missedSteers;
    private static final Set<String> mutedParents;
    private static final StateFlow<Set<String>> parentsWithAgentWork;
    private static final ConcurrentHashMap<String, Function1<QueuedDelegation, Boolean>> queuedStarters;
    private static final ConcurrentHashMap<String, Function1<String, Boolean>> steerHooks;
    private static final ConcurrentHashMap<String, Function0<Unit>> tabReleases;
    public static final AgentJobRegistry INSTANCE = new AgentJobRegistry();
    private static volatile int maxConcurrentChildJobsPerParent = 3;
    private static final MutableStateFlow<Map<String, AgentJob>> _jobs = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
    private static final StateFlow<Map<String, AgentJob>> jobs = FlowKt.asStateFlow(_jobs);
    private static final MutableSharedFlow<AgentJobCompletion> _completions = SharedFlowKt.MutableSharedFlow$default(0, 16, null, 5, null);
    private static final SharedFlow<AgentJobCompletion> completions = FlowKt.asSharedFlow(_completions);
    private static final HashMap<String, Function0<Unit>> cancelHooks = new HashMap<>();
    private static final HashMap<String, Function1<AgentJob, Unit>> completionHooks = new HashMap<>();
    private static final List<QueuedDelegation> queuedDelegations = new ArrayList();
    private static final MutableStateFlow<Integer> queueRevision = StateFlowKt.MutableStateFlow(0);
    private static final CoroutineScope registryScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));

    /* JADX INFO: renamed from: com.openminis.app.agent.jobs.AgentJobRegistry$awaitChildSlot$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.jobs.AgentJobRegistry", f = "AgentJobRegistry.kt", i = {}, l = {StatusLine.HTTP_TEMP_REDIRECT}, m = "awaitChildSlot", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AgentJobRegistry.this.awaitChildSlot(null, 0L, this);
        }
    }

    private AgentJobRegistry() {
    }

    public final int getMaxConcurrentChildJobsPerParent() {
        return maxConcurrentChildJobsPerParent;
    }

    static {
        MutableStateFlow flow = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        BuildersKt__Builders_commonKt.launch$default(registryScope, null, null, new AgentJobRegistry$parentsWithAgentWork$1$1(flow, null), 3, null);
        parentsWithAgentWork = flow;
        queuedStarters = new ConcurrentHashMap<>();
        steerHooks = new ConcurrentHashMap<>();
        missedSteers = new ConcurrentHashMap<>();
        missedSteerDrains = new ConcurrentHashMap<>();
        tabReleases = new ConcurrentHashMap<>();
        mutedParents = Collections.synchronizedSet(new LinkedHashSet());
        STOP_DIAG_SELF = SetsKt.setOf((Object[]) new String[]{"stopDiagCaller", "stopDiagCaller$default", "muteDelegationResults", "clearDelegationMute", "isDelegationMuted"});
        interruptedCounters = new ConcurrentHashMap<>();
        $stable = 8;
    }

    public final int debugSetMaxConcurrentChildJobs(Integer n) {
        maxConcurrentChildJobsPerParent = RangesKt.coerceIn(n != null ? n.intValue() : 3, 1, 32);
        AppLogger.INSTANCE.info(TAG, "[T-loadtest-limits] maxConcurrentChildJobsPerParent=" + maxConcurrentChildJobsPerParent);
        drainIfStalled();
        return maxConcurrentChildJobsPerParent;
    }

    public final StateFlow<Map<String, AgentJob>> getJobs() {
        return jobs;
    }

    public final SharedFlow<AgentJobCompletion> getCompletions() {
        return completions;
    }

    public final Function3<String, String, String, Unit> getFollowUpDispatcher() {
        return followUpDispatcher;
    }

    public final void setFollowUpDispatcher(Function3<? super String, ? super String, ? super String, Unit> function3) {
        followUpDispatcher = function3;
    }

    public final AgentJob register(String title, String label, AgentJobOrigin origin, AgentJobTrigger trigger, AgentJobTarget target, String prompt, AgentJobThen then, String agentName, String runSessionId, boolean wasResumed) {
        AgentJobThen resolvedThen;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(target, "target");
        if (then == null) {
            resolvedThen = target.isChildOfCurrent() ? new AgentJobThen.FollowUpParent(null) : AgentJobThen.None.INSTANCE;
        } else {
            resolvedThen = then;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        AgentJob job = new AgentJob(string, label, title, origin, trigger, target, prompt, resolvedThen, null, 0, null, runSessionId, null, null, agentName, wasResumed, null, null, 0L, null, null, null, 4142848, null);
        _jobs.setValue(MapsKt.plus(_jobs.getValue(), TuplesKt.to(job.getId(), job)));
        AppLogger.INSTANCE.info(TAG, "REGISTER " + job.getLogLabel() + " then=" + resolvedThen);
        return job;
    }

    public final AgentJob job(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return _jobs.getValue().get(id);
    }

    public final AgentJob jobByLabel(String label) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(label, "label");
        Iterable $this$firstOrNull$iv = _jobs.getValue().values();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            AgentJob it2 = (AgentJob) element$iv;
            if (Intrinsics.areEqual(it2.getLabel(), label) && it2.isActive()) {
                return (AgentJob) element$iv;
            }
        }
        element$iv = null;
        return (AgentJob) element$iv;
    }

    public final List<AgentJob> list() {
        Iterable $this$sortedByDescending$iv = _jobs.getValue().values();
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$list$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                AgentJob it = (AgentJob) t2;
                AgentJob it2 = (AgentJob) t;
                return ComparisonsKt.compareValues(Long.valueOf(it.getCreatedAtMs()), Long.valueOf(it2.getCreatedAtMs()));
            }
        });
    }

    public final List<AgentJob> activeChildren(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Iterable $this$filter$iv = _jobs.getValue().values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AgentJob it = (AgentJob) element$iv$iv;
            if (Intrinsics.areEqual(it.getTarget().getParentSessionIdOrNull(), parentSessionId) && it.isActive()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$activeChildren$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                AgentJob it2 = (AgentJob) t;
                AgentJob it3 = (AgentJob) t2;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getCreatedAtMs()), Long.valueOf(it3.getCreatedAtMs()));
            }
        });
    }

    public final AgentJob jobForSession(String runSessionId) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(runSessionId, "runSessionId");
        Iterable $this$firstOrNull$iv = _jobs.getValue().values();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            AgentJob it2 = (AgentJob) element$iv;
            if (Intrinsics.areEqual(it2.getRunSessionId(), runSessionId)) {
                return (AgentJob) element$iv;
            }
        }
        element$iv = null;
        return (AgentJob) element$iv;
    }

    public final int runningChildJobCount(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Iterable $this$count$iv = _jobs.getValue().values();
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            AgentJob it = (AgentJob) element$iv;
            if ((Intrinsics.areEqual(it.getTarget().getParentSessionIdOrNull(), parentSessionId) && it.isActive()) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    public final int getTotalRunningChildJobCount() {
        Iterable $this$count$iv = _jobs.getValue().values();
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            AgentJob it = (AgentJob) element$iv;
            if ((it.getTarget().isChildOfCurrent() && it.isActive()) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    public final Map<String, Integer> runningChildJobCountsByParent() {
        Iterable $this$filter$iv = _jobs.getValue().values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AgentJob it = (AgentJob) element$iv$iv;
            if (it.isActive()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            AgentJob it2 = (AgentJob) element$iv$iv$iv;
            String parentSessionIdOrNull = it2.getTarget().getParentSessionIdOrNull();
            if (parentSessionIdOrNull != null) {
                destination$iv$iv2.add(parentSessionIdOrNull);
            }
        }
        final Iterable $this$groupingBy$iv = (List) destination$iv$iv2;
        return GroupingKt.eachCount(new Grouping<String, String>() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$runningChildJobCountsByParent$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            public Iterator<String> sourceIterator() {
                return $this$groupingBy$iv.iterator();
            }

            @Override // kotlin.collections.Grouping
            public String keyOf(String element) {
                String it3 = element;
                return it3;
            }
        });
    }

    public final boolean canStartChildJob(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        return runningChildJobCount(parentSessionId) < maxConcurrentChildJobsPerParent;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitChildSlot(String parentSessionId, long timeoutMs, Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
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
                if (canStartChildJob(parentSessionId)) {
                    return Boxing.boxBoolean(true);
                }
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(parentSessionId, null);
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(timeoutMs, anonymousClass2, anonymousClass1);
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
        Boolean bool = (Boolean) objWithTimeoutOrNull;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.jobs.AgentJobRegistry$awaitChildSlot$2, reason: invalid class name */
    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.jobs.AgentJobRegistry$awaitChildSlot$2", f = "AgentJobRegistry.kt", i = {}, l = {StatusLine.HTTP_PERM_REDIRECT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $parentSessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$parentSessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$parentSessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.openminis.app.agent.jobs.AgentJobRegistry$awaitChildSlot$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AgentJobRegistry.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", "", "Lcom/openminis/app/agent/jobs/AgentJob;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.agent.jobs.AgentJobRegistry$awaitChildSlot$2$1", f = "AgentJobRegistry.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Map<String, ? extends AgentJob>, Continuation<? super Boolean>, Object> {
            final /* synthetic */ String $parentSessionId;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$parentSessionId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$parentSessionId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends AgentJob> map, Continuation<? super Boolean> continuation) {
                return invoke2((Map<String, AgentJob>) map, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(Map<String, AgentJob> map, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass1) create(map, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(AgentJobRegistry.INSTANCE.canStartChildJob(this.$parentSessionId));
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
                    if (FlowKt.first(AgentJobRegistry.INSTANCE.getJobs(), new AnonymousClass1(this.$parentSessionId, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Boxing.boxBoolean(true);
        }
    }

    /* JADX INFO: compiled from: AgentJobRegistry.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/agent/jobs/AgentJobRegistry$QueuedDelegation;", "", "parentSessionId", "", "argsJson", "toolUseId", "queuedAtMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getParentSessionId", "()Ljava/lang/String;", "getArgsJson", "getToolUseId", "getQueuedAtMs", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class QueuedDelegation {
        public static final int $stable = 0;
        private final String argsJson;
        private final String parentSessionId;
        private final long queuedAtMs;
        private final String toolUseId;

        public static /* synthetic */ QueuedDelegation copy$default(QueuedDelegation queuedDelegation, String str, String str2, String str3, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = queuedDelegation.parentSessionId;
            }
            if ((i & 2) != 0) {
                str2 = queuedDelegation.argsJson;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                str3 = queuedDelegation.toolUseId;
            }
            String str5 = str3;
            if ((i & 8) != 0) {
                j = queuedDelegation.queuedAtMs;
            }
            return queuedDelegation.copy(str, str4, str5, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getParentSessionId() {
            return this.parentSessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getArgsJson() {
            return this.argsJson;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getToolUseId() {
            return this.toolUseId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getQueuedAtMs() {
            return this.queuedAtMs;
        }

        public final QueuedDelegation copy(String parentSessionId, String argsJson, String toolUseId, long queuedAtMs) {
            Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
            return new QueuedDelegation(parentSessionId, argsJson, toolUseId, queuedAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QueuedDelegation)) {
                return false;
            }
            QueuedDelegation queuedDelegation = (QueuedDelegation) other;
            return Intrinsics.areEqual(this.parentSessionId, queuedDelegation.parentSessionId) && Intrinsics.areEqual(this.argsJson, queuedDelegation.argsJson) && Intrinsics.areEqual(this.toolUseId, queuedDelegation.toolUseId) && this.queuedAtMs == queuedDelegation.queuedAtMs;
        }

        public int hashCode() {
            return (((((this.parentSessionId.hashCode() * 31) + this.argsJson.hashCode()) * 31) + this.toolUseId.hashCode()) * 31) + Long.hashCode(this.queuedAtMs);
        }

        public String toString() {
            return "QueuedDelegation(parentSessionId=" + this.parentSessionId + ", argsJson=" + this.argsJson + ", toolUseId=" + this.toolUseId + ", queuedAtMs=" + this.queuedAtMs + ")";
        }

        public QueuedDelegation(String parentSessionId, String argsJson, String toolUseId, long queuedAtMs) {
            Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
            this.parentSessionId = parentSessionId;
            this.argsJson = argsJson;
            this.toolUseId = toolUseId;
            this.queuedAtMs = queuedAtMs;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ QueuedDelegation(String str, String str2, String str3, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            long jCurrentTimeMillis;
            if ((i & 8) == 0) {
                jCurrentTimeMillis = j;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            this(str, str2, str3, jCurrentTimeMillis);
        }

        public final String getParentSessionId() {
            return this.parentSessionId;
        }

        public final String getArgsJson() {
            return this.argsJson;
        }

        public final String getToolUseId() {
            return this.toolUseId;
        }

        public final long getQueuedAtMs() {
            return this.queuedAtMs;
        }
    }

    public final StateFlow<Set<String>> getParentsWithAgentWork() {
        return parentsWithAgentWork;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> computeParentsWithAgentWork(Map<String, AgentJob> jobs2) {
        List queued;
        Iterable $this$filter$iv = jobs2.values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AgentJob it = (AgentJob) element$iv$iv;
            if (it.isActive()) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            AgentJob it2 = (AgentJob) element$iv$iv$iv;
            String parentSessionIdOrNull = it2.getTarget().getParentSessionIdOrNull();
            if (parentSessionIdOrNull != null) {
                destination$iv$iv2.add(parentSessionIdOrNull);
            }
        }
        List running = (List) destination$iv$iv2;
        synchronized (queuedDelegations) {
            Iterable $this$map$iv = queuedDelegations;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                QueuedDelegation it3 = (QueuedDelegation) item$iv$iv;
                destination$iv$iv3.add(it3.getParentSessionId());
            }
            queued = (List) destination$iv$iv3;
        }
        return CollectionsKt.toSet(CollectionsKt.plus((Collection) running, (Iterable) queued));
    }

    public final boolean hasAgentWork(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        return computeParentsWithAgentWork(_jobs.getValue()).contains(parentSessionId);
    }

    public final void registerQueuedStarter(String parentSessionId, Function1<? super QueuedDelegation, Boolean> starter) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Intrinsics.checkNotNullParameter(starter, "starter");
        if (parentSessionId.length() == 0) {
            return;
        }
        queuedStarters.put(parentSessionId, starter);
    }

    public final void unregisterQueuedStarter(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        queuedStarters.remove(parentSessionId);
    }

    public final boolean enqueueDelegation(QueuedDelegation item) {
        int count$iv;
        Intrinsics.checkNotNullParameter(item, "item");
        synchronized (queuedDelegations) {
            Iterable $this$count$iv = queuedDelegations;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    QueuedDelegation it = (QueuedDelegation) element$iv;
                    if (Intrinsics.areEqual(it.getParentSessionId(), item.getParentSessionId()) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int forParent = count$iv;
            if (forParent >= 10) {
                return false;
            }
            queuedDelegations.add(item);
            MutableStateFlow<Integer> mutableStateFlow = queueRevision;
            mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
            AppLogger.INSTANCE.info(TAG, "QUEUE + tool=" + StringsKt.take(item.getToolUseId(), 12) + " parent=" + StringsKt.take(item.getParentSessionId(), 8) + " depth=" + (forParent + 1) + " total=" + queuedDelegations.size());
            return true;
        }
    }

    public final int queuedCount(String parentSessionId) {
        int count$iv;
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        synchronized (queuedDelegations) {
            Iterable $this$count$iv = queuedDelegations;
            if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    QueuedDelegation it = (QueuedDelegation) element$iv;
                    if (Intrinsics.areEqual(it.getParentSessionId(), parentSessionId) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return count$iv;
    }

    public final boolean isQueued(String toolUseId) {
        boolean z;
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        synchronized (queuedDelegations) {
            Iterable $this$any$iv = queuedDelegations;
            z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    QueuedDelegation it = (QueuedDelegation) element$iv;
                    if (Intrinsics.areEqual(it.getToolUseId(), toolUseId)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    public final void dropQueuedDelegations(String parentSessionId, String reason) {
        int removed;
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        synchronized (queuedDelegations) {
            Iterable $this$filter$iv = queuedDelegations;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                QueuedDelegation it = (QueuedDelegation) element$iv$iv;
                if (Intrinsics.areEqual(it.getParentSessionId(), parentSessionId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List hit = (List) destination$iv$iv;
            queuedDelegations.removeAll(hit);
            MutableStateFlow<Integer> mutableStateFlow = queueRevision;
            mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
            removed = hit.size();
        }
        if (removed > 0) {
            AppLogger.INSTANCE.info(TAG, "QUEUE drop " + removed + " for " + StringsKt.take(parentSessionId, 8) + " (" + reason + ")");
        }
    }

    private final void drainQueuedDelegations() {
        QueuedDelegation queuedDelegation;
        Object objM13175constructorimpl;
        HashSet startedFor = new HashSet();
        while (true) {
            synchronized (queuedDelegations) {
                int index$iv = 0;
                Iterator<QueuedDelegation> it = queuedDelegations.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        index$iv = -1;
                        break;
                    }
                    Object item$iv = it.next();
                    QueuedDelegation it2 = (QueuedDelegation) item$iv;
                    if (!startedFor.contains(it2.getParentSessionId()) && INSTANCE.canStartChildJob(it2.getParentSessionId())) {
                        break;
                    } else {
                        index$iv++;
                    }
                }
                int i = index$iv;
                if (i < 0) {
                    queuedDelegation = null;
                } else {
                    QueuedDelegation queuedDelegationRemove = queuedDelegations.remove(i);
                    QueuedDelegation queuedDelegation2 = queuedDelegationRemove;
                    MutableStateFlow<Integer> mutableStateFlow = queueRevision;
                    mutableStateFlow.setValue(Integer.valueOf(mutableStateFlow.getValue().intValue() + 1));
                    queuedDelegation = queuedDelegationRemove;
                }
            }
            if (queuedDelegation == null) {
                return;
            }
            QueuedDelegation next = queuedDelegation;
            Function1<QueuedDelegation, Boolean> function1 = queuedStarters.get(next.getParentSessionId());
            if (function1 == null) {
                AppLogger.INSTANCE.info(TAG, "QUEUE parent " + StringsKt.take(next.getParentSessionId(), 8) + " not live — dropping " + StringsKt.take(next.getToolUseId(), 12));
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    AgentJobRegistry agentJobRegistry = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(function1.invoke(next).booleanValue()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Throwable e = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (e != null) {
                    AppLogger.INSTANCE.warning(TAG, "QUEUE start failed for " + StringsKt.take(next.getToolUseId(), 12) + ": " + e.getMessage());
                    objM13175constructorimpl = false;
                }
                boolean started = ((Boolean) objM13175constructorimpl).booleanValue();
                AppLogger.INSTANCE.info(TAG, "QUEUE - tool=" + StringsKt.take(next.getToolUseId(), 12) + " parent=" + StringsKt.take(next.getParentSessionId(), 8) + " started=" + started);
                if (started) {
                    startedFor.add(next.getParentSessionId());
                }
            }
        }
    }

    public final String siblingSummary(String parentSessionId, String excludingJobId, int interruptedCount) {
        int i;
        int count$iv;
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Intrinsics.checkNotNullParameter(excludingJobId, "excludingJobId");
        Iterable $this$filter$iv = _jobs.getValue().values();
        Collection destination$iv$iv = new ArrayList();
        Iterator it = $this$filter$iv.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object element$iv$iv = it.next();
            AgentJob it2 = (AgentJob) element$iv$iv;
            if (!Intrinsics.areEqual(it2.getId(), excludingJobId) && Intrinsics.areEqual(it2.getTarget().getParentSessionIdOrNull(), parentSessionId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable siblings = (List) destination$iv$iv;
        Iterable $this$count$iv = siblings;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            count$iv = 0;
        } else {
            count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                AgentJob it3 = (AgentJob) element$iv;
                if ((it3.getState() == AgentJobState.RUNNING) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int running = count$iv;
        Iterable $this$count$iv2 = siblings;
        if (!($this$count$iv2 instanceof Collection) || !((Collection) $this$count$iv2).isEmpty()) {
            int count$iv2 = 0;
            for (Object element$iv2 : $this$count$iv2) {
                AgentJob it4 = (AgentJob) element$iv2;
                if ((it4.getState() == AgentJobState.PENDING) && (count$iv2 = count$iv2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = count$iv2;
        }
        int pending = i;
        int queued = queuedCount(parentSessionId);
        List parts = new ArrayList();
        if (running + pending > 0) {
            parts.add((running + pending) + " still running");
        }
        if (queued > 0) {
            parts.add(queued + " queued");
        }
        if (interruptedCount > 0) {
            parts.add(interruptedCount + " interrupted (the app was restarted; resume with action=resume, or leave them)");
        }
        if (parts.isEmpty()) {
            return null;
        }
        return "Other sub agents in this conversation: " + CollectionsKt.joinToString$default(parts, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null) + ".";
    }

    public final void drainIfStalled() {
        boolean z;
        synchronized (queuedDelegations) {
            Iterable $this$any$iv = queuedDelegations;
            z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    QueuedDelegation it = (QueuedDelegation) element$iv;
                    if (INSTANCE.canStartChildJob(it.getParentSessionId())) {
                        z = true;
                        break;
                    }
                }
            }
        }
        boolean waiting = z;
        if (waiting) {
            AppLogger.INSTANCE.info(TAG, "QUEUE stalled with a free slot — draining");
            drainQueuedDelegations();
        }
    }

    private final AgentJob update(String jobId, Function1<? super AgentJob, AgentJob> f) {
        AgentJob cur = _jobs.getValue().get(jobId);
        if (cur == null) {
            return null;
        }
        AgentJob next = f.invoke(cur);
        _jobs.setValue(MapsKt.plus(_jobs.getValue(), TuplesKt.to(jobId, next)));
        return next;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentJob setTierUsed$lambda$33(String $tier, AgentJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((1048319 & 1) != 0 ? it.id : null, (1048319 & 2) != 0 ? it.label : null, (1048319 & 4) != 0 ? it.title : null, (1048319 & 8) != 0 ? it.origin : null, (1048319 & 16) != 0 ? it.trigger : null, (1048319 & 32) != 0 ? it.target : null, (1048319 & 64) != 0 ? it.prompt : null, (1048319 & 128) != 0 ? it.then : null, (1048319 & 256) != 0 ? it.state : null, (1048319 & 512) != 0 ? it.firedCount : 0, (1048319 & 1024) != 0 ? it.remaining : null, (1048319 & 2048) != 0 ? it.runSessionId : null, (1048319 & 4096) != 0 ? it.tierUsed : $tier, (1048319 & 8192) != 0 ? it.modelOrigin : null, (1048319 & 16384) != 0 ? it.agentName : null, (1048319 & 32768) != 0 ? it.wasResumed : false, (1048319 & 65536) != 0 ? it.progressLevel : null, (1048319 & 131072) != 0 ? it.summaryLine : null, (1048319 & 262144) != 0 ? it.createdAtMs : 0L, (1048319 & 524288) != 0 ? it.startedAtMs : null, (1048576 & 1048319) != 0 ? it.finishedAtMs : null, (1048319 & 2097152) != 0 ? it.resultText : null);
    }

    public final void setTierUsed(String jobId, final String tier) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(tier, "tier");
        update(jobId, new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentJobRegistry.setTierUsed$lambda$33(tier, (AgentJob) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentJob setModelOrigin$lambda$34(String $origin, AgentJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((1048319 & 1) != 0 ? it.id : null, (1048319 & 2) != 0 ? it.label : null, (1048319 & 4) != 0 ? it.title : null, (1048319 & 8) != 0 ? it.origin : null, (1048319 & 16) != 0 ? it.trigger : null, (1048319 & 32) != 0 ? it.target : null, (1048319 & 64) != 0 ? it.prompt : null, (1048319 & 128) != 0 ? it.then : null, (1048319 & 256) != 0 ? it.state : null, (1048319 & 512) != 0 ? it.firedCount : 0, (1048319 & 1024) != 0 ? it.remaining : null, (1048319 & 2048) != 0 ? it.runSessionId : null, (1048319 & 4096) != 0 ? it.tierUsed : null, (1048319 & 8192) != 0 ? it.modelOrigin : $origin, (1048319 & 16384) != 0 ? it.agentName : null, (1048319 & 32768) != 0 ? it.wasResumed : false, (1048319 & 65536) != 0 ? it.progressLevel : null, (1048319 & 131072) != 0 ? it.summaryLine : null, (1048319 & 262144) != 0 ? it.createdAtMs : 0L, (1048319 & 524288) != 0 ? it.startedAtMs : null, (1048576 & 1048319) != 0 ? it.finishedAtMs : null, (1048319 & 2097152) != 0 ? it.resultText : null);
    }

    public final void setModelOrigin(String jobId, final String origin) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        update(jobId, new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentJobRegistry.setModelOrigin$lambda$34(origin, (AgentJob) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentJob setProgressLevel$lambda$35(String $level, AgentJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((1048319 & 1) != 0 ? it.id : null, (1048319 & 2) != 0 ? it.label : null, (1048319 & 4) != 0 ? it.title : null, (1048319 & 8) != 0 ? it.origin : null, (1048319 & 16) != 0 ? it.trigger : null, (1048319 & 32) != 0 ? it.target : null, (1048319 & 64) != 0 ? it.prompt : null, (1048319 & 128) != 0 ? it.then : null, (1048319 & 256) != 0 ? it.state : null, (1048319 & 512) != 0 ? it.firedCount : 0, (1048319 & 1024) != 0 ? it.remaining : null, (1048319 & 2048) != 0 ? it.runSessionId : null, (1048319 & 4096) != 0 ? it.tierUsed : null, (1048319 & 8192) != 0 ? it.modelOrigin : null, (1048319 & 16384) != 0 ? it.agentName : null, (1048319 & 32768) != 0 ? it.wasResumed : false, (1048319 & 65536) != 0 ? it.progressLevel : $level, (1048319 & 131072) != 0 ? it.summaryLine : null, (1048319 & 262144) != 0 ? it.createdAtMs : 0L, (1048319 & 524288) != 0 ? it.startedAtMs : null, (1048576 & 1048319) != 0 ? it.finishedAtMs : null, (1048319 & 2097152) != 0 ? it.resultText : null);
    }

    public final void setProgressLevel(String jobId, final String level) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(level, "level");
        update(jobId, new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentJobRegistry.setProgressLevel$lambda$35(level, (AgentJob) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentJob setSummaryLine$lambda$36(String $line, AgentJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((1048319 & 1) != 0 ? it.id : null, (1048319 & 2) != 0 ? it.label : null, (1048319 & 4) != 0 ? it.title : null, (1048319 & 8) != 0 ? it.origin : null, (1048319 & 16) != 0 ? it.trigger : null, (1048319 & 32) != 0 ? it.target : null, (1048319 & 64) != 0 ? it.prompt : null, (1048319 & 128) != 0 ? it.then : null, (1048319 & 256) != 0 ? it.state : null, (1048319 & 512) != 0 ? it.firedCount : 0, (1048319 & 1024) != 0 ? it.remaining : null, (1048319 & 2048) != 0 ? it.runSessionId : null, (1048319 & 4096) != 0 ? it.tierUsed : null, (1048319 & 8192) != 0 ? it.modelOrigin : null, (1048319 & 16384) != 0 ? it.agentName : null, (1048319 & 32768) != 0 ? it.wasResumed : false, (1048319 & 65536) != 0 ? it.progressLevel : null, (1048319 & 131072) != 0 ? it.summaryLine : $line, (1048319 & 262144) != 0 ? it.createdAtMs : 0L, (1048319 & 524288) != 0 ? it.startedAtMs : null, (1048576 & 1048319) != 0 ? it.finishedAtMs : null, (1048319 & 2097152) != 0 ? it.resultText : null);
    }

    public final void setSummaryLine(String jobId, final String line) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(line, "line");
        update(jobId, new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentJobRegistry.setSummaryLine$lambda$36(line, (AgentJob) obj);
            }
        });
    }

    public final void setCompletionHook(String jobId, Function1<? super AgentJob, Unit> hook) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(hook, "hook");
        completionHooks.put(jobId, hook);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentJob setThen$lambda$37(AgentJobThen $then, AgentJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((1048319 & 1) != 0 ? it.id : null, (1048319 & 2) != 0 ? it.label : null, (1048319 & 4) != 0 ? it.title : null, (1048319 & 8) != 0 ? it.origin : null, (1048319 & 16) != 0 ? it.trigger : null, (1048319 & 32) != 0 ? it.target : null, (1048319 & 64) != 0 ? it.prompt : null, (1048319 & 128) != 0 ? it.then : $then, (1048319 & 256) != 0 ? it.state : null, (1048319 & 512) != 0 ? it.firedCount : 0, (1048319 & 1024) != 0 ? it.remaining : null, (1048319 & 2048) != 0 ? it.runSessionId : null, (1048319 & 4096) != 0 ? it.tierUsed : null, (1048319 & 8192) != 0 ? it.modelOrigin : null, (1048319 & 16384) != 0 ? it.agentName : null, (1048319 & 32768) != 0 ? it.wasResumed : false, (1048319 & 65536) != 0 ? it.progressLevel : null, (1048319 & 131072) != 0 ? it.summaryLine : null, (1048319 & 262144) != 0 ? it.createdAtMs : 0L, (1048319 & 524288) != 0 ? it.startedAtMs : null, (1048576 & 1048319) != 0 ? it.finishedAtMs : null, (1048319 & 2097152) != 0 ? it.resultText : null);
    }

    public final void setThen(String jobId, final AgentJobThen then) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(then, "then");
        update(jobId, new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentJobRegistry.setThen$lambda$37(then, (AgentJob) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void markRunning$default(AgentJobRegistry agentJobRegistry, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        agentJobRegistry.markRunning(str, str2, function0);
    }

    public final void markRunning(String jobId, final String sessionId, Function0<Unit> onCancel) {
        String strTake;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        AgentJob job = update(jobId, new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentJobRegistry.markRunning$lambda$39(sessionId, (AgentJob) obj);
            }
        });
        if (job == null) {
            return;
        }
        if (onCancel != null) {
            cancelHooks.put(jobId, onCancel);
        }
        AppLogger appLogger = AppLogger.INSTANCE;
        String logLabel = job.getLogLabel();
        if (sessionId == null || (strTake = StringsKt.take(sessionId, 8)) == null) {
            strTake = "nil";
        }
        appLogger.info(TAG, "RUNNING " + logLabel + " session=" + strTake + " fired=" + job.getFiredCount());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentJob markRunning$lambda$39(String $sessionId, AgentJob it) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(it, "it");
        AgentJobState agentJobState = AgentJobState.RUNNING;
        Long startedAtMs = it.getStartedAtMs();
        long jLongValue = startedAtMs != null ? startedAtMs.longValue() : System.currentTimeMillis();
        int firedCount = it.getFiredCount() + 1;
        String runSessionId = $sessionId == null ? it.getRunSessionId() : $sessionId;
        Integer remaining = it.getRemaining();
        if (remaining != null) {
            int r = remaining.intValue();
            numValueOf = Integer.valueOf(Math.max(0, r - 1));
        } else {
            numValueOf = null;
        }
        return it.copy((1048319 & 1) != 0 ? it.id : null, (1048319 & 2) != 0 ? it.label : null, (1048319 & 4) != 0 ? it.title : null, (1048319 & 8) != 0 ? it.origin : null, (1048319 & 16) != 0 ? it.trigger : null, (1048319 & 32) != 0 ? it.target : null, (1048319 & 64) != 0 ? it.prompt : null, (1048319 & 128) != 0 ? it.then : null, (1048319 & 256) != 0 ? it.state : agentJobState, (1048319 & 512) != 0 ? it.firedCount : firedCount, (1048319 & 1024) != 0 ? it.remaining : numValueOf, (1048319 & 2048) != 0 ? it.runSessionId : runSessionId, (1048319 & 4096) != 0 ? it.tierUsed : null, (1048319 & 8192) != 0 ? it.modelOrigin : null, (1048319 & 16384) != 0 ? it.agentName : null, (1048319 & 32768) != 0 ? it.wasResumed : false, (1048319 & 65536) != 0 ? it.progressLevel : null, (1048319 & 131072) != 0 ? it.summaryLine : null, (1048319 & 262144) != 0 ? it.createdAtMs : 0L, (1048319 & 524288) != 0 ? it.startedAtMs : Long.valueOf(jLongValue), (1048576 & 1048319) != 0 ? it.finishedAtMs : null, (1048319 & 2097152) != 0 ? it.resultText : null);
    }

    public final void registerSteerHook(String jobId, Function1<? super String, Boolean> hook) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(hook, "hook");
        steerHooks.put(jobId, hook);
    }

    public final void registerMissedSteerDrain(String jobId, Function0<? extends List<String>> drain) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(drain, "drain");
        missedSteerDrains.put(jobId, drain);
    }

    public final void registerTabRelease(String jobId, Function0<Unit> release) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(release, "release");
        tabReleases.put(jobId, release);
    }

    public final boolean steer(String jobId, String message) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(message, "message");
        Function1<String, Boolean> function1 = steerHooks.get(jobId);
        if (function1 == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AgentJobRegistry agentJobRegistry = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(function1.invoke(message).booleanValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final void recordMissedSteers(String jobId, List<String> messages) {
        List<String> listPutIfAbsent;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return;
        }
        ConcurrentMap $this$getOrPut$iv = missedSteers;
        List<String> arrayList = $this$getOrPut$iv.get(jobId);
        if (arrayList == null && (listPutIfAbsent = $this$getOrPut$iv.putIfAbsent(jobId, (arrayList = new ArrayList()))) != null) {
            arrayList = listPutIfAbsent;
        }
        arrayList.addAll(messages);
    }

    public final List<String> missedSteersFor(String jobId) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        List<String> listEmptyList = missedSteers.get(jobId);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.toList(listEmptyList);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0199  */
    public final void finish(String jobId, final AgentJobState state, final String result) {
        AgentJob job;
        boolean z;
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(state, "state");
        AgentJob cur = _jobs.getValue().get(jobId);
        if (cur == null || !cur.isActive() || (job = update(jobId, new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentJobRegistry.finish$lambda$42(state, result, (AgentJob) obj);
            }
        })) == null) {
            return;
        }
        cancelHooks.remove(jobId);
        steerHooks.remove(jobId);
        Function0<Unit> function0Remove = tabReleases.remove(jobId);
        if (function0Remove != null) {
            AgentJobRegistry agentJobRegistry = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                function0Remove.invoke();
                objM13175constructorimpl3 = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Result.m13174boximpl(objM13175constructorimpl3);
        }
        Function0<List<String>> function0Remove2 = missedSteerDrains.remove(jobId);
        if (function0Remove2 != null) {
            AgentJobRegistry agentJobRegistry2 = INSTANCE;
            AgentJobRegistry agentJobRegistry3 = INSTANCE;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(function0Remove2.invoke());
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = listEmptyList;
            }
            agentJobRegistry2.recordMissedSteers(jobId, (List) objM13175constructorimpl2);
        }
        AppLogger appLogger = AppLogger.INSTANCE;
        String logLabel = job.getLogLabel();
        Long elapsedMs = job.getElapsedMs();
        appLogger.info(TAG, "FINISH " + logLabel + " elapsed=" + ((elapsedMs != null ? elapsedMs.longValue() : 0L) / ((long) 1000)) + "s result=" + (result != null ? result.length() : 0) + "ch");
        Function1<AgentJob, Unit> function1Remove = completionHooks.remove(jobId);
        if (function1Remove != null) {
            AgentJobRegistry agentJobRegistry4 = INSTANCE;
            try {
                Result.Companion companion5 = Result.INSTANCE;
                AgentJob agentJob = _jobs.getValue().get(jobId);
                if (agentJob == null) {
                    agentJob = job;
                }
                function1Remove.invoke(agentJob);
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        AgentJob agentJob2 = _jobs.getValue().get(jobId);
        if (agentJob2 == null) {
            agentJob2 = job;
        }
        runThen(agentJob2);
        Iterable $this$filter$iv = _jobs.getValue().values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AgentJob dep = (AgentJob) element$iv$iv;
            Iterable $this$filter$iv2 = $this$filter$iv;
            if (dep.getState() == AgentJobState.PENDING) {
                AgentJobTrigger trigger = dep.getTrigger();
                AgentJobTrigger.OnCompletion onCompletion = trigger instanceof AgentJobTrigger.OnCompletion ? (AgentJobTrigger.OnCompletion) trigger : null;
                if (Intrinsics.areEqual(onCompletion != null ? onCompletion.getOfJobId() : null, jobId)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            AgentJob it = (AgentJob) item$iv$iv;
            destination$iv$iv2.add(it.getId());
        }
        List dependents = (List) destination$iv$iv2;
        if (!dependents.isEmpty()) {
            AppLogger appLogger2 = AppLogger.INSTANCE;
            List $this$map$iv2 = dependents;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                String it2 = (String) item$iv$iv2;
                destination$iv$iv3.add(StringsKt.take(it2, 8));
            }
            appLogger2.info(TAG, "onCompletion dependents " + ((List) destination$iv$iv3) + " armed by " + StringsKt.take(jobId, 8) + " — producer runs them");
        }
        _completions.tryEmit(new AgentJobCompletion(jobId, state, dependents));
        drainQueuedDelegations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AgentJob finish$lambda$42(AgentJobState $state, String $result, AgentJob it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((1048319 & 1) != 0 ? it.id : null, (1048319 & 2) != 0 ? it.label : null, (1048319 & 4) != 0 ? it.title : null, (1048319 & 8) != 0 ? it.origin : null, (1048319 & 16) != 0 ? it.trigger : null, (1048319 & 32) != 0 ? it.target : null, (1048319 & 64) != 0 ? it.prompt : null, (1048319 & 128) != 0 ? it.then : null, (1048319 & 256) != 0 ? it.state : $state, (1048319 & 512) != 0 ? it.firedCount : 0, (1048319 & 1024) != 0 ? it.remaining : null, (1048319 & 2048) != 0 ? it.runSessionId : null, (1048319 & 4096) != 0 ? it.tierUsed : null, (1048319 & 8192) != 0 ? it.modelOrigin : null, (1048319 & 16384) != 0 ? it.agentName : null, (1048319 & 32768) != 0 ? it.wasResumed : false, (1048319 & 65536) != 0 ? it.progressLevel : null, (1048319 & 131072) != 0 ? it.summaryLine : null, (1048319 & 262144) != 0 ? it.createdAtMs : 0L, (1048319 & 524288) != 0 ? it.startedAtMs : null, (1048576 & 1048319) != 0 ? it.finishedAtMs : Long.valueOf(System.currentTimeMillis()), (1048319 & 2097152) != 0 ? it.resultText : $result);
    }

    public final void cancel(String jobId, String reason) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        AgentJob cur = _jobs.getValue().get(jobId);
        if (cur != null && cur.isActive()) {
            AppLogger.INSTANCE.info(TAG, "CANCEL " + cur.getLogLabel() + " reason=" + reason);
            Function0<Unit> function0Remove = cancelHooks.remove(jobId);
            finish(jobId, AgentJobState.CANCELLED, null);
            if (function0Remove != null) {
                AgentJobRegistry agentJobRegistry = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    function0Remove.invoke();
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Result.m13174boximpl(objM13175constructorimpl);
            }
        }
    }

    public final void cancelByLabel(String label, String reason) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Iterable $this$filter$iv = _jobs.getValue().values();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            AgentJob it = (AgentJob) element$iv$iv;
            if (Intrinsics.areEqual(it.getLabel(), label)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            AgentJob it2 = (AgentJob) element$iv;
            INSTANCE.cancel(it2.getId(), reason);
        }
    }

    public final void cancelAll(String parentSessionId, String reason) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Iterable $this$forEach$iv = activeChildren(parentSessionId);
        for (Object element$iv : $this$forEach$iv) {
            AgentJob it = (AgentJob) element$iv;
            INSTANCE.cancel(it.getId(), reason);
        }
    }

    public final void cancelSiblings(String ofChildSessionId, String reason) {
        AgentJobTarget target;
        Intrinsics.checkNotNullParameter(ofChildSessionId, "ofChildSessionId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        AgentJob agentJobJobForSession = jobForSession(ofChildSessionId);
        String parent = (agentJobJobForSession == null || (target = agentJobJobForSession.getTarget()) == null) ? null : target.getParentSessionIdOrNull();
        if (parent == null) {
            AgentJob it = jobForSession(ofChildSessionId);
            if (it == null || !it.isActive()) {
                return;
            }
            INSTANCE.cancel(it.getId(), reason);
            return;
        }
        muteDelegationResults(parent);
        dropQueuedDelegations(parent, reason);
        Iterable $this$forEach$iv = activeChildren(parent);
        for (Object element$iv : $this$forEach$iv) {
            INSTANCE.cancel(((AgentJob) element$iv).getId(), reason);
        }
    }

    public final void muteDelegationResults(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        mutedParents.add(parentSessionId);
        AppLogger.INSTANCE.info(TAG, "delegation results muted for parent " + StringsKt.take(parentSessionId, 8));
        AppLogger.INSTANCE.info(TAG, "[stop-diag] mute ADD sid=" + parentSessionId + " set=" + mutedSnapshot() + " caller=" + stopDiagCaller$app_githubDebug$default(this, 0, 1, null));
    }

    public final void clearDelegationMute(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        boolean removed = mutedParents.remove(parentSessionId);
        if (removed) {
            AppLogger.INSTANCE.info(TAG, "delegation mute cleared for parent " + StringsKt.take(parentSessionId, 8));
        }
        AppLogger.INSTANCE.info(TAG, "[stop-diag] mute REMOVE sid=" + parentSessionId + " removed=" + removed + " set=" + mutedSnapshot() + " caller=" + stopDiagCaller$app_githubDebug$default(this, 0, 1, null));
    }

    public final boolean isDelegationMuted(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        boolean muted = mutedParents.contains(parentSessionId);
        if (muted) {
            AppLogger.INSTANCE.info(TAG, "[stop-diag] mute HIT sid=" + parentSessionId + " set=" + mutedSnapshot() + " caller=" + stopDiagCaller$app_githubDebug$default(this, 0, 1, null));
        }
        return muted;
    }

    public final List<String> mutedSnapshot() {
        List<String> list;
        Set<String> mutedParents2 = mutedParents;
        Intrinsics.checkNotNullExpressionValue(mutedParents2, "mutedParents");
        synchronized (mutedParents2) {
            Set<String> mutedParents3 = mutedParents;
            Intrinsics.checkNotNullExpressionValue(mutedParents3, "mutedParents");
            list = CollectionsKt.toList(mutedParents3);
        }
        return list;
    }

    public final int activeChildCount(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        return activeChildren(parentSessionId).size();
    }

    public static /* synthetic */ String stopDiagCaller$app_githubDebug$default(AgentJobRegistry agentJobRegistry, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 6;
        }
        return agentJobRegistry.stopDiagCaller$app_githubDebug(i);
    }

    public final String stopDiagCaller$app_githubDebug(int frames) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
        return SequencesKt.joinToString$default(SequencesKt.take(SequencesKt.filterNot(SequencesKt.drop(ArraysKt.asSequence(stackTrace), 1), new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AgentJobRegistry.stopDiagCaller$lambda$60((StackTraceElement) obj));
            }
        }), frames), " <- ", null, null, 0, null, new Function1() { // from class: com.openminis.app.agent.jobs.AgentJobRegistry$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AgentJobRegistry.stopDiagCaller$lambda$61((StackTraceElement) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean stopDiagCaller$lambda$60(StackTraceElement it) {
        String className = it.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        if (!StringsKt.startsWith$default(className, "java.lang.Thread", false, 2, (Object) null)) {
            String className2 = it.getClassName();
            Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
            if (!StringsKt.endsWith$default(className2, TAG, false, 2, (Object) null) || !STOP_DIAG_SELF.contains(it.getMethodName())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence stopDiagCaller$lambda$61(StackTraceElement it) {
        String className = it.getClassName();
        Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
        return StringsKt.substringAfterLast$default(className, '.', (String) null, 2, (Object) null) + "." + it.getMethodName() + ":" + it.getLineNumber();
    }

    public static /* synthetic */ void pruneFinished$default(AgentJobRegistry agentJobRegistry, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 3600000;
        }
        agentJobRegistry.pruneFinished(j);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004c  */
    public final void pruneFinished(long olderThanMs) {
        boolean z;
        long cutoff = System.currentTimeMillis() - olderThanMs;
        MutableStateFlow<Map<String, AgentJob>> mutableStateFlow = _jobs;
        Map<String, AgentJob> value = _jobs.getValue();
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry<String, AgentJob> entry : value.entrySet()) {
            AgentJob it = entry.getValue();
            if (it.isActive()) {
                z = true;
            } else {
                Long finishedAtMs = it.getFinishedAtMs();
                if ((finishedAtMs != null ? finishedAtMs.longValue() : it.getCreatedAtMs()) >= cutoff) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                result$iv.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap $this$filterValues$iv = result$iv;
        mutableStateFlow.setValue($this$filterValues$iv);
    }

    public final void resetForTest$app_githubDebug() {
        _jobs.setValue(MapsKt.emptyMap());
        cancelHooks.clear();
        completionHooks.clear();
        AppLogger.INSTANCE.info(TAG, "[stop-diag] mute CLEAR-ALL (test reset) set=" + mutedSnapshot());
        followUpDispatcher = null;
        mutedParents.clear();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    private final void runThen(AgentJob job) {
        String it;
        String xml;
        Object objM13175constructorimpl;
        AgentJobThen then = job.getThen();
        AgentJobThen.FollowUpParent followUpParent = then instanceof AgentJobThen.FollowUpParent ? (AgentJobThen.FollowUpParent) then : null;
        if (followUpParent == null) {
            return;
        }
        AgentJobThen.FollowUpParent then2 = followUpParent;
        String parent = job.getTarget().getParentSessionIdOrNull();
        if (parent == null) {
            return;
        }
        SubAgentTerminationStore terminations = SubAgentTerminationStore.INSTANCE.getShared();
        if (isDelegationMuted(parent)) {
            AppLogger.INSTANCE.info(TAG, "then.FollowUpParent " + StringsKt.take(job.getId(), 8) + " suppressed — parent " + StringsKt.take(parent, 8) + " stopped");
            terminations.setDeliveryForJob(job.getId(), SubAgentTermination.Delivery.FAILED, "withheld: the user stopped the parent's agents");
            return;
        }
        SubAgentTermination termination = terminations.terminalForJob(job.getId());
        if (termination != null) {
            SubAgentTerminationRules subAgentTerminationRules = SubAgentTerminationRules.INSTANCE;
            String resultText = job.getResultText();
            if (resultText == null) {
                resultText = "";
            }
            it = subAgentTerminationRules.helperResultText(resultText, termination);
        } else {
            it = job.getResultText();
            if (it == null) {
                it = HelperRunner.INSTANCE.emptyResultNote(job.getState().getWire());
            } else {
                if (StringsKt.isBlank(it)) {
                    it = null;
                }
                if (it == null) {
                    it = HelperRunner.INSTANCE.emptyResultNote(job.getState().getWire());
                }
            }
        }
        String result = it;
        String it2 = then2.getTemplate();
        if (it2 == null) {
            xml = completionCallback(job, result).getXml();
        } else {
            String str = it2.length() > 0 ? it2 : null;
            if (str != null) {
                xml = StringsKt.replace$default(str, ScheduledTask.RESULT_PLACEHOLDER, result, false, 4, (Object) null);
                if (xml == null) {
                }
            }
            xml = completionCallback(job, result).getXml();
        }
        String text = xml;
        Function3<? super String, ? super String, ? super String, Unit> function3 = followUpDispatcher;
        if (function3 == null) {
            AppLogger.INSTANCE.warning(TAG, "then.FollowUpParent " + StringsKt.take(job.getId(), 8) + " dropped — no dispatcher installed");
            terminations.setDeliveryForJob(job.getId(), SubAgentTermination.Delivery.FAILED, "no delivery path installed");
            return;
        }
        AppLogger.INSTANCE.info(TAG, "then.FollowUpParent " + StringsKt.take(job.getId(), 8) + " → parent " + StringsKt.take(parent, 8) + " state=" + job.getState().getWire());
        try {
            Result.Companion companion = Result.INSTANCE;
            AgentJobRegistry agentJobRegistry = this;
            function3.invoke(parent, text, job.getId());
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it3 != null) {
            AppLogger.INSTANCE.warning(TAG, "then.FollowUpParent " + StringsKt.take(job.getId(), 8) + " failed: " + it3.getMessage());
            String id = job.getId();
            SubAgentTermination.Delivery delivery = SubAgentTermination.Delivery.FAILED;
            String message = it3.getMessage();
            if (message == null) {
                message = "delivery threw";
            }
            terminations.setDeliveryForJob(id, delivery, message);
        }
    }

    public final void registerInterruptedCounter(String parentSessionId, Function0<Integer> counter) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        Intrinsics.checkNotNullParameter(counter, "counter");
        if (parentSessionId.length() == 0) {
            return;
        }
        interruptedCounters.put(parentSessionId, counter);
    }

    public final void unregisterInterruptedCounter(String parentSessionId) {
        Intrinsics.checkNotNullParameter(parentSessionId, "parentSessionId");
        interruptedCounters.remove(parentSessionId);
    }

    private final String siblingsFor(AgentJob job) {
        Object objM13175constructorimpl;
        String parent = job.getTarget().getParentSessionIdOrNull();
        if (parent == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            AgentJobRegistry agentJobRegistry = this;
            Function0<Integer> function0 = interruptedCounters.get(parent);
            objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(function0 != null ? function0.invoke().intValue() : 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = 0;
        }
        int interrupted = ((Number) objM13175constructorimpl).intValue();
        return siblingSummary(parent, job.getId(), interrupted);
    }

    public final AgentCallback completionCallback(AgentJob job, String result) {
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(result, "result");
        AgentCallback.Kind kind = AgentCallback.Kind.FINISHED;
        String id = job.getId();
        String runSessionId = job.getRunSessionId();
        String title = job.getTitle();
        String wire = job.getState().getWire();
        String modelOrigin = job.getModelOrigin();
        if (modelOrigin == null) {
            modelOrigin = job.getTierUsed();
        }
        String str = modelOrigin;
        String strElapsedClock = elapsedClock(job.getElapsedMs());
        String agentName = job.getAgentName();
        String summaryLine = job.getSummaryLine();
        return new AgentCallback(kind, id, runSessionId, title, wire, str, strElapsedClock, null, null, null, agentName, summaryLine != null ? StringsKt.removePrefix(summaryLine, (CharSequence) "Summary: ") : null, siblingsFor(job), result, 896, null);
    }

    public final String elapsedClock(Long ms) {
        StringBuilder sbAppend;
        if (ms == null) {
            return null;
        }
        long s = ms.longValue() / ((long) 1000);
        if (s >= 60) {
            long j = 60;
            String str = String.format("%02d", Arrays.copyOf(new Object[]{Long.valueOf(s % j)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sbAppend = new StringBuilder().append(s / j).append("m").append(str);
        } else {
            sbAppend = new StringBuilder().append(s);
        }
        return sbAppend.append("s").toString();
    }
}
