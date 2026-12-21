package com.openminis.app.mikova.wechat;

import android.content.Context;
import com.mibot.cap.phone.a11y.ScreenAccessibility;
import com.mibot.core.uistate.ScreenEvent;
import com.openminis.app.BuildConfig;
import com.openminis.app.mibot.queue.TaskRunQueue;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: WeChatBridgeService.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes21.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0014J\u001c\u0010\u0015\u001a\u00020\u000e2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rJ\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u000eJ\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u0005J\u0010\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/openminis/app/mikova/wechat/WeChatBridgeService;", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "<init>", "()V", "WECHAT_PACKAGE", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "prefs", "Lcom/openminis/app/mikova/wechat/WeChatPrefs;", "job", "Lkotlinx/coroutines/Job;", "activity", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "onLog", "Lkotlin/Function1;", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "active", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "getActive", "()Z", "activityLog", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "setLogListener", "l", "start", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "stop", "onMessage", "text", "log", "line", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WeChatBridgeService {
    public static final String WECHAT_PACKAGE = "com.tencent.mm";
    private static Job job;
    private static Function1<? super String, Unit> onLog;
    private static WeChatPrefs prefs;
    public static final WeChatBridgeService INSTANCE = new WeChatBridgeService();
    private static final List<String> activity = new ArrayList();
    public static final int $stable = 8;

    private WeChatBridgeService() {
    }

    public final boolean getActive() {
        Job job2 = job;
        return job2 != null && job2.isActive();
    }

    public final List<String> activityLog() {
        List<String> list;
        synchronized (activity) {
            list = CollectionsKt.toList(activity);
        }
        return list;
    }

    public final void setLogListener(Function1<? super String, Unit> l) {
        onLog = l;
    }

    public final void start(Context context, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Job job2 = job;
        boolean z = false;
        if (job2 != null && job2.isActive()) {
            z = true;
        }
        if (z) {
            return;
        }
        Context app = context.getApplicationContext();
        Intrinsics.checkNotNull(app);
        prefs = new WeChatPrefs(app);
        job = BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(app, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.wechat.WeChatBridgeService$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: WeChatBridgeService.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mikova.wechat.WeChatBridgeService$start$1", f = "WeChatBridgeService.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$app, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow $this$flatMapLatest$iv = ScreenAccessibility.Companion.getInstance();
                    final Flow $this$flatMapLatest$iv2 = FlowKt.transformLatest($this$flatMapLatest$iv, new WeChatBridgeService$start$1$invokeSuspend$$inlined$flatMapLatest$1(null));
                    Flow<ScreenEvent> flow = new Flow<ScreenEvent>() { // from class: com.openminis.app.mikova.wechat.WeChatBridgeService$start$1$invokeSuspend$$inlined$filter$1

                        /* JADX INFO: renamed from: com.openminis.app.mikova.wechat.WeChatBridgeService$start$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                        /* JADX INFO: compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public static final class AnonymousClass2<T> implements FlowCollector {
                            final /* synthetic */ FlowCollector $this_unsafeFlow;

                            /* JADX INFO: renamed from: com.openminis.app.mikova.wechat.WeChatBridgeService$start$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            @DebugMetadata(c = "com.openminis.app.mikova.wechat.WeChatBridgeService$start$1$invokeSuspend$$inlined$filter$1$2", f = "WeChatBridgeService.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                            public static final class AnonymousClass1 extends ContinuationImpl {
                                Object L$0;
                                Object L$1;
                                int label;
                                /* synthetic */ Object result;

                                public AnonymousClass1(Continuation continuation) {
                                    super(continuation);
                                }

                                public final Object invokeSuspend(Object obj) {
                                    this.result = obj;
                                    this.label |= Integer.MIN_VALUE;
                                    return AnonymousClass2.this.emit(null, (Continuation) this);
                                }
                            }

                            public AnonymousClass2(FlowCollector flowCollector) {
                                this.$this_unsafeFlow = flowCollector;
                            }

                            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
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
                                        if (Intrinsics.areEqual(it.getPackageName(), WeChatBridgeService.WECHAT_PACKAGE)) {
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

                        public Object collect(FlowCollector collector, Continuation $completion) {
                            Object objCollect = $this$flatMapLatest$iv2.collect(new AnonymousClass2(collector), $completion);
                            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                        }
                    };
                    final Context context = this.$app;
                    this.label = 1;
                    if (flow.collect(new FlowCollector() { // from class: com.openminis.app.mikova.wechat.WeChatBridgeService.start.1.3
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((ScreenEvent) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(ScreenEvent ev, Continuation<? super Unit> continuation) {
                            String text = ev.getText();
                            String text2 = text != null ? StringsKt.trim(text).toString() : null;
                            if (text2 == null) {
                                text2 = BuildConfig.ANTHROPIC_OAUTH_IDENTIFIER_PROMPT;
                            }
                            if (text2.length() == 0) {
                                return Unit.INSTANCE;
                            }
                            WeChatBridgeService weChatBridgeService = WeChatBridgeService.INSTANCE;
                            Context context2 = context;
                            Intrinsics.checkNotNull(context2);
                            weChatBridgeService.onMessage(context2, text2);
                            return Unit.INSTANCE;
                        }
                    }, (Continuation) this) == coroutine_suspended) {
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

    public final void stop() {
        Job job2 = job;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        job = null;
    }

    public final String onMessage(Context context, String text) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        WeChatPrefs it = prefs;
        if (it == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            it = new WeChatPrefs(applicationContext);
            prefs = it;
        }
        if (!it.getEnabled()) {
            return null;
        }
        boolean z2 = true;
        if (!it.getWhitelist().isEmpty()) {
            Iterable $this$any$iv = it.getWhitelist();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object element$iv = it2.next();
                        if (StringsKt.contains$default(text, (String) element$iv, false, 2, (Object) null)) {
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
                z2 = false;
            }
        }
        boolean allowed = z2;
        if (!allowed) {
            return null;
        }
        TaskRunQueue.Companion companion = TaskRunQueue.Companion;
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        TaskRunQueue queue = companion.get(applicationContext2);
        String reply = WeChatReplyRouter.INSTANCE.route(WECHAT_PACKAGE, text, queue);
        if (reply != null) {
            log("↩ " + reply);
        }
        return reply;
    }

    private final void log(String line) {
        String stamp = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
        synchronized (activity) {
            activity.add(stamp + " " + line);
            if (activity.size() > 50) {
                activity.remove(0);
            }
            Unit unit = Unit.INSTANCE;
        }
        Function1<? super String, Unit> function1 = onLog;
        if (function1 != null) {
            function1.invoke(line);
        }
    }
}
