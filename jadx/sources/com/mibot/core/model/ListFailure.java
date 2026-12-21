package com.mibot.core.model;

import com.google.common.net.HttpHeaders;
import com.mibot.core.net.ProxyFailure;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.network.TailscaleLoginFlow;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelCatalog.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/model/ListFailure;", "", "text", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getText", "()Ljava/lang/String;", "BadUrl", "Auth", "Quota", "RateLimited", TailscaleLoginFlow.TAG, "ProxyUnreachable", "ProxyAuth", "NotSupported", HttpHeaders.SERVER, "BadResponse", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ListFailure {
    BadUrl("接口地址不对,要以 http:// 或 https:// 开头"),
    Auth("API Key 无效或没有权限"),
    Quota("账户额度已用完"),
    RateLimited("请求太频繁,请稍后再试"),
    Network("连不上这个地址,请检查网络和接口地址"),
    ProxyUnreachable("连不上网络代理,或代理没有转发这个请求;请检查设置 › 网络代理"),
    ProxyAuth("网络代理拒绝了账号或密码,请检查设置 › 网络代理"),
    NotSupported("这个服务不提供模型列表"),
    Server("服务暂时出错,请稍后再试"),
    BadResponse("返回的内容看不懂,请检查接口地址和接口类型");

    private final String text;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    ListFailure(String text) {
        this.text = text;
    }

    public final String getText() {
        return this.text;
    }

    /* JADX INFO: compiled from: ModelCatalog.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/ListFailure$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/core/model/ListFailure;", "e", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: ModelCatalog.kt */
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

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ListFailure of(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            ModelError.Proxy proxy = e instanceof ModelError.Proxy ? (ModelError.Proxy) e : null;
            ProxyFailure failure = proxy != null ? proxy.getFailure() : null;
            switch (failure == null ? -1 : WhenMappings.$EnumSwitchMapping$0[failure.ordinal()]) {
                case -1:
                    return ListFailure.Network;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    return ListFailure.ProxyUnreachable;
                case 2:
                    return ListFailure.ProxyAuth;
            }
        }
    }

    public static EnumEntries<ListFailure> getEntries() {
        return $ENTRIES;
    }
}
