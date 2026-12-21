package com.mibot.core.agent;

import com.mibot.core.model.ModelError;
import com.mibot.core.net.ProxyFailure;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StopRules.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0002¨\u0006\u0006"}, d2 = {"userReason", "", "e", "Lcom/mibot/core/model/ModelError;", "quoted", "detail", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StopRulesKt {

    /* JADX INFO: compiled from: StopRules.kt */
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

    public static final String userReason(ModelError e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ModelError.Auth) {
            return "模型服务拒绝了请求:API Key 无效或没有权限。请在设置里检查 API Key 是否填写正确、是否有权使用该模型。";
        }
        if (e instanceof ModelError.QuotaExceeded) {
            return "模型账户额度已用完,请检查服务商账户的余额或套餐。";
        }
        if (e instanceof ModelError.ModelNotFound) {
            String check = ((ModelError.ModelNotFound) e).getModel().length() == 0 ? "请到设置 › 模型检查模型名和 Base URL 是否正确。" : "去设置 › 模型,检查模型名(要填完整的模型 ID,比如 Gemini 的模型名类似 gemini-flash-latest)或改用对应的预设。";
            if (((ModelError.ModelNotFound) e).getDetail().length() > 0) {
                return (((ModelError.ModelNotFound) e).getModel().length() == 0 ? "" : "调用模型「" + ((ModelError.ModelNotFound) e).getModel() + "」时") + "服务端回复：" + quoted(((ModelError.ModelNotFound) e).getDetail()) + "。可能是模型名不对，或者服务那边暂时不可用。" + check;
            }
            if (((ModelError.ModelNotFound) e).getModel().length() == 0) {
                return "找不到该模型," + check;
            }
            return "模型「" + ((ModelError.ModelNotFound) e).getModel() + "」在这个服务商那里不存在。" + check;
        }
        String str = "当前模型";
        if (e instanceof ModelError.ModelNotAvailable) {
            String model = ((ModelError.ModelNotAvailable) e).getModel();
            if (!(model.length() == 0)) {
                str = model;
            }
            return "模型「" + ((Object) str) + "」这个账号没开通或没权限用。去设置 › 模型换一个模型，或到服务商后台开通。";
        }
        if (e instanceof ModelError.ToolsUnsupported) {
            String model2 = ((ModelError.ToolsUnsupported) e).getModel();
            if (!(model2.length() == 0)) {
                str = model2;
            }
            return "模型「" + ((Object) str) + "」不支持调用工具,Omega 干活要靠工具。去设置 › 模型换一个会调用工具的模型。";
        }
        if (e instanceof ModelError.ContextTooLong) {
            return "对话内容超出了模型的上下文长度,请换用上下文更长的模型,或把任务拆小一些。";
        }
        if (e instanceof ModelError.ContentRefused) {
            return "模型拒绝处理该内容,请调整任务描述或换一个模型。";
        }
        if (e instanceof ModelError.ReasoningEffortRejected) {
            return "模型不接受所选的思考强度。服务端回复：" + quoted(((ModelError.ReasoningEffortRejected) e).getDetail()) + "。请到设置 › 模型,把思考强度改为默认或服务端支持的档位。";
        }
        if (e instanceof ModelError.RateLimited) {
            return "模型服务限流,重试后仍然请求太频繁。请稍后再试,或检查账户的调用频率限制。";
        }
        if (e instanceof ModelError.Network) {
            return "连接模型服务失败,重试后仍然不通。请检查网络和 Base URL。";
        }
        if (e instanceof ModelError.Proxy) {
            switch (WhenMappings.$EnumSwitchMapping$0[((ModelError.Proxy) e).getFailure().ordinal()]) {
                case 1:
                    return "连不上网络代理,或代理没有转发这个请求,重试后仍然不通。请检查代理是否开着、设置 › 网络代理 里的地址和端口是否正确;不需要代理时把它清空。";
                case 2:
                    return "网络代理拒绝了账号或密码(HTTP 407)。请在设置 › 网络代理 里检查代理地址中的用户名和密码。";
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (e instanceof ModelError.Server) {
            return "模型服务出错(HTTP " + ((ModelError.Server) e).getStatus() + "),请稍后再试。";
        }
        if (e instanceof ModelError.StreamCut) {
            return "模型的回复还没传完,连接就在上游被断开了,重试后仍然如此。常见原因是网络不稳,或中转服务、网关的空闲超时太短(模型长时间思考时容易碰上)。请稍后再试。";
        }
        if (e instanceof ModelError.BadResponse) {
            return e.getMessage() + "。请检查 Base URL 和接口类型是否匹配。";
        }
        if (e instanceof ModelError.ChatGptLimitReached) {
            return "ChatGPT 额度用完了,稍后再试。用量可以在 ChatGPT 设置 › 用量(chatgpt.com/settings/usage)查看;Plus 每 5 小时的额度和其他用 ChatGPT 登录的 App 共用。也可以先换一个模型。";
        }
        if (e instanceof ModelError.ChatGptNotEligible) {
            return "这个账号不能在其他 App 里用 ChatGPT 额度(需要 Plus 或 Pro,并且所在地区和账号设置允许)。" + (((ModelError.ChatGptNotEligible) e).getDetail().length() == 0 ? "" : "服务端说明:" + quoted(((ModelError.ChatGptNotEligible) e).getDetail()) + "。") + "可以换一个模型。";
        }
        if (e instanceof ModelError.SignInExpired) {
            return ((ModelError.SignInExpired) e).getAccount() + " 登录已失效,请在设置 › 模型里重新用 " + ((ModelError.SignInExpired) e).getAccount() + " 登录。";
        }
        if (!(e instanceof ModelError.AccountPlanNotAllowed)) {
            throw new NoWhenBranchMatchedException();
        }
        return "你的 " + ((ModelError.AccountPlanNotAllowed) e).getAccount() + " 订阅档位不能用这个接口(HTTP 403)。" + (((ModelError.AccountPlanNotAllowed) e).getDetail().length() == 0 ? "" : "服务端说明:" + quoted(((ModelError.AccountPlanNotAllowed) e).getDetail()) + "。") + "可以改用 " + ((ModelError.AccountPlanNotAllowed) e).getAccount() + " 的 API Key,或在设置 › 模型里换一个模型。";
    }

    private static final String quoted(String detail) {
        if (!StringsKt.endsWith$default(detail, "..", false, 2, (Object) null) && (StringsKt.endsWith$default(detail, ".", false, 2, (Object) null) || StringsKt.endsWith$default(detail, "。", false, 2, (Object) null))) {
            return StringsKt.dropLast(detail, 1);
        }
        return detail;
    }
}
