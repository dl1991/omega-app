package com.mibot.core.eval;

import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: BarrierSignals.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/core/eval/BarrierSignals;", "", "<init>", "()V", "SIGNALS", "", "", "", "shows", "", "kind", "texts", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BarrierSignals {
    public static final BarrierSignals INSTANCE = new BarrierSignals();
    private static final Map<String, List<String>> SIGNALS = MapsKt.mapOf(TuplesKt.to("login", CollectionsKt.listOf((Object[]) new String[]{"获取验证码", "发送验证码", "短信验证码", "请输入密码", "密码登录", "验证码登录", "手机号登录", "扫码登录", "重新登录", "欢迎登录", "登录后查看", "sign in", "log in"})), TuplesKt.to("captcha", CollectionsKt.listOf((Object[]) new String[]{"人机验证", "安全验证", "滑块验证", "拖动滑块", "请完成验证", "验证您是真人", "captcha", "verify you are human", "not a robot"})));

    private BarrierSignals() {
    }

    public final boolean shows(String kind, List<String> texts) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(texts, "texts");
        Iterable iterable = (List) SIGNALS.get(kind);
        if (iterable == null) {
            return false;
        }
        String text = CollectionsKt.joinToString$default(texts, StringUtils.LF, null, null, 0, null, null, 62, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
        Iterable $this$any$iv = iterable;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default((CharSequence) text, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }
}
