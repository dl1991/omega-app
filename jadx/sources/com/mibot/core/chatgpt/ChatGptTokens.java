package com.mibot.core.chatgpt;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ChatGptSession.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0096@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/chatgpt/ChatGptTokens;", "Lcom/mibot/core/model/BearerToken;", "auth", "Lcom/mibot/core/chatgpt/ChatGptAuth;", "load", "Lkotlin/Function0;", "Lcom/mibot/core/chatgpt/ChatGptSession;", "save", "Lkotlin/Function1;", "", MainScreenWatch.KEY_NOW, "", "refreshAheadMs", "<init>", "(Lcom/mibot/core/chatgpt/ChatGptAuth;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;J)V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "refreshable", "", "getRefreshable", "()Z", "get", "", "fresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatGptTokens implements BearerToken {
    private final ChatGptAuth auth;
    private final Function0<ChatGptSession> load;
    private final Mutex lock;
    private final Function0<Long> now;
    private final long refreshAheadMs;
    private final Function1<ChatGptSession, Unit> save;

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptTokens$get$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatGptSession.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.chatgpt.ChatGptTokens", f = "ChatGptSession.kt", i = {0, 0, 0, 1, 1, 1}, l = {170, 68}, m = "get", n = {"this", "$this$withLock_u24default$iv", "fresh", "this", "$this$withLock_u24default$iv", "s"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2"})
    static final class C12171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C12171(Continuation<? super C12171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatGptTokens.this.get(false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChatGptTokens(ChatGptAuth auth, Function0<ChatGptSession> load, Function1<? super ChatGptSession, Unit> save, Function0<Long> now, long refreshAheadMs) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(load, "load");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(now, "now");
        this.auth = auth;
        this.load = load;
        this.save = save;
        this.now = now;
        this.refreshAheadMs = refreshAheadMs;
        this.lock = MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ChatGptTokens(ChatGptAuth chatGptAuth, Function0 function0, Function1 function1, Function0 function2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Function0 function3;
        long j2;
        if ((i & 8) == 0) {
            function3 = function2;
        } else {
            function3 = AnonymousClass1.INSTANCE;
        }
        if ((i & 16) == 0) {
            j2 = j;
        } else {
            j2 = 300000;
        }
        this(chatGptAuth, function0, function1, function3, j2);
    }

    /* JADX INFO: renamed from: com.mibot.core.chatgpt.ChatGptTokens$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatGptSession.kt */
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

    /* JADX WARN: Code duplicated, block: B:25:0x0094 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0043, B:23:0x008a, B:25:0x0094, B:32:0x00a3, B:37:0x00b4, B:39:0x00cc, B:40:0x00d2, B:44:0x00e1, B:83:0x01d0, B:84:0x01e0, B:85:0x01e1, B:86:0x01e8), top: B:89:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x009c  */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a3 A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0043, B:23:0x008a, B:25:0x0094, B:32:0x00a3, B:37:0x00b4, B:39:0x00cc, B:40:0x00d2, B:44:0x00e1, B:83:0x01d0, B:84:0x01e0, B:85:0x01e1, B:86:0x01e8), top: B:89:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0043, B:23:0x008a, B:25:0x0094, B:32:0x00a3, B:37:0x00b4, B:39:0x00cc, B:40:0x00d2, B:44:0x00e1, B:83:0x01d0, B:84:0x01e0, B:85:0x01e1, B:86:0x01e8), top: B:89:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0109 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x011c A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0127 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0150 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0175 A[Catch: all -> 0x01ca, TRY_LEAVE, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0188 A[Catch: all -> 0x01ca, TRY_ENTER, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0190 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0197 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a0 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01b2 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01bc A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01c4 A[Catch: all -> 0x01ca, TryCatch #1 {all -> 0x01ca, blocks: (B:48:0x0103, B:50:0x0109, B:52:0x011c, B:53:0x0120, B:55:0x0127, B:56:0x012b, B:58:0x0150, B:59:0x0156, B:61:0x0175, B:65:0x0188, B:66:0x018f, B:67:0x0190, B:69:0x0197, B:71:0x01a0, B:72:0x01b1, B:73:0x01b2, B:74:0x01b7, B:75:0x01b8, B:77:0x01bc, B:78:0x01c3, B:79:0x01c4, B:80:0x01c9), top: B:90:0x0103 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d0 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {all -> 0x0050, blocks: (B:13:0x0043, B:23:0x008a, B:25:0x0094, B:32:0x00a3, B:37:0x00b4, B:39:0x00cc, B:40:0x00d2, B:44:0x00e1, B:83:0x01d0, B:84:0x01e0, B:85:0x01e1, B:86:0x01e8), top: B:89:0x0029 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00a0, please report this as an issue */
    @Override // com.mibot.core.model.BearerToken
    public Object get(boolean z, Continuation<? super String> continuation) throws Throwable {
        C12171 c12171;
        boolean fresh;
        ChatGptTokens chatGptTokens;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        ChatGptSession s;
        Object objRefresh;
        Object owner$iv2;
        Mutex $this$withLock_u24default$iv2;
        ChatGptTokens chatGptTokens2;
        int i;
        ChatGptSession s2;
        boolean z2;
        String accessToken;
        TokenResult r;
        ChatGptTokens chatGptTokens3;
        String refreshToken;
        String idToken;
        List<String> scopes;
        ChatGptSession next;
        if (continuation instanceof C12171) {
            c12171 = (C12171) continuation;
            if ((c12171.label & Integer.MIN_VALUE) != 0) {
                c12171.label -= Integer.MIN_VALUE;
            } else {
                c12171 = new C12171(continuation);
            }
        } else {
            c12171 = new C12171(continuation);
        }
        C12171 c12172 = c12171;
        Object $result = c12172.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c12172.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    fresh = z;
                    Mutex $this$withLock_u24default$iv3 = this.lock;
                    c12172.L$0 = this;
                    c12172.L$1 = $this$withLock_u24default$iv3;
                    c12172.Z$0 = fresh;
                    c12172.label = 1;
                    if ($this$withLock_u24default$iv3.lock(null, c12172) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    chatGptTokens = this;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                    owner$iv = null;
                    s = chatGptTokens.load.invoke();
                    if (s != null) {
                        if (s.getSignedIn()) {
                            s = null;
                        }
                        if (s != null) {
                            if (!fresh) {
                                if (s.getAccessToken().length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2 && chatGptTokens.now.invoke().longValue() < s.getExpiresAtMs() - chatGptTokens.refreshAheadMs) {
                                    accessToken = s.getAccessToken();
                                }
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                return accessToken;
                            }
                            if (!(s.getRefreshToken().length() == 0)) {
                                chatGptTokens.save.invoke(s.signedOut());
                                throw new ModelError.SignInExpired(null, 1, null);
                            }
                            ChatGptAuth chatGptAuth = chatGptTokens.auth;
                            String clientId = s.getClientId();
                            String refreshToken2 = s.getRefreshToken();
                            c12172.L$0 = chatGptTokens;
                            c12172.L$1 = $this$withLock_u24default$iv;
                            c12172.L$2 = s;
                            c12172.label = 2;
                            objRefresh = chatGptAuth.refresh(clientId, refreshToken2, c12172);
                            if (objRefresh == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            chatGptTokens2 = chatGptTokens;
                            i = 0;
                            s2 = s;
                            try {
                                r = (TokenResult) objRefresh;
                                if (!(r instanceof TokenResult.Ok)) {
                                    chatGptTokens3 = chatGptTokens2;
                                    if (!(r instanceof TokenResult.Rejected)) {
                                        if (r instanceof TokenResult.Failed) {
                                            throw ((TokenResult.Failed) r).getError();
                                        }
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (!((TokenResult.Rejected) r).getTerminal()) {
                                        throw new ModelError.Auth();
                                    }
                                    chatGptTokens3.save.invoke(s2.signedOut());
                                    throw new ModelError.SignInExpired(null, 1, null);
                                }
                                TokenSet t = ((TokenResult.Ok) r).getTokens();
                                String accessToken2 = t.getAccessToken();
                                refreshToken = t.getRefreshToken();
                                if (refreshToken == null) {
                                    refreshToken = s2.getRefreshToken();
                                }
                                String str = refreshToken;
                                idToken = t.getIdToken();
                                if (idToken == null) {
                                    idToken = s2.getIdToken();
                                }
                                String str2 = idToken;
                                long jLongValue = chatGptTokens2.now.invoke().longValue() + (t.getExpiresInSec() * ((long) 1000));
                                scopes = t.getScopes();
                                if (scopes.isEmpty()) {
                                    scopes = s2.getScopes();
                                }
                                next = ChatGptSession.copy$default(s2, null, null, null, accessToken2, str, str2, jLongValue, scopes, 7, null);
                                chatGptTokens2.save.invoke(next);
                                if (!next.getPlanUsage()) {
                                    throw new ModelError.ChatGptNotEligible(null, 1, null);
                                }
                                accessToken = next.getAccessToken();
                                owner$iv = owner$iv2;
                                $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                                $this$withLock_u24default$iv.unlock(owner$iv);
                                return accessToken;
                            } catch (Throwable th) {
                                th = th;
                                Object owner$iv3 = owner$iv2;
                                Mutex $this$withLock_u24default$iv4 = $this$withLock_u24default$iv2;
                                $this$withLock_u24default$iv4.unlock(owner$iv3);
                                throw th;
                            }
                        }
                    }
                    throw new ModelError.SignInExpired(null, 1, null);
                case 1:
                    fresh = c12172.Z$0;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) c12172.L$1;
                    chatGptTokens = (ChatGptTokens) c12172.L$0;
                    ResultKt.throwOnFailure($result);
                    s = chatGptTokens.load.invoke();
                    if (s != null) {
                        if (s.getSignedIn()) {
                            s = null;
                        }
                        if (s != null) {
                            if (!fresh) {
                                if (s.getAccessToken().length() > 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                }
                                break;
                            }
                            if (!(s.getRefreshToken().length() == 0)) {
                                chatGptTokens.save.invoke(s.signedOut());
                                throw new ModelError.SignInExpired(null, 1, null);
                            }
                            ChatGptAuth chatGptAuth2 = chatGptTokens.auth;
                            String clientId2 = s.getClientId();
                            String refreshToken3 = s.getRefreshToken();
                            c12172.L$0 = chatGptTokens;
                            c12172.L$1 = $this$withLock_u24default$iv;
                            c12172.L$2 = s;
                            c12172.label = 2;
                            objRefresh = chatGptAuth2.refresh(clientId2, refreshToken3, c12172);
                            if (objRefresh == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            owner$iv2 = owner$iv;
                            $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                            chatGptTokens2 = chatGptTokens;
                            i = 0;
                            s2 = s;
                            r = (TokenResult) objRefresh;
                            if (!(r instanceof TokenResult.Ok)) {
                                chatGptTokens3 = chatGptTokens2;
                                if (!(r instanceof TokenResult.Rejected)) {
                                    if (r instanceof TokenResult.Failed) {
                                        throw ((TokenResult.Failed) r).getError();
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (!((TokenResult.Rejected) r).getTerminal()) {
                                    throw new ModelError.Auth();
                                }
                                chatGptTokens3.save.invoke(s2.signedOut());
                                throw new ModelError.SignInExpired(null, 1, null);
                            }
                            TokenSet t2 = ((TokenResult.Ok) r).getTokens();
                            String accessToken3 = t2.getAccessToken();
                            refreshToken = t2.getRefreshToken();
                            if (refreshToken == null) {
                                refreshToken = s2.getRefreshToken();
                            }
                            String str3 = refreshToken;
                            idToken = t2.getIdToken();
                            if (idToken == null) {
                                idToken = s2.getIdToken();
                            }
                            String str4 = idToken;
                            long jLongValue2 = chatGptTokens2.now.invoke().longValue() + (t2.getExpiresInSec() * ((long) 1000));
                            scopes = t2.getScopes();
                            if (scopes.isEmpty()) {
                                scopes = s2.getScopes();
                            }
                            next = ChatGptSession.copy$default(s2, null, null, null, accessToken3, str3, str4, jLongValue2, scopes, 7, null);
                            chatGptTokens2.save.invoke(next);
                            if (!next.getPlanUsage()) {
                                throw new ModelError.ChatGptNotEligible(null, 1, null);
                            }
                            accessToken = next.getAccessToken();
                            owner$iv = owner$iv2;
                            $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                            $this$withLock_u24default$iv.unlock(owner$iv);
                            return accessToken;
                        }
                    }
                    throw new ModelError.SignInExpired(null, 1, null);
                case 2:
                    i = 0;
                    ChatGptSession s3 = (ChatGptSession) c12172.L$2;
                    Mutex $this$withLock_u24default$iv5 = (Mutex) c12172.L$1;
                    ChatGptTokens chatGptTokens4 = (ChatGptTokens) c12172.L$0;
                    ResultKt.throwOnFailure($result);
                    objRefresh = $result;
                    s2 = s3;
                    owner$iv2 = null;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv5;
                    chatGptTokens2 = chatGptTokens4;
                    r = (TokenResult) objRefresh;
                    if (!(r instanceof TokenResult.Ok)) {
                        chatGptTokens3 = chatGptTokens2;
                        if (!(r instanceof TokenResult.Rejected)) {
                            if (r instanceof TokenResult.Failed) {
                                throw ((TokenResult.Failed) r).getError();
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!((TokenResult.Rejected) r).getTerminal()) {
                            throw new ModelError.Auth();
                        }
                        chatGptTokens3.save.invoke(s2.signedOut());
                        throw new ModelError.SignInExpired(null, 1, null);
                    }
                    TokenSet t3 = ((TokenResult.Ok) r).getTokens();
                    String accessToken4 = t3.getAccessToken();
                    refreshToken = t3.getRefreshToken();
                    if (refreshToken == null) {
                        refreshToken = s2.getRefreshToken();
                    }
                    String str5 = refreshToken;
                    idToken = t3.getIdToken();
                    if (idToken == null) {
                        idToken = s2.getIdToken();
                    }
                    String str6 = idToken;
                    long jLongValue3 = chatGptTokens2.now.invoke().longValue() + (t3.getExpiresInSec() * ((long) 1000));
                    scopes = t3.getScopes();
                    if (scopes.isEmpty()) {
                        scopes = s2.getScopes();
                    }
                    next = ChatGptSession.copy$default(s2, null, null, null, accessToken4, str5, str6, jLongValue3, scopes, 7, null);
                    chatGptTokens2.save.invoke(next);
                    if (!next.getPlanUsage()) {
                        throw new ModelError.ChatGptNotEligible(null, 1, null);
                    }
                    accessToken = next.getAccessToken();
                    owner$iv = owner$iv2;
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv.unlock(owner$iv);
                    return accessToken;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
