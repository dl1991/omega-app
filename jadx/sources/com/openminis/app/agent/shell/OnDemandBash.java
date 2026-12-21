package com.openminis.app.agent.shell;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.browser.trusted.sharing.ShareTarget;
import com.google.mlkit.common.MlKitException;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.network.NetworkScope;
import com.openminis.app.network.NetworkUrlRequest;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: OnDemandBash.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003'()B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020 H\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010$\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010%\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u000e\u0010&\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash;", "", "<init>", "()V", "TAG", "", "PREFS", "KEY_FAIL_COUNT", "KEY_LAST_FAIL", "MAX_STRIKES", "", "BACKOFF_WINDOW_MS", "", "UNAVAILABLE_TTL_MS", "INSTALL_BUDGET_MS", "STOPPED_EXIT", "STOPPED_REASON", "APK_PROBE_URL", "lock", "Lkotlinx/coroutines/sync/Mutex;", "availability", "Lcom/openminis/app/agent/shell/OnDemandBash$Availability;", "attemptedInstallThisLaunch", "", "ensureBash", "Lcom/openminis/app/agent/shell/OnDemandBash$Outcome;", "context", "Landroid/content/Context;", "executor", "Lcom/openminis/app/agent/shell/OnDemandBash$Executor;", "(Landroid/content/Context;Lcom/openminis/app/agent/shell/OnDemandBash$Executor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markDisappeared", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markUnavailable", "backoffReason", "recordFailure", "clearFailure", "networkReachable", "Availability", "Executor", "Outcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnDemandBash {
    private static final String APK_PROBE_URL = "https://dl-cdn.alpinelinux.org/alpine/";
    private static final long BACKOFF_WINDOW_MS = 86400000;
    private static final long INSTALL_BUDGET_MS = 60000;
    private static final String KEY_FAIL_COUNT = "failCount";
    private static final String KEY_LAST_FAIL = "lastFailAt";
    private static final int MAX_STRIKES = 3;
    private static final String PREFS = "bash_install";
    private static final int STOPPED_EXIT = 130;
    public static final String STOPPED_REASON = "stopped by the user";
    private static final String TAG = "Bashism";
    private static final long UNAVAILABLE_TTL_MS = 600000;
    private static boolean attemptedInstallThisLaunch;
    public static final OnDemandBash INSTANCE = new OnDemandBash();
    private static final Mutex lock = MutexKt.Mutex$default(false, 1, null);
    private static Availability availability = Availability.Unknown.INSTANCE;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OnDemandBash.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash$Executor;", "", "run", "", DshToolRegistry.COMMAND_TOOL, "", "timeoutMs", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Executor {
        Object run(String str, long j, Continuation<? super Integer> continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.shell.OnDemandBash$ensureBash$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnDemandBash.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.shell.OnDemandBash", f = "OnDemandBash.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {164, 67, 86, 92, MlKitException.NOT_ENOUGH_SPACE}, m = "ensureBash", n = {"context", "executor", "$this$withLock_u24default$iv", "context", "executor", "$this$withLock_u24default$iv", "context", "executor", "$this$withLock_u24default$iv", "context", "executor", "$this$withLock_u24default$iv", "context", "$this$withLock_u24default$iv", "rc"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnDemandBash.this.ensureBash(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.shell.OnDemandBash$markDisappeared$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OnDemandBash.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.shell.OnDemandBash", f = "OnDemandBash.kt", i = {0}, l = {164}, m = "markDisappeared", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class C13921 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C13921(Continuation<? super C13921> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnDemandBash.this.markDisappeared(this);
        }
    }

    private OnDemandBash() {
    }

    /* JADX INFO: compiled from: OnDemandBash.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash$Availability;", "", "<init>", "()V", "Unknown", "Available", "Unavailable", "Lcom/openminis/app/agent/shell/OnDemandBash$Availability$Available;", "Lcom/openminis/app/agent/shell/OnDemandBash$Availability$Unavailable;", "Lcom/openminis/app/agent/shell/OnDemandBash$Availability$Unknown;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static abstract class Availability {
        public /* synthetic */ Availability(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: OnDemandBash.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash$Availability$Unknown;", "Lcom/openminis/app/agent/shell/OnDemandBash$Availability;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Unknown extends Availability {
            public static final int $stable = 0;
            public static final Unknown INSTANCE = new Unknown();

            private Unknown() {
                super(null);
            }
        }

        private Availability() {
        }

        /* JADX INFO: compiled from: OnDemandBash.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash$Availability$Available;", "Lcom/openminis/app/agent/shell/OnDemandBash$Availability;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Available extends Availability {
            public static final int $stable = 0;
            public static final Available INSTANCE = new Available();

            private Available() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: OnDemandBash.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash$Availability$Unavailable;", "Lcom/openminis/app/agent/shell/OnDemandBash$Availability;", "until", "", "<init>", "(J)V", "getUntil", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unavailable extends Availability {
            public static final int $stable = 0;
            private final long until;

            public static /* synthetic */ Unavailable copy$default(Unavailable unavailable, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = unavailable.until;
                }
                return unavailable.copy(j);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getUntil() {
                return this.until;
            }

            public final Unavailable copy(long until) {
                return new Unavailable(until);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Unavailable) && this.until == ((Unavailable) other).until;
            }

            public int hashCode() {
                return Long.hashCode(this.until);
            }

            public String toString() {
                return "Unavailable(until=" + this.until + ")";
            }

            public Unavailable(long until) {
                super(null);
                this.until = until;
            }

            public final long getUntil() {
                return this.until;
            }
        }
    }

    /* JADX INFO: compiled from: OnDemandBash.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash$Outcome;", "", "<init>", "()V", "Available", "Unavailable", "Lcom/openminis/app/agent/shell/OnDemandBash$Outcome$Available;", "Lcom/openminis/app/agent/shell/OnDemandBash$Outcome$Unavailable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Outcome {
        public static final int $stable = 0;

        public /* synthetic */ Outcome(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: OnDemandBash.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash$Outcome$Available;", "Lcom/openminis/app/agent/shell/OnDemandBash$Outcome;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Available extends Outcome {
            public static final int $stable = 0;
            public static final Available INSTANCE = new Available();

            private Available() {
                super(null);
            }
        }

        private Outcome() {
        }

        /* JADX INFO: compiled from: OnDemandBash.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/agent/shell/OnDemandBash$Outcome$Unavailable;", "Lcom/openminis/app/agent/shell/OnDemandBash$Outcome;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Unavailable extends Outcome {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ Unavailable copy$default(Unavailable unavailable, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = unavailable.reason;
                }
                return unavailable.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Unavailable copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Unavailable(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Unavailable) && Intrinsics.areEqual(this.reason, ((Unavailable) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Unavailable(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unavailable(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:104:0x0209 A[Catch: all -> 0x02cb, TRY_LEAVE, TryCatch #3 {all -> 0x02cb, blocks: (B:102:0x01ff, B:104:0x0209, B:63:0x0158, B:65:0x0160, B:70:0x0170, B:73:0x0179, B:75:0x017d, B:78:0x018d, B:80:0x0195), top: B:154:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x021a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0233 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x0234  */
    /* JADX WARN: Code duplicated, block: B:115:0x0241  */
    /* JADX WARN: Code duplicated, block: B:116:0x0243  */
    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:125:0x025b A[Catch: all -> 0x0248, TRY_LEAVE, TryCatch #1 {all -> 0x0248, blocks: (B:113:0x0239, B:125:0x025b, B:128:0x0274), top: B:152:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0274 A[Catch: all -> 0x0248, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0248, blocks: (B:113:0x0239, B:125:0x025b, B:128:0x0274), top: B:152:0x0239 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x021d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x01c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0104 A[Catch: all -> 0x010a, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x010a, blocks: (B:38:0x0104, B:45:0x0115, B:47:0x0124), top: B:153:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0111 A[Catch: all -> 0x02de, TRY_ENTER, TRY_LEAVE, TryCatch #13 {all -> 0x02de, blocks: (B:36:0x00fa, B:43:0x0111), top: B:170:0x00fa }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0115 A[Catch: all -> 0x010a, TRY_ENTER, TryCatch #2 {all -> 0x010a, blocks: (B:38:0x0104, B:45:0x0115, B:47:0x0124), top: B:153:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0124 A[Catch: all -> 0x010a, TRY_LEAVE, TryCatch #2 {all -> 0x010a, blocks: (B:38:0x0104, B:45:0x0115, B:47:0x0124), top: B:153:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x012f  */
    /* JADX WARN: Code duplicated, block: B:55:0x013e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0160 A[Catch: all -> 0x02cb, TRY_LEAVE, TryCatch #3 {all -> 0x02cb, blocks: (B:102:0x01ff, B:104:0x0209, B:63:0x0158, B:65:0x0160, B:70:0x0170, B:73:0x0179, B:75:0x017d, B:78:0x018d, B:80:0x0195), top: B:154:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0170 A[Catch: all -> 0x02cb, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x02cb, blocks: (B:102:0x01ff, B:104:0x0209, B:63:0x0158, B:65:0x0160, B:70:0x0170, B:73:0x0179, B:75:0x017d, B:78:0x018d, B:80:0x0195), top: B:154:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0179 A[Catch: all -> 0x02cb, TRY_ENTER, TryCatch #3 {all -> 0x02cb, blocks: (B:102:0x01ff, B:104:0x0209, B:63:0x0158, B:65:0x0160, B:70:0x0170, B:73:0x0179, B:75:0x017d, B:78:0x018d, B:80:0x0195), top: B:154:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x017d A[Catch: all -> 0x02cb, TRY_LEAVE, TryCatch #3 {all -> 0x02cb, blocks: (B:102:0x01ff, B:104:0x0209, B:63:0x0158, B:65:0x0160, B:70:0x0170, B:73:0x0179, B:75:0x017d, B:78:0x018d, B:80:0x0195), top: B:154:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x018d A[Catch: all -> 0x02cb, TRY_ENTER, TryCatch #3 {all -> 0x02cb, blocks: (B:102:0x01ff, B:104:0x0209, B:63:0x0158, B:65:0x0160, B:70:0x0170, B:73:0x0179, B:75:0x017d, B:78:0x018d, B:80:0x0195), top: B:154:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0195 A[Catch: all -> 0x02cb, TRY_LEAVE, TryCatch #3 {all -> 0x02cb, blocks: (B:102:0x01ff, B:104:0x0209, B:63:0x0158, B:65:0x0160, B:70:0x0170, B:73:0x0179, B:75:0x017d, B:78:0x018d, B:80:0x0195), top: B:154:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:95:0x01dc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00bc: MOVE (r22 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r7 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$i$f$withLock' int)]), block:B:29:0x00b8 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00b8: MOVE (r5 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:29:0x00b8 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public final Object ensureBash(Context context, Executor executor, Continuation<? super Outcome> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        ?? r5;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv;
        Object executor2;
        Executor executor3;
        Object owner$iv2;
        Context context2;
        int i;
        Availability a;
        Mutex $this$withLock_u24default$iv2;
        Object objRun;
        int probe;
        String it;
        Mutex mutex;
        Mutex $this$withLock_u24default$iv3;
        Object owner$iv3;
        int rc;
        Mutex $this$withLock_u24default$iv4;
        Object objRun2;
        Context context3;
        int i2;
        int rc2;
        boolean z;
        boolean verified;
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
        Object obj2 = null;
        try {
            try {
                switch (anonymousClass1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv = lock;
                        executor2 = null;
                        anonymousClass1.L$0 = context;
                        anonymousClass1.L$1 = executor;
                        anonymousClass1.L$2 = $this$withLock_u24default$iv;
                        anonymousClass1.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        executor3 = executor;
                        owner$iv2 = null;
                        context2 = context;
                        i = 0;
                        try {
                            a = availability;
                            try {
                                if (a instanceof Availability.Available) {
                                    Outcome.Available available = Outcome.Available.INSTANCE;
                                    $this$withLock_u24default$iv.unlock(executor2);
                                    return available;
                                }
                                if (a instanceof Availability.Unavailable) {
                                    if (System.currentTimeMillis() < ((Availability.Unavailable) a).getUntil()) {
                                        Outcome.Unavailable unavailable = new Outcome.Unavailable("bash not installed");
                                        $this$withLock_u24default$iv.unlock(executor2);
                                        return unavailable;
                                    }
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                    owner$iv = executor2;
                                    try {
                                        availability = Availability.Unknown.INSTANCE;
                                    } catch (Throwable th) {
                                        th = th;
                                        r5 = $this$withLock_u24default$iv2;
                                    }
                                    break;
                                } else {
                                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                                    owner$iv = executor2;
                                    try {
                                        if (!(a instanceof Availability.Unknown)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r5 = $this$withLock_u24default$iv2;
                                    }
                                }
                                anonymousClass1.L$0 = context2;
                                anonymousClass1.L$1 = executor3;
                                anonymousClass1.L$2 = $this$withLock_u24default$iv2;
                                anonymousClass1.label = 2;
                                objRun = executor3.run("command -v bash >/dev/null 2>&1", 15000L, anonymousClass1);
                                if (objRun == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                try {
                                    probe = ((Number) objRun).intValue();
                                    if (probe == 0) {
                                        availability = Availability.Available.INSTANCE;
                                        Outcome.Available available2 = Outcome.Available.INSTANCE;
                                        $this$withLock_u24default$iv2.unlock(owner$iv);
                                        return available2;
                                    }
                                    if (probe == 130) {
                                        Outcome.Unavailable unavailable2 = new Outcome.Unavailable(STOPPED_REASON);
                                        $this$withLock_u24default$iv2.unlock(owner$iv);
                                        return unavailable2;
                                    }
                                    if (attemptedInstallThisLaunch) {
                                        INSTANCE.markUnavailable();
                                        Outcome.Unavailable unavailable3 = new Outcome.Unavailable("bash install already attempted this session");
                                        $this$withLock_u24default$iv2.unlock(owner$iv);
                                        return unavailable3;
                                    }
                                    it = INSTANCE.backoffReason(context2);
                                    if (it != null) {
                                        INSTANCE.markUnavailable();
                                        Outcome.Unavailable unavailable4 = new Outcome.Unavailable(it);
                                        $this$withLock_u24default$iv2.unlock(owner$iv);
                                        return unavailable4;
                                    }
                                    attemptedInstallThisLaunch = true;
                                    OnDemandBash onDemandBash = INSTANCE;
                                    anonymousClass1.L$0 = context2;
                                    anonymousClass1.L$1 = executor3;
                                    anonymousClass1.L$2 = $this$withLock_u24default$iv2;
                                    anonymousClass1.label = 3;
                                    $result = onDemandBash.networkReachable(anonymousClass1);
                                    if ($result == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    mutex = $this$withLock_u24default$iv2;
                                    try {
                                        if (((Boolean) $result).booleanValue()) {
                                            $this$withLock_u24default$iv3 = mutex;
                                            try {
                                                Log.i(TAG, "installing bash (budget 60s)…");
                                                anonymousClass1.L$0 = context2;
                                                anonymousClass1.L$1 = executor3;
                                                anonymousClass1.L$2 = $this$withLock_u24default$iv3;
                                                anonymousClass1.label = 4;
                                                owner$iv3 = owner$iv;
                                                try {
                                                    $result = executor3.run("apk add bash", 60000L, anonymousClass1);
                                                    if ($result == coroutine_suspended) {
                                                        return coroutine_suspended;
                                                    }
                                                    owner$iv = owner$iv3;
                                                    rc = ((Number) $result).intValue();
                                                    if (rc == 130) {
                                                        attemptedInstallThisLaunch = false;
                                                        Log.i(TAG, "bash install stopped by the user");
                                                        Outcome.Unavailable unavailable5 = new Outcome.Unavailable(STOPPED_REASON);
                                                        $this$withLock_u24default$iv3.unlock(owner$iv);
                                                        return unavailable5;
                                                    }
                                                    $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                                                    if (rc == 0) {
                                                        try {
                                                            anonymousClass1.L$0 = context2;
                                                            anonymousClass1.L$1 = $this$withLock_u24default$iv4;
                                                            anonymousClass1.L$2 = null;
                                                            anonymousClass1.I$0 = rc;
                                                            anonymousClass1.label = 5;
                                                            objRun2 = executor3.run("command -v bash >/dev/null 2>&1", 15000L, anonymousClass1);
                                                            if (objRun2 == coroutine_suspended) {
                                                                return coroutine_suspended;
                                                            }
                                                            context3 = context2;
                                                            i2 = i;
                                                            obj2 = owner$iv;
                                                            rc2 = rc;
                                                            try {
                                                                if (((Number) objRun2).intValue() == 0) {
                                                                    z = true;
                                                                } else {
                                                                    rc = rc2;
                                                                    context2 = context3;
                                                                    owner$iv = obj2;
                                                                    i = i2;
                                                                }
                                                                verified = z;
                                                                if (!verified) {
                                                                    INSTANCE.recordFailure(context3);
                                                                    INSTANCE.markUnavailable();
                                                                    Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                                                                    Outcome.Unavailable unavailable6 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                                                                    $this$withLock_u24default$iv4.unlock(obj2);
                                                                    return unavailable6;
                                                                }
                                                                INSTANCE.clearFailure(context3);
                                                                availability = Availability.Available.INSTANCE;
                                                                attemptedInstallThisLaunch = false;
                                                                Log.i(TAG, "bash installed OK");
                                                                Outcome.Available available3 = Outcome.Available.INSTANCE;
                                                                $this$withLock_u24default$iv4.unlock(obj2);
                                                                return available3;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                r5 = $this$withLock_u24default$iv4;
                                                                owner$iv = obj2;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            r5 = $this$withLock_u24default$iv4;
                                                        }
                                                    }
                                                    context3 = context2;
                                                    z = false;
                                                    obj2 = owner$iv;
                                                    rc2 = rc;
                                                    verified = z;
                                                    if (!verified) {
                                                        INSTANCE.recordFailure(context3);
                                                        INSTANCE.markUnavailable();
                                                        Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                                                        Outcome.Unavailable unavailable7 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                                                        $this$withLock_u24default$iv4.unlock(obj2);
                                                        return unavailable7;
                                                    }
                                                    INSTANCE.clearFailure(context3);
                                                    availability = Availability.Available.INSTANCE;
                                                    attemptedInstallThisLaunch = false;
                                                    Log.i(TAG, "bash installed OK");
                                                    Outcome.Available available4 = Outcome.Available.INSTANCE;
                                                    $this$withLock_u24default$iv4.unlock(obj2);
                                                    return available4;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    owner$iv = owner$iv3;
                                                    r5 = $this$withLock_u24default$iv3;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                r5 = $this$withLock_u24default$iv3;
                                            }
                                        } else {
                                            try {
                                                INSTANCE.recordFailure(context2);
                                                INSTANCE.markUnavailable();
                                                Outcome.Unavailable unavailable8 = new Outcome.Unavailable("network/apk mirror unreachable");
                                                mutex.unlock(owner$iv);
                                                return unavailable8;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                r5 = mutex;
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        r5 = mutex;
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    r5 = $this$withLock_u24default$iv2;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                r5 = $this$withLock_u24default$iv;
                                owner$iv = executor2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            r5 = $this$withLock_u24default$iv;
                            owner$iv = executor2;
                        }
                        r5.unlock(owner$iv);
                        throw th;
                    case 1:
                        owner$iv2 = null;
                        $this$withLock_u24default$iv = (Mutex) anonymousClass1.L$2;
                        Executor executor4 = (Executor) anonymousClass1.L$1;
                        Context context4 = (Context) anonymousClass1.L$0;
                        ResultKt.throwOnFailure($result);
                        context2 = context4;
                        executor3 = executor4;
                        executor2 = null;
                        i = 0;
                        a = availability;
                        if (a instanceof Availability.Available) {
                            Outcome.Available available5 = Outcome.Available.INSTANCE;
                            $this$withLock_u24default$iv.unlock(executor2);
                            return available5;
                        }
                        if (a instanceof Availability.Unavailable) {
                            if (System.currentTimeMillis() < ((Availability.Unavailable) a).getUntil()) {
                                Outcome.Unavailable unavailable9 = new Outcome.Unavailable("bash not installed");
                                $this$withLock_u24default$iv.unlock(executor2);
                                return unavailable9;
                            }
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            owner$iv = executor2;
                            availability = Availability.Unknown.INSTANCE;
                            break;
                        } else {
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            owner$iv = executor2;
                            if (!(a instanceof Availability.Unknown)) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        anonymousClass1.L$0 = context2;
                        anonymousClass1.L$1 = executor3;
                        anonymousClass1.L$2 = $this$withLock_u24default$iv2;
                        anonymousClass1.label = 2;
                        objRun = executor3.run("command -v bash >/dev/null 2>&1", 15000L, anonymousClass1);
                        if (objRun == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        probe = ((Number) objRun).intValue();
                        if (probe == 0) {
                            availability = Availability.Available.INSTANCE;
                            Outcome.Available available6 = Outcome.Available.INSTANCE;
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return available6;
                        }
                        if (probe == 130) {
                            Outcome.Unavailable unavailable10 = new Outcome.Unavailable(STOPPED_REASON);
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return unavailable10;
                        }
                        if (attemptedInstallThisLaunch) {
                            INSTANCE.markUnavailable();
                            Outcome.Unavailable unavailable11 = new Outcome.Unavailable("bash install already attempted this session");
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return unavailable11;
                        }
                        it = INSTANCE.backoffReason(context2);
                        if (it != null) {
                            INSTANCE.markUnavailable();
                            Outcome.Unavailable unavailable12 = new Outcome.Unavailable(it);
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return unavailable12;
                        }
                        attemptedInstallThisLaunch = true;
                        OnDemandBash onDemandBash2 = INSTANCE;
                        anonymousClass1.L$0 = context2;
                        anonymousClass1.L$1 = executor3;
                        anonymousClass1.L$2 = $this$withLock_u24default$iv2;
                        anonymousClass1.label = 3;
                        $result = onDemandBash2.networkReachable(anonymousClass1);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex = $this$withLock_u24default$iv2;
                        if (((Boolean) $result).booleanValue()) {
                            INSTANCE.recordFailure(context2);
                            INSTANCE.markUnavailable();
                            Outcome.Unavailable unavailable13 = new Outcome.Unavailable("network/apk mirror unreachable");
                            mutex.unlock(owner$iv);
                            return unavailable13;
                        }
                        $this$withLock_u24default$iv3 = mutex;
                        Log.i(TAG, "installing bash (budget 60s)…");
                        anonymousClass1.L$0 = context2;
                        anonymousClass1.L$1 = executor3;
                        anonymousClass1.L$2 = $this$withLock_u24default$iv3;
                        anonymousClass1.label = 4;
                        owner$iv3 = owner$iv;
                        $result = executor3.run("apk add bash", 60000L, anonymousClass1);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv = owner$iv3;
                        rc = ((Number) $result).intValue();
                        if (rc == 130) {
                            attemptedInstallThisLaunch = false;
                            Log.i(TAG, "bash install stopped by the user");
                            Outcome.Unavailable unavailable14 = new Outcome.Unavailable(STOPPED_REASON);
                            $this$withLock_u24default$iv3.unlock(owner$iv);
                            return unavailable14;
                        }
                        $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                        if (rc == 0) {
                            anonymousClass1.L$0 = context2;
                            anonymousClass1.L$1 = $this$withLock_u24default$iv4;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.I$0 = rc;
                            anonymousClass1.label = 5;
                            objRun2 = executor3.run("command -v bash >/dev/null 2>&1", 15000L, anonymousClass1);
                            if (objRun2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            context3 = context2;
                            i2 = i;
                            obj2 = owner$iv;
                            rc2 = rc;
                            if (((Number) objRun2).intValue() == 0) {
                                z = true;
                            } else {
                                rc = rc2;
                                context2 = context3;
                                owner$iv = obj2;
                                i = i2;
                            }
                            verified = z;
                            if (!verified) {
                                INSTANCE.recordFailure(context3);
                                INSTANCE.markUnavailable();
                                Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                                Outcome.Unavailable unavailable15 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                                $this$withLock_u24default$iv4.unlock(obj2);
                                return unavailable15;
                            }
                            INSTANCE.clearFailure(context3);
                            availability = Availability.Available.INSTANCE;
                            attemptedInstallThisLaunch = false;
                            Log.i(TAG, "bash installed OK");
                            Outcome.Available available7 = Outcome.Available.INSTANCE;
                            $this$withLock_u24default$iv4.unlock(obj2);
                            return available7;
                        }
                        context3 = context2;
                        z = false;
                        obj2 = owner$iv;
                        rc2 = rc;
                        verified = z;
                        if (!verified) {
                            INSTANCE.recordFailure(context3);
                            INSTANCE.markUnavailable();
                            Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                            Outcome.Unavailable unavailable16 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                            $this$withLock_u24default$iv4.unlock(obj2);
                            return unavailable16;
                        }
                        INSTANCE.clearFailure(context3);
                        availability = Availability.Available.INSTANCE;
                        attemptedInstallThisLaunch = false;
                        Log.i(TAG, "bash installed OK");
                        Outcome.Available available8 = Outcome.Available.INSTANCE;
                        $this$withLock_u24default$iv4.unlock(obj2);
                        return available8;
                        r5.unlock(owner$iv);
                        throw th;
                    case 2:
                        Mutex mutex2 = (Mutex) anonymousClass1.L$2;
                        executor3 = (Executor) anonymousClass1.L$1;
                        context2 = (Context) anonymousClass1.L$0;
                        ResultKt.throwOnFailure($result);
                        $this$withLock_u24default$iv2 = mutex2;
                        objRun = $result;
                        i = 0;
                        owner$iv2 = null;
                        owner$iv = null;
                        probe = ((Number) objRun).intValue();
                        if (probe == 0) {
                            availability = Availability.Available.INSTANCE;
                            Outcome.Available available9 = Outcome.Available.INSTANCE;
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return available9;
                        }
                        if (probe == 130) {
                            Outcome.Unavailable unavailable17 = new Outcome.Unavailable(STOPPED_REASON);
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return unavailable17;
                        }
                        if (attemptedInstallThisLaunch) {
                            INSTANCE.markUnavailable();
                            Outcome.Unavailable unavailable18 = new Outcome.Unavailable("bash install already attempted this session");
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return unavailable18;
                        }
                        it = INSTANCE.backoffReason(context2);
                        if (it != null) {
                            INSTANCE.markUnavailable();
                            Outcome.Unavailable unavailable19 = new Outcome.Unavailable(it);
                            $this$withLock_u24default$iv2.unlock(owner$iv);
                            return unavailable19;
                        }
                        attemptedInstallThisLaunch = true;
                        OnDemandBash onDemandBash3 = INSTANCE;
                        anonymousClass1.L$0 = context2;
                        anonymousClass1.L$1 = executor3;
                        anonymousClass1.L$2 = $this$withLock_u24default$iv2;
                        anonymousClass1.label = 3;
                        $result = onDemandBash3.networkReachable(anonymousClass1);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        mutex = $this$withLock_u24default$iv2;
                        if (((Boolean) $result).booleanValue()) {
                            INSTANCE.recordFailure(context2);
                            INSTANCE.markUnavailable();
                            Outcome.Unavailable unavailable110 = new Outcome.Unavailable("network/apk mirror unreachable");
                            mutex.unlock(owner$iv);
                            return unavailable110;
                        }
                        $this$withLock_u24default$iv3 = mutex;
                        Log.i(TAG, "installing bash (budget 60s)…");
                        anonymousClass1.L$0 = context2;
                        anonymousClass1.L$1 = executor3;
                        anonymousClass1.L$2 = $this$withLock_u24default$iv3;
                        anonymousClass1.label = 4;
                        owner$iv3 = owner$iv;
                        $result = executor3.run("apk add bash", 60000L, anonymousClass1);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv = owner$iv3;
                        rc = ((Number) $result).intValue();
                        if (rc == 130) {
                            attemptedInstallThisLaunch = false;
                            Log.i(TAG, "bash install stopped by the user");
                            Outcome.Unavailable unavailable111 = new Outcome.Unavailable(STOPPED_REASON);
                            $this$withLock_u24default$iv3.unlock(owner$iv);
                            return unavailable111;
                        }
                        $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                        if (rc == 0) {
                            anonymousClass1.L$0 = context2;
                            anonymousClass1.L$1 = $this$withLock_u24default$iv4;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.I$0 = rc;
                            anonymousClass1.label = 5;
                            objRun2 = executor3.run("command -v bash >/dev/null 2>&1", 15000L, anonymousClass1);
                            if (objRun2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            context3 = context2;
                            i2 = i;
                            obj2 = owner$iv;
                            rc2 = rc;
                            if (((Number) objRun2).intValue() == 0) {
                                z = true;
                            } else {
                                rc = rc2;
                                context2 = context3;
                                owner$iv = obj2;
                                i = i2;
                            }
                            verified = z;
                            if (!verified) {
                                INSTANCE.recordFailure(context3);
                                INSTANCE.markUnavailable();
                                Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                                Outcome.Unavailable unavailable112 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                                $this$withLock_u24default$iv4.unlock(obj2);
                                return unavailable112;
                            }
                            INSTANCE.clearFailure(context3);
                            availability = Availability.Available.INSTANCE;
                            attemptedInstallThisLaunch = false;
                            Log.i(TAG, "bash installed OK");
                            Outcome.Available available10 = Outcome.Available.INSTANCE;
                            $this$withLock_u24default$iv4.unlock(obj2);
                            return available10;
                        }
                        context3 = context2;
                        z = false;
                        obj2 = owner$iv;
                        rc2 = rc;
                        verified = z;
                        if (!verified) {
                            INSTANCE.recordFailure(context3);
                            INSTANCE.markUnavailable();
                            Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                            Outcome.Unavailable unavailable113 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                            $this$withLock_u24default$iv4.unlock(obj2);
                            return unavailable113;
                        }
                        INSTANCE.clearFailure(context3);
                        availability = Availability.Available.INSTANCE;
                        attemptedInstallThisLaunch = false;
                        Log.i(TAG, "bash installed OK");
                        Outcome.Available available11 = Outcome.Available.INSTANCE;
                        $this$withLock_u24default$iv4.unlock(obj2);
                        return available11;
                        r5.unlock(owner$iv);
                        throw th;
                    case 3:
                        mutex = (Mutex) anonymousClass1.L$2;
                        executor3 = (Executor) anonymousClass1.L$1;
                        context2 = (Context) anonymousClass1.L$0;
                        ResultKt.throwOnFailure($result);
                        i = 0;
                        owner$iv2 = null;
                        owner$iv = null;
                        if (((Boolean) $result).booleanValue()) {
                            INSTANCE.recordFailure(context2);
                            INSTANCE.markUnavailable();
                            Outcome.Unavailable unavailable114 = new Outcome.Unavailable("network/apk mirror unreachable");
                            mutex.unlock(owner$iv);
                            return unavailable114;
                        }
                        $this$withLock_u24default$iv3 = mutex;
                        Log.i(TAG, "installing bash (budget 60s)…");
                        anonymousClass1.L$0 = context2;
                        anonymousClass1.L$1 = executor3;
                        anonymousClass1.L$2 = $this$withLock_u24default$iv3;
                        anonymousClass1.label = 4;
                        owner$iv3 = owner$iv;
                        $result = executor3.run("apk add bash", 60000L, anonymousClass1);
                        if ($result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv = owner$iv3;
                        rc = ((Number) $result).intValue();
                        if (rc == 130) {
                            attemptedInstallThisLaunch = false;
                            Log.i(TAG, "bash install stopped by the user");
                            Outcome.Unavailable unavailable115 = new Outcome.Unavailable(STOPPED_REASON);
                            $this$withLock_u24default$iv3.unlock(owner$iv);
                            return unavailable115;
                        }
                        $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                        if (rc == 0) {
                            anonymousClass1.L$0 = context2;
                            anonymousClass1.L$1 = $this$withLock_u24default$iv4;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.I$0 = rc;
                            anonymousClass1.label = 5;
                            objRun2 = executor3.run("command -v bash >/dev/null 2>&1", 15000L, anonymousClass1);
                            if (objRun2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            context3 = context2;
                            i2 = i;
                            obj2 = owner$iv;
                            rc2 = rc;
                            if (((Number) objRun2).intValue() == 0) {
                                z = true;
                            } else {
                                rc = rc2;
                                context2 = context3;
                                owner$iv = obj2;
                                i = i2;
                            }
                            verified = z;
                            if (!verified) {
                                INSTANCE.recordFailure(context3);
                                INSTANCE.markUnavailable();
                                Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                                Outcome.Unavailable unavailable116 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                                $this$withLock_u24default$iv4.unlock(obj2);
                                return unavailable116;
                            }
                            INSTANCE.clearFailure(context3);
                            availability = Availability.Available.INSTANCE;
                            attemptedInstallThisLaunch = false;
                            Log.i(TAG, "bash installed OK");
                            Outcome.Available available12 = Outcome.Available.INSTANCE;
                            $this$withLock_u24default$iv4.unlock(obj2);
                            return available12;
                        }
                        context3 = context2;
                        z = false;
                        obj2 = owner$iv;
                        rc2 = rc;
                        verified = z;
                        if (!verified) {
                            INSTANCE.recordFailure(context3);
                            INSTANCE.markUnavailable();
                            Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                            Outcome.Unavailable unavailable117 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                            $this$withLock_u24default$iv4.unlock(obj2);
                            return unavailable117;
                        }
                        INSTANCE.clearFailure(context3);
                        availability = Availability.Available.INSTANCE;
                        attemptedInstallThisLaunch = false;
                        Log.i(TAG, "bash installed OK");
                        Outcome.Available available13 = Outcome.Available.INSTANCE;
                        $this$withLock_u24default$iv4.unlock(obj2);
                        return available13;
                        r5.unlock(owner$iv);
                        throw th;
                    case 4:
                        Mutex mutex3 = (Mutex) anonymousClass1.L$2;
                        executor3 = (Executor) anonymousClass1.L$1;
                        Context context5 = (Context) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            $this$withLock_u24default$iv3 = mutex3;
                            context2 = context5;
                            owner$iv = null;
                            i = 0;
                            rc = ((Number) $result).intValue();
                            if (rc == 130) {
                                attemptedInstallThisLaunch = false;
                                Log.i(TAG, "bash install stopped by the user");
                                Outcome.Unavailable unavailable118 = new Outcome.Unavailable(STOPPED_REASON);
                                $this$withLock_u24default$iv3.unlock(owner$iv);
                                return unavailable118;
                            }
                            $this$withLock_u24default$iv4 = $this$withLock_u24default$iv3;
                            if (rc == 0) {
                                anonymousClass1.L$0 = context2;
                                anonymousClass1.L$1 = $this$withLock_u24default$iv4;
                                anonymousClass1.L$2 = null;
                                anonymousClass1.I$0 = rc;
                                anonymousClass1.label = 5;
                                objRun2 = executor3.run("command -v bash >/dev/null 2>&1", 15000L, anonymousClass1);
                                if (objRun2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                context3 = context2;
                                i2 = i;
                                obj2 = owner$iv;
                                rc2 = rc;
                                if (((Number) objRun2).intValue() == 0) {
                                    z = true;
                                } else {
                                    rc = rc2;
                                    context2 = context3;
                                    owner$iv = obj2;
                                    i = i2;
                                }
                                verified = z;
                                if (!verified) {
                                    INSTANCE.recordFailure(context3);
                                    INSTANCE.markUnavailable();
                                    Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                                    Outcome.Unavailable unavailable119 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                                    $this$withLock_u24default$iv4.unlock(obj2);
                                    return unavailable119;
                                }
                                INSTANCE.clearFailure(context3);
                                availability = Availability.Available.INSTANCE;
                                attemptedInstallThisLaunch = false;
                                Log.i(TAG, "bash installed OK");
                                Outcome.Available available14 = Outcome.Available.INSTANCE;
                                $this$withLock_u24default$iv4.unlock(obj2);
                                return available14;
                            }
                            context3 = context2;
                            z = false;
                            obj2 = owner$iv;
                            rc2 = rc;
                            verified = z;
                            if (!verified) {
                                INSTANCE.recordFailure(context3);
                                INSTANCE.markUnavailable();
                                Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                                Outcome.Unavailable unavailable1110 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                                $this$withLock_u24default$iv4.unlock(obj2);
                                return unavailable1110;
                            }
                            INSTANCE.clearFailure(context3);
                            availability = Availability.Available.INSTANCE;
                            attemptedInstallThisLaunch = false;
                            Log.i(TAG, "bash installed OK");
                            Outcome.Available available15 = Outcome.Available.INSTANCE;
                            $this$withLock_u24default$iv4.unlock(obj2);
                            return available15;
                        } catch (Throwable th12) {
                            th = th12;
                            r5 = mutex3;
                            owner$iv = null;
                        }
                        break;
                    case 5:
                        i2 = 0;
                        rc2 = anonymousClass1.I$0;
                        $this$withLock_u24default$iv4 = (Mutex) anonymousClass1.L$1;
                        context3 = (Context) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            objRun2 = $result;
                            if (((Number) objRun2).intValue() == 0) {
                                z = true;
                            } else {
                                rc = rc2;
                                context2 = context3;
                                owner$iv = obj2;
                                i = i2;
                                context3 = context2;
                                z = false;
                                obj2 = owner$iv;
                                rc2 = rc;
                            }
                            verified = z;
                            if (!verified) {
                                INSTANCE.recordFailure(context3);
                                INSTANCE.markUnavailable();
                                Log.e(TAG, "bash install failed (rc=" + rc2 + ")");
                                Outcome.Unavailable unavailable1111 = new Outcome.Unavailable("apk add bash failed (rc=" + rc2 + ")");
                                $this$withLock_u24default$iv4.unlock(obj2);
                                return unavailable1111;
                            }
                            INSTANCE.clearFailure(context3);
                            availability = Availability.Available.INSTANCE;
                            attemptedInstallThisLaunch = false;
                            Log.i(TAG, "bash installed OK");
                            Outcome.Available available16 = Outcome.Available.INSTANCE;
                            $this$withLock_u24default$iv4.unlock(obj2);
                            return available16;
                        } catch (Throwable th13) {
                            th = th13;
                            r5 = $this$withLock_u24default$iv4;
                            owner$iv = null;
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th14) {
                th = th14;
                r5 = continuation;
            }
        } catch (Throwable th15) {
            th = th15;
            r5 = obj;
            owner$iv = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object markDisappeared(Continuation<? super Unit> continuation) {
        C13921 c13921;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        if (continuation instanceof C13921) {
            c13921 = (C13921) continuation;
            if ((c13921.label & Integer.MIN_VALUE) != 0) {
                c13921.label -= Integer.MIN_VALUE;
            } else {
                c13921 = new C13921(continuation);
            }
        } else {
            c13921 = new C13921(continuation);
        }
        Object $result = c13921.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13921.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$withLock_u24default$iv = lock;
                owner$iv = null;
                c13921.L$0 = $this$withLock_u24default$iv;
                c13921.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c13921) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c13921.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            availability = Availability.Unknown.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            $this$withLock_u24default$iv.unlock(owner$iv);
        }
    }

    private final void markUnavailable() {
        availability = new Availability.Unavailable(System.currentTimeMillis() + 600000);
    }

    private final String backoffReason(Context context) {
        SharedPreferences p = context.getSharedPreferences(PREFS, 0);
        int count = p.getInt(KEY_FAIL_COUNT, 0);
        if (count >= 3) {
            return "bash install disabled after 3 failures (retry manually: apk add bash)";
        }
        long last = p.getLong(KEY_LAST_FAIL, 0L);
        if (last <= 0 || System.currentTimeMillis() - last >= 86400000) {
            return null;
        }
        return "bash install backing off (recent failure)";
    }

    private final void recordFailure(Context context) {
        SharedPreferences p = context.getSharedPreferences(PREFS, 0);
        p.edit().putInt(KEY_FAIL_COUNT, p.getInt(KEY_FAIL_COUNT, 0) + 1).putLong(KEY_LAST_FAIL, System.currentTimeMillis()).apply();
    }

    private final void clearFailure(Context context) {
        context.getSharedPreferences(PREFS, 0).edit().remove(KEY_FAIL_COUNT).remove(KEY_LAST_FAIL).apply();
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.shell.OnDemandBash$networkReachable$2, reason: invalid class name */
    /* JADX INFO: compiled from: OnDemandBash.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.shell.OnDemandBash$networkReachable$2", f = "OnDemandBash.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    boolean z = false;
                    try {
                        NetworkUrlRequest.Response responseOpen = NetworkUrlRequest.INSTANCE.open(NetworkScope.SHELL.getTag(), OnDemandBash.APK_PROBE_URL, (24 & 4) != 0 ? ShareTarget.METHOD_GET : "HEAD", (24 & 8) != 0 ? MapsKt.emptyMap() : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : Boxing.boxInt(5000), (24 & 64) != 0 ? null : Boxing.boxInt(5000));
                        try {
                            NetworkUrlRequest.Response it = responseOpen;
                            int code = it.getCode();
                            CloseableKt.closeFinally(responseOpen, null);
                            if (200 <= code && code < 500) {
                                z = true;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(responseOpen, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                    }
                    return Boxing.boxBoolean(z);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object networkReachable(Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }
}
