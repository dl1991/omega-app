package com.mibot.cap.web;

import android.webkit.ValueCallback;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.mibot.core.cap.web.PageDigest;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: PageScript.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 S2\u00020\u0001:\u0002RSB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0018\u001a\u00020\u0019H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001c\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u001fJ\u0017\u0010 \u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010\u001aJ\u000e\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010\u001aJ.\u0010&\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010'2\u0006\u0010)\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J \u0010+\u001a\u00020,2\u0006\u0010)\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J\u001e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020%H\u0086@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u0004\u0018\u00010\t2\u0006\u0010/\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u001fJ\u0010\u00103\u001a\u0004\u0018\u00010(H\u0086@¢\u0006\u0002\u0010\u001aJ \u00104\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J\"\u00105\u001a\u0002062\b\u0010)\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J(\u00107\u001a\u00020\t2\u0006\u00108\u001a\u00020(2\u0006\u00109\u001a\u00020(2\b\b\u0002\u0010:\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010;J\u0010\u0010<\u001a\u0004\u0018\u00010=H\u0086@¢\u0006\u0002\u0010\u001aJ\u001c\u0010>\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010'H\u0086@¢\u0006\u0002\u0010\u001aJ\u0010\u0010?\u001a\u0004\u0018\u00010\tH\u0086@¢\u0006\u0002\u0010\u001aJ\u0016\u0010@\u001a\u00020\u00192\u0006\u0010A\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u001fJ0\u0010B\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010'2\b\u0010)\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001e\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010*J \u0010C\u001a\u0004\u0018\u00010D2\u0006\u0010A\u001a\u00020\t2\u0006\u0010E\u001a\u00020%H\u0082@¢\u0006\u0002\u00101J\u0018\u0010F\u001a\u0004\u0018\u00010D2\u0006\u0010G\u001a\u00020\tH\u0082@¢\u0006\u0002\u0010\u001fJ\"\u0010H\u001a\u0004\u0018\u00010\t2\u0006\u0010I\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020%H\u0082@¢\u0006\u0002\u00101J \u0010J\u001a\u0010\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(\u0018\u00010'2\b\u0010K\u001a\u0004\u0018\u00010DH\u0002J\b\u0010L\u001a\u00020\tH\u0002J\u0018\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020\t2\u0006\u0010O\u001a\u00020\tH\u0002J\u0010\u0010P\u001a\u00020\t2\u0006\u0010Q\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0012\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u000e\u0010\u0014\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006T"}, d2 = {"Lcom/mibot/cap/web/PageScript;", "", "tab", "Lcom/mibot/cap/web/WebTab;", "useDocumentStart", "", "<init>", "(Lcom/mibot/cap/web/WebTab;Z)V", "value", "", "bridgeName", "getBridgeName$app_githubDebug", "()Ljava/lang/String;", "secret", "source", "getSource", "source$delegate", "Lkotlin/Lazy;", "bootstrap", "getBootstrap", "documentStartRegistered", "documentStart", "getDocumentStart", "()Z", "install", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "present", "inject", "tree", "key", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refNodesExpression", "refNodesExpression$app_githubDebug", "facts", "Lcom/mibot/cap/web/PageFacts;", "mutationCount", "", "centerOf", "Lkotlin/Pair;", "", "ref", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hitTest", "Lcom/mibot/cap/web/HitResult;", "readBlob", "Lcom/mibot/cap/web/PageScript$Blob;", "url", "maxBytes", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadName", "navStatus", "isActive", "fieldValue", "Lcom/mibot/cap/web/FieldValue;", "readPage", "maxChars", "offset", "scroll", "(IIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "digest", "Lkotlinx/serialization/json/JsonObject;", "contentSample", "startLazy", "endLazy", "token", "scrollState", "poll", "Lkotlinx/serialization/json/JsonElement;", "timeoutMs", "call", "expr", "raw", "js", "pair", "e", "nextToken", "error", "code", "message", "quote", "s", "Blob", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageScript {
    private static final String ASSET = "web/page.js";
    private static final long BLOB_TIMEOUT_MS = 30000;
    private static final long CALL_TIMEOUT_MS = 5000;
    public static final String DEFAULT_KEY = "default";
    private static final String EMPTY_TREE = "{\"els\":[],\"vw\":0,\"vh\":0,\"dpr\":1,\"trunc\":false,\"mut\":0}";
    private static final long LAZY_TIMEOUT_MS = 5000;
    private static final int MAX_NAMED_URL_CHARS = 100000;
    private static final int MAX_READ_CHARS = 30000;
    private static final long POLL_MS = 100;
    private static final long READ_TIMEOUT_MS = 15000;
    private volatile String bridgeName;
    private boolean documentStart;
    private boolean documentStartRegistered;
    private volatile String secret;

    /* JADX INFO: renamed from: source$delegate, reason: from kotlin metadata */
    private final Lazy source;
    private final WebTab tab;
    private final boolean useDocumentStart;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$call$1, reason: invalid class name */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 0, 1, 1}, l = {251, 255}, m = "call", n = {"this", "expr", "attempt", "this", "expr"}, s = {"L$0", "L$1", "I$2", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.call(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$centerOf$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {118}, m = "centerOf", n = {}, s = {})
    static final class C00431 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00431(Continuation<? super C00431> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.centerOf(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$contentSample$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {215}, m = "contentSample", n = {}, s = {})
    static final class C00441 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00441(Continuation<? super C00441> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.contentSample((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$digest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 1, 1, 2}, l = {208, 209, 210}, m = "digest", n = {"this", "token", "this", "token", "r"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class C00451 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00451(Continuation<? super C00451> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.digest((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$downloadName$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {170}, m = "downloadName", n = {}, s = {})
    static final class C00461 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00461(Continuation<? super C00461> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.downloadName(null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$facts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {110}, m = "facts", n = {}, s = {})
    static final class C00471 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00471(Continuation<? super C00471> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.facts((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$fieldValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {181}, m = "fieldValue", n = {}, s = {})
    static final class C00481 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00481(Continuation<? super C00481> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.fieldValue(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$hitTest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {121}, m = "hitTest", n = {}, s = {})
    static final class C00491 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00491(Continuation<? super C00491> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.hitTest(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$install$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {0, 1}, l = {70, 79, 79}, m = "install", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C00501 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00501(Continuation<? super C00501> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.install((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$isActive$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {178}, m = "isActive", n = {}, s = {})
    static final class C00511 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00511(Continuation<? super C00511> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.isActive(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$mutationCount$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {115}, m = "mutationCount", n = {}, s = {})
    static final class C00521 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00521(Continuation<? super C00521> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.mutationCount((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$navStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {174}, m = "navStatus", n = {}, s = {})
    static final class C00531 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00531(Continuation<? super C00531> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.navStatus((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$poll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 0, 1, 1, 1}, l = {238, 241}, m = "poll", n = {"this", "token", "end", "this", "token", "end"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0"})
    static final class C00541 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00541(Continuation<? super C00541> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.poll(null, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$present$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {83}, m = "present", n = {}, s = {})
    static final class C00551 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00551(Continuation<? super C00551> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.present((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$readBlob$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 0, 2, 2, 2, 7, 7, 7, 7}, l = {144, 160, 145, 160, 160, 160, 160, 151, 160, 160, 160, 160}, m = "readBlob", n = {"this", "token", "maxBytes", "this", "token", "maxBytes", "this", "token", "meta", "chunks"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3"})
    static final class C00571 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00571(Continuation<? super C00571> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.readBlob(null, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$readPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 1, 1, 2}, l = {196, 197, 199}, m = "readPage", n = {"this", "token", "this", "token", "this"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class C00581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00581(Continuation<? super C00581> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.readPage(0, 0, false, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$scrollState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {233}, m = "scrollState", n = {}, s = {})
    static final class C00591 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00591(Continuation<? super C00591> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.scrollState(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$startLazy$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {0, 0, 1}, l = {222, 223}, m = "startLazy", n = {"this", "token", "token"}, s = {"L$0", "L$1", "L$0"})
    static final class C00601 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00601(Continuation<? super C00601> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.startLazy((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$tree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript", f = "PageScript.kt", i = {}, l = {99}, m = "tree", n = {}, s = {})
    static final class C00611 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C00611(Continuation<? super C00611> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PageScript.this.tree(null, (Continuation) this);
        }
    }

    public PageScript(WebTab tab, boolean useDocumentStart) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.tab = tab;
        this.useDocumentStart = useDocumentStart;
        this.bridgeName = INSTANCE.newBridgeName();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.secret = string;
        this.source = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.web.PageScript$$ExternalSyntheticLambda0
            public final Object invoke() {
                return PageScript.source_delegate$lambda$1(this.f$0);
            }
        });
    }

    public /* synthetic */ PageScript(WebTab webTab, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(webTab, (i & 2) != 0 ? true : z);
    }

    /* JADX INFO: renamed from: getBridgeName$app_githubDebug, reason: from getter */
    public final String getBridgeName() {
        return this.bridgeName;
    }

    private final String getSource() {
        return (String) this.source.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String source_delegate$lambda$1(PageScript this$0) throws IOException {
        InputStream inputStreamOpen = this$0.tab.getView().getContext().getAssets().open(ASSET);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            BufferedReader it = bufferedReader;
            String text = TextStreamsKt.readText(it);
            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
            return text;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getBootstrap() {
        return "(\n" + getSource() + "\n)(" + quote(this.bridgeName) + "," + quote(this.secret) + ")";
    }

    public final boolean getDocumentStart() {
        return this.documentStart;
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$install$2, reason: invalid class name */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript$install$2", f = "PageScript.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PageScript.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    if (!PageScript.this.documentStartRegistered) {
                        PageScript.this.documentStartRegistered = true;
                        if (PageScript.this.useDocumentStart && WebViewFeature.isFeatureSupported("DOCUMENT_START_SCRIPT")) {
                            WebViewCompat.addDocumentStartJavaScript(PageScript.this.tab.getView(), PageScript.this.getBootstrap(), SetsKt.setOf("*"));
                            PageScript.this.documentStart = true;
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object install(Continuation<? super Unit> continuation) {
        C00501 c00501;
        PageScript pageScript;
        Object objPresent;
        if (continuation instanceof C00501) {
            c00501 = (C00501) continuation;
            if ((c00501.label & Integer.MIN_VALUE) != 0) {
                c00501.label -= Integer.MIN_VALUE;
            } else {
                c00501 = new C00501(continuation);
            }
        } else {
            c00501 = new C00501(continuation);
        }
        Object $result = c00501.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00501.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                pageScript = this;
                CoroutineContext main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = pageScript.new AnonymousClass2(null);
                c00501.L$0 = pageScript;
                c00501.label = 1;
                if (BuildersKt.withContext(main, anonymousClass2, c00501) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c00501.L$0 = pageScript;
                c00501.label = 2;
                objPresent = pageScript.present(c00501);
                if (objPresent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) objPresent).booleanValue()) {
                    c00501.L$0 = null;
                    c00501.label = 3;
                    if (pageScript.inject(c00501) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                pageScript = (PageScript) c00501.L$0;
                ResultKt.throwOnFailure($result);
                c00501.L$0 = pageScript;
                c00501.label = 2;
                objPresent = pageScript.present(c00501);
                if (objPresent == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (!((Boolean) objPresent).booleanValue()) {
                    c00501.L$0 = null;
                    c00501.label = 3;
                    if (pageScript.inject(c00501) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 2:
                pageScript = (PageScript) c00501.L$0;
                ResultKt.throwOnFailure($result);
                objPresent = $result;
                if (!((Boolean) objPresent).booleanValue()) {
                    c00501.L$0 = null;
                    c00501.label = 3;
                    if (pageScript.inject(c00501) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object present(Continuation<? super Boolean> continuation) {
        C00551 c00551;
        Object objRaw$default;
        if (continuation instanceof C00551) {
            c00551 = (C00551) continuation;
            if ((c00551.label & Integer.MIN_VALUE) != 0) {
                c00551.label -= Integer.MIN_VALUE;
            } else {
                c00551 = new C00551(continuation);
            }
        } else {
            c00551 = new C00551(continuation);
        }
        Object $result = c00551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00551.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = "(function(){var g=window[" + quote(this.bridgeName) + "];return typeof g==='function'&&!!g(" + quote(this.secret) + ");})()";
                c00551.label = 1;
                objRaw$default = raw$default(this, str, 0L, c00551, 2, null);
                if (objRaw$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objRaw$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(Intrinsics.areEqual(objRaw$default, "true"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object inject(Continuation<? super Unit> continuation) {
        if (!this.documentStart) {
            this.bridgeName = INSTANCE.newBridgeName();
            this.secret = UUID.randomUUID().toString();
        }
        Object objRaw$default = raw$default(this, getBootstrap(), 0L, continuation, 2, null);
        return objRaw$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRaw$default : Unit.INSTANCE;
    }

    public static /* synthetic */ Object tree$default(PageScript pageScript, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = DEFAULT_KEY;
        }
        return pageScript.tree(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object tree(String key, Continuation<? super String> continuation) {
        C00611 c00611;
        String p0;
        Object objCall;
        String string;
        if (continuation instanceof C00611) {
            c00611 = (C00611) continuation;
            if ((c00611.label & Integer.MIN_VALUE) != 0) {
                c00611.label -= Integer.MIN_VALUE;
            } else {
                c00611 = new C00611(continuation);
            }
        } else {
            c00611 = new C00611(continuation);
        }
        Object $result = c00611.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00611.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (key == null || (p0 = quote(key)) == null) {
                    p0 = "null";
                }
                c00611.label = 1;
                objCall = call("tree(" + p0 + ")", c00611);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonElement it = (JsonElement) objCall;
        if (it != null) {
            if (!(it instanceof JsonObject)) {
                it = null;
            }
            if (it != null && (string = it.toString()) != null) {
                return string;
            }
        }
        return EMPTY_TREE;
    }

    public final String refNodesExpression$app_githubDebug(String key) {
        String p0;
        String strQuote = quote(this.bridgeName);
        String strQuote2 = quote(this.secret);
        if (key == null || (p0 = quote(key)) == null) {
            p0 = "null";
        }
        return "(function(){var g=window[" + strQuote + "];var m=typeof g==='function'&&g(" + strQuote2 + ");return m?m.refNodes(" + p0 + "):null;})()";
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object facts(Continuation<? super PageFacts> continuation) {
        C00471 c00471;
        Object objCall;
        JsonPrimitive jsonPrimitive;
        String content;
        if (continuation instanceof C00471) {
            c00471 = (C00471) continuation;
            if ((c00471.label & Integer.MIN_VALUE) != 0) {
                c00471.label -= Integer.MIN_VALUE;
            } else {
                c00471 = new C00471(continuation);
            }
        } else {
            c00471 = new C00471(continuation);
        }
        Object $result = c00471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00471.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00471.label = 1;
                objCall = call("facts()", c00471);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonObject r = objCall instanceof JsonObject ? (JsonObject) objCall : null;
        if (r == null) {
            return new PageFacts(false, CollectionsKt.emptyList());
        }
        Object obj = r.get("frames");
        Iterable iterableEmptyList = (List) (obj instanceof JsonArray ? (JsonArray) obj : null);
        if (iterableEmptyList == null) {
            iterableEmptyList = CollectionsKt.emptyList();
        }
        Iterable<Object> $this$forEach$iv$iv$iv = iterableEmptyList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
            JsonPrimitive jsonPrimitive2 = element$iv$iv instanceof JsonPrimitive ? (JsonPrimitive) element$iv$iv : null;
            if (jsonPrimitive2 != null) {
                JsonPrimitive p = jsonPrimitive2;
                if (!p.isString()) {
                    jsonPrimitive2 = null;
                }
                if (jsonPrimitive2 != null) {
                    content = jsonPrimitive2.getContent();
                } else {
                    content = null;
                }
            } else {
                content = null;
            }
            if (content != null) {
                destination$iv$iv.add(content);
            }
        }
        List frames = (List) destination$iv$iv;
        JsonElement jsonElement = (JsonElement) r.get("password");
        return new PageFacts((jsonElement == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? false : Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(true)), frames);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object mutationCount(Continuation<? super Long> continuation) {
        C00521 c00521;
        Object objCall;
        if (continuation instanceof C00521) {
            c00521 = (C00521) continuation;
            if ((c00521.label & Integer.MIN_VALUE) != 0) {
                c00521.label -= Integer.MIN_VALUE;
            } else {
                c00521 = new C00521(continuation);
            }
        } else {
            c00521 = new C00521(continuation);
        }
        Object $result = c00521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00521.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00521.label = 1;
                objCall = call("mutationCount()", c00521);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonPrimitive jsonPrimitive = objCall instanceof JsonPrimitive ? (JsonPrimitive) objCall : null;
        return Boxing.boxLong(jsonPrimitive != null ? JsonElementKt.getLong(jsonPrimitive) : 0L);
    }

    public static /* synthetic */ Object centerOf$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = DEFAULT_KEY;
        }
        return pageScript.centerOf(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object centerOf(String ref, String key, Continuation<? super Pair<Integer, Integer>> continuation) {
        C00431 c00431;
        Object obj;
        PageScript pageScript;
        if (continuation instanceof C00431) {
            c00431 = (C00431) continuation;
            if ((c00431.label & Integer.MIN_VALUE) != 0) {
                c00431.label -= Integer.MIN_VALUE;
            } else {
                c00431 = new C00431(continuation);
            }
        } else {
            c00431 = new C00431(continuation);
        }
        Object $result = c00431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00431.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = "centerOf(" + quote(ref) + "," + quote(key) + ")";
                c00431.L$0 = this;
                c00431.label = 1;
                Object objCall = call(str, c00431);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objCall;
                pageScript = this;
                break;
            case 1:
                pageScript = (PageScript) c00431.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return pageScript.pair((JsonElement) obj);
    }

    public static /* synthetic */ Object hitTest$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = DEFAULT_KEY;
        }
        return pageScript.hitTest(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object hitTest(String ref, String key, Continuation<? super HitResult> continuation) {
        C00491 c00491;
        Object objCall;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        if (continuation instanceof C00491) {
            c00491 = (C00491) continuation;
            if ((c00491.label & Integer.MIN_VALUE) != 0) {
                c00491.label -= Integer.MIN_VALUE;
            } else {
                c00491 = new C00491(continuation);
            }
        } else {
            c00491 = new C00491(continuation);
        }
        Object $result = c00491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00491.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = "hitTest(" + quote(ref) + "," + quote(key) + ")";
                c00491.label = 1;
                objCall = call(str, c00491);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String content = null;
        JsonObject r = objCall instanceof JsonObject ? (JsonObject) objCall : null;
        if (r == null) {
            return HitResult.Gone.INSTANCE;
        }
        JsonElement jsonElement = (JsonElement) r.get("k");
        String content2 = (jsonElement == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : jsonPrimitive2.getContent();
        if (content2 != null) {
            switch (content2.hashCode()) {
                case -1962582373:
                    if (content2.equals(WebScreen.OFFSCREEN)) {
                        return HitResult.Offscreen.INSTANCE;
                    }
                    break;
                case 103315:
                    if (content2.equals("hit")) {
                        Object obj = r.get("x");
                        Intrinsics.checkNotNull(obj);
                        int i = JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) obj));
                        Object obj2 = r.get("y");
                        Intrinsics.checkNotNull(obj2);
                        return new HitResult.Hit(i, JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) obj2)));
                    }
                    break;
                case 346845663:
                    if (content2.equals(WebScreen.OBSCURED)) {
                        JsonElement jsonElement2 = (JsonElement) r.get("by");
                        if (jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null) {
                            content = jsonPrimitive.getContent();
                        }
                        if (content == null) {
                            content = "";
                        }
                        return new HitResult.Obscured(content);
                    }
                    break;
            }
        }
        return HitResult.Gone.INSTANCE;
    }

    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/web/PageScript$Blob;", "", "Ok", "Failed", "Lcom/mibot/cap/web/PageScript$Blob$Failed;", "Lcom/mibot/cap/web/PageScript$Blob$Ok;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Blob {

        /* JADX INFO: compiled from: PageScript.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/PageScript$Blob$Ok;", "Lcom/mibot/cap/web/PageScript$Blob;", "mime", "", "bytes", "", "<init>", "(Ljava/lang/String;[B)V", "getMime", "()Ljava/lang/String;", "getBytes", "()[B", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Ok implements Blob {
            public static final int $stable = 8;
            private final byte[] bytes;
            private final String mime;

            public Ok(String mime, byte[] bytes) {
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                this.mime = mime;
                this.bytes = bytes;
            }

            public final byte[] getBytes() {
                return this.bytes;
            }

            public final String getMime() {
                return this.mime;
            }
        }

        /* JADX INFO: compiled from: PageScript.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/web/PageScript$Blob$Failed;", "Lcom/mibot/cap/web/PageScript$Blob;", "error", "", "<init>", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Failed implements Blob {
            public static final int $stable = 0;
            private final String error;

            public Failed(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public final String getError() {
                return this.error;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02bb A[Catch: all -> 0x034e, TryCatch #5 {all -> 0x034e, blocks: (B:105:0x02b7, B:107:0x02bb, B:110:0x02c1, B:113:0x02c8, B:118:0x02d6, B:120:0x02dc, B:128:0x031a), top: B:190:0x02b7 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02be  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c1 A[Catch: all -> 0x034e, TryCatch #5 {all -> 0x034e, blocks: (B:105:0x02b7, B:107:0x02bb, B:110:0x02c1, B:113:0x02c8, B:118:0x02d6, B:120:0x02dc, B:128:0x031a), top: B:190:0x02b7 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d6 A[Catch: all -> 0x034e, TryCatch #5 {all -> 0x034e, blocks: (B:105:0x02b7, B:107:0x02bb, B:110:0x02c1, B:113:0x02c8, B:118:0x02d6, B:120:0x02dc, B:128:0x031a), top: B:190:0x02b7 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02dc A[Catch: all -> 0x034e, TRY_LEAVE, TryCatch #5 {all -> 0x034e, blocks: (B:105:0x02b7, B:107:0x02bb, B:110:0x02c1, B:113:0x02c8, B:118:0x02d6, B:120:0x02dc, B:128:0x031a), top: B:190:0x02b7 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x030e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x030f  */
    /* JADX WARN: Code duplicated, block: B:126:0x0312  */
    /* JADX WARN: Code duplicated, block: B:127:0x0317  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:99:0x0276 A[Catch: all -> 0x03e1, TRY_LEAVE, TryCatch #0 {all -> 0x03e1, blocks: (B:97:0x0270, B:99:0x0276), top: B:181:0x0270 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x00d0: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY] A[D('token' java.lang.String)]), block:B:33:0x00d0 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0414: MOVE (r14 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY] A[D('token' java.lang.String)]), block:B:174:0x0414 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x00d1: MOVE (r15 I:??[OBJECT, ARRAY] A[D('token' java.lang.String)]) = (r16 I:??[OBJECT, ARRAY] A[D('this' com.mibot.cap.web.PageScript)]), block:B:33:0x00d0 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x02b2 -> B:190:0x02b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object readBlob(java.lang.String r25, long r26, kotlin.coroutines.Continuation<? super com.mibot.cap.web.PageScript.Blob> r28) {
        /*
            Method dump skipped, instruction units count: 1130
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.PageScript.readBlob(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object downloadName(String url, Continuation<? super String> continuation) {
        C00461 c00461;
        Object objCall;
        if (continuation instanceof C00461) {
            c00461 = (C00461) continuation;
            if ((c00461.label & Integer.MIN_VALUE) != 0) {
                c00461.label -= Integer.MIN_VALUE;
            } else {
                c00461 = new C00461(continuation);
            }
        } else {
            c00461 = new C00461(continuation);
        }
        Object $result = c00461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00461.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (url.length() > MAX_NAMED_URL_CHARS) {
                    return null;
                }
                String str = "downloadName(" + quote(url) + ")";
                c00461.label = 1;
                objCall = call(str, c00461);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonPrimitive jsonPrimitive = objCall instanceof JsonPrimitive ? (JsonPrimitive) objCall : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.isString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return jsonPrimitive.getContent();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object navStatus(Continuation<? super Integer> continuation) {
        C00531 c00531;
        Object objCall;
        if (continuation instanceof C00531) {
            c00531 = (C00531) continuation;
            if ((c00531.label & Integer.MIN_VALUE) != 0) {
                c00531.label -= Integer.MIN_VALUE;
            } else {
                c00531 = new C00531(continuation);
            }
        } else {
            c00531 = new C00531(continuation);
        }
        Object $result = c00531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00531.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                c00531.label = 1;
                objCall = call("navStatus()", c00531);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonPrimitive jsonPrimitive = objCall instanceof JsonPrimitive ? (JsonPrimitive) objCall : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getIntOrNull(jsonPrimitive);
        }
        return null;
    }

    public static /* synthetic */ Object isActive$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = DEFAULT_KEY;
        }
        return pageScript.isActive(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object isActive(String ref, String key, Continuation<? super Boolean> continuation) {
        C00511 c00511;
        Object objCall;
        if (continuation instanceof C00511) {
            c00511 = (C00511) continuation;
            if ((c00511.label & Integer.MIN_VALUE) != 0) {
                c00511.label -= Integer.MIN_VALUE;
            } else {
                c00511 = new C00511(continuation);
            }
        } else {
            c00511 = new C00511(continuation);
        }
        Object $result = c00511.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00511.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str = "isActive(" + quote(ref) + "," + quote(key) + ")";
                c00511.label = 1;
                objCall = call(str, c00511);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonPrimitive jsonPrimitive = objCall instanceof JsonPrimitive ? (JsonPrimitive) objCall : null;
        return Boxing.boxBoolean(jsonPrimitive != null ? Intrinsics.areEqual(JsonElementKt.getBooleanOrNull(jsonPrimitive), Boxing.boxBoolean(true)) : false);
    }

    public static /* synthetic */ Object fieldValue$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = DEFAULT_KEY;
        }
        return pageScript.fieldValue(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fieldValue(String ref, String key, Continuation<? super FieldValue> continuation) {
        C00481 c00481;
        String p0;
        Object objCall;
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2;
        if (continuation instanceof C00481) {
            c00481 = (C00481) continuation;
            if ((c00481.label & Integer.MIN_VALUE) != 0) {
                c00481.label -= Integer.MIN_VALUE;
            } else {
                c00481 = new C00481(continuation);
            }
        } else {
            c00481 = new C00481(continuation);
        }
        Object $result = c00481.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00481.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (ref == null || (p0 = quote(ref)) == null) {
                    p0 = "null";
                }
                String str = "fieldValue(" + p0 + "," + quote(key) + ")";
                c00481.label = 1;
                objCall = call(str, c00481);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String content = null;
        JsonObject r = objCall instanceof JsonObject ? (JsonObject) objCall : null;
        if (r == null) {
            return FieldValue.NotAField.INSTANCE;
        }
        JsonElement jsonElement = (JsonElement) r.get("k");
        String content2 = (jsonElement == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : jsonPrimitive2.getContent();
        if (Intrinsics.areEqual(content2, "password")) {
            Object obj = r.get("len");
            Intrinsics.checkNotNull(obj);
            return new FieldValue.Password(JsonElementKt.getInt(JsonElementKt.getJsonPrimitive((JsonElement) obj)));
        }
        if (!Intrinsics.areEqual(content2, "text")) {
            return FieldValue.NotAField.INSTANCE;
        }
        JsonElement jsonElement2 = (JsonElement) r.get("v");
        if (jsonElement2 != null && (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) != null) {
            content = jsonPrimitive.getContent();
        }
        if (content == null) {
            content = "";
        }
        return new FieldValue.Text(content);
    }

    public static /* synthetic */ Object readPage$default(PageScript pageScript, int i, int i2, boolean z, Continuation continuation, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = true;
        }
        return pageScript.readPage(i, i2, z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:36:0x0100  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object readPage(int maxChars, int offset, boolean scroll, Continuation<? super String> continuation) {
        C00581 c00581;
        String token;
        Object objCall;
        PageScript pageScript;
        Object objPoll;
        JsonElement r;
        String str;
        PageScript pageScript2;
        if (continuation instanceof C00581) {
            c00581 = (C00581) continuation;
            if ((c00581.label & Integer.MIN_VALUE) != 0) {
                c00581.label -= Integer.MIN_VALUE;
            } else {
                c00581 = new C00581(continuation);
            }
        } else {
            c00581 = new C00581(continuation);
        }
        Object $result = c00581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00581.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                token = nextToken();
                int maxChars2 = RangesKt.coerceIn(maxChars, 1, MAX_READ_CHARS);
                String str2 = "startRead(" + quote(token) + "," + maxChars2 + "," + RangesKt.coerceAtLeast(offset, 0) + "," + (scroll) + ")";
                c00581.L$0 = this;
                c00581.L$1 = token;
                c00581.label = 1;
                objCall = call(str2, c00581);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScript = this;
                if (objCall == null) {
                    return pageScript.error("read_failed", "page script unavailable");
                }
                c00581.L$0 = pageScript;
                c00581.L$1 = token;
                c00581.label = 2;
                objPoll = pageScript.poll(token, READ_TIMEOUT_MS, c00581);
                if (objPoll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r = (JsonElement) objPoll;
                if (r != null) {
                    return r.toString();
                }
                str = "discard(" + pageScript.quote(token) + ")";
                c00581.L$0 = pageScript;
                c00581.L$1 = null;
                c00581.label = 3;
                if (pageScript.call(str, c00581) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScript2 = pageScript;
                return pageScript2.error("read_failed", "page did not finish reading");
            case 1:
                String token2 = (String) c00581.L$1;
                pageScript = (PageScript) c00581.L$0;
                ResultKt.throwOnFailure($result);
                token = token2;
                objCall = $result;
                if (objCall == null) {
                    return pageScript.error("read_failed", "page script unavailable");
                }
                c00581.L$0 = pageScript;
                c00581.L$1 = token;
                c00581.label = 2;
                objPoll = pageScript.poll(token, READ_TIMEOUT_MS, c00581);
                if (objPoll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r = (JsonElement) objPoll;
                if (r != null) {
                    return r.toString();
                }
                str = "discard(" + pageScript.quote(token) + ")";
                c00581.L$0 = pageScript;
                c00581.L$1 = null;
                c00581.label = 3;
                if (pageScript.call(str, c00581) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScript2 = pageScript;
                return pageScript2.error("read_failed", "page did not finish reading");
            case 2:
                String token3 = (String) c00581.L$1;
                pageScript = (PageScript) c00581.L$0;
                ResultKt.throwOnFailure($result);
                token = token3;
                objPoll = $result;
                r = (JsonElement) objPoll;
                if (r != null) {
                    return r.toString();
                }
                str = "discard(" + pageScript.quote(token) + ")";
                c00581.L$0 = pageScript;
                c00581.L$1 = null;
                c00581.label = 3;
                if (pageScript.call(str, c00581) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScript2 = pageScript;
                return pageScript2.error("read_failed", "page did not finish reading");
            case 3:
                pageScript2 = (PageScript) c00581.L$0;
                ResultKt.throwOnFailure($result);
                return pageScript2.error("read_failed", "page did not finish reading");
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object digest(Continuation<? super JsonObject> continuation) {
        C00451 c00451;
        Object objCall;
        PageScript pageScript;
        String token;
        Object objPoll;
        JsonElement r;
        String str;
        JsonElement r2;
        JsonObject jsonObject;
        JsonObject it;
        if (continuation instanceof C00451) {
            c00451 = (C00451) continuation;
            if ((c00451.label & Integer.MIN_VALUE) != 0) {
                c00451.label -= Integer.MIN_VALUE;
            } else {
                c00451 = new C00451(continuation);
            }
        } else {
            c00451 = new C00451(continuation);
        }
        Object $result = c00451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00451.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String token2 = nextToken();
                String str2 = "startDigest(" + quote(token2) + "," + PageDigest.INSTANCE.getScriptOptions() + ")";
                c00451.L$0 = this;
                c00451.L$1 = token2;
                c00451.label = 1;
                objCall = call(str2, c00451);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pageScript = this;
                token = token2;
                if (objCall == null) {
                    return null;
                }
                c00451.L$0 = pageScript;
                c00451.L$1 = token;
                c00451.label = 2;
                objPoll = pageScript.poll(token, READ_TIMEOUT_MS, c00451);
                if (objPoll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r = (JsonElement) objPoll;
                if (r == null) {
                    str = "discard(" + pageScript.quote(token) + ")";
                    c00451.L$0 = r;
                    c00451.L$1 = null;
                    c00451.label = 3;
                    if (pageScript.call(str, c00451) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    r = r2;
                }
                if (r instanceof JsonObject) {
                    jsonObject = (JsonObject) r;
                } else {
                    jsonObject = null;
                }
                if (jsonObject != null) {
                    return null;
                }
                it = jsonObject;
                if (it.get("error") == null) {
                    return jsonObject;
                }
                return null;
            case 1:
                token = (String) c00451.L$1;
                pageScript = (PageScript) c00451.L$0;
                ResultKt.throwOnFailure($result);
                objCall = $result;
                if (objCall == null) {
                    return null;
                }
                c00451.L$0 = pageScript;
                c00451.L$1 = token;
                c00451.label = 2;
                objPoll = pageScript.poll(token, READ_TIMEOUT_MS, c00451);
                if (objPoll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                r = (JsonElement) objPoll;
                if (r == null) {
                    str = "discard(" + pageScript.quote(token) + ")";
                    c00451.L$0 = r;
                    c00451.L$1 = null;
                    c00451.label = 3;
                    if (pageScript.call(str, c00451) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    r = r2;
                }
                if (r instanceof JsonObject) {
                    jsonObject = (JsonObject) r;
                } else {
                    jsonObject = null;
                }
                if (jsonObject != null) {
                    return null;
                }
                it = jsonObject;
                if (it.get("error") == null) {
                    return jsonObject;
                }
                return null;
            case 2:
                token = (String) c00451.L$1;
                pageScript = (PageScript) c00451.L$0;
                ResultKt.throwOnFailure($result);
                objPoll = $result;
                r = (JsonElement) objPoll;
                if (r == null) {
                    str = "discard(" + pageScript.quote(token) + ")";
                    c00451.L$0 = r;
                    c00451.L$1 = null;
                    c00451.label = 3;
                    if (pageScript.call(str, c00451) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r;
                    r = r2;
                }
                if (r instanceof JsonObject) {
                    jsonObject = (JsonObject) r;
                } else {
                    jsonObject = null;
                }
                if (jsonObject != null) {
                    return null;
                }
                it = jsonObject;
                if (it.get("error") == null) {
                    return jsonObject;
                }
                return null;
            case 3:
                r2 = (JsonElement) c00451.L$0;
                ResultKt.throwOnFailure($result);
                r = r2;
                if (r instanceof JsonObject) {
                    jsonObject = (JsonObject) r;
                } else {
                    jsonObject = null;
                }
                if (jsonObject != null) {
                    return null;
                }
                it = jsonObject;
                if (it.get("error") == null) {
                    return jsonObject;
                }
                return null;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object contentSample(Continuation<? super Pair<Integer, Integer>> continuation) {
        C00441 c00441;
        Object obj;
        PageScript $this$contentSample_u24lambda_u2412;
        Object objCall;
        if (continuation instanceof C00441) {
            c00441 = (C00441) continuation;
            if ((c00441.label & Integer.MIN_VALUE) != 0) {
                c00441.label -= Integer.MIN_VALUE;
            } else {
                c00441 = new C00441(continuation);
            }
        } else {
            c00441 = new C00441(continuation);
        }
        Object $result = c00441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00441.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Result.Companion companion = Result.Companion;
                    $this$contentSample_u24lambda_u2412 = this;
                    c00441.L$0 = $this$contentSample_u24lambda_u2412;
                    c00441.label = 1;
                    objCall = $this$contentSample_u24lambda_u2412.call("contentSample()", c00441);
                    if (objCall == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    $this$contentSample_u24lambda_u2412 = (PageScript) c00441.L$0;
                    ResultKt.throwOnFailure($result);
                    objCall = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj = Result.constructor-impl($this$contentSample_u24lambda_u2412.pair((JsonElement) objCall));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object startLazy(Continuation<? super String> continuation) {
        C00601 c00601;
        PageScript pageScript;
        String token;
        Object objCall;
        if (continuation instanceof C00601) {
            c00601 = (C00601) continuation;
            if ((c00601.label & Integer.MIN_VALUE) != 0) {
                c00601.label -= Integer.MIN_VALUE;
            } else {
                c00601 = new C00601(continuation);
            }
        } else {
            c00601 = new C00601(continuation);
        }
        Object $result = c00601.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00601.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                pageScript = this;
                token = pageScript.nextToken();
                String str = "startLazy(" + pageScript.quote(token) + ")";
                c00601.L$0 = pageScript;
                c00601.L$1 = token;
                c00601.label = 1;
                objCall = pageScript.call(str, c00601);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                token = (String) c00601.L$1;
                pageScript = (PageScript) c00601.L$0;
                ResultKt.throwOnFailure($result);
                objCall = $result;
                break;
            case 2:
                String token2 = (String) c00601.L$0;
                ResultKt.throwOnFailure($result);
                return token2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (objCall == null) {
            return null;
        }
        c00601.L$0 = token;
        c00601.L$1 = null;
        c00601.label = 2;
        if (pageScript.poll(token, WebScreen.SETTLE_CAP_MS, c00601) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return token;
    }

    public final Object endLazy(String token, Continuation<? super Unit> continuation) {
        Object objCall = call("endLazy(" + quote(token) + ")", continuation);
        return objCall == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCall : Unit.INSTANCE;
    }

    public static /* synthetic */ Object scrollState$default(PageScript pageScript, String str, String str2, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = DEFAULT_KEY;
        }
        return pageScript.scrollState(str, str2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object scrollState(String ref, String key, Continuation<? super Pair<Integer, Integer>> continuation) {
        C00591 c00591;
        String p0;
        Object obj;
        PageScript pageScript;
        if (continuation instanceof C00591) {
            c00591 = (C00591) continuation;
            if ((c00591.label & Integer.MIN_VALUE) != 0) {
                c00591.label -= Integer.MIN_VALUE;
            } else {
                c00591 = new C00591(continuation);
            }
        } else {
            c00591 = new C00591(continuation);
        }
        Object $result = c00591.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00591.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (ref == null || (p0 = quote(ref)) == null) {
                    p0 = "null";
                }
                String str = "scrollState(" + p0 + "," + quote(key) + ")";
                c00591.L$0 = this;
                c00591.label = 1;
                Object objCall = call(str, c00591);
                if (objCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objCall;
                pageScript = this;
                break;
                break;
            case 1:
                pageScript = (PageScript) c00591.L$0;
                ResultKt.throwOnFailure($result);
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return pageScript.pair((JsonElement) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0060  */
    /* JADX WARN: Code duplicated, block: B:19:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00b8 -> B:15:0x0058). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object poll(java.lang.String r10, long r11, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonElement> r13) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.PageScript.poll(java.lang.String, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x0076  */
    /* JADX WARN: Code duplicated, block: B:18:0x00d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:22:0x00e6 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:32:0x0113  */
    /* JADX WARN: Code duplicated, block: B:35:0x0118  */
    /* JADX WARN: Code duplicated, block: B:36:0x011b  */
    /* JADX WARN: Code duplicated, block: B:39:0x011f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0139  */
    /* JADX WARN: Code duplicated, block: B:48:0x014a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x014b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x014b -> B:50:0x0151). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0155 -> B:52:0x015d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object call(java.lang.String r22, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonElement> r23) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.web.PageScript.call(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object raw$default(PageScript pageScript, String str, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = WebScreen.SETTLE_CAP_MS;
        }
        return pageScript.raw(str, j, continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$raw$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.PageScript$raw$2", f = "PageScript.kt", i = {}, l = {264}, m = "invokeSuspend", n = {}, s = {})
    static final class C00562 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ String $js;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00562(String str, Continuation<? super C00562> continuation) {
            super(2, continuation);
            this.$js = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PageScript.this.new C00562(this.$js, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.PageScript$raw$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: PageScript.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.PageScript$raw$2$1", f = "PageScript.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            final /* synthetic */ String $js;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ PageScript this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(PageScript pageScript, String str, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = pageScript;
                this.$js = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$js, continuation);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        PageScript pageScript = this.this$0;
                        String str = this.$js;
                        this.L$0 = pageScript;
                        this.L$1 = str;
                        this.label = 1;
                        Continuation uCont$iv = (Continuation) this;
                        CancellableContinuation cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                        cancellableContinuationImpl.initCancellability();
                        final CancellableContinuation c = cancellableContinuationImpl;
                        pageScript.tab.getView().evaluateJavascript(str, new ValueCallback() { // from class: com.mibot.cap.web.PageScript$raw$2$1$1$1
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(String it) {
                                Continuation continuation = c;
                                Result.Companion companion = Result.Companion;
                                continuation.resumeWith(Result.constructor-impl(it));
                            }
                        });
                        Object result = cancellableContinuationImpl.getResult();
                        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended((Continuation) this);
                        }
                        if (result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return result;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(PageScript.this, this.$js, null), (Continuation) this);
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
    public final Object raw(String js, long timeoutMs, Continuation<? super String> continuation) {
        if (this.tab.getCrashed()) {
            return null;
        }
        return TimeoutKt.withTimeoutOrNull(timeoutMs, new C00562(js, null), continuation);
    }

    private final Pair<Integer, Integer> pair(JsonElement e) {
        JsonArray a = e instanceof JsonArray ? (JsonArray) e : null;
        if (a != null && a.size() == 2) {
            return TuplesKt.to(Integer.valueOf(JsonElementKt.getInt(JsonElementKt.getJsonPrimitive(a.get(0)))), Integer.valueOf(JsonElementKt.getInt(JsonElementKt.getJsonPrimitive(a.get(1)))));
        }
        return null;
    }

    private final String nextToken() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String error(String code, String message) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", false);
        JsonElementBuildersKt.put(builder$iv, "error", code);
        JsonElementBuildersKt.put(builder$iv, "message", message);
        return builder$iv.build().toString();
    }

    private final String quote(String s) {
        return JsonElementKt.JsonPrimitive(s).toString();
    }

    /* JADX INFO: compiled from: PageScript.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/web/PageScript$Companion;", "", "<init>", "()V", "newBridgeName", "", "ASSET", "MAX_NAMED_URL_CHARS", "", "DEFAULT_KEY", "MAX_READ_CHARS", "READ_TIMEOUT_MS", "", "LAZY_TIMEOUT_MS", "BLOB_TIMEOUT_MS", "CALL_TIMEOUT_MS", "POLL_MS", "EMPTY_TREE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String newBridgeName() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "_" + StringsKt.take(StringsKt.replace$default(string, "-", "", false, 4, (Object) null), 16);
        }
    }
}
