package com.openminis.app.agent.userask;

import com.openminis.app.logging.AppLogger;
import com.openminis.app.tools.ToolExecutionResult;
import com.openminis.app.ui.chat.SendReturnMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserAskToolRunner.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010JZ\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskToolRunner;", "", "<init>", "()V", "TAG", "", "executeDeferred", "Lcom/openminis/app/tools/ToolExecutionResult;", "argsJson", "toolCallId", "sessionId", "sessionTitle", "nowMs", "", "requestId", "beforeShow", "Lcom/openminis/app/agent/userask/UserAskToolRunner$BeforeShow;", "execute", "timeoutMinutes", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;Lcom/openminis/app/agent/userask/UserAskToolRunner$BeforeShow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "BeforeShow", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class UserAskToolRunner {
    public static final int $stable = 0;
    public static final UserAskToolRunner INSTANCE = new UserAskToolRunner();
    private static final String TAG = "UserAsk";

    /* JADX INFO: compiled from: UserAskToolRunner.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskToolRunner$BeforeShow;", "", "onAsk", "", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public interface BeforeShow {
        void onAsk(PendingAsk ask);
    }

    /* JADX INFO: renamed from: com.openminis.app.agent.userask.UserAskToolRunner$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserAskToolRunner.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.agent.userask.UserAskToolRunner", f = "UserAskToolRunner.kt", i = {0}, l = {92}, m = "execute", n = {"sessionId"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserAskToolRunner.this.execute(null, null, null, null, 0, 0L, null, null, (Continuation) this);
        }
    }

    private UserAskToolRunner() {
    }

    public final ToolExecutionResult executeDeferred(String argsJson, String toolCallId, String sessionId, String sessionTitle, long nowMs, String requestId, BeforeShow beforeShow) throws Throwable {
        Object obj;
        Unit unit;
        Intrinsics.checkNotNullParameter(argsJson, "argsJson");
        Intrinsics.checkNotNullParameter(toolCallId, "toolCallId");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Object objM8parseIoAF18A = UserAskParser.INSTANCE.m8parseIoAF18A(argsJson);
        Throwable th = Result.exceptionOrNull-impl(objM8parseIoAF18A);
        if (th != null) {
            return new ToolExecutionResult("Error: " + th.getMessage(), false, (byte[]) null, (String) null, "", (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
        }
        UserAskRequest request = (UserAskRequest) objM8parseIoAF18A;
        String str = sessionId;
        if (str == null || str.length() == 0) {
            return new ToolExecutionResult(UserAskResolver.INSTANCE.encode(UserAskResolver.INSTANCE.unavailable(request.getQuestions())), true, (byte[]) null, (String) null, "", (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
        }
        PendingAsk ask = PendingAsk.copy$default(PendingAsk.INSTANCE.create(requestId, sessionId, toolCallId, request.getQuestions(), nowMs, 0), null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, false, sessionTitle, null, true, 98303, null);
        try {
            Result.Companion companion = Result.Companion;
            UserAskToolRunner userAskToolRunner = this;
            if (beforeShow != null) {
                beforeShow.onAsk(ask);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.constructor-impl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Throwable it = Result.exceptionOrNull-impl(obj);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "[UserAsk] record not saved for req=" + StringsKt.take(ask.getRequestId(), 8) + ": " + it.getClass().getSimpleName());
        }
        UserAskCenter.INSTANCE.beginDeferred(ask);
        AppLogger.INSTANCE.info(TAG, "[UserAsk] DEFERRED sid=" + StringsKt.take(sessionId, 8) + " tool=" + StringsKt.take(toolCallId, 16) + " questions=" + request.getQuestions().size() + " - card left open, run continues");
        return new ToolExecutionResult(UserAskDeferred.INSTANCE.toolResult(request.getQuestions().size()), true, (byte[]) null, (String) null, "", (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object execute(String argsJson, String toolCallId, String sessionId, String sessionTitle, int timeoutMinutes, long j, String str, BeforeShow beforeShow, Continuation<? super ToolExecutionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String sessionId2;
        Object obj;
        Object objWait;
        Unit unit;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Object objM8parseIoAF18A = UserAskParser.INSTANCE.m8parseIoAF18A(argsJson);
                Throwable it = Result.exceptionOrNull-impl(objM8parseIoAF18A);
                if (it != null) {
                    return new ToolExecutionResult("Error: " + it.getMessage(), false, (byte[]) null, (String) null, "", (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                }
                UserAskRequest request = (UserAskRequest) objM8parseIoAF18A;
                String str2 = sessionId;
                if (str2 == null || str2.length() == 0) {
                    return new ToolExecutionResult(UserAskResolver.INSTANCE.encode(UserAskResolver.INSTANCE.unavailable(request.getQuestions())), true, (byte[]) null, (String) null, "", (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
                }
                sessionId2 = sessionId;
                PendingAsk ask = PendingAsk.copy$default(PendingAsk.INSTANCE.create(str, sessionId, toolCallId, request.getQuestions(), j, UserAskSettingsSpec.INSTANCE.clampTimeout(timeoutMinutes)), null, null, null, null, null, null, 0, null, null, null, 0L, null, 0, null, false, sessionTitle, null, false, 229375, null);
                UserAskCenter.INSTANCE.claim(ask.getRequestId());
                try {
                    Result.Companion companion = Result.Companion;
                    UserAskToolRunner userAskToolRunner = this;
                    if (beforeShow != null) {
                        beforeShow.onAsk(ask);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    obj = Result.constructor-impl(unit);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Throwable it2 = Result.exceptionOrNull-impl(obj);
                if (it2 != null) {
                    AppLogger.INSTANCE.warning(TAG, "[UserAsk] record not saved for req=" + StringsKt.take(ask.getRequestId(), 8) + ": " + it2.getClass().getSimpleName());
                }
                AppLogger.INSTANCE.info(TAG, "[UserAsk] waiting_user ENTER sid=" + StringsKt.take(sessionId2, 8) + " tool=" + StringsKt.take(toolCallId, 16));
                UserAskCenter.begin$default(UserAskCenter.INSTANCE, ask, false, 2, null);
                UserAskCenter userAskCenter = UserAskCenter.INSTANCE;
                String requestId = ask.getRequestId();
                anonymousClass2.L$0 = sessionId2;
                anonymousClass2.label = 1;
                objWait = userAskCenter.wait(requestId, (Continuation<? super String>) anonymousClass2);
                if (objWait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
                break;
            case SendReturnMode.PREF_SEND /* 1 */:
                String sessionId3 = (String) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                sessionId2 = sessionId3;
                objWait = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String result = (String) objWait;
        AppLogger appLogger = AppLogger.INSTANCE;
        String strTake = StringsKt.take(sessionId2, 8);
        Iterable $this$map$iv = UserAskResolver.INSTANCE.statuses(result);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(((UserAskResultStatus) item$iv$iv).getWire());
        }
        int $i$f$map = result.length();
        appLogger.info(TAG, "[UserAsk] waiting_user EXIT sid=" + strTake + " statuses=" + ((List) destination$iv$iv) + " resultLen=" + $i$f$map);
        return new ToolExecutionResult(result, true, (byte[]) null, (String) null, "", (String) null, (String) null, (String) null, false, 492, (DefaultConstructorMarker) null);
    }
}
