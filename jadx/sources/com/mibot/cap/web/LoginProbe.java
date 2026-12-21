package com.mibot.cap.web;

import android.util.Log;
import android.webkit.ValueCallback;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.cap.web.WebUrlPolicy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: LoginProbe.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\bJ(\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020&0*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010!\u001a\n #*\u0004\u0018\u00010\"0\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$¨\u0006+"}, d2 = {"Lcom/mibot/cap/web/LoginProbe;", "", "<init>", "()V", "LOGIN_PATH", "Lkotlin/text/Regex;", "LOGOUT_EXACT", "", "", "LOGOUT", "", "NOT_LOGOUT", "SIGN_IN", "ACCOUNT", "LOGOUT_SLACK", "", "classify", "Lcom/mibot/cap/web/LoginState;", "s", "Lcom/mibot/cap/web/LoginSignals;", "isLogout", "", "t", "loginUrl", ImagesContract.URL, "norm", "parse", "raw", "SCRIPT", "getSCRIPT", "()Ljava/lang/String;", "SCAN_BUDGET", "TAG", "worker", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ExecutorService;", "probe", "", "tab", "Lcom/mibot/cap/web/WebTab;", "onResult", "Lkotlin/Function2;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginProbe {
    private static final int LOGOUT_SLACK = 4;
    private static final int SCAN_BUDGET = 4000;
    private static final String TAG = "MikaLoginProbe";
    public static final LoginProbe INSTANCE = new LoginProbe();
    private static final Regex LOGIN_PATH = new Regex("(^|[/_.-])(log-?in|sign-?in|sign_in|logon|passport|sso|oauth|authorize|auth/login|account/login|user/login)([/_.?#-]|$)", RegexOption.IGNORE_CASE);
    private static final Set<String> LOGOUT_EXACT = SetsKt.setOf((Object[]) new String[]{"退出", "注销", "logout", "signout"});
    private static final List<String> LOGOUT = CollectionsKt.listOf((Object[]) new String[]{"退出登录", "退出账号", "安全退出", "注销登录", "log out", "sign out", "log off"});
    private static final List<String> NOT_LOGOUT = CollectionsKt.listOf((Object[]) new String[]{"说明", "帮助", "须知", "协议", "账号注销", "注销账号", "注销账户", "help", "how to", "delete account"});
    private static final List<String> SIGN_IN = CollectionsKt.listOf((Object[]) new String[]{"登录", "登入", "请登录", "立即登录", "登录/注册", "注册/登录", "登录 / 注册", "注册 / 登录", "log in", "login", "sign in", "signin", "sign in / register", "sign up / log in"});
    private static final List<String> ACCOUNT = CollectionsKt.listOf((Object[]) new String[]{"个人中心", "我的账号", "我的账户", "账号设置", "账户设置", "my account", "your account", "account settings"});
    private static final String SCRIPT = "(function(){try{\nvar out={url:location.href,pw:false,account:[],avatars:0},budget=4000;\nfunction vis(e){var r=e.getBoundingClientRect();if(r.width<2||r.height<2)return null;var c=getComputedStyle(e);return c.display!=='none'&&c.visibility!=='hidden'&&+c.opacity>0.05?r:null;}\nfunction top(e,r){return r.top+scrollY<160||!!e.closest('header,nav,[role=banner],[role=navigation]');}\nvar w=document.createTreeWalker(document.body||document.documentElement,NodeFilter.SHOW_ELEMENT),e,n=0;\nwhile((e=w.nextNode())&&n++<budget){var t=e.tagName,r;\nif(t==='INPUT'){var y=(e.getAttribute('type')||'').toLowerCase();if(y==='password'&&!out.pw&&vis(e))out.pw=true;if(y!=='submit'&&y!=='button')continue;}\nif(t==='A'||t==='BUTTON'||t==='INPUT'||e.getAttribute('role')==='button'||e.getAttribute('role')==='link'||e.getAttribute('role')==='menuitem'){\nif(out.account.length>=60)continue;var s=String(e.innerText||e.value||e.getAttribute('aria-label')||e.getAttribute('title')||'').replace(/\\s+/g,' ').trim();\nif(s&&s.length<=24&&(r=vis(e))&&top(e,r))out.account.push(s);continue;}\nif(t==='IMG'&&out.avatars<3){var k=(e.className&&typeof e.className==='string'?e.className:'')+' '+(e.getAttribute('alt')||'')+' '+(e.getAttribute('src')||'');\nif(/avatar|头像/i.test(k)&&(r=vis(e))&&top(e,r)&&!e.closest('article,li,[class*=comment],[class*=list],[class*=feed]'))out.avatars++;}}\nreturn JSON.stringify(out);}catch(x){return null;}})()";
    private static final ExecutorService worker = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.mibot.cap.web.LoginProbe$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return LoginProbe.worker$lambda$13(runnable);
        }
    });
    public static final int $stable = 8;

    private LoginProbe() {
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[LOOP:3: B:32:0x00ae->B:44:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x00d5 A[SYNTHETIC] */
    public final LoginState classify(LoginSignals s) {
        boolean logout;
        boolean account;
        Iterable $this$any$iv;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$map$iv = s.getAccount();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv.add(norm(p0));
        }
        Iterable texts = (List) destination$iv$iv;
        Iterable $this$any$iv2 = texts;
        if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
            Iterator it = $this$any$iv2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    logout = false;
                    break;
                }
                Object element$iv = it.next();
                String p1 = (String) element$iv;
                if (isLogout(p1)) {
                    logout = true;
                    break;
                }
            }
        } else {
            logout = false;
        }
        Iterable $this$any$iv3 = texts;
        if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
            account = false;
        } else {
            Iterator it2 = $this$any$iv3.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    account = false;
                    break;
                }
                Object element$iv2 = it2.next();
                String t = (String) element$iv2;
                Iterable $this$any$iv4 = ACCOUNT;
                if (($this$any$iv4 instanceof Collection) && ((Collection) $this$any$iv4).isEmpty()) {
                    $this$any$iv = $this$any$iv3;
                    z = false;
                } else {
                    Iterator it3 = $this$any$iv4.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            $this$any$iv = $this$any$iv3;
                            z = false;
                            break;
                        }
                        Object element$iv3 = it3.next();
                        String it4 = (String) element$iv3;
                        if (Intrinsics.areEqual(t, it4)) {
                            $this$any$iv = $this$any$iv3;
                        } else {
                            $this$any$iv = $this$any$iv3;
                            if (!StringsKt.startsWith$default(t, it4, false, 2, (Object) null)) {
                                z2 = false;
                            }
                            if (z2) {
                                z = true;
                                break;
                            }
                            $this$any$iv3 = $this$any$iv;
                        }
                        z2 = true;
                        if (z2) {
                            z = true;
                            break;
                        }
                        $this$any$iv3 = $this$any$iv;
                    }
                }
                if (z) {
                    account = true;
                    break;
                }
                $this$any$iv3 = $this$any$iv;
            }
        }
        Iterable $this$any$iv5 = texts;
        if (!($this$any$iv5 instanceof Collection) || !((Collection) $this$any$iv5).isEmpty()) {
            Iterator it5 = $this$any$iv5.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    z3 = false;
                    break;
                }
                Object element$iv4 = it5.next();
                if (SIGN_IN.contains((String) element$iv4)) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
        }
        boolean signIn = z3;
        if (loginUrl(s.getUrl())) {
            return LoginState.Unknown;
        }
        if (s.getPasswordVisible() && !logout) {
            return LoginState.SignedOut;
        }
        if ((!logout && !account) || signIn || s.getPasswordVisible()) {
            return (!signIn || logout || account || s.getAvatars() != 0) ? LoginState.Unknown : LoginState.SignedOut;
        }
        return LoginState.SignedIn;
    }

    private final boolean isLogout(String t) {
        boolean z;
        boolean z2;
        Iterable $this$none$iv = NOT_LOGOUT;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    String it2 = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) t, (CharSequence) it2, false, 2, (Object) null)) {
                        z = false;
                        break;
                    }
                } else {
                    z = true;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            if (LOGOUT_EXACT.contains(t)) {
                return true;
            }
            Iterable $this$any$iv = LOGOUT;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv2 = it3.next();
                        String w = (String) element$iv2;
                        if (Intrinsics.areEqual(t, w) || (StringsKt.startsWith$default(t, w, false, 2, (Object) null) && t.length() <= w.length() + 4)) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public final boolean loginUrl(String url) {
        Object objM13175constructorimpl;
        if (url == null) {
            return false;
        }
        LoginProbe loginProbe = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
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
            return false;
        }
        return LOGIN_PATH.containsMatchIn(path);
    }

    private final String norm(String t) {
        String lowerCase = StringsKt.trim((CharSequence) t).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new Regex("\\s+").replace(lowerCase, StringUtils.SPACE);
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0101  */
    public final LoginSignals parse(String raw) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Integer intOrNull;
        String content;
        try {
            Result.Companion companion = Result.INSTANCE;
            LoginProbe loginProbe = this;
            Json.Companion companion2 = Json.INSTANCE;
            if (raw == null) {
                return null;
            }
            JsonElement toJsonElement = companion2.parseToJsonElement(raw);
            JsonPrimitive jsonPrimitive = toJsonElement instanceof JsonPrimitive ? (JsonPrimitive) toJsonElement : null;
            objM13175constructorimpl = Result.m13175constructorimpl(jsonPrimitive != null ? JsonElementKt.getContentOrNull(jsonPrimitive) : null);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String inner = (String) objM13175constructorimpl;
        if (inner == null) {
            return null;
        }
        try {
            Result.Companion companion4 = Result.INSTANCE;
            LoginProbe loginProbe2 = this;
            JsonElement toJsonElement2 = Json.INSTANCE.parseToJsonElement(inner);
            objM13175constructorimpl2 = Result.m13175constructorimpl(toJsonElement2 instanceof JsonObject ? (JsonObject) toJsonElement2 : null);
        } catch (Throwable th2) {
            Result.Companion companion5 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        JsonObject o = (JsonObject) objM13175constructorimpl2;
        if (o == null) {
            return null;
        }
        Object obj = o.get((Object) ImagesContract.URL);
        JsonPrimitive jsonPrimitive2 = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        String contentOrNull = jsonPrimitive2 != null ? JsonElementKt.getContentOrNull(jsonPrimitive2) : null;
        Object obj2 = o.get((Object) "pw");
        JsonPrimitive jsonPrimitive3 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        boolean zAreEqual = jsonPrimitive3 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive3), (Object) true) : false;
        Object obj3 = o.get((Object) "account");
        JsonArray jsonArrayEmptyList = obj3 instanceof JsonArray ? (JsonArray) obj3 : null;
        if (jsonArrayEmptyList == null) {
            jsonArrayEmptyList = CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = jsonArrayEmptyList;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            JsonElement it = (JsonElement) element$iv$iv$iv;
            JsonPrimitive jsonPrimitive4 = it instanceof JsonPrimitive ? (JsonPrimitive) it : null;
            if (jsonPrimitive4 != null) {
                JsonPrimitive p = jsonPrimitive4;
                if (!p.getIsString()) {
                    jsonPrimitive4 = null;
                }
                if (jsonPrimitive4 != null) {
                    content = jsonPrimitive4.getContent();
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
        ArrayList arrayList = (List) destination$iv$iv;
        Object obj4 = o.get((Object) "avatars");
        JsonPrimitive jsonPrimitive5 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
        return new LoginSignals(contentOrNull, zAreEqual, arrayList, (jsonPrimitive5 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive5)) == null) ? 0 : intOrNull.intValue());
    }

    public final String getSCRIPT() {
        return SCRIPT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread worker$lambda$13(Runnable r) {
        Thread $this$worker_u24lambda_u2413_u24lambda_u2412 = new Thread(r, "mika-login-probe");
        $this$worker_u24lambda_u2413_u24lambda_u2412.setDaemon(true);
        return $this$worker_u24lambda_u2413_u24lambda_u2412;
    }

    public final void probe(WebTab tab, final Function2<? super String, ? super LoginState, Unit> onResult) {
        String p0;
        final String p1;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (tab.getDestroyed() || tab.getCrashed() || tab.getLoading() || (p0 = tab.getView().getUrl()) == null) {
            return;
        }
        if (!StringsKt.startsWith$default(p0, ProxyConfig.MATCH_HTTP, false, 2, (Object) null)) {
            p0 = null;
        }
        if (p0 == null || (p1 = WebUrlPolicy.INSTANCE.host(p0)) == null) {
            return;
        }
        tab.getView().evaluateJavascript(SCRIPT, new ValueCallback() { // from class: com.mibot.cap.web.LoginProbe$$ExternalSyntheticLambda2
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                LoginProbe.probe$lambda$18(p1, onResult, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void probe$lambda$18(final String $host, final Function2 $onResult, final String raw) {
        worker.execute(new Runnable() { // from class: com.mibot.cap.web.LoginProbe$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                LoginProbe.probe$lambda$18$lambda$17(raw, $host, $onResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void probe$lambda$18$lambda$17(String $raw, String $host, Function2 $onResult) {
        LoginSignals signals = INSTANCE.parse($raw);
        if (signals == null) {
            return;
        }
        String p0 = signals.getUrl();
        if (Intrinsics.areEqual(p0 != null ? WebUrlPolicy.INSTANCE.host(p0) : null, $host)) {
            LoginState state = INSTANCE.classify(signals);
            Log.i(TAG, "login probe " + $host + ": " + state);
            $onResult.invoke($host, state);
        }
    }
}
