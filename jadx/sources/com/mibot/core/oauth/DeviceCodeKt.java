package com.mibot.core.oauth;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.DelayKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: DeviceCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001an\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052$\b\u0002\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0086@¢\u0006\u0002\u0010\u000f\u001a\u0016\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010\u0019\u001a\u0016\u0010\u001a\u001a\u0004\u0018\u00010\r*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\rH\u0002\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u000e\u0010\u0014\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0016X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"awaitDeviceGrant", "Lcom/mibot/core/oauth/OauthTokens;", "grant", "Lcom/mibot/core/oauth/DeviceGrant;", MainScreenWatch.KEY_NOW, "Lkotlin/Function0;", "", "sleep", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "poll", "", "Lcom/mibot/core/oauth/DevicePoll;", "(Lcom/mibot/core/oauth/DeviceGrant;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TERMINAL_REFRESH", "", "getTERMINAL_REFRESH", "()Ljava/util/Set;", "SLOW_DOWN_MS", "MAX_POLL_FAILURES", "", "oauthSleep", "ms", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "str", "Lkotlinx/serialization/json/JsonObject;", "k", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeviceCodeKt {
    private static final int MAX_POLL_FAILURES = 3;
    private static final long SLOW_DOWN_MS = 5000;
    private static final Set<String> TERMINAL_REFRESH = SetsKt.setOf((Object[]) new String[]{"invalid_grant", "invalid_refresh_token", "token_expired", "refresh_token_expired", "refresh_token_invalidated", "refresh_token_reused"});

    /* JADX INFO: renamed from: com.mibot.core.oauth.DeviceCodeKt$awaitDeviceGrant$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.oauth.DeviceCodeKt", f = "DeviceCode.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {168, 169, 172, 185}, m = "awaitDeviceGrant", n = {"grant", MainScreenWatch.KEY_NOW, "sleep", "poll", "deadline", "intervalMs", "failures", "grant", MainScreenWatch.KEY_NOW, "sleep", "poll", "deadline", "intervalMs", "grant", MainScreenWatch.KEY_NOW, "sleep", "poll", "deadline", "intervalMs", "grant", MainScreenWatch.KEY_NOW, "sleep", "poll", "deadline", "intervalMs", "failures"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "J$0", "J$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DeviceCodeKt.awaitDeviceGrant(null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:21:0x0105 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0106  */
    /* JADX WARN: Code duplicated, block: B:25:0x0128  */
    /* JADX WARN: Code duplicated, block: B:27:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0156  */
    /* JADX WARN: Code duplicated, block: B:30:0x016c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0176  */
    /* JADX WARN: Code duplicated, block: B:34:0x01a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:44:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x0207  */
    /* JADX WARN: Code duplicated, block: B:53:0x020c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0223  */
    /* JADX WARN: Code duplicated, block: B:58:0x0227  */
    /* JADX WARN: Code duplicated, block: B:60:0x022c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0261 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0262  */
    /* JADX WARN: Code duplicated, block: B:65:0x0274  */
    /* JADX WARN: Code duplicated, block: B:67:0x028f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0262 -> B:17:0x00dc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object awaitDeviceGrant(com.mibot.core.oauth.DeviceGrant r27, kotlin.jvm.functions.Function0<java.lang.Long> r28, kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r29, kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super com.mibot.core.oauth.DevicePoll>, ? extends java.lang.Object> r30, kotlin.coroutines.Continuation<? super com.mibot.core.oauth.OauthTokens> r31) {
        /*
            Method dump skipped, instruction units count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.oauth.DeviceCodeKt.awaitDeviceGrant(com.mibot.core.oauth.DeviceGrant, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object awaitDeviceGrant$default(DeviceGrant deviceGrant, Function0 function0, Function2 function2, Function2 function3, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = AnonymousClass2.INSTANCE;
        }
        return awaitDeviceGrant(deviceGrant, function0, function2, function3, continuation);
    }

    /* JADX INFO: renamed from: com.mibot.core.oauth.DeviceCodeKt$awaitDeviceGrant$2, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Long, Continuation<? super Unit>, Object>, SuspendFunction {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(2, DeviceCodeKt.class, "oauthSleep", "oauthSleep(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
        }

        public final Object invoke(long p0, Continuation<? super Unit> continuation) {
            return DeviceCodeKt.oauthSleep(p0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
            return invoke(l.longValue(), continuation);
        }
    }

    public static final Set<String> getTERMINAL_REFRESH() {
        return TERMINAL_REFRESH;
    }

    public static final Object oauthSleep(long ms, Continuation<? super Unit> continuation) {
        Object objDelay = DelayKt.delay(ms, continuation);
        return objDelay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDelay : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String str(JsonObject $this$str, String k) {
        Object obj = $this$str.get((Object) k);
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive == null) {
            return null;
        }
        JsonPrimitive it = jsonPrimitive;
        if (!it.getIsString()) {
            jsonPrimitive = null;
        }
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull(jsonPrimitive);
        }
        return null;
    }
}
