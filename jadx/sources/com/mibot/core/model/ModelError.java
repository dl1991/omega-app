package com.mibot.core.model;

import androidx.core.app.NotificationCompat;
import com.google.common.net.HttpHeaders;
import com.mibot.core.net.ProxyFailure;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.network.TailscaleLoginFlow;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelError.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0012\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001aB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0012\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,¨\u0006-"}, d2 = {"Lcom/mibot/core/model/ModelError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Auth", "QuotaExceeded", "RateLimited", "ContextTooLong", "ModelNotFound", "ModelNotAvailable", "ToolsUnsupported", TailscaleLoginFlow.TAG, "Proxy", "StreamCut", HttpHeaders.SERVER, "ContentRefused", "ReasoningEffortRejected", "ChatGptLimitReached", "ChatGptNotEligible", "SignInExpired", "AccountPlanNotAllowed", "BadResponse", "Lcom/mibot/core/model/ModelError$AccountPlanNotAllowed;", "Lcom/mibot/core/model/ModelError$Auth;", "Lcom/mibot/core/model/ModelError$BadResponse;", "Lcom/mibot/core/model/ModelError$ChatGptLimitReached;", "Lcom/mibot/core/model/ModelError$ChatGptNotEligible;", "Lcom/mibot/core/model/ModelError$ContentRefused;", "Lcom/mibot/core/model/ModelError$ContextTooLong;", "Lcom/mibot/core/model/ModelError$ModelNotAvailable;", "Lcom/mibot/core/model/ModelError$ModelNotFound;", "Lcom/mibot/core/model/ModelError$Network;", "Lcom/mibot/core/model/ModelError$Proxy;", "Lcom/mibot/core/model/ModelError$QuotaExceeded;", "Lcom/mibot/core/model/ModelError$RateLimited;", "Lcom/mibot/core/model/ModelError$ReasoningEffortRejected;", "Lcom/mibot/core/model/ModelError$Server;", "Lcom/mibot/core/model/ModelError$SignInExpired;", "Lcom/mibot/core/model/ModelError$StreamCut;", "Lcom/mibot/core/model/ModelError$ToolsUnsupported;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ModelError extends Exception {
    public /* synthetic */ ModelError(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/model/ModelError$Auth;", "Lcom/mibot/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Auth extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public Auth() {
            super("API Key 无效或没有权限", null, 2, 0 == true ? 1 : 0);
        }
    }

    private ModelError(String message, Throwable cause) {
        super(message, cause);
    }

    public /* synthetic */ ModelError(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th, null);
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/model/ModelError$QuotaExceeded;", "Lcom/mibot/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class QuotaExceeded extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public QuotaExceeded() {
            super("额度已用完", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/mibot/core/model/ModelError$RateLimited;", "Lcom/mibot/core/model/ModelError;", "retryAfterMs", "", "<init>", "(Ljava/lang/Long;)V", "getRetryAfterMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RateLimited extends ModelError {
        private final Long retryAfterMs;

        /* JADX WARN: Multi-variable type inference failed */
        public RateLimited(Long l) {
            super("请求太频繁,请稍后再试", null, 2, 0 == true ? 1 : 0);
            this.retryAfterMs = l;
        }

        public final Long getRetryAfterMs() {
            return this.retryAfterMs;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/model/ModelError$ContextTooLong;", "Lcom/mibot/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContextTooLong extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public ContextTooLong() {
            super("对话内容超出模型上下文长度", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/mibot/core/model/ModelError$ModelNotFound;", "Lcom/mibot/core/model/ModelError;", "model", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ModelNotFound extends ModelError {
        private final String detail;
        private final String model;

        /* JADX WARN: Multi-variable type inference failed */
        public ModelNotFound() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ ModelNotFound(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getModel() {
            return this.model;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ModelNotFound(String model, String detail) {
            super(model.length() == 0 ? "找不到该模型" : "找不到模型「" + model + "」", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.model = model;
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/mibot/core/model/ModelError$ModelNotAvailable;", "Lcom/mibot/core/model/ModelError;", "model", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ModelNotAvailable extends ModelError {
        private final String detail;
        private final String model;

        /* JADX WARN: Multi-variable type inference failed */
        public ModelNotAvailable() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ ModelNotAvailable(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getModel() {
            return this.model;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ModelNotAvailable(String model, String detail) {
            super(model.length() == 0 ? "这个账号用不了该模型(没开通或没权限)" : "这个账号用不了模型「" + model + "」(没开通或没权限)", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.model = model;
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/ModelError$ToolsUnsupported;", "Lcom/mibot/core/model/ModelError;", "model", "", "<init>", "(Ljava/lang/String;)V", "getModel", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ToolsUnsupported extends ModelError {
        private final String model;

        /* JADX WARN: Multi-variable type inference failed */
        public ToolsUnsupported() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ ToolsUnsupported(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

        public final String getModel() {
            return this.model;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ToolsUnsupported(String model) {
            super(model.length() == 0 ? "该模型不支持调用工具" : "模型「" + model + "」不支持调用工具", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/model/ModelError$Network;", "Lcom/mibot/core/model/ModelError;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Network extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public Network() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public Network(Throwable cause) {
            super("网络连接失败", cause, null);
        }

        public /* synthetic */ Network(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : th);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mibot/core/model/ModelError$Proxy;", "Lcom/mibot/core/model/ModelError;", "failure", "Lcom/mibot/core/net/ProxyFailure;", "cause", "", "<init>", "(Lcom/mibot/core/net/ProxyFailure;Ljava/lang/Throwable;)V", "getFailure", "()Lcom/mibot/core/net/ProxyFailure;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Proxy extends ModelError {
        private final ProxyFailure failure;

        /* JADX INFO: compiled from: ModelError.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ProxyFailure.values().length];
                try {
                    iArr[ProxyFailure.Unreachable.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ProxyFailure.AuthFailed.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Proxy(ProxyFailure failure, Throwable cause) {
            String str;
            Intrinsics.checkNotNullParameter(failure, "failure");
            switch (WhenMappings.$EnumSwitchMapping$0[failure.ordinal()]) {
                case 1:
                    str = "连不上网络代理";
                    break;
                case 2:
                    str = "网络代理拒绝了账号或密码";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            super(str, cause, null);
            this.failure = failure;
        }

        public /* synthetic */ Proxy(ProxyFailure proxyFailure, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(proxyFailure, (i & 2) != 0 ? null : th);
        }

        public final ProxyFailure getFailure() {
            return this.failure;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/model/ModelError$StreamCut;", "Lcom/mibot/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StreamCut extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public StreamCut() {
            super("回复还没传完,连接就被断开了", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/ModelError$Server;", "Lcom/mibot/core/model/ModelError;", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(I)V", "getStatus", "()I", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Server extends ModelError {
        private final int status;

        /* JADX WARN: Multi-variable type inference failed */
        public Server(int i) {
            super("模型服务出错(HTTP " + i + ")", null, 2, 0 == true ? 1 : 0);
            this.status = i;
        }

        public final int getStatus() {
            return this.status;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/model/ModelError$ContentRefused;", "Lcom/mibot/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ContentRefused extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public ContentRefused() {
            super("模型拒绝处理该内容", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/ModelError$ReasoningEffortRejected;", "Lcom/mibot/core/model/ModelError;", "detail", "", "<init>", "(Ljava/lang/String;)V", "getDetail", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ReasoningEffortRejected extends ModelError {
        private final String detail;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ReasoningEffortRejected(String detail) {
            super("模型不接受所选的思考强度", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
        }

        public final String getDetail() {
            return this.detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mibot/core/model/ModelError$ChatGptLimitReached;", "Lcom/mibot/core/model/ModelError;", "<init>", "()V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ChatGptLimitReached extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public ChatGptLimitReached() {
            super("ChatGPT 额度用完了", null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/ModelError$ChatGptNotEligible;", "Lcom/mibot/core/model/ModelError;", "detail", "", "<init>", "(Ljava/lang/String;)V", "getDetail", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ChatGptNotEligible extends ModelError {
        private final String detail;

        /* JADX WARN: Multi-variable type inference failed */
        public ChatGptNotEligible() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ ChatGptNotEligible(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str);
        }

        public final String getDetail() {
            return this.detail;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public ChatGptNotEligible(String detail) {
            super(detail.length() == 0 ? "这个账号不能在其他 App 里用 ChatGPT 额度" : "这个账号不能在其他 App 里用 ChatGPT 额度: " + detail, null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/ModelError$SignInExpired;", "Lcom/mibot/core/model/ModelError;", "account", "", "<init>", "(Ljava/lang/String;)V", "getAccount", "()Ljava/lang/String;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SignInExpired extends ModelError {
        private final String account;

        /* JADX WARN: Multi-variable type inference failed */
        public SignInExpired() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SignInExpired(String account) {
            super("登录已失效,请重新登录", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(account, "account");
            this.account = account;
        }

        public /* synthetic */ SignInExpired(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "ChatGPT" : str);
        }

        public final String getAccount() {
            return this.account;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/mibot/core/model/ModelError$AccountPlanNotAllowed;", "Lcom/mibot/core/model/ModelError;", "account", "", "detail", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccount", "()Ljava/lang/String;", "getDetail", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AccountPlanNotAllowed extends ModelError {
        private final String account;
        private final String detail;

        public /* synthetic */ AccountPlanNotAllowed(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2);
        }

        public final String getAccount() {
            return this.account;
        }

        public final String getDetail() {
            return this.detail;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AccountPlanNotAllowed(String account, String detail) {
            super("你的" + account + "订阅档位不能用这个接口", null, 2, 0 == true ? 1 : 0);
            Intrinsics.checkNotNullParameter(account, "account");
            Intrinsics.checkNotNullParameter(detail, "detail");
            this.account = account;
            this.detail = detail;
        }
    }

    /* JADX INFO: compiled from: ModelError.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/ModelError$BadResponse;", "Lcom/mibot/core/model/ModelError;", "detail", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BadResponse extends ModelError {
        /* JADX WARN: Multi-variable type inference failed */
        public BadResponse() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public /* synthetic */ BadResponse(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : th);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BadResponse(String detail, Throwable cause) {
            super(detail.length() == 0 ? "模型返回了无法解析的内容" : "模型返回了无法解析的内容: " + detail, cause, null);
            Intrinsics.checkNotNullParameter(detail, "detail");
        }
    }
}
