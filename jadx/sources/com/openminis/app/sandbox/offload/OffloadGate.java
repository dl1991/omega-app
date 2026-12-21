package com.openminis.app.sandbox.offload;

import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: OffloadGate.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ,\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/sandbox/offload/OffloadGate;", "", "<init>", "()V", "allow", "", "toolName", "", "displayName", "sessionId", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "enforce", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffloadGate {
    public static final int $stable = 0;
    public static final OffloadGate INSTANCE = new OffloadGate();

    private OffloadGate() {
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.offload.OffloadGate$allow$1, reason: invalid class name */
    /* JADX INFO: compiled from: OffloadGate.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.sandbox.offload.OffloadGate$allow$1", f = "OffloadGate.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $displayName;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ String $toolName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, String str3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$toolName = str;
            this.$displayName = str2;
            this.$sessionId = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$toolName, this.$displayName, this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    OffloadPermissionManager offloadPermissionManager = OffloadPermissionManager.INSTANCE;
                    String str = this.$toolName;
                    String str2 = this.$displayName;
                    String str3 = this.$sessionId;
                    if (str3 == null) {
                        str3 = OffloadPermissionManager.OFFLOAD_GLOBAL_SESSION_ID;
                    }
                    this.label = 1;
                    Object objCheckPermission = offloadPermissionManager.checkPermission(str, str2, str3, this);
                    if (objCheckPermission == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objCheckPermission;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ boolean allow$default(OffloadGate offloadGate, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return offloadGate.allow(str, str2, str3);
    }

    public final boolean allow(String toolName, String displayName, String sessionId) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return ((Boolean) BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass1(toolName, displayName, sessionId, null), 1, null)).booleanValue();
    }

    public final boolean allow(String toolName, String displayName, NativeOffloadRequest request) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(request, "request");
        return allow(toolName, displayName, request.getSessionId());
    }

    public static /* synthetic */ NativeOffloadResult enforce$default(OffloadGate offloadGate, String str, String str2, OffloadArgs offloadArgs, NativeOffloadRequest nativeOffloadRequest, int i, Object obj) {
        if ((i & 8) != 0) {
            nativeOffloadRequest = null;
        }
        return offloadGate.enforce(str, str2, offloadArgs, nativeOffloadRequest);
    }

    public final NativeOffloadResult enforce(String toolName, String displayName, OffloadArgs args, NativeOffloadRequest request) {
        Intrinsics.checkNotNullParameter(toolName, "toolName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(args, "args");
        if (allow(toolName, displayName, request != null ? request.getSessionId() : null)) {
            return null;
        }
        String body = new JSONObject().put("error", "permission_denied").put("message", "Agent is not allowed to use " + displayName + ". Open Settings → Permissions to change.").toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return new NativeOffloadResult(126, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
    }
}
