package com.mibot.core.oauth;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.model.BearerToken;
import com.mibot.core.model.ModelError;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: AccountSession.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b\u00126\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0005\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/mibot/core/oauth/AccountTokens;", "Lcom/mibot/core/model/BearerToken;", "account", "", "refresh", "Lkotlin/Function2;", "Lcom/mibot/core/oauth/AccountSession;", "Lkotlin/coroutines/Continuation;", "Lcom/mibot/core/oauth/OauthTokenResult;", "", "load", "Lkotlin/Function0;", "save", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "before", "after", "", MainScreenWatch.KEY_NOW, "", "refreshAheadMs", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;J)V", "Lkotlin/jvm/functions/Function2;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "refreshable", "", "getRefreshable", "()Z", "get", "fresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountTokens implements BearerToken {
    private final String account;
    private final Function0<AccountSession> load;
    private final Mutex lock;
    private final Function0<Long> now;
    private final Function2<AccountSession, Continuation<? super OauthTokenResult>, Object> refresh;
    private final long refreshAheadMs;
    private final Function2<AccountSession, AccountSession, Unit> save;

    /* JADX INFO: renamed from: com.mibot.core.oauth.AccountTokens$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AccountSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.AccountTokens", f = "AccountSession.kt", i = {0, 0, 0, 1, 1, 1}, l = {127, 97}, m = "get", n = {"this", "$this$withLock_u24default$iv", "fresh", "this", "$this$withLock_u24default$iv", "s"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2"})
    static final class C12381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12381(Continuation<? super C12381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccountTokens.this.get(false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AccountTokens(String account, Function2<? super AccountSession, ? super Continuation<? super OauthTokenResult>, ? extends Object> refresh, Function0<AccountSession> load, Function2<? super AccountSession, ? super AccountSession, Unit> save, Function0<Long> now, long refreshAheadMs) {
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(refresh, "refresh");
        Intrinsics.checkNotNullParameter(load, "load");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(now, "now");
        this.account = account;
        this.refresh = refresh;
        this.load = load;
        this.save = save;
        this.now = now;
        this.refreshAheadMs = refreshAheadMs;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AccountTokens(String str, Function2 function2, Function0 function0, Function2 function3, Function0 function1, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function4;
        long j2;
        if ((i & 16) == 0) {
            function4 = function1;
        } else {
            function4 = AnonymousClass1.INSTANCE;
        }
        if ((i & 32) == 0) {
            j2 = j;
        } else {
            j2 = 300000;
        }
        this(str, function2, function0, function3, function4, j2);
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.AccountTokens$1, reason: invalid class name */
    /* JADX INFO: compiled from: AccountSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // com.mibot.core.model.BearerToken
    public boolean getRefreshable() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0093 A[Catch: all -> 0x01af, TryCatch #1 {all -> 0x01af, blocks: (B:23:0x0089, B:25:0x0093, B:31:0x00a1, B:36:0x00b1, B:38:0x00c8, B:39:0x00ce, B:76:0x01a7, B:77:0x01ae), top: B:83:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a1 A[Catch: all -> 0x01af, TryCatch #1 {all -> 0x01af, blocks: (B:23:0x0089, B:25:0x0093, B:31:0x00a1, B:36:0x00b1, B:38:0x00c8, B:39:0x00ce, B:76:0x01a7, B:77:0x01ae), top: B:83:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0100 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0127 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0136 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x013b  */
    /* JADX WARN: Code duplicated, block: B:59:0x016a  */
    /* JADX WARN: Code duplicated, block: B:62:0x016f A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0178 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0189 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x018f A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0193 A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x019b A[Catch: all -> 0x01a1, TryCatch #0 {all -> 0x01a1, blocks: (B:43:0x00e7, B:45:0x00ed, B:47:0x0100, B:48:0x0104, B:50:0x0127, B:51:0x012d, B:53:0x0136, B:55:0x013c, B:60:0x016b, B:62:0x016f, B:64:0x0178, B:65:0x0188, B:66:0x0189, B:67:0x018e, B:68:0x018f, B:70:0x0193, B:71:0x019a, B:72:0x019b, B:73:0x01a0), top: B:82:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    @Override // com.mibot.core.model.BearerToken
    public Object get(boolean z, Continuation<? super String> continuation) throws Throwable {
        C12381 c12381;
        boolean fresh;
        AccountTokens accountTokens;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        Object owner$iv2;
        Mutex $this$withLock_u24default$iv2;
        AccountSession s;
        Object objInvoke;
        Object owner$iv3;
        Mutex $this$withLock_u24default$iv3;
        AccountTokens accountTokens2;
        AccountSession s2;
        String accessToken;
        OauthTokenResult r;
        AccountTokens accountTokens3;
        String refreshToken;
        List<String> scopes;
        String apiBase;
        String apiBase2;
        if (continuation instanceof C12381) {
            c12381 = (C12381) continuation;
            if ((c12381.label & Integer.MIN_VALUE) != 0) {
                c12381.label -= Integer.MIN_VALUE;
            } else {
                c12381 = new C12381(continuation);
            }
        } else {
            c12381 = new C12381(continuation);
        }
        C12381 c12382 = c12381;
        Object $result = c12382.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z2 = true;
        switch (c12382.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                fresh = z;
                Mutex $this$withLock_u24default$iv4 = this.lock;
                c12382.L$0 = this;
                c12382.L$1 = $this$withLock_u24default$iv4;
                c12382.Z$0 = fresh;
                c12382.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, c12382) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                accountTokens = this;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                owner$iv = null;
                try {
                    s = accountTokens.load.invoke();
                    if (s != null) {
                        if (s.getSignedIn()) {
                            s = null;
                        }
                        if (s != null) {
                            if (!fresh) {
                                if (s.getAccessToken().length() > 0) {
                                    z2 = false;
                                }
                                if (!z2 && accountTokens.now.invoke().longValue() < s.getExpiresAtMs() - accountTokens.refreshAheadMs) {
                                    accessToken = s.getAccessToken();
                                }
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                return accessToken;
                            }
                            Function2<AccountSession, Continuation<? super OauthTokenResult>, Object> function2 = accountTokens.refresh;
                            c12382.L$0 = accountTokens;
                            c12382.L$1 = $this$withLock_u24default$iv;
                            c12382.L$2 = s;
                            c12382.label = 2;
                            objInvoke = function2.invoke(s, c12382);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            owner$iv3 = owner$iv;
                            $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                            accountTokens2 = accountTokens;
                            s2 = s;
                            try {
                                r = (OauthTokenResult) objInvoke;
                                if (!(r instanceof OauthTokenResult.Ok)) {
                                    accountTokens3 = accountTokens2;
                                    if (!(r instanceof OauthTokenResult.Rejected)) {
                                        if (r instanceof OauthTokenResult.Failed) {
                                            throw ((OauthTokenResult.Failed) r).getError();
                                        }
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (!((OauthTokenResult.Rejected) r).getTerminal()) {
                                        throw new ModelError.Auth();
                                    }
                                    accountTokens3.save.invoke(s2, s2.signedOut());
                                    throw new ModelError.SignInExpired(accountTokens3.account);
                                }
                                OauthTokens t = ((OauthTokenResult.Ok) r).getTokens();
                                String accessToken2 = t.getAccessToken();
                                refreshToken = t.getRefreshToken();
                                if (refreshToken == null) {
                                    refreshToken = s2.getRefreshToken();
                                }
                                String str = refreshToken;
                                long jLongValue = accountTokens2.now.invoke().longValue() + (t.getExpiresInSec() * ((long) 1000));
                                scopes = t.getScopes();
                                if (scopes.isEmpty()) {
                                    scopes = s2.getScopes();
                                }
                                List<String> list = scopes;
                                apiBase = t.getApiBase();
                                if (apiBase == null) {
                                    apiBase2 = s2.getApiBase();
                                } else {
                                    apiBase2 = apiBase;
                                }
                                AccountSession next = AccountSession.copy$default(s2, null, null, null, accessToken2, str, jLongValue, list, apiBase2, null, null, null, 1799, null);
                                accountTokens2.save.invoke(s2, next);
                                accessToken = next.getAccessToken();
                                owner$iv = owner$iv3;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                return accessToken;
                            } catch (Throwable th) {
                                th = th;
                                owner$iv2 = owner$iv3;
                                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv3;
                                $this$withLock_u24default$iv2.unlock(owner$iv2);
                                throw th;
                            }
                        }
                    }
                    throw new ModelError.SignInExpired(accountTokens.account);
                } catch (Throwable th2) {
                    th = th2;
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            case 1:
                fresh = c12382.Z$0;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c12382.L$1;
                accountTokens = (AccountTokens) c12382.L$0;
                ResultKt.throwOnFailure($result);
                s = accountTokens.load.invoke();
                if (s != null) {
                    if (s.getSignedIn()) {
                        s = null;
                    }
                    if (s != null) {
                        if (!fresh) {
                            if (s.getAccessToken().length() > 0) {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                            break;
                        }
                        Function2<AccountSession, Continuation<? super OauthTokenResult>, Object> function3 = accountTokens.refresh;
                        c12382.L$0 = accountTokens;
                        c12382.L$1 = $this$withLock_u24default$iv;
                        c12382.L$2 = s;
                        c12382.label = 2;
                        objInvoke = function3.invoke(s, c12382);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv3 = owner$iv;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        accountTokens2 = accountTokens;
                        s2 = s;
                        r = (OauthTokenResult) objInvoke;
                        if (!(r instanceof OauthTokenResult.Ok)) {
                            accountTokens3 = accountTokens2;
                            if (!(r instanceof OauthTokenResult.Rejected)) {
                                if (r instanceof OauthTokenResult.Failed) {
                                    throw ((OauthTokenResult.Failed) r).getError();
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            if (!((OauthTokenResult.Rejected) r).getTerminal()) {
                                throw new ModelError.Auth();
                            }
                            accountTokens3.save.invoke(s2, s2.signedOut());
                            throw new ModelError.SignInExpired(accountTokens3.account);
                        }
                        OauthTokens t2 = ((OauthTokenResult.Ok) r).getTokens();
                        String accessToken3 = t2.getAccessToken();
                        refreshToken = t2.getRefreshToken();
                        if (refreshToken == null) {
                            refreshToken = s2.getRefreshToken();
                        }
                        String str2 = refreshToken;
                        long jLongValue2 = accountTokens2.now.invoke().longValue() + (t2.getExpiresInSec() * ((long) 1000));
                        scopes = t2.getScopes();
                        if (scopes.isEmpty()) {
                            scopes = s2.getScopes();
                        }
                        List<String> list2 = scopes;
                        apiBase = t2.getApiBase();
                        if (apiBase == null) {
                            apiBase2 = s2.getApiBase();
                        } else {
                            apiBase2 = apiBase;
                        }
                        AccountSession next2 = AccountSession.copy$default(s2, null, null, null, accessToken3, str2, jLongValue2, list2, apiBase2, null, null, null, 1799, null);
                        accountTokens2.save.invoke(s2, next2);
                        accessToken = next2.getAccessToken();
                        owner$iv = owner$iv3;
                        $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                        $this$withLock_u24default$iv.unlock(owner$iv);
                        return accessToken;
                    }
                }
                throw new ModelError.SignInExpired(accountTokens.account);
            case 2:
                AccountSession s3 = (AccountSession) c12382.L$2;
                owner$iv2 = null;
                $this$withLock_u24default$iv2 = (Mutex) c12382.L$1;
                AccountTokens accountTokens4 = (AccountTokens) c12382.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    s2 = s3;
                    owner$iv3 = null;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv2;
                    accountTokens2 = accountTokens4;
                    r = (OauthTokenResult) objInvoke;
                    if (!(r instanceof OauthTokenResult.Ok)) {
                        accountTokens3 = accountTokens2;
                        if (!(r instanceof OauthTokenResult.Rejected)) {
                            if (r instanceof OauthTokenResult.Failed) {
                                throw ((OauthTokenResult.Failed) r).getError();
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!((OauthTokenResult.Rejected) r).getTerminal()) {
                            throw new ModelError.Auth();
                        }
                        accountTokens3.save.invoke(s2, s2.signedOut());
                        throw new ModelError.SignInExpired(accountTokens3.account);
                    }
                    OauthTokens t3 = ((OauthTokenResult.Ok) r).getTokens();
                    String accessToken4 = t3.getAccessToken();
                    refreshToken = t3.getRefreshToken();
                    if (refreshToken == null) {
                        refreshToken = s2.getRefreshToken();
                    }
                    String str3 = refreshToken;
                    long jLongValue3 = accountTokens2.now.invoke().longValue() + (t3.getExpiresInSec() * ((long) 1000));
                    scopes = t3.getScopes();
                    if (scopes.isEmpty()) {
                        scopes = s2.getScopes();
                    }
                    List<String> list3 = scopes;
                    apiBase = t3.getApiBase();
                    if (apiBase == null) {
                        apiBase2 = s2.getApiBase();
                    } else {
                        apiBase2 = apiBase;
                    }
                    AccountSession next3 = AccountSession.copy$default(s2, null, null, null, accessToken4, str3, jLongValue3, list3, apiBase2, null, null, null, 1799, null);
                    accountTokens2.save.invoke(s2, next3);
                    accessToken = next3.getAccessToken();
                    owner$iv = owner$iv3;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return accessToken;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv2.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
