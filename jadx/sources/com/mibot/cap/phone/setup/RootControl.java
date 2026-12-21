package com.mibot.cap.phone.setup;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.core.shell.RootGrant;
import com.mibot.core.shell.RootStart;
import com.mibot.core.shell.SuAnswer;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: RootControl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002-.B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u001c\u001a\u00020\u0017H\u0002J\u0006\u0010\u001d\u001a\u00020\bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\"J\u0006\u0010#\u001a\u00020\bJ\u0006\u0010$\u001a\u00020\bJ\u0006\u0010%\u001a\u00020\bJ\u0006\u0010&\u001a\u00020\u0017J\u000e\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0017J\u000e\u0010)\u001a\u00020\b2\u0006\u0010!\u001a\u00020\"J\u0012\u0010*\u001a\u0004\u0018\u00010\"2\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/mibot/cap/phone/setup/RootControl;", "", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "changed", "Lkotlin/Function0;", "", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/cap/phone/setup/RootControl$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "suFound", "", "Ljava/lang/Boolean;", "startRequest", "Ljava/util/concurrent/atomic/AtomicInteger;", "commandsRequest", "suPresent", "refresh", "rootStart", "Lcom/mibot/core/shell/RootStart;", "setStartAnswer", "a", "Lcom/mibot/core/shell/SuAnswer;", "suGone", "requestStart", "turnOffStart", "commandsAllowed", "setCommands", "on", "commandsDenied", "answer", "key", "", "State", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootControl {

    @Deprecated
    public static final long ASK_TIMEOUT_MS = 60000;

    @Deprecated
    public static final String KEY_COMMANDS = "commands";

    @Deprecated
    public static final String KEY_COMMANDS_ANSWER = "commandsAnswer";

    @Deprecated
    public static final String KEY_START = "start";

    @Deprecated
    public static final String KEY_START_ANSWER = "startAnswer";

    @Deprecated
    public static final String PREFS = "root";
    private final MutableStateFlow<State> _state;
    private final Function0<Unit> changed;
    private final AtomicInteger commandsRequest;
    private final SharedPreferences prefs;
    private final CoroutineScope scope;
    private final AtomicInteger startRequest;
    private final StateFlow<State> state;
    private volatile Boolean suFound;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public RootControl(Context context, CoroutineScope scope, Function0<Unit> changed) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(changed, "changed");
        this.scope = scope;
        this.changed = changed;
        this.prefs = context.getApplicationContext().getSharedPreferences("root", 0);
        this._state = StateFlowKt.MutableStateFlow(new State(false, this.prefs.getBoolean(KEY_START, false), RootGrant.INSTANCE.of(answer(KEY_START_ANSWER)), this.prefs.getBoolean(KEY_COMMANDS, false), RootGrant.INSTANCE.of(answer(KEY_COMMANDS_ANSWER))));
        this.state = FlowKt.asStateFlow(this._state);
        this.startRequest = new AtomicInteger(0);
        this.commandsRequest = new AtomicInteger(0);
    }

    /* JADX INFO: compiled from: RootControl.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/mibot/cap/phone/setup/RootControl$State;", "", "suPresent", "", "startRequested", "startGrant", "Lcom/mibot/core/shell/RootGrant;", RootControl.KEY_COMMANDS, "commandsGrant", "<init>", "(ZZLcom/mibot/core/shell/RootGrant;ZLcom/mibot/core/shell/RootGrant;)V", "getSuPresent", "()Z", "getStartRequested", "getStartGrant", "()Lcom/mibot/core/shell/RootGrant;", "getCommands", "getCommandsGrant", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class State {
        public static final int $stable = 0;
        private final boolean commands;
        private final RootGrant commandsGrant;
        private final RootGrant startGrant;
        private final boolean startRequested;
        private final boolean suPresent;

        public State() {
            this(false, false, null, false, null, 31, null);
        }

        public static /* synthetic */ State copy$default(State state, boolean z, boolean z2, RootGrant rootGrant, boolean z3, RootGrant rootGrant2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = state.suPresent;
            }
            if ((i & 2) != 0) {
                z2 = state.startRequested;
            }
            boolean z4 = z2;
            if ((i & 4) != 0) {
                rootGrant = state.startGrant;
            }
            RootGrant rootGrant3 = rootGrant;
            if ((i & 8) != 0) {
                z3 = state.commands;
            }
            boolean z5 = z3;
            if ((i & 16) != 0) {
                rootGrant2 = state.commandsGrant;
            }
            return state.copy(z, z4, rootGrant3, z5, rootGrant2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuPresent() {
            return this.suPresent;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getStartRequested() {
            return this.startRequested;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final RootGrant getStartGrant() {
            return this.startGrant;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getCommands() {
            return this.commands;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final RootGrant getCommandsGrant() {
            return this.commandsGrant;
        }

        public final State copy(boolean suPresent, boolean startRequested, RootGrant startGrant, boolean commands, RootGrant commandsGrant) {
            Intrinsics.checkNotNullParameter(startGrant, "startGrant");
            Intrinsics.checkNotNullParameter(commandsGrant, "commandsGrant");
            return new State(suPresent, startRequested, startGrant, commands, commandsGrant);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return this.suPresent == state.suPresent && this.startRequested == state.startRequested && this.startGrant == state.startGrant && this.commands == state.commands && this.commandsGrant == state.commandsGrant;
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.suPresent) * 31) + Boolean.hashCode(this.startRequested)) * 31) + this.startGrant.hashCode()) * 31) + Boolean.hashCode(this.commands)) * 31) + this.commandsGrant.hashCode();
        }

        public String toString() {
            return "State(suPresent=" + this.suPresent + ", startRequested=" + this.startRequested + ", startGrant=" + this.startGrant + ", commands=" + this.commands + ", commandsGrant=" + this.commandsGrant + ")";
        }

        public State(boolean suPresent, boolean startRequested, RootGrant startGrant, boolean commands, RootGrant commandsGrant) {
            Intrinsics.checkNotNullParameter(startGrant, "startGrant");
            Intrinsics.checkNotNullParameter(commandsGrant, "commandsGrant");
            this.suPresent = suPresent;
            this.startRequested = startRequested;
            this.startGrant = startGrant;
            this.commands = commands;
            this.commandsGrant = commandsGrant;
        }

        public /* synthetic */ State(boolean z, boolean z2, RootGrant rootGrant, boolean z3, RootGrant rootGrant2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? RootGrant.Unknown : rootGrant, (i & 8) == 0 ? z3 : false, (i & 16) != 0 ? RootGrant.Unknown : rootGrant2);
        }

        public final boolean getSuPresent() {
            return this.suPresent;
        }

        public final boolean getStartRequested() {
            return this.startRequested;
        }

        public final RootGrant getStartGrant() {
            return this.startGrant;
        }

        public final boolean getCommands() {
            return this.commands;
        }

        public final RootGrant getCommandsGrant() {
            return this.commandsGrant;
        }
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    private final boolean suPresent() {
        State value;
        State it;
        Boolean bool = this.suFound;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = RootShell.INSTANCE.su() != null;
        boolean found = z;
        this.suFound = Boolean.valueOf(found);
        MutableStateFlow<State> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, State.copy$default(it, found, false, null, false, null, 30, null)));
        return z;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.RootControl$refresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: RootControl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.RootControl$refresh$1", f = "RootControl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RootControl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object prevValue$iv;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Boolean before = RootControl.this.suFound;
                    boolean found = RootShell.INSTANCE.su() != null;
                    RootControl.this.suFound = Boxing.boxBoolean(found);
                    MutableStateFlow $this$update$iv = RootControl.this._state;
                    do {
                        prevValue$iv = $this$update$iv.getValue();
                    } while (!$this$update$iv.compareAndSet(prevValue$iv, State.copy$default((State) prevValue$iv, found, false, null, false, null, 30, null)));
                    if (before != null) {
                        if (!Intrinsics.areEqual(before, Boxing.boxBoolean(found)) && ((State) RootControl.this._state.getValue()).getStartRequested()) {
                            RootControl.this.changed.invoke();
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void refresh() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final RootStart rootStart() {
        return RootStart.INSTANCE.of(this._state.getValue().getStartRequested(), suPresent(), answer(KEY_START_ANSWER));
    }

    public final void setStartAnswer(SuAnswer a) {
        State value;
        State it;
        if (a == null) {
            this.prefs.edit().remove(KEY_START_ANSWER).apply();
        } else {
            this.prefs.edit().putString(KEY_START_ANSWER, a.name()).apply();
        }
        MutableStateFlow<State> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, State.copy$default(it, false, false, RootGrant.INSTANCE.of(a), false, null, 27, null)));
    }

    public final void suGone() {
        State value;
        State it;
        if (Intrinsics.areEqual((Object) this.suFound, (Object) false)) {
            return;
        }
        this.suFound = false;
        MutableStateFlow<State> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, State.copy$default(it, false, false, null, false, null, 30, null)));
    }

    public final void requestStart() {
        State value;
        State it;
        State current = this._state.getValue();
        if (current.getStartGrant() == RootGrant.Granted || current.getStartGrant() == RootGrant.Pending) {
            return;
        }
        int request = this.startRequest.incrementAndGet();
        this.prefs.edit().putBoolean(KEY_START, true).remove(KEY_START_ANSWER).apply();
        MutableStateFlow<State> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, State.copy$default(it, false, true, RootGrant.Pending, false, null, 25, null)));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(request, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.RootControl$requestStart$2, reason: invalid class name */
    /* JADX INFO: compiled from: RootControl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.RootControl$requestStart$2", f = "RootControl.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $request;
        int label;
        final /* synthetic */ RootControl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int i, RootControl rootControl, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = i;
            this.this$0 = rootControl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$request, this.this$0, continuation);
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
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RootControl$requestStart$2$a$1(null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SuAnswer a = (SuAnswer) $result;
            if (this.$request != this.this$0.startRequest.get()) {
                return Unit.INSTANCE;
            }
            if (a == null) {
                this.this$0.setStartAnswer(null);
                this.this$0.suGone();
            } else {
                this.this$0.setStartAnswer(a);
            }
            this.this$0.changed.invoke();
            return Unit.INSTANCE;
        }
    }

    public final void turnOffStart() {
        State value;
        State it;
        this.startRequest.incrementAndGet();
        this.prefs.edit().putBoolean(KEY_START, false).remove(KEY_START_ANSWER).apply();
        MutableStateFlow<State> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, State.copy$default(it, false, false, RootGrant.Unknown, false, null, 25, null)));
    }

    public final boolean commandsAllowed() {
        return this._state.getValue().getCommands() && answer(KEY_COMMANDS_ANSWER) == SuAnswer.Granted && suPresent();
    }

    public final void setCommands(boolean on) {
        State value;
        State it;
        State value2;
        State it2;
        if (!on) {
            this.commandsRequest.incrementAndGet();
            this.prefs.edit().putBoolean(KEY_COMMANDS, false).apply();
            MutableStateFlow<State> mutableStateFlow = this._state;
            do {
                value2 = mutableStateFlow.getValue();
                it2 = value2;
            } while (!mutableStateFlow.compareAndSet(value2, State.copy$default(it2, false, false, null, false, RootGrant.Unknown, 7, null)));
            return;
        }
        if (this._state.getValue().getCommandsGrant() == RootGrant.Pending) {
            return;
        }
        int request = this.commandsRequest.incrementAndGet();
        MutableStateFlow<State> mutableStateFlow2 = this._state;
        do {
            value = mutableStateFlow2.getValue();
            it = value;
        } while (!mutableStateFlow2.compareAndSet(value, State.copy$default(it, false, false, null, false, RootGrant.Pending, 15, null)));
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(request, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.RootControl$setCommands$3, reason: invalid class name */
    /* JADX INFO: compiled from: RootControl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.RootControl$setCommands$3", f = "RootControl.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $request;
        int label;
        final /* synthetic */ RootControl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(int i, RootControl rootControl, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$request = i;
            this.this$0 = rootControl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$request, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            Object prevValue$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RootControl$setCommands$3$a$1(null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                    break;
                case 1:
                    $result = obj;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SuAnswer a = (SuAnswer) $result;
            if (this.$request != this.this$0.commandsRequest.get()) {
                return Unit.INSTANCE;
            }
            if (a == null) {
                this.this$0.suGone();
            }
            boolean ok = a == SuAnswer.Granted;
            this.this$0.prefs.edit().putBoolean(RootControl.KEY_COMMANDS, ok).putString(RootControl.KEY_COMMANDS_ANSWER, a != null ? a.name() : null).apply();
            MutableStateFlow $this$update$iv = this.this$0._state;
            do {
                prevValue$iv = $this$update$iv.getValue();
            } while (!$this$update$iv.compareAndSet(prevValue$iv, State.copy$default((State) prevValue$iv, false, false, null, ok, RootGrant.INSTANCE.of(a), 7, null)));
            return Unit.INSTANCE;
        }
    }

    public final void commandsDenied(SuAnswer a) {
        State value;
        State it;
        Intrinsics.checkNotNullParameter(a, "a");
        this.commandsRequest.incrementAndGet();
        this.prefs.edit().putBoolean(KEY_COMMANDS, false).putString(KEY_COMMANDS_ANSWER, a.name()).apply();
        MutableStateFlow<State> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            it = value;
        } while (!mutableStateFlow.compareAndSet(value, State.copy$default(it, false, false, null, false, RootGrant.INSTANCE.of(a), 7, null)));
    }

    private final SuAnswer answer(String key) {
        Object obj = null;
        String n = this.prefs.getString(key, null);
        if (n == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv = SuAnswer.getEntries();
        for (Object element$iv : $this$firstOrNull$iv) {
            SuAnswer it = (SuAnswer) element$iv;
            if (Intrinsics.areEqual(it.name(), n)) {
                obj = element$iv;
                break;
            }
        }
        return (SuAnswer) obj;
    }

    /* JADX INFO: compiled from: RootControl.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/setup/RootControl$Companion;", "", "<init>", "()V", "PREFS", "", "KEY_START", "KEY_START_ANSWER", "KEY_COMMANDS", "KEY_COMMANDS_ANSWER", "ASK_TIMEOUT_MS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
