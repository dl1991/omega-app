package com.mibot.core.cap.web;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.ScreenCheck;
import com.mibot.core.uistate.ScreenDiagnosis;
import com.mibot.core.uistate.ScreenState;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.IOException;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: WebBarrier.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ \u0010\u001b\u001a\u0004\u0018\u00010\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u001d\u001a\u00020\tH\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\tJ\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\t2\b\u0010#\u001a\u0004\u0018\u00010\tH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mibot/core/cap/web/WebBarrier;", "", "<init>", "()V", "RISK_STATUS", "", "", "RISK_WORDS", "", "", "CAPTCHA_HOSTS", "CAPTCHA_PATHS", "Lkotlin/Pair;", "CAPTCHA_HOST_WORDS", "INTERSTITIAL_WORDS", "INTERSTITIAL_TITLES", "INTERSTITIAL_CUES", "INTERSTITIAL_MAX_CHARS", "INTERSTITIAL_MAX_TEXTS", "API_RISK_WORDS", "API_MESSAGE_KEYS", "API_MESSAGE_MAX", "UNSUPPORTED_WORDS", "classify", "Lcom/mibot/core/uistate/ScreenCheck;", "f", "Lcom/mibot/core/cap/web/WebFacts;", "interstitial", "texts", "compact", "apiRisk", ChatSearchUnits.BODY, "captchaFrame", "", ImagesContract.URL, "pageHost", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebBarrier {
    private static final int API_MESSAGE_MAX = 200;
    private static final int INTERSTITIAL_MAX_CHARS = 800;
    private static final int INTERSTITIAL_MAX_TEXTS = 40;
    public static final WebBarrier INSTANCE = new WebBarrier();
    private static final Set<Integer> RISK_STATUS = SetsKt.setOf((Object[]) new Integer[]{403, 429, 503});
    private static final List<String> RISK_WORDS = CollectionsKt.listOf((Object[]) new String[]{"访问受限", "频繁", "异常", "blocked", "too many requests"});
    private static final List<String> CAPTCHA_HOSTS = CollectionsKt.listOf((Object[]) new String[]{"recaptcha.net", "hcaptcha.com", "challenges.cloudflare.com", "geetest.com", "arkoselabs.com", "funcaptcha.com"});
    private static final List<Pair<String, String>> CAPTCHA_PATHS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("google.com", "/recaptcha"), TuplesKt.to("gstatic.com", "/recaptcha")});
    private static final List<String> CAPTCHA_HOST_WORDS = CollectionsKt.listOf("captcha");
    private static final List<String> INTERSTITIAL_WORDS = CollectionsKt.listOf((Object[]) new String[]{"访问异常", "异常访问", "访问行为异常", "访问存在异常", "环境异常", "环境存在异常", "存在安全风险", "当前访问存在风险", "操作频繁", "操作过于频繁", "访问过于频繁", "请求过于频繁", "访问频繁", "unusualtraffic", "unusualactivity", "suspiciousactivity", "automatedqueries", "automatedrequests", "checkingyourbrowser", "accesstemporarilyrestricted", "requestwasblocked", "requesthasbeenblocked"});
    private static final List<String> INTERSTITIAL_TITLES = CollectionsKt.listOf((Object[]) new String[]{"安全提示", "安全检查", "安全警告", "securitycheck", "securitynotice", "securityverification"});
    private static final List<String> INTERSTITIAL_CUES = CollectionsKt.listOf((Object[]) new String[]{"异常", "验证", "频繁", "风险", "unusual", "verify", "suspicious", "robot", "automated"});
    private static final List<String> API_RISK_WORDS = CollectionsKt.plus((Collection) INTERSTITIAL_WORDS, (Iterable) CollectionsKt.listOf((Object[]) new String[]{"环境存在风险", "账号存在风险", "请求异常", "访问受限", "abnormal", "riskcontrol", "toomanyrequests", "ratelimit"}));
    private static final Set<String> API_MESSAGE_KEYS = SetsKt.setOf((Object[]) new String[]{"message", NotificationCompat.CATEGORY_MESSAGE, "errmsg", "errormsg", "error_msg", "errormessage", "error", "tip", "tips", "toast", HelperHandoff.KEY_REASON});
    private static final List<String> UNSUPPORTED_WORDS = CollectionsKt.listOf((Object[]) new String[]{"请在浏览器中打开", "当前浏览器不支持", "不支持此浏览器", "请下载app继续", "browserisnotsupported", "browsernotsupported"});

    private WebBarrier() {
    }

    public final ScreenCheck classify(WebFacts f) throws IOException {
        Object element$iv;
        Object element$iv2;
        Intrinsics.checkNotNullParameter(f, "f");
        ScreenCheck base = ScreenDiagnosis.INSTANCE.classify(f.getBase());
        if (base.getState() == ScreenState.NEEDS_HUMAN) {
            return base;
        }
        CharSequence text = CollectionsKt.joinToString$default(f.getBase().getTexts(), StringUtils.LF, null, null, 0, null, null, 62, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
        CharSequence $this$filterNotTo$iv$iv = text;
        Appendable destination$iv$iv = new StringBuilder();
        for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
            char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
            if (!CharsKt.isWhitespace(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String $this$filterNot$iv = ((StringBuilder) destination$iv$iv).toString();
        String currentApp = f.getBase().getCurrentApp();
        if (currentApp == null) {
            currentApp = f.getHost();
        }
        String app = currentApp;
        Object obj = null;
        if (CollectionsKt.contains(RISK_STATUS, f.getHttpStatus())) {
            Iterable $this$firstOrNull$iv = RISK_WORDS;
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it.next();
            } while (!StringsKt.contains$default(text, (CharSequence) element$iv2, false, 2, (Object) null));
            String it2 = (String) element$iv2;
            if (it2 != null) {
                return new ScreenCheck(ScreenState.NEEDS_HUMAN, app, true, "access_blocked", "HTTP " + f.getHttpStatus() + " with text: " + it2);
            }
        }
        Iterable $this$firstOrNull$iv2 = f.getFrameUrls();
        Iterator it3 = $this$firstOrNull$iv2.iterator();
        do {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
        } while (!INSTANCE.captchaFrame((String) element$iv, f.getHost()));
        String it4 = (String) element$iv;
        if (it4 != null) {
            return new ScreenCheck(ScreenState.NEEDS_HUMAN, app, true, "captcha", "verification frame from " + WebUrlPolicy.INSTANCE.host(it4));
        }
        String it5 = interstitial(f.getBase().getTexts(), $this$filterNot$iv);
        if (it5 != null) {
            return new ScreenCheck(ScreenState.NEEDS_HUMAN, app, true, "access_blocked", "risk-control page: \"" + it5 + "\"");
        }
        Iterable $this$firstOrNull$iv3 = UNSUPPORTED_WORDS;
        for (Object element$iv3 : $this$firstOrNull$iv3) {
            if (StringsKt.contains$default((CharSequence) $this$filterNot$iv, (CharSequence) element$iv3, false, 2, (Object) null)) {
                obj = element$iv3;
                break;
            }
        }
        String it6 = (String) obj;
        if (it6 != null) {
            return new ScreenCheck(ScreenState.NORMAL, app, false, ScreenDiagnosis.UNSUPPORTED_BROWSER, "the site refuses this embedded browser (\"" + it6 + "\"): switch route to the app if it is installed, or end_not_done");
        }
        return base;
    }

    private final String interstitial(List<String> texts, String compact) {
        Object element$iv;
        Object element$iv2;
        Object element$iv3;
        if (texts.size() > 40 || compact.length() > 800) {
            return null;
        }
        Iterable $this$firstOrNull$iv = INTERSTITIAL_WORDS;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
        } while (!StringsKt.contains$default((CharSequence) compact, (CharSequence) element$iv, false, 2, (Object) null));
        String it2 = (String) element$iv;
        if (it2 != null) {
            return it2;
        }
        Iterable $this$firstOrNull$iv2 = INTERSTITIAL_TITLES;
        Iterator it3 = $this$firstOrNull$iv2.iterator();
        do {
            if (!it3.hasNext()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = it3.next();
        } while (!StringsKt.contains$default((CharSequence) compact, (CharSequence) element$iv2, false, 2, (Object) null));
        String title = (String) element$iv2;
        if (title == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv3 = INTERSTITIAL_CUES;
        Iterator it4 = $this$firstOrNull$iv3.iterator();
        do {
            if (!it4.hasNext()) {
                element$iv3 = null;
                break;
            }
            element$iv3 = it4.next();
        } while (!StringsKt.contains$default((CharSequence) compact, (CharSequence) element$iv3, false, 2, (Object) null));
        String it5 = (String) element$iv3;
        if (it5 != null) {
            return title + " … " + it5;
        }
        return null;
    }

    public final String apiRisk(String body) throws IOException {
        String it;
        Object objM13175constructorimpl;
        String s;
        JsonObject o;
        boolean z;
        if (body != null && (it = StringsKt.trim((CharSequence) body).toString()) != null) {
            if (!StringsKt.startsWith$default(it, "{", false, 2, (Object) null)) {
                it = null;
            }
            if (it != null) {
                String text = it;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    WebBarrier webBarrier = this;
                    JsonElement toJsonElement = Json.INSTANCE.parseToJsonElement(text);
                    objM13175constructorimpl = Result.m13175constructorimpl(toJsonElement instanceof JsonObject ? (JsonObject) toJsonElement : null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                JsonObject o2 = (JsonObject) objM13175constructorimpl;
                if (o2 == null) {
                    return null;
                }
                for (Map.Entry<String, JsonElement> entry : o2.entrySet()) {
                    String k = entry.getKey();
                    JsonElement v = entry.getValue();
                    Set<String> set = API_MESSAGE_KEYS;
                    String lowerCase = k.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (set.contains(lowerCase)) {
                        JsonPrimitive it2 = v instanceof JsonPrimitive ? (JsonPrimitive) v : null;
                        if (it2 != null) {
                            if (!it2.getIsString()) {
                                it2 = null;
                            }
                            if (it2 != null && (s = it2.getContent()) != null) {
                                CharSequence $this$filterNot$iv = s.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue($this$filterNot$iv, "toLowerCase(...)");
                                CharSequence $this$filterNotTo$iv$iv = $this$filterNot$iv;
                                Appendable destination$iv$iv = new StringBuilder();
                                for (int i = 0; i < $this$filterNotTo$iv$iv.length(); i++) {
                                    char element$iv$iv = $this$filterNotTo$iv$iv.charAt(i);
                                    if (!CharsKt.isWhitespace(element$iv$iv)) {
                                        destination$iv$iv.append(element$iv$iv);
                                    }
                                }
                                String $this$filterNot$iv2 = ((StringBuilder) destination$iv$iv).toString();
                                if ($this$filterNot$iv2.length() <= 200) {
                                    Iterable $this$any$iv = API_RISK_WORDS;
                                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                                        Iterator it3 = $this$any$iv.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Object element$iv = it3.next();
                                                o = o2;
                                                if (StringsKt.contains$default((CharSequence) $this$filterNot$iv2, (CharSequence) element$iv, false, 2, (Object) null)) {
                                                    z = true;
                                                    break;
                                                }
                                                o2 = o;
                                            } else {
                                                o = o2;
                                                z = false;
                                                break;
                                            }
                                        }
                                    } else {
                                        o = o2;
                                        z = false;
                                    }
                                    if (z) {
                                        return StringsKt.take(StringsKt.trim((CharSequence) s).toString(), 200);
                                    }
                                    o2 = o;
                                }
                            }
                        }
                        o2 = o2;
                    }
                }
                return null;
            }
        }
        return null;
    }

    private final boolean captchaFrame(String url, String pageHost) {
        Object objM13175constructorimpl;
        boolean z;
        boolean z2;
        boolean z3;
        String h = WebUrlPolicy.INSTANCE.host(url);
        if (h == null) {
            return false;
        }
        if (pageHost != null) {
            String lowerCase = pageHost.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(h, StringsKt.removePrefix(lowerCase, (CharSequence) "www."))) {
                return false;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WebBarrier webBarrier = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new URI(StringsKt.trim((CharSequence) url).toString()).getRawPath());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String path = (String) objM13175constructorimpl;
        if (path == null) {
            path = "";
        }
        Iterable $this$any$iv = CAPTCHA_HOSTS;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it.next();
                String p0 = (String) element$iv;
                if (captchaFrame$under(h, p0)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (!z) {
            Iterable $this$any$iv2 = CAPTCHA_PATHS;
            if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                Iterator it2 = $this$any$iv2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv2 = it2.next();
                    Pair pair = (Pair) element$iv2;
                    String d = (String) pair.component1();
                    String p = (String) pair.component2();
                    if (captchaFrame$under(h, d) && StringsKt.startsWith$default(path, p, false, 2, (Object) null)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                Iterable $this$any$iv3 = CAPTCHA_HOST_WORDS;
                if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
                    Iterator it3 = $this$any$iv3.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z3 = false;
                            break;
                        }
                        Object element$iv3 = it3.next();
                        String it4 = (String) element$iv3;
                        if (StringsKt.contains$default((CharSequence) h, (CharSequence) it4, false, 2, (Object) null)) {
                            z3 = true;
                            break;
                        }
                    }
                } else {
                    z3 = false;
                }
                if (!z3) {
                    return false;
                }
            }
        }
        return true;
    }

    private static final boolean captchaFrame$under(String h, String d) {
        return Intrinsics.areEqual(h, d) || StringsKt.endsWith$default(h, new StringBuilder().append(".").append(d).toString(), false, 2, (Object) null);
    }
}
