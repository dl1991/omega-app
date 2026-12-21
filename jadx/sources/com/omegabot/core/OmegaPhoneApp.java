package com.omegabot.core;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.autofill.HintConstants;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import coil.util.Utils;
import com.mibot.cap.phone.a11y.ScreenAccessibility;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.DeviceUnlockInput;
import com.mibot.core.access.AppAccessState;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.settings.AppAccessStore;
import com.openminis.app.MinisApp;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.AgentToolDefinition;
import com.openminis.app.data.model.AgentToolParam;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.mikova.vd.MikovaDisplayManager;
import com.openminis.app.mikova.vd.MikovaVdController;
import com.openminis.app.mikova.vd.VdScreen;
import com.openminis.app.mikova.wechat.WeChatBridgeService;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.tools.ToolExecutionResult;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.json.JSONObject;

/* JADX INFO: compiled from: OmegaPhoneApp.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001CB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019J(\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\"\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050!0\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\"\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0005J\u001c\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u0002J&\u0010'\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\r2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010.\u001a\u00020/H\u0002J\u000e\u00101\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019J\n\u00102\u001a\u0004\u0018\u00010\u0005H\u0002J\u001a\u00103\u001a\u0004\u0018\u00010\u001b2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0002J\u001a\u00104\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00105\u001a\u00020\u0005H\u0002J&\u00106\u001a\u00020/2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u000208H\u0082@¢\u0006\u0002\u0010:J&\u0010;\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010+J&\u0010<\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010+J\u001c\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070!2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J&\u0010>\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010+J&\u0010?\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001eJ(\u0010A\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010*\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001eJ\u0018\u0010B\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006D"}, d2 = {"Lcom/omegabot/core/OmegaPhoneApp;", "", "<init>", "()V", "NAME", "", "MAX_NODES", "", "value", "displayId", "getDisplayId", "()I", "lastHits", "", "Lcom/omegabot/core/OmegaPhoneApp$Hit;", "CN_APPS", "", "getCN_APPS", "()Ljava/util/Map;", "SENSITIVE", "Lkotlin/text/Regex;", "definition", "Lcom/openminis/app/data/model/AgentToolDefinition;", "promptStatus", "ctx", "Landroid/content/Context;", "execute", "Lcom/openminis/app/tools/ToolExecutionResult;", "sessionId", "argsJson", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "statusText", "launcherApps", "Lkotlin/Pair;", "listApps", "resolvePackage", HintConstants.AUTOFILL_HINT_NAME, "accessDenied", "pkg", AbstractCircuitBreaker.PROPERTY_NAME, "args", "Lorg/json/JSONObject;", ChatSearchUnits.TITLE, "(Landroid/content/Context;Lorg/json/JSONObject;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "roots", "Landroid/view/accessibility/AccessibilityNodeInfo;", "a11yOff", "", "A11Y_OFF", "readScreen", "currentSensitive", "pausedIfSensitive", "findByText", "text", "gestureTap", "x", "", "y", "(Landroid/content/Context;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tap", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "screenSize", "swipe", "key", "which", "screenshot", "ok", "Hit", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaPhoneApp {
    private static final String A11Y_OFF = "A11Y_OFF: Omega 的无障碍服务没有运行，读不到屏幕、也点不了。请用户在 [功能自检](minis://settings/selfcheck) 里一键开启（有 Shizuku 时一键完成；侧载安装需先在应用信息里「允许受限设置」）。";
    private static final int MAX_NODES = 110;
    public static final String NAME = "phone_app";
    private static volatile int displayId;
    public static final OmegaPhoneApp INSTANCE = new OmegaPhoneApp();
    private static volatile List<Hit> lastHits = CollectionsKt.emptyList();
    private static final Map<String, String> CN_APPS = MapsKt.linkedMapOf(TuplesKt.to("微信", WeChatBridgeService.WECHAT_PACKAGE), TuplesKt.to("wechat", WeChatBridgeService.WECHAT_PACKAGE), TuplesKt.to("支付宝", "com.eg.android.AlipayGphone"), TuplesKt.to("alipay", "com.eg.android.AlipayGphone"), TuplesKt.to("淘宝", "com.taobao.taobao"), TuplesKt.to("天猫", "com.tmall.wireless"), TuplesKt.to("闲鱼", "com.taobao.idlefish"), TuplesKt.to("京东", "com.jingdong.app.mall"), TuplesKt.to("拼多多", "com.xunmeng.pinduoduo"), TuplesKt.to("美团", "com.sankuai.meituan"), TuplesKt.to("饿了么", "me.ele"), TuplesKt.to("大众点评", "com.dianping.v1"), TuplesKt.to("抖音", "com.ss.android.ugc.aweme"), TuplesKt.to("快手", "com.smile.gifmaker"), TuplesKt.to("今日头条", "com.ss.android.article.news"), TuplesKt.to("哔哩哔哩", "tv.danmaku.bili"), TuplesKt.to("b站", "tv.danmaku.bili"), TuplesKt.to("bilibili", "tv.danmaku.bili"), TuplesKt.to("小红书", "com.xingin.xhs"), TuplesKt.to("微博", "com.sina.weibo"), TuplesKt.to("知乎", "com.zhihu.android"), TuplesKt.to("qq", "com.tencent.mobileqq"), TuplesKt.to("qq音乐", "com.tencent.qqmusic"), TuplesKt.to("网易云音乐", "com.netease.cloudmusic"), TuplesKt.to("12306", "com.MobileTicket"), TuplesKt.to("铁路12306", "com.MobileTicket"), TuplesKt.to("携程", "ctrip.android.view"), TuplesKt.to("滴滴", "com.sdu.didi.psnger"), TuplesKt.to("高德地图", "com.autonavi.minimap"), TuplesKt.to("百度地图", "com.baidu.BaiduMap"), TuplesKt.to("钉钉", "com.alibaba.android.rimet"), TuplesKt.to("飞书", "com.ss.android.lark"), TuplesKt.to("企业微信", "com.tencent.wework"), TuplesKt.to("云闪付", "com.unionpay"), TuplesKt.to("招商银行", "cmb.pb"), TuplesKt.to("工商银行", "com.icbc"), TuplesKt.to("建设银行", "com.chinamworld.main"), TuplesKt.to("设置", "com.android.settings"), TuplesKt.to(Routes.SETTINGS, "com.android.settings"), TuplesKt.to("chrome", "com.android.chrome"), TuplesKt.to("浏览器", "com.android.chrome"));
    private static final Regex SENSITIVE = new Regex("(确认支付|立即支付|确认付款|付款码|收款码|支付密码|输入密码|请输入密码|验证码|短信验证|校验码|动态码|人脸识别|刷脸|指纹|转账|收银台|pay now|payment|verification code|one-time code|otp|enter password)", RegexOption.IGNORE_CASE);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPhoneApp$key$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaPhoneApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPhoneApp", f = "OmegaPhoneApp.kt", i = {0, 0, 0, 0}, l = {451}, m = "key", n = {"this", "ctx", "which", ChatSearchUnits.TITLE}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return OmegaPhoneApp.this.key(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPhoneApp$open$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaPhoneApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPhoneApp", f = "OmegaPhoneApp.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {208, 211, 226}, m = AbstractCircuitBreaker.PROPERTY_NAME, n = {"this", "ctx", ChatSearchUnits.TITLE, "pkg", "screen", "this", "ctx", ChatSearchUnits.TITLE, "pkg", "screen", "this", "ctx", ChatSearchUnits.TITLE, "pkg", AppsAfterTask.KEY_NOTE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C13531 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C13531(Continuation<? super C13531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPhoneApp.this.open(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPhoneApp$screenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaPhoneApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPhoneApp", f = "OmegaPhoneApp.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {458, 461}, m = "screenshot", n = {"this", "ctx", "sessionId", ChatSearchUnits.TITLE, "id", "this", "ctx", "sessionId", ChatSearchUnits.TITLE, "id"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class C13541 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13541(Continuation<? super C13541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPhoneApp.this.screenshot(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPhoneApp$swipe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaPhoneApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPhoneApp", f = "OmegaPhoneApp.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {429, 437}, m = "swipe", n = {"this", "ctx", "args", ChatSearchUnits.TITLE, "this", "ctx", "args", ChatSearchUnits.TITLE}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C13551 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13551(Continuation<? super C13551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPhoneApp.this.swipe(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPhoneApp$tap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaPhoneApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPhoneApp", f = "OmegaPhoneApp.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {370, 375, 381}, m = "tap", n = {"this", "ctx", ChatSearchUnits.TITLE, "hit", "this", "ctx", "args", ChatSearchUnits.TITLE, "this", "ctx", ChatSearchUnits.TITLE, "how"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    static final class C13561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13561(Continuation<? super C13561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPhoneApp.this.tap(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPhoneApp$type$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaPhoneApp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPhoneApp", f = "OmegaPhoneApp.kt", i = {0, 0, 0, 0}, l = {405}, m = ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, n = {"this", "ctx", ChatSearchUnits.TITLE, "text"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C13571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C13571(Continuation<? super C13571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPhoneApp.this.type(null, null, null, this);
        }
    }

    private OmegaPhoneApp() {
    }

    public final int getDisplayId() {
        return displayId;
    }

    /* JADX INFO: compiled from: OmegaPhoneApp.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/omegabot/core/OmegaPhoneApp$Hit;", "", "index", "", "bounds", "Landroid/graphics/Rect;", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "editable", "", "<init>", "(ILandroid/graphics/Rect;Landroid/view/accessibility/AccessibilityNodeInfo;Z)V", "getIndex", "()I", "getBounds", "()Landroid/graphics/Rect;", "getNode", "()Landroid/view/accessibility/AccessibilityNodeInfo;", "getEditable", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class Hit {
        private final Rect bounds;
        private final boolean editable;
        private final int index;
        private final AccessibilityNodeInfo node;

        public static /* synthetic */ Hit copy$default(Hit hit, int i, Rect rect, AccessibilityNodeInfo accessibilityNodeInfo, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = hit.index;
            }
            if ((i2 & 2) != 0) {
                rect = hit.bounds;
            }
            if ((i2 & 4) != 0) {
                accessibilityNodeInfo = hit.node;
            }
            if ((i2 & 8) != 0) {
                z = hit.editable;
            }
            return hit.copy(i, rect, accessibilityNodeInfo, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Rect getBounds() {
            return this.bounds;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final AccessibilityNodeInfo getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getEditable() {
            return this.editable;
        }

        public final Hit copy(int index, Rect bounds, AccessibilityNodeInfo node, boolean editable) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            Intrinsics.checkNotNullParameter(node, "node");
            return new Hit(index, bounds, node, editable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hit)) {
                return false;
            }
            Hit hit = (Hit) other;
            return this.index == hit.index && Intrinsics.areEqual(this.bounds, hit.bounds) && Intrinsics.areEqual(this.node, hit.node) && this.editable == hit.editable;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.index) * 31) + this.bounds.hashCode()) * 31) + this.node.hashCode()) * 31) + Boolean.hashCode(this.editable);
        }

        public String toString() {
            return "Hit(index=" + this.index + ", bounds=" + this.bounds + ", node=" + this.node + ", editable=" + this.editable + ")";
        }

        public Hit(int index, Rect bounds, AccessibilityNodeInfo node, boolean editable) {
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            Intrinsics.checkNotNullParameter(node, "node");
            this.index = index;
            this.bounds = bounds;
            this.node = node;
            this.editable = editable;
        }

        public final Rect getBounds() {
            return this.bounds;
        }

        public final boolean getEditable() {
            return this.editable;
        }

        public final int getIndex() {
            return this.index;
        }

        public final AccessibilityNodeInfo getNode() {
            return this.node;
        }
    }

    public final Map<String, String> getCN_APPS() {
        return CN_APPS;
    }

    public final AgentToolDefinition definition() {
        return new AgentToolDefinition(NAME, "Operate apps on the user's own phone (操控手机): open an app, read its screen, tap, type, swipe, go back, take a screenshot. Every action returns the screen content afterwards as a numbered list of on-screen elements, so work in a loop: open → read → act (tap by `index` or `text`) → check the returned screen → next action; use `screenshot` when the list is empty or unclear (canvas, WebView, images). `open` runs the app on an off-screen Omega virtual display by default (does not disturb the user); it falls back to the main screen when no virtual display can host the app. These are the user's own, already-logged-in apps and accounts: reading their own messages, orders, balances or settings there is the user's own data, not a third-party action. If the result says PAUSED_SENSITIVE (payment, password or verification-code screen), stop and ask the user; only continue with confirmed=true after they say so, and never invent a code or password. If it says A11Y_OFF, give the user the link [开启无障碍](minis://settings/selfcheck) and stop.", MapsKt.mapOf(TuplesKt.to(DshToolRegistry.TITLE, new AgentToolParam("string", "A concise 5-10 word summary shown to the user, in the user's language (e.g. '打开微信读取未读消息').", null, null, 12, null)), TuplesKt.to("action", new AgentToolParam("string", "open | read | tap | type | swipe | back | home | screenshot | list_apps | status | close_display", CollectionsKt.listOf((Object[]) new String[]{AbstractCircuitBreaker.PROPERTY_NAME, "read", "tap", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "swipe", "back", "home", "screenshot", "list_apps", NotificationCompat.CATEGORY_STATUS, "close_display"}), null, 8, null)), TuplesKt.to(KnowledgeIndex.APP, new AgentToolParam("string", "action=open: app name (中文名 like 微信/支付宝/设置, or English) or package name.", null, null, 12, null)), TuplesKt.to("display", new AgentToolParam("string", "action=open: 'virtual' (default, off-screen) or 'main' (the screen the user sees).", CollectionsKt.listOf((Object[]) new String[]{"virtual", "main"}), null, 8, null)), TuplesKt.to("index", new AgentToolParam("integer", "tap/type: the [n] number of an element from the last screen list.", null, null, 12, null)), TuplesKt.to("text", new AgentToolParam("string", "tap: visible text or description of the element to tap (exact match first, then contains). type: the text to enter.", null, null, 12, null)), TuplesKt.to("target", new AgentToolParam("string", "type only: text/hint of the input field to type into (default: the focused or first input field).", null, null, 12, null)), TuplesKt.to("x", new AgentToolParam("integer", "tap: x pixel coordinate (only when no element fits).", null, null, 12, null)), TuplesKt.to("y", new AgentToolParam("integer", "tap: y pixel coordinate.", null, null, 12, null)), TuplesKt.to("direction", new AgentToolParam("string", "swipe: up | down | left | right (up = scroll the content down to see more).", CollectionsKt.listOf((Object[]) new String[]{"up", "down", "left", "right"}), null, 8, null)), TuplesKt.to("confirmed", new AgentToolParam("boolean", "Only after the user explicitly agreed to continue on a payment / password / verification-code screen.", null, null, 12, null))), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "action"}), CollectionsKt.listOf((Object[]) new String[]{DshToolRegistry.TITLE, "action", KnowledgeIndex.APP, "display", "index", "text", "target", "x", "y", "direction", "confirmed"}));
    }

    public final String promptStatus(Context ctx) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        MikovaDisplayManager vdManager;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        boolean z = true;
        Object obj = false;
        boolean a11y = MinisAccessibilityService.INSTANCE.getInstance() != null;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaPhoneApp omegaPhoneApp = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(ShizukuManager.INSTANCE.isReady()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = obj;
        }
        boolean shizuku = ((Boolean) objM13175constructorimpl).booleanValue();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OmegaPhoneApp omegaPhoneApp2 = this;
            Context applicationContext = ctx.getApplicationContext();
            MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
            if (minisApp == null || (vdManager = minisApp.getVdManager()) == null || !vdManager.shellAvailable()) {
                z = false;
            }
            objM13175constructorimpl2 = Result.m13175constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        boolean vd = ((Boolean) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? false : objM13175constructorimpl2)).booleanValue();
        return "accessibility=" + (a11y ? "on" : "OFF") + ", shizuku=" + (shizuku ? "ready" : BooleanUtils.NO) + ", virtual display for third-party apps=" + (vd ? BooleanUtils.YES : "no (open falls back to the main screen)");
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPhoneApp$execute$2, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaPhoneApp.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/tools/ToolExecutionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPhoneApp$execute$2", f = "OmegaPhoneApp.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5}, l = {TarConstants.PREFIXLEN_XSTAR, 133, 134, 135, 136, 137}, m = "invokeSuspend", n = {ChatSearchUnits.TITLE, "action", ChatSearchUnits.TITLE, "action", ChatSearchUnits.TITLE, "action", ChatSearchUnits.TITLE, "action", ChatSearchUnits.TITLE, "action", ChatSearchUnits.TITLE, "action"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ToolExecutionResult>, Object> {
        final /* synthetic */ String $argsJson;
        final /* synthetic */ Context $ctx;
        final /* synthetic */ String $sessionId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$ctx = context;
            this.$sessionId = str;
            this.$argsJson = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$ctx, this.$sessionId, this.$argsJson, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ToolExecutionResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0225 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:101:0x0226  */
        /* JADX WARN: Code restructure failed: missing block: B:127:0x02a9, code lost:
        
            if (r6.equals("scroll") == false) goto L128;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Not initialized variable reg: 4, insn: 0x0086: MOVE (r19 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY] A[D('title' java.lang.String)]), block:B:25:0x0086 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String action;
            Throwable th;
            String title;
            String title2;
            Object $result;
            Object objM13175constructorimpl;
            String action2;
            Object $result2;
            String title3;
            Object $result3;
            Object objKey;
            Object $result4;
            Object $result5;
            Object $result6;
            Object $result7;
            MikovaDisplayManager vdManager;
            ToolExecutionResult toolExecutionResult;
            Object $result8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            $result = obj;
                            String str = this.$argsJson;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                String str2 = str;
                                if (StringsKt.isBlank(str2)) {
                                    str2 = "{}";
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(str2));
                            } catch (Throwable th2) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                                objM13175constructorimpl = new JSONObject();
                            }
                            JSONObject args = (JSONObject) objM13175constructorimpl;
                            String str3 = "操控手机";
                            String strOptString = args.optString(DshToolRegistry.TITLE, "操控手机");
                            if (!StringsKt.isBlank(strOptString)) {
                                str3 = strOptString;
                            }
                            String title4 = str3;
                            String strOptString2 = args.optString("action", "read");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            action2 = strOptString2.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(action2, "toLowerCase(...)");
                            Context app = this.$ctx.getApplicationContext();
                            try {
                                switch (action2.hashCode()) {
                                    case -1224637069:
                                        if (action2.equals("list_apps")) {
                                            OmegaPhoneApp omegaPhoneApp = OmegaPhoneApp.INSTANCE;
                                            OmegaPhoneApp omegaPhoneApp2 = OmegaPhoneApp.INSTANCE;
                                            Intrinsics.checkNotNull(app);
                                            String strListApps = omegaPhoneApp2.listApps(app);
                                            Intrinsics.checkNotNull(title4);
                                            return omegaPhoneApp.ok(strListApps, title4);
                                        }
                                        String str4 = "Unknown action '" + action2 + "'.";
                                        Intrinsics.checkNotNull(title4);
                                        return new ToolExecutionResult(str4, false, null, null, title4, null, null, null, false, 492, null);
                                    case -907680051:
                                        break;
                                    case -892481550:
                                        if (!action2.equals(NotificationCompat.CATEGORY_STATUS)) {
                                            String str5 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str5, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp3 = OmegaPhoneApp.INSTANCE;
                                        OmegaPhoneApp omegaPhoneApp4 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        String strStatusText = omegaPhoneApp4.statusText(app);
                                        Intrinsics.checkNotNull(title4);
                                        return omegaPhoneApp3.ok(strStatusText, title4);
                                    case -416447130:
                                        if (!action2.equals("screenshot")) {
                                            String str6 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str6, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp5 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        String str7 = this.$sessionId;
                                        Intrinsics.checkNotNull(title4);
                                        this.L$0 = title4;
                                        this.L$1 = action2;
                                        this.label = 6;
                                        Object objScreenshot = omegaPhoneApp5.screenshot(app, str7, title4, this);
                                        if (objScreenshot == $result8) {
                                            return $result8;
                                        }
                                        $result2 = objScreenshot;
                                        title3 = title4;
                                        toolExecutionResult = (ToolExecutionResult) $result2;
                                        return toolExecutionResult;
                                    case 114595:
                                        if (!action2.equals("tap")) {
                                            String str8 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str8, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp6 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        Intrinsics.checkNotNull(title4);
                                        this.L$0 = title4;
                                        this.L$1 = action2;
                                        this.label = 2;
                                        Object objTap = omegaPhoneApp6.tap(app, args, title4, this);
                                        if (objTap == $result8) {
                                            return $result8;
                                        }
                                        $result3 = objTap;
                                        title3 = title4;
                                        toolExecutionResult = (ToolExecutionResult) $result3;
                                        return toolExecutionResult;
                                    case 3015911:
                                        if (!action2.equals("back")) {
                                            String str9 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str9, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp7 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        Intrinsics.checkNotNull(title4);
                                        this.L$0 = title4;
                                        this.L$1 = action2;
                                        this.label = 5;
                                        objKey = omegaPhoneApp7.key(app, action2, title4, this);
                                        if (objKey == $result8) {
                                            return $result8;
                                        }
                                        $result4 = objKey;
                                        title3 = title4;
                                        toolExecutionResult = (ToolExecutionResult) $result4;
                                        return toolExecutionResult;
                                    case 3208415:
                                        if (!action2.equals("home")) {
                                            String str10 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str10, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp8 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        Intrinsics.checkNotNull(title4);
                                        this.L$0 = title4;
                                        this.L$1 = action2;
                                        this.label = 5;
                                        objKey = omegaPhoneApp8.key(app, action2, title4, this);
                                        if (objKey == $result8) {
                                            return $result8;
                                        }
                                        $result4 = objKey;
                                        title3 = title4;
                                        toolExecutionResult = (ToolExecutionResult) $result4;
                                        return toolExecutionResult;
                                    case 3417674:
                                        if (!action2.equals(AbstractCircuitBreaker.PROPERTY_NAME)) {
                                            String str11 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str11, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp9 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        Intrinsics.checkNotNull(title4);
                                        this.L$0 = title4;
                                        this.L$1 = action2;
                                        this.label = 1;
                                        Object objOpen = omegaPhoneApp9.open(app, args, title4, this);
                                        if (objOpen == $result8) {
                                            return $result8;
                                        }
                                        $result5 = objOpen;
                                        title3 = title4;
                                        toolExecutionResult = (ToolExecutionResult) $result5;
                                        return toolExecutionResult;
                                    case 3496342:
                                        if (!action2.equals("read")) {
                                            String str12 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str12, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp10 = OmegaPhoneApp.INSTANCE;
                                        OmegaPhoneApp omegaPhoneApp11 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        String screen = omegaPhoneApp11.readScreen(app);
                                        Intrinsics.checkNotNull(title4);
                                        return omegaPhoneApp10.ok(screen, title4);
                                    case 3575610:
                                        if (!action2.equals(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY)) {
                                            String str13 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str13, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp12 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        Intrinsics.checkNotNull(title4);
                                        this.L$0 = title4;
                                        this.L$1 = action2;
                                        this.label = 3;
                                        Object objType = omegaPhoneApp12.type(app, args, title4, this);
                                        if (objType == $result8) {
                                            return $result8;
                                        }
                                        $result6 = objType;
                                        title3 = title4;
                                        toolExecutionResult = (ToolExecutionResult) $result6;
                                        return toolExecutionResult;
                                    case 109854522:
                                        if (!action2.equals("swipe")) {
                                            String str14 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str14, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        OmegaPhoneApp omegaPhoneApp13 = OmegaPhoneApp.INSTANCE;
                                        Intrinsics.checkNotNull(app);
                                        Intrinsics.checkNotNull(title4);
                                        this.L$0 = title4;
                                        this.L$1 = action2;
                                        this.label = 4;
                                        Object objSwipe = omegaPhoneApp13.swipe(app, args, title4, this);
                                        if (objSwipe == $result8) {
                                            return $result8;
                                        }
                                        $result7 = objSwipe;
                                        title3 = title4;
                                        toolExecutionResult = (ToolExecutionResult) $result7;
                                        return toolExecutionResult;
                                    case 922297723:
                                        if (!action2.equals("close_display")) {
                                            String str15 = "Unknown action '" + action2 + "'.";
                                            Intrinsics.checkNotNull(title4);
                                            return new ToolExecutionResult(str15, false, null, null, title4, null, null, null, false, 492, null);
                                        }
                                        int id = OmegaPhoneApp.INSTANCE.getDisplayId();
                                        if (id != 0) {
                                            try {
                                                Result.Companion companion3 = Result.INSTANCE;
                                                Unit unit = null;
                                                MinisApp minisApp = app instanceof MinisApp ? (MinisApp) app : null;
                                                if (minisApp != null && (vdManager = minisApp.getVdManager()) != null) {
                                                    vdManager.close(id);
                                                    unit = Unit.INSTANCE;
                                                }
                                                Result.m13175constructorimpl(unit);
                                            } catch (Throwable th3) {
                                                Result.Companion companion4 = Result.INSTANCE;
                                                Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                            }
                                            break;
                                        }
                                        OmegaPhoneApp omegaPhoneApp14 = OmegaPhoneApp.INSTANCE;
                                        OmegaPhoneApp.displayId = 0;
                                        OmegaPhoneApp omegaPhoneApp15 = OmegaPhoneApp.INSTANCE;
                                        String str16 = "已关闭虚拟屏 " + id + "，之后的操作作用于主屏。";
                                        Intrinsics.checkNotNull(title4);
                                        return omegaPhoneApp15.ok(str16, title4);
                                    default:
                                        String str17 = "Unknown action '" + action2 + "'.";
                                        Intrinsics.checkNotNull(title4);
                                        return new ToolExecutionResult(str17, false, null, null, title4, null, null, null, false, 492, null);
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                $result8 = $result;
                                title = title4;
                                action = action2;
                                Throwable t = th;
                                if (t instanceof CancellationException) {
                                    throw t;
                                }
                                String str18 = "phone_app " + action + " failed: " + t.getClass().getSimpleName() + ": " + t.getMessage();
                                Intrinsics.checkNotNull(title);
                                return new ToolExecutionResult(str18, false, null, null, title, null, null, null, false, 492, null);
                            }
                            break;
                        case 1:
                            $result5 = obj;
                            String action3 = (String) this.L$1;
                            title3 = (String) this.L$0;
                            ResultKt.throwOnFailure($result5);
                            action2 = action3;
                            $result = $result5;
                            toolExecutionResult = (ToolExecutionResult) $result5;
                            return toolExecutionResult;
                        case 2:
                            $result3 = obj;
                            String action4 = (String) this.L$1;
                            title3 = (String) this.L$0;
                            ResultKt.throwOnFailure($result3);
                            action2 = action4;
                            $result = $result3;
                            toolExecutionResult = (ToolExecutionResult) $result3;
                            return toolExecutionResult;
                        case 3:
                            $result6 = obj;
                            String action5 = (String) this.L$1;
                            title3 = (String) this.L$0;
                            ResultKt.throwOnFailure($result6);
                            action2 = action5;
                            $result = $result6;
                            toolExecutionResult = (ToolExecutionResult) $result6;
                            return toolExecutionResult;
                        case 4:
                            $result7 = obj;
                            String action6 = (String) this.L$1;
                            title3 = (String) this.L$0;
                            ResultKt.throwOnFailure($result7);
                            action2 = action6;
                            $result = $result7;
                            toolExecutionResult = (ToolExecutionResult) $result7;
                            return toolExecutionResult;
                        case 5:
                            $result4 = obj;
                            String action7 = (String) this.L$1;
                            title3 = (String) this.L$0;
                            ResultKt.throwOnFailure($result4);
                            action2 = action7;
                            $result = $result4;
                            toolExecutionResult = (ToolExecutionResult) $result4;
                            return toolExecutionResult;
                        case 6:
                            $result2 = obj;
                            String action8 = (String) this.L$1;
                            title3 = (String) this.L$0;
                            ResultKt.throwOnFailure($result2);
                            action2 = action8;
                            $result = $result2;
                            toolExecutionResult = (ToolExecutionResult) $result2;
                            return toolExecutionResult;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th5) {
                    th = th5;
                    title = title2;
                }
            } catch (Throwable th6) {
                $result8 = $result;
                action = action2;
                String str19 = title3;
                th = th6;
                title = str19;
            }
        }
    }

    public final Object execute(Context ctx, String sessionId, String argsJson, Continuation<? super ToolExecutionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new AnonymousClass2(ctx, sessionId, argsJson, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String statusText(Context ctx) {
        Object objM13175constructorimpl;
        State<List<VdScreen>> screens;
        List<VdScreen> listEmptyList = null;
        MinisApp minisApp = ctx instanceof MinisApp ? (MinisApp) ctx : null;
        MikovaDisplayManager mgr = minisApp != null ? minisApp.getVdManager() : null;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaPhoneApp omegaPhoneApp = this;
            if (mgr != null && (screens = mgr.getScreens()) != null) {
                listEmptyList = screens.getValue();
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            objM13175constructorimpl = Result.m13175constructorimpl(CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, new Function1() { // from class: com.omegabot.core.OmegaPhoneApp$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OmegaPhoneApp.statusText$lambda$3$lambda$2((VdScreen) obj);
                }
            }, 31, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "";
        }
        String screens2 = (String) objM13175constructorimpl;
        return "phone_app status: " + promptStatus(ctx) + "; current display=" + displayId + "; virtual displays=[" + screens2 + "]; android=" + Build.VERSION.SDK_INT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence statusText$lambda$3$lambda$2(VdScreen it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDisplayId() + "(" + it.getBackend() + ")";
    }

    private final List<Pair<String, String>> launcherApps(Context ctx) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaPhoneApp omegaPhoneApp = this;
            PackageManager pm = ctx.getPackageManager();
            Intent i = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
            Intrinsics.checkNotNullExpressionValue(i, "addCategory(...)");
            Iterable iterableQueryIntentActivities = pm.queryIntentActivities(i, 0);
            Intrinsics.checkNotNullExpressionValue(iterableQueryIntentActivities, "queryIntentActivities(...)");
            Iterable $this$map$iv = iterableQueryIntentActivities;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ResolveInfo it = (ResolveInfo) item$iv$iv;
                destination$iv$iv.add(TuplesKt.to(it.loadLabel(pm).toString(), it.activityInfo.packageName));
            }
            Iterable $this$distinctBy$iv = (List) destination$iv$iv;
            HashSet set$iv = new HashSet();
            ArrayList list$iv = new ArrayList();
            for (Object e$iv : $this$distinctBy$iv) {
                if (set$iv.add((String) ((Pair) e$iv).getSecond())) {
                    list$iv.add(e$iv);
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(list$iv);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        return (List) objM13175constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String listApps(Context ctx) {
        Iterable $this$sortedBy$iv = launcherApps(ctx);
        List apps = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.omegabot.core.OmegaPhoneApp$listApps$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it = (Pair) t;
                String str = (String) it.getFirst();
                Pair it2 = (Pair) t2;
                return ComparisonsKt.compareValues(str, (String) it2.getFirst());
            }
        });
        return "Installed launcher apps (" + apps.size() + "):\n" + CollectionsKt.joinToString$default(CollectionsKt.take(apps, 250), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.omegabot.core.OmegaPhoneApp$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaPhoneApp.listApps$lambda$8((Pair) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence listApps$lambda$8(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFirst() + " = " + it.getSecond();
    }

    public final String resolvePackage(Context ctx, String name) {
        Object element$iv;
        Object element$iv2;
        Object element$iv3;
        Map.Entry it;
        Pair it2;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(name, "name");
        String q = StringsKt.trim((CharSequence) name).toString();
        if (q.length() == 0) {
            return null;
        }
        PackageManager pm = ctx.getPackageManager();
        if (StringsKt.contains$default((CharSequence) q, '.', false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) q, ' ', false, 2, (Object) null) && resolvePackage$installed(pm, q)) {
            return q;
        }
        Map<String, String> map = CN_APPS;
        String lowerCase = q.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String it3 = map.get(lowerCase);
        if (it3 != null && resolvePackage$installed(pm, it3)) {
            return it3;
        }
        Iterable iterableLauncherApps = launcherApps(ctx);
        Iterable $this$firstOrNull$iv = iterableLauncherApps;
        Iterator it4 = $this$firstOrNull$iv.iterator();
        do {
            if (!it4.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it4.next();
        } while (!StringsKt.equals((String) ((Pair) element$iv).getFirst(), q, true));
        Pair it5 = (Pair) element$iv;
        if (it5 != null) {
            return (String) it5.getSecond();
        }
        Iterable $this$firstOrNull$iv2 = iterableLauncherApps;
        Iterator it6 = $this$firstOrNull$iv2.iterator();
        do {
            if (!it6.hasNext()) {
                element$iv2 = null;
                break;
            }
            element$iv2 = it6.next();
            it2 = (Pair) element$iv2;
        } while (!(StringsKt.contains((CharSequence) it2.getFirst(), (CharSequence) q, true) || (StringsKt.contains((CharSequence) q, (CharSequence) it2.getFirst(), true) && ((String) it2.getFirst()).length() >= 2)));
        Pair it7 = (Pair) element$iv2;
        if (it7 != null) {
            return (String) it7.getSecond();
        }
        Iterable $this$firstOrNull$iv3 = CN_APPS.entrySet();
        Iterator it8 = $this$firstOrNull$iv3.iterator();
        do {
            if (!it8.hasNext()) {
                element$iv3 = null;
                break;
            }
            element$iv3 = it8.next();
            it = (Map.Entry) element$iv3;
        } while (!(StringsKt.contains((CharSequence) q, (CharSequence) it.getKey(), true) && resolvePackage$installed(pm, (String) it.getValue())));
        Map.Entry it9 = (Map.Entry) element$iv3;
        if (it9 != null) {
            return (String) it9.getValue();
        }
        return null;
    }

    private static final boolean resolvePackage$installed(PackageManager pm, String p) {
        Object objM13175constructorimpl;
        OmegaPhoneApp omegaPhoneApp = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            pm.getPackageInfo(p, 0);
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    private final String accessDenied(Context ctx, String pkg) {
        Object objM13175constructorimpl;
        AppAccessStore appAccess;
        String str = pkg;
        if ((str == null || StringsKt.isBlank(str)) || Intrinsics.areEqual(pkg, ctx.getPackageName())) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaPhoneApp omegaPhoneApp = this;
            MinisApp minisApp = ctx instanceof MinisApp ? (MinisApp) ctx : null;
            objM13175constructorimpl = Result.m13175constructorimpl((minisApp == null || (appAccess = minisApp.getAppAccess()) == null) ? null : appAccess.current());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        AppAccessState st = (AppAccessState) objM13175constructorimpl;
        if (st == null || st.denial(pkg) == null) {
            return null;
        }
        return "APP_BLOCKED: 用户在「我的 › 权限与自动化 › 应用接入」里禁止了 Omega 操作 " + pkg + "。告诉用户这一点；不要换别的方式绕过。";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:104:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:118:0x0327 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0329  */
    /* JADX WARN: Code duplicated, block: B:123:0x0373 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:124:0x0374  */
    /* JADX WARN: Code duplicated, block: B:128:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:130:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:131:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:138:0x0282 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x02b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x03cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x03b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0194  */
    /* JADX WARN: Code duplicated, block: B:68:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x01df  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0205 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0206  */
    /* JADX WARN: Code duplicated, block: B:85:0x023c  */
    /* JADX WARN: Code duplicated, block: B:86:0x025b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0273  */
    /* JADX WARN: Code duplicated, block: B:92:0x027c  */
    /*  JADX ERROR: JadxRuntimeException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v38 'element$iv'  java.lang.Object, still in use, count: 2, list:
          (r0v38 'element$iv' java.lang.Object) from 0x0190: PHI (r0 I:??) = (r0v19 'element$iv' java.lang.Object), (r0v38 'element$iv' java.lang.Object) binds: [B:57:0x018f, B:150:0x0190] A[DONT_GENERATE, DONT_INLINE]
          (r0v38 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x017b: CHECK_CAST (com.openminis.app.mikova.vd.VdScreen) (r0v38 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.processIfRequested(IfRegionVisitor.java:36)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:56)
        */
    public final java.lang.Object open(android.content.Context r38, org.json.JSONObject r39, java.lang.String r40, kotlin.coroutines.Continuation<? super com.openminis.app.tools.ToolExecutionResult> r41) {
        /*
            Method dump skipped, instruction units count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.core.OmegaPhoneApp.open(android.content.Context, org.json.JSONObject, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00de A[SYNTHETIC] */
    private final List<AccessibilityNodeInfo> roots(Context ctx) {
        ScreenAccessibility svc;
        Object objM13175constructorimpl;
        boolean z;
        boolean z2;
        int id = displayId;
        if (id != 0) {
            if (Build.VERSION.SDK_INT >= 30 && (svc = ScreenAccessibility.INSTANCE.getInstance().getValue()) != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    OmegaPhoneApp omegaPhoneApp = this;
                    Iterable $this$mapNotNull$iv = svc.windowsOn(id);
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                        AccessibilityWindowInfo it = (AccessibilityWindowInfo) element$iv$iv$iv;
                        AccessibilityNodeInfo root = it.getRoot();
                        if (root != null) {
                            destination$iv$iv.add(root);
                        }
                    }
                    objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                List listEmptyList = CollectionsKt.emptyList();
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = listEmptyList;
                }
                return (List) objM13175constructorimpl;
            }
            return CollectionsKt.emptyList();
        }
        MinisAccessibilityService svc2 = MinisAccessibilityService.INSTANCE.getInstance();
        if (svc2 == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList out = new ArrayList();
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OmegaPhoneApp omegaPhoneApp2 = this;
            Iterable windows = svc2.getWindows();
            if (windows == null) {
                windows = CollectionsKt.emptyList();
            }
            Iterable $this$filter$iv = windows;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                AccessibilityWindowInfo it2 = (AccessibilityWindowInfo) element$iv$iv;
                if (it2.getType() != 4) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            Iterable ws = (List) destination$iv$iv2;
            Iterable $this$sortedBy$iv = ws;
            Iterable $this$forEach$iv = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.omegabot.core.OmegaPhoneApp$roots$lambda$30$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    AccessibilityWindowInfo it3 = (AccessibilityWindowInfo) t;
                    AccessibilityWindowInfo it4 = (AccessibilityWindowInfo) t2;
                    return ComparisonsKt.compareValues(Integer.valueOf(it3.getType() == 1 ? 0 : 1), Integer.valueOf(it4.getType() != 1 ? 1 : 0));
                }
            });
            for (Object element$iv : $this$forEach$iv) {
                AccessibilityWindowInfo w = (AccessibilityWindowInfo) element$iv;
                AccessibilityNodeInfo p0 = w.getRoot();
                if (p0 != null) {
                    out.add(p0);
                }
            }
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (out.isEmpty()) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                OmegaPhoneApp omegaPhoneApp3 = this;
                AccessibilityNodeInfo p1 = svc2.getRootInActiveWindow();
                Result.m13175constructorimpl(p1 != null ? Boolean.valueOf(out.add(p1)) : null);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
        }
        ArrayList $this$filter$iv2 = out;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            AccessibilityNodeInfo it3 = (AccessibilityNodeInfo) element$iv$iv2;
            CharSequence packageName = it3.getPackageName();
            if (Intrinsics.areEqual(packageName != null ? packageName.toString() : null, ctx.getPackageName())) {
                z = true;
                if (out.size() != 1) {
                    z2 = false;
                }
                if (z2) {
                    destination$iv$iv3.add(element$iv$iv2);
                }
            } else {
                z = true;
            }
            z2 = z;
            if (z2) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        return (List) destination$iv$iv3;
    }

    private final boolean a11yOff() {
        return MinisAccessibilityService.INSTANCE.getInstance() == null && ScreenAccessibility.INSTANCE.getInstance().getValue() == null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String readScreen(Context ctx) {
        String it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (a11yOff()) {
            return A11Y_OFF;
        }
        List<AccessibilityNodeInfo> listRoots = roots(ctx);
        if (listRoots.isEmpty()) {
            return "SCREEN(display=" + displayId + "): 读不到窗口（应用可能还在加载，或这是一块没有内容的虚拟屏）。可以稍后 read 或用 screenshot。";
        }
        ArrayList hits = new ArrayList();
        ArrayList lines = new ArrayList();
        Ref.ObjectRef sensitive = new Ref.ObjectRef();
        LinkedHashSet pkgs = new LinkedHashSet();
        List<AccessibilityNodeInfo> $this$forEach$iv = listRoots;
        for (Object element$iv : $this$forEach$iv) {
            readScreen$walk(hits, pkgs, sensitive, lines, (AccessibilityNodeInfo) element$iv, 0);
        }
        lastHits = hits;
        int i = displayId;
        LinkedHashSet $this$filter$iv = pkgs;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            List<AccessibilityNodeInfo> list = listRoots;
            if (!Intrinsics.areEqual((String) element$iv$iv, DeviceUnlockInput.SYSTEM_UI)) {
                destination$iv$iv.add(element$iv$iv);
            }
            listRoots = list;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take((List) destination$iv$iv, 2), null, null, null, 0, null, null, 63, null);
        if (strJoinToString$default.length() == 0) {
            strJoinToString$default = "?";
        }
        String head = "SCREEN(display=" + i + ", app=" + ((Object) strJoinToString$default) + ReadableCore.listSeparatorKey + hits.size() + " elements; flags c=clickable e=input s=scrollable):";
        String it2 = (String) sensitive.element;
        if (it2 == null || (it = "\n⚠ SENSITIVE screen detected (「" + it2 + "」): before tapping or typing here, stop and ask the user (PAUSED_SENSITIVE).") == null) {
            it = "";
        }
        String strJoinToString$default2 = CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null);
        if (strJoinToString$default2.length() == 0) {
            strJoinToString$default2 = "(no readable elements — try screenshot)";
        }
        return head + StringUtils.LF + ((Object) strJoinToString$default2) + it;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0226  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f7  */
    /* JADX WARN: Type inference failed for: r5v20, types: [T, java.lang.String] */
    private static final void readScreen$walk(ArrayList<Hit> arrayList, LinkedHashSet<String> linkedHashSet, Ref.ObjectRef<String> objectRef, ArrayList<String> arrayList2, AccessibilityNodeInfo n, int depth) {
        boolean z;
        Object objM13175constructorimpl;
        boolean z2;
        String label;
        String string;
        String string2;
        String string3;
        String strReplace$default;
        String string4;
        String strReplace$default2;
        String p0;
        if (n == null || depth > 45) {
            return;
        }
        if (arrayList.size() < MAX_NODES && n.isVisibleToUser()) {
            CharSequence packageName = n.getPackageName();
            if (packageName != null && (p0 = packageName.toString()) != null) {
                linkedHashSet.add(p0);
            }
            CharSequence text = n.getText();
            String string5 = (text == null || (string4 = text.toString()) == null || (strReplace$default2 = StringsKt.replace$default(string4, '\n', ' ', false, 4, (Object) null)) == null) ? null : StringsKt.trim((CharSequence) strReplace$default2).toString();
            if (string5 == null) {
                string5 = "";
            }
            String text2 = string5;
            CharSequence contentDescription = n.getContentDescription();
            String string6 = (contentDescription == null || (string3 = contentDescription.toString()) == null || (strReplace$default = StringsKt.replace$default(string3, '\n', ' ', false, 4, (Object) null)) == null) ? null : StringsKt.trim((CharSequence) strReplace$default).toString();
            if (string6 == null) {
                string6 = "";
            }
            String desc = string6;
            CharSequence hintText = n.getHintText();
            String string7 = (hintText == null || (string2 = hintText.toString()) == null) ? null : StringsKt.trim((CharSequence) string2).toString();
            if (string7 == null) {
                string7 = "";
            }
            String hint = string7;
            String viewIdResourceName = n.getViewIdResourceName();
            String strSubstringAfter$default = viewIdResourceName != null ? StringsKt.substringAfter$default(viewIdResourceName, ":id/", (String) null, 2, (Object) null) : null;
            String vid = strSubstringAfter$default != null ? strSubstringAfter$default : "";
            boolean editable = n.isEditable();
            if (!(text2.length() > 0)) {
                if (!(desc.length() > 0) && !editable) {
                    if (n.isClickable()) {
                        z = vid.length() > 0;
                    }
                }
            }
            boolean interesting = z;
            if (objectRef.element == null) {
                if (n.isPassword()) {
                    objectRef.element = "密码输入框";
                } else {
                    MatchResult it = Regex.find$default(SENSITIVE, text2 + StringUtils.SPACE + desc + StringUtils.SPACE + hint, 0, 2, null);
                    if (it != null) {
                        objectRef.element = it.getValue();
                    }
                }
            }
            if (interesting) {
                Rect b = new Rect();
                n.getBoundsInScreen(b);
                if (b.width() <= 0 || b.height() <= 0) {
                    editable = editable;
                } else {
                    int idx = arrayList.size() + 1;
                    arrayList.add(new Hit(idx, b, n, editable));
                    StringBuilder $this$readScreen_u24walk_u24lambda_u2438 = new StringBuilder();
                    if (n.isClickable() || n.isLongClickable()) {
                        $this$readScreen_u24walk_u24lambda_u2438.append('c');
                    }
                    if (editable) {
                        $this$readScreen_u24walk_u24lambda_u2438.append('e');
                    }
                    if (n.isScrollable()) {
                        $this$readScreen_u24walk_u24lambda_u2438.append('s');
                    }
                    if (n.isCheckable()) {
                        $this$readScreen_u24walk_u24lambda_u2438.append(n.isChecked() ? "✓" : "□");
                    }
                    if (n.isSelected()) {
                        $this$readScreen_u24walk_u24lambda_u2438.append('*');
                    }
                    String flags = $this$readScreen_u24walk_u24lambda_u2438.toString();
                    String[] strArr = new String[4];
                    strArr[0] = StringsKt.take(text2, 60);
                    String it2 = (desc.length() > 0) && !Intrinsics.areEqual(desc, text2) ? desc : null;
                    strArr[1] = it2 != null ? "desc=" + StringsKt.take(it2, 50) : null;
                    if (!(hint.length() > 0)) {
                        z2 = false;
                    } else if (text2.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    String it3 = z2 ? hint : null;
                    strArr[2] = it3 != null ? "hint=" + StringsKt.take(it3, 30) : null;
                    String it4 = vid.length() > 0 ? vid : null;
                    strArr[3] = it4 != null ? "id=" + StringsKt.take(it4, 30) : null;
                    Iterable $this$filter$iv = CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr));
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        Iterable $this$filter$iv2 = $this$filter$iv;
                        if (((String) element$iv$iv).length() > 0) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$filter$iv = $this$filter$iv2;
                    }
                    String label2 = CollectionsKt.joinToString$default((List) destination$iv$iv, " | ", null, null, 0, null, null, 62, null);
                    ArrayList<String> arrayList3 = arrayList2;
                    String str = label2;
                    if (str.length() == 0) {
                        CharSequence className = n.getClassName();
                        if (className != null && (string = className.toString()) != null) {
                            label = StringsKt.substringAfterLast$default(string, '.', (String) null, 2, (Object) null);
                            if (label == null) {
                            }
                            str = label;
                        }
                        label = "?";
                        str = label;
                    }
                    arrayList3.add("[" + idx + "] " + ((Object) str) + " {" + flags + "} @" + b.centerX() + "," + b.centerY());
                }
            } else {
                editable = editable;
            }
            int childCount = n.getChildCount();
            for (int i = 0; i < childCount; i++) {
                OmegaPhoneApp omegaPhoneApp = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(n.getChild(i));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                readScreen$walk(arrayList, linkedHashSet, objectRef, arrayList2, (AccessibilityNodeInfo) objM13175constructorimpl, depth + 1);
            }
        }
    }

    private final String currentSensitive() {
        Object objM13175constructorimpl;
        Iterable $this$forEach$iv = lastHits;
        for (Object element$iv : $this$forEach$iv) {
            Hit h = (Hit) element$iv;
            AccessibilityNodeInfo n = h.getNode();
            OmegaPhoneApp omegaPhoneApp = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(n.isPassword()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            if (((Boolean) objM13175constructorimpl).booleanValue()) {
                return "密码输入框";
            }
            CharSequence text = n.getText();
            String string = text != null ? text.toString() : null;
            if (string == null) {
                string = "";
            }
            CharSequence contentDescription = n.getContentDescription();
            String string2 = contentDescription != null ? contentDescription.toString() : null;
            String t = string + StringUtils.SPACE + (string2 != null ? string2 : "");
            MatchResult it = Regex.find$default(SENSITIVE, t, 0, 2, null);
            if (it != null) {
                return it.getValue();
            }
        }
        return null;
    }

    private final ToolExecutionResult pausedIfSensitive(JSONObject args, String title) {
        String why;
        if (args.optBoolean("confirmed", false) || (why = currentSensitive()) == null) {
            return null;
        }
        return new ToolExecutionResult("PAUSED_SENSITIVE: 当前屏幕像是支付/密码/验证码页面（「" + why + "」）。已自动暂停：请用一句话问用户是否继续，或请用户自己完成这一步；只有用户明确同意后才可带 confirmed=true 再调用。不要编造验证码或密码。", false, null, null, title, null, null, null, false, 492, null);
    }

    private final Hit findByText(Context ctx, String text) {
        Object element$iv;
        Object element$iv2;
        Object obj;
        OmegaPhoneApp $this$findByText_u24lambda_u2463;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        if (lastHits.isEmpty()) {
            readScreen(ctx);
        }
        String q = StringsKt.trim((CharSequence) text).toString();
        Iterable $this$firstOrNull$iv = lastHits;
        Iterator it = $this$firstOrNull$iv.iterator();
        do {
            if (!it.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it.next();
            Hit h = (Hit) element$iv;
            Iterable $this$any$iv = findByText$label(h);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z3 = false;
                        break;
                    }
                    Object element$iv3 = it2.next();
                    String it3 = (String) element$iv3;
                    if (Intrinsics.areEqual(it3, q)) {
                        z3 = true;
                        break;
                    }
                }
            } else {
                z3 = false;
            }
        } while (!z3);
        Hit hit = (Hit) element$iv;
        if (hit == null) {
            Iterable $this$firstOrNull$iv2 = lastHits;
            Iterator it4 = $this$firstOrNull$iv2.iterator();
            do {
                if (!it4.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it4.next();
                Hit h2 = (Hit) element$iv2;
                Iterable $this$any$iv2 = findByText$label(h2);
                if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                    Iterator it5 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv4 = it5.next();
                        String it6 = (String) element$iv4;
                        if (StringsKt.contains((CharSequence) it6, (CharSequence) q, true)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
            } while (!z2);
            hit = (Hit) element$iv2;
            if (hit == null) {
                OmegaPhoneApp $this$findByText_u24lambda_u2464 = this;
                int i2 = 0;
                $this$findByText_u24lambda_u2464.readScreen(ctx);
                Iterable $this$firstOrNull$iv3 = lastHits;
                for (Object element$iv5 : $this$firstOrNull$iv3) {
                    Hit h3 = (Hit) element$iv5;
                    Iterable $this$any$iv3 = findByText$label(h3);
                    if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                        $this$findByText_u24lambda_u2463 = $this$findByText_u24lambda_u2464;
                        i = i2;
                        z = false;
                    } else {
                        Iterator it7 = $this$any$iv3.iterator();
                        while (true) {
                            if (!it7.hasNext()) {
                                $this$findByText_u24lambda_u2463 = $this$findByText_u24lambda_u2464;
                                i = i2;
                                z = false;
                                break;
                            }
                            Object element$iv6 = it7.next();
                            String it8 = (String) element$iv6;
                            $this$findByText_u24lambda_u2463 = $this$findByText_u24lambda_u2464;
                            i = i2;
                            if (StringsKt.contains((CharSequence) it8, (CharSequence) q, true)) {
                                z = true;
                                break;
                            }
                            $this$findByText_u24lambda_u2464 = $this$findByText_u24lambda_u2463;
                            i2 = i;
                        }
                    }
                    if (z) {
                        obj = element$iv5;
                        return (Hit) obj;
                    }
                    $this$findByText_u24lambda_u2464 = $this$findByText_u24lambda_u2463;
                    i2 = i;
                }
                obj = null;
                return (Hit) obj;
            }
        }
        return hit;
    }

    private static final List<String> findByText$label(Hit h) {
        String[] strArr = new String[2];
        CharSequence text = h.getNode().getText();
        strArr[0] = text != null ? text.toString() : null;
        CharSequence contentDescription = h.getNode().getContentDescription();
        strArr[1] = contentDescription != null ? contentDescription.toString() : null;
        Iterable $this$map$iv = CollectionsKt.filterNotNull(CollectionsKt.listOf((Object[]) strArr));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object gestureTap(Context ctx, float x, float y, Continuation<? super Boolean> continuation) {
        Object objM13175constructorimpl;
        MikovaVdController c;
        int id = displayId;
        boolean z = false;
        if (id != 0) {
            MinisApp minisApp = ctx instanceof MinisApp ? (MinisApp) ctx : null;
            if (minisApp == null || (c = minisApp.getVdController()) == null) {
                return Boxing.boxBoolean(false);
            }
            return MikovaVdController.tap$default(c, id, x, y, null, continuation, 8, null);
        }
        MinisAccessibilityService svc = MinisAccessibilityService.INSTANCE.getInstance();
        if (svc != null) {
            Path p = new Path();
            p.moveTo(x, y);
            p.lineTo(x, y);
            if (svc.dispatchSimpleGesture(p, 0L, 60L, (8 & 8) != 0 ? 5000L : 0L)) {
                return Boxing.boxBoolean(true);
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaPhoneApp omegaPhoneApp = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean(ShizukuManager.INSTANCE.isReady()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Boolean boolBoxBoolean = Boxing.boxBoolean(false);
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = boolBoxBoolean;
        }
        if (((Boolean) objM13175constructorimpl).booleanValue()) {
            if (ShizukuManager.INSTANCE.runProcess(new String[]{"input", "tap", String.valueOf((int) x), String.valueOf((int) y)}, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? null : null, (6 & 8) != 0 ? 5000L : 0L).getExitCode() == 0) {
                z = true;
            }
            return Boxing.boxBoolean(z);
        }
        return Boxing.boxBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:110:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:115:0x0323 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:116:0x0324  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x0210 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x0211  */
    /* JADX WARN: Code duplicated, block: B:96:0x021c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0253  */
    /*  JADX ERROR: JadxRuntimeException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r12v17 'element$iv'  java.lang.Object, still in use, count: 2, list:
          (r12v17 'element$iv' java.lang.Object) from 0x00f9: PHI (r12 I:??) = (r12v14 'element$iv' java.lang.Object), (r12v17 'element$iv' java.lang.Object) binds: [B:38:0x00f7, B:125:0x00f9] A[DONT_GENERATE, DONT_INLINE]
          (r12v17 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x00e3: CHECK_CAST (com.omegabot.core.OmegaPhoneApp$Hit) (r12v17 'element$iv' java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.processIfRequested(IfRegionVisitor.java:36)
        	at jadx.core.dex.visitors.regions.LoopRegionVisitor.visit(LoopRegionVisitor.java:56)
        */
    public final java.lang.Object tap(android.content.Context r26, org.json.JSONObject r27, java.lang.String r28, kotlin.coroutines.Continuation<? super com.openminis.app.tools.ToolExecutionResult> r29) {
        /*
            Method dump skipped, instruction units count: 900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.core.OmegaPhoneApp.tap(android.content.Context, org.json.JSONObject, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:83:0x0177  */
    /* JADX WARN: Code duplicated, block: B:84:0x017c  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v53 java.lang.Object, still in use, count: 2, list:
          (r0v53 java.lang.Object) from 0x0173: PHI (r0 I:??) = (r0v50 java.lang.Object), (r0v53 java.lang.Object) binds: [B:80:0x0172, B:138:0x0173] A[DONT_GENERATE, DONT_INLINE]
          (r0v53 java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x0167: CHECK_CAST (com.omegabot.core.OmegaPhoneApp$Hit) (r0v53 java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object type(android.content.Context r25, org.json.JSONObject r26, java.lang.String r27, kotlin.coroutines.Continuation<? super com.openminis.app.tools.ToolExecutionResult> r28) {
        /*
            Method dump skipped, instruction units count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.core.OmegaPhoneApp.type(android.content.Context, org.json.JSONObject, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Pair<Integer, Integer> screenSize(Context ctx) {
        MikovaDisplayManager vdManager;
        State<List<VdScreen>> screens;
        Iterable iterable;
        int id = displayId;
        if (id != 0) {
            Object obj = null;
            MinisApp minisApp = ctx instanceof MinisApp ? (MinisApp) ctx : null;
            if (minisApp != null && (vdManager = minisApp.getVdManager()) != null && (screens = vdManager.getScreens()) != null && (iterable = (List) screens.getValue()) != null) {
                Iterable $this$firstOrNull$iv = iterable;
                for (Object element$iv : $this$firstOrNull$iv) {
                    if (((VdScreen) element$iv).getDisplayId() == id) {
                        obj = element$iv;
                        break;
                    }
                }
                VdScreen it = (VdScreen) obj;
                if (it != null) {
                    return TuplesKt.to(Integer.valueOf(it.getWidth()), Integer.valueOf(it.getHeight()));
                }
            }
        }
        DisplayMetrics dm = ctx.getResources().getDisplayMetrics();
        return TuplesKt.to(Integer.valueOf(dm.widthPixels), Integer.valueOf(dm.heightPixels));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x014f  */
    /* JADX WARN: Code duplicated, block: B:46:0x020f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0213  */
    /* JADX WARN: Code duplicated, block: B:73:0x0319  */
    /* JADX WARN: Code duplicated, block: B:75:0x0337  */
    /* JADX WARN: Code duplicated, block: B:77:0x034b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object swipe(Context ctx, JSONObject args, String title, Continuation<? super ToolExecutionResult> continuation) {
        C13551 c13551;
        List listListOf;
        Object obj;
        float x1;
        float y1;
        float x2;
        Object objM13175constructorimpl;
        int i;
        boolean z;
        boolean z2;
        String title2;
        Context ctx2;
        JSONObject args2;
        OmegaPhoneApp omegaPhoneApp;
        MikovaVdController vdController;
        boolean z3;
        Object obj2;
        boolean ok;
        Object obj3;
        if (continuation instanceof C13551) {
            c13551 = (C13551) continuation;
            if ((c13551.label & Integer.MIN_VALUE) != 0) {
                c13551.label -= Integer.MIN_VALUE;
            } else {
                c13551 = new C13551(continuation);
            }
        } else {
            c13551 = new C13551(continuation);
        }
        C13551 c13552 = c13551;
        Object $result = c13552.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str = "up";
        String str2 = "direction";
        switch (c13552.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Pair<Integer, Integer> pairScreenSize = screenSize(ctx);
                int w = pairScreenSize.component1().intValue();
                int h = pairScreenSize.component2().intValue();
                float cx = w / 2.0f;
                float cy = h / 2.0f;
                String strOptString = args.optString("direction", "up");
                if (strOptString != null) {
                    switch (strOptString) {
                        case "down":
                            listListOf = CollectionsKt.listOf((Object[]) new Float[]{Boxing.boxFloat(cx), Boxing.boxFloat(h * 0.3f), Boxing.boxFloat(cx), Boxing.boxFloat(h * 0.75f)});
                            break;
                        case "left":
                            listListOf = CollectionsKt.listOf((Object[]) new Float[]{Boxing.boxFloat(w * 0.85f), Boxing.boxFloat(cy), Boxing.boxFloat(w * 0.15f), Boxing.boxFloat(cy)});
                            break;
                        case "right":
                            listListOf = CollectionsKt.listOf((Object[]) new Float[]{Boxing.boxFloat(w * 0.15f), Boxing.boxFloat(cy), Boxing.boxFloat(w * 0.85f), Boxing.boxFloat(cy)});
                            break;
                        default:
                            listListOf = CollectionsKt.listOf((Object[]) new Float[]{Boxing.boxFloat(cx), Boxing.boxFloat(h * 0.75f), Boxing.boxFloat(cx), Boxing.boxFloat(h * 0.3f)});
                            break;
                    }
                } else {
                    listListOf = CollectionsKt.listOf((Object[]) new Float[]{Boxing.boxFloat(cx), Boxing.boxFloat(h * 0.75f), Boxing.boxFloat(cx), Boxing.boxFloat(h * 0.3f)});
                }
                float x3 = ((Number) listListOf.get(0)).floatValue();
                float y2 = ((Number) listListOf.get(1)).floatValue();
                float x4 = ((Number) listListOf.get(2)).floatValue();
                float y3 = ((Number) listListOf.get(3)).floatValue();
                int id = displayId;
                if (id == 0) {
                    str2 = "direction";
                    str = "up";
                    MinisAccessibilityService svc = MinisAccessibilityService.INSTANCE.getInstance();
                    try {
                        if (svc != null) {
                            Path $this$swipe_u24lambda_u2483 = new Path();
                            x1 = x3;
                            y1 = y2;
                            $this$swipe_u24lambda_u2483.moveTo(x1, y1);
                            $this$swipe_u24lambda_u2483.lineTo(x4, y3);
                            obj = coroutine_suspended;
                            x2 = x4;
                            if (svc.dispatchSimpleGesture($this$swipe_u24lambda_u2483, 0L, 350L, (8 & 8) != 0 ? 5000L : 0L)) {
                                z = true;
                                i = 2;
                            }
                            title2 = title;
                            ctx2 = ctx;
                            args2 = args;
                            omegaPhoneApp = this;
                        } else {
                            obj = coroutine_suspended;
                            x1 = x3;
                            y1 = y2;
                            x2 = x4;
                        }
                        Result.Companion companion = Result.INSTANCE;
                        OmegaPhoneApp omegaPhoneApp2 = this;
                        objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean(ShizukuManager.INSTANCE.isReady()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = boolBoxBoolean;
                    }
                    if (((Boolean) objM13175constructorimpl).booleanValue()) {
                        z = true;
                        i = 2;
                        z2 = ShizukuManager.INSTANCE.runProcess(new String[]{"input", "swipe", String.valueOf((int) x1), String.valueOf((int) y1), String.valueOf((int) x2), String.valueOf((int) y3), "350"}, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? null : null, (6 & 8) != 0 ? 5000L : 0L).getExitCode() == 0 ? z : false;
                        title2 = title;
                        ctx2 = ctx;
                        args2 = args;
                        omegaPhoneApp = this;
                    } else {
                        i = 2;
                    }
                    title2 = title;
                    ctx2 = ctx;
                    args2 = args;
                    omegaPhoneApp = this;
                    break;
                } else {
                    MinisApp minisApp = ctx instanceof MinisApp ? (MinisApp) ctx : null;
                    if (minisApp == null || (vdController = minisApp.getVdController()) == null) {
                        str2 = "direction";
                        str = "up";
                        obj = coroutine_suspended;
                        z2 = false;
                        title2 = title;
                        ctx2 = ctx;
                        args2 = args;
                        omegaPhoneApp = this;
                        i = 2;
                    } else {
                        c13552.L$0 = this;
                        c13552.L$1 = ctx;
                        c13552.L$2 = args;
                        c13552.L$3 = title;
                        c13552.label = 1;
                        z3 = false;
                        obj2 = coroutine_suspended;
                        $result = MikovaVdController.swipe$default(vdController, id, x3, y2, x4, y3, 350L, null, c13552, 64, null);
                        if ($result == obj2) {
                            return obj2;
                        }
                        title2 = title;
                        ctx2 = ctx;
                        args2 = args;
                        omegaPhoneApp = this;
                        obj = obj2;
                        if (((Boolean) $result).booleanValue()) {
                            z2 = true;
                            i = 2;
                        } else {
                            z2 = z3;
                            i = 2;
                        }
                    }
                }
                ok = z2;
                if (!ok) {
                    return new ToolExecutionResult("滑动失败（无障碍未开启且没有 Shizuku）。", false, null, null, title2, null, null, null, false, 492, null);
                }
                c13552.L$0 = omegaPhoneApp;
                c13552.L$1 = ctx2;
                c13552.L$2 = args2;
                c13552.L$3 = title2;
                c13552.label = i;
                obj3 = obj;
                if (DelayKt.delay(900L, c13552) == obj3) {
                    return obj3;
                }
                return omegaPhoneApp.ok("swiped " + args2.optString(str2, str) + StringUtils.LF + omegaPhoneApp.readScreen(ctx2), title2);
            case 1:
                title2 = (String) c13552.L$3;
                args2 = (JSONObject) c13552.L$2;
                ctx2 = (Context) c13552.L$1;
                omegaPhoneApp = (OmegaPhoneApp) c13552.L$0;
                ResultKt.throwOnFailure($result);
                obj2 = coroutine_suspended;
                z3 = false;
                obj = obj2;
                if (((Boolean) $result).booleanValue()) {
                    z2 = true;
                    i = 2;
                } else {
                    z2 = z3;
                    i = 2;
                }
                ok = z2;
                if (!ok) {
                    return new ToolExecutionResult("滑动失败（无障碍未开启且没有 Shizuku）。", false, null, null, title2, null, null, null, false, 492, null);
                }
                c13552.L$0 = omegaPhoneApp;
                c13552.L$1 = ctx2;
                c13552.L$2 = args2;
                c13552.L$3 = title2;
                c13552.label = i;
                obj3 = obj;
                if (DelayKt.delay(900L, c13552) == obj3) {
                    return obj3;
                }
                return omegaPhoneApp.ok("swiped " + args2.optString(str2, str) + StringUtils.LF + omegaPhoneApp.readScreen(ctx2), title2);
            case 2:
                title2 = (String) c13552.L$3;
                args2 = (JSONObject) c13552.L$2;
                ctx2 = (Context) c13552.L$1;
                omegaPhoneApp = (OmegaPhoneApp) c13552.L$0;
                ResultKt.throwOnFailure($result);
                str2 = "direction";
                str = "up";
                return omegaPhoneApp.ok("swiped " + args2.optString(str2, str) + StringUtils.LF + omegaPhoneApp.readScreen(ctx2), title2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object key(Context context, String str, String title, Continuation<? super ToolExecutionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        OmegaPhoneApp omegaPhoneApp;
        String which;
        Context ctx;
        int i;
        boolean z;
        String title2;
        MikovaVdController vdController;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                omegaPhoneApp = this;
                which = str;
                ctx = context;
                int id = displayId;
                if (id == 0) {
                    i = 1;
                    MinisAccessibilityService companion = MinisAccessibilityService.INSTANCE.getInstance();
                    if (companion == null) {
                        z = false;
                    } else {
                        if (companion.performGlobalAction(Intrinsics.areEqual(which, "home") ? 2 : 1)) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                } else {
                    MinisApp minisApp = ctx instanceof MinisApp ? (MinisApp) ctx : null;
                    if (minisApp == null || (vdController = minisApp.getVdController()) == null) {
                        i = 1;
                    } else {
                        i = 1;
                        if (MikovaVdController.key$default(vdController, id, Intrinsics.areEqual(which, "home") ? 3 : 4, null, 4, null)) {
                            z = true;
                        }
                    }
                    z = false;
                }
                boolean ok = z;
                if (!ok) {
                    return new ToolExecutionResult(which + " 失败（无障碍未开启）。", false, null, null, title, null, null, null, false, 492, null);
                }
                anonymousClass1.L$0 = omegaPhoneApp;
                anonymousClass1.L$1 = ctx;
                anonymousClass1.L$2 = which;
                anonymousClass1.L$3 = title;
                anonymousClass1.label = i;
                if (DelayKt.delay(800L, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                title2 = title;
                break;
                break;
            case 1:
                title2 = (String) anonymousClass1.L$3;
                which = (String) anonymousClass1.L$2;
                ctx = (Context) anonymousClass1.L$1;
                omegaPhoneApp = (OmegaPhoneApp) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return omegaPhoneApp.ok(which + StringUtils.LF + omegaPhoneApp.readScreen(ctx), title2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:44:0x011c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x0160  */
    /* JADX WARN: Code duplicated, block: B:54:0x016c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0189  */
    /* JADX WARN: Code duplicated, block: B:58:0x019f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0263  */
    /* JADX WARN: Code duplicated, block: B:73:0x0274  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6, types: [T, java.lang.String] */
    public final Object screenshot(Context context, String str, String str2, Continuation<? super ToolExecutionResult> continuation) {
        C13541 c13541;
        OmegaPhoneApp omegaPhoneApp;
        String title;
        Context ctx;
        String title2;
        int id;
        String title3;
        Object objWithContext;
        OmegaPhoneApp omegaPhoneApp2;
        int id2;
        Context ctx2;
        String sessionId;
        String sessionId2;
        MikovaVdController vdController;
        Object objScreenshotPng;
        OmegaPhoneApp omegaPhoneApp3;
        int id3;
        Context ctx3;
        String sessionId3;
        String sessionId4;
        byte[] it;
        Bitmap bmp;
        float scale;
        byte[] bytes;
        String name;
        Ref.ObjectRef hostPath;
        Ref.ObjectRef linuxPath;
        String it2;
        String it3;
        MinisAccessibilityService.ShotResult r;
        Bitmap bitmap;
        if (continuation instanceof C13541) {
            c13541 = (C13541) continuation;
            if ((c13541.label & Integer.MIN_VALUE) != 0) {
                c13541.label -= Integer.MIN_VALUE;
            } else {
                c13541 = new C13541(continuation);
            }
        } else {
            c13541 = new C13541(continuation);
        }
        C13541 c13542 = c13541;
        Object $result = c13542.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str3 = "";
        Bitmap bitmapDecodeByteArray = null;
        switch (c13542.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                omegaPhoneApp = this;
                title = str;
                ctx = context;
                title2 = str2;
                id = displayId;
                if (id != 0) {
                    MinisApp minisApp = ctx instanceof MinisApp ? (MinisApp) ctx : null;
                    if (minisApp == null || (vdController = minisApp.getVdController()) == null) {
                        title3 = title2;
                    } else {
                        c13542.L$0 = omegaPhoneApp;
                        c13542.L$1 = ctx;
                        c13542.L$2 = title;
                        c13542.L$3 = title2;
                        c13542.I$0 = id;
                        c13542.label = 1;
                        objScreenshotPng = vdController.screenshotPng(id, c13542);
                        if (objScreenshotPng == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        omegaPhoneApp3 = omegaPhoneApp;
                        id3 = id;
                        ctx3 = ctx;
                        sessionId3 = title;
                        sessionId4 = title2;
                        it = (byte[]) objScreenshotPng;
                        if (it != null) {
                            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(it, 0, it.length);
                            id = id3;
                            OmegaPhoneApp omegaPhoneApp4 = omegaPhoneApp3;
                            title3 = sessionId4;
                            title = sessionId3;
                            ctx = ctx3;
                            omegaPhoneApp = omegaPhoneApp4;
                        } else {
                            id = id3;
                            title2 = sessionId4;
                            title = sessionId3;
                            ctx = ctx3;
                            omegaPhoneApp = omegaPhoneApp3;
                            title3 = title2;
                        }
                    }
                } else if (Build.VERSION.SDK_INT >= 30) {
                    MinisAccessibilityService svc = MinisAccessibilityService.INSTANCE.getInstance();
                    if (svc == null) {
                        return new ToolExecutionResult(A11Y_OFF, false, null, null, title2, null, null, null, false, 492, null);
                    }
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    OmegaPhoneApp$screenshot$bmp$r$1 omegaPhoneApp$screenshot$bmp$r$1 = new OmegaPhoneApp$screenshot$bmp$r$1(svc, null);
                    c13542.L$0 = omegaPhoneApp;
                    c13542.L$1 = ctx;
                    c13542.L$2 = title;
                    c13542.L$3 = title2;
                    c13542.I$0 = id;
                    c13542.label = 2;
                    objWithContext = BuildersKt.withContext(io2, omegaPhoneApp$screenshot$bmp$r$1, c13542);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    omegaPhoneApp2 = omegaPhoneApp;
                    id2 = id;
                    ctx2 = ctx;
                    sessionId = title;
                    sessionId2 = title2;
                    r = (MinisAccessibilityService.ShotResult) objWithContext;
                    bitmap = r.getBitmap();
                    if (bitmap == null) {
                        String errorCode = r.getErrorCode();
                        String errorMessage = r.getErrorMessage();
                        return new ToolExecutionResult("截图失败：" + errorCode + StringUtils.SPACE + (errorMessage != null ? errorMessage : "") + "（防截屏页面会是黑的）。", false, null, null, sessionId2, null, null, null, false, 492, null);
                    }
                    id = id2;
                    bitmapDecodeByteArray = bitmap;
                    title3 = sessionId2;
                    title = sessionId;
                    ctx = ctx2;
                    omegaPhoneApp = omegaPhoneApp2;
                } else {
                    title3 = title2;
                }
                bmp = bitmapDecodeByteArray;
                if (bmp == null) {
                    return new ToolExecutionResult("截图失败（需要 Android 11+ 的无障碍截图，或虚拟屏还没有画面）。", false, null, null, title3, null, null, null, false, 492, null);
                }
                scale = 1280.0f / Math.max(bmp.getWidth(), bmp.getHeight());
                if (scale < 1.0f) {
                    bmp = Bitmap.createScaledBitmap(bmp, (int) (bmp.getWidth() * scale), (int) (bmp.getHeight() * scale), true);
                }
                Intrinsics.checkNotNull(bmp);
                Bitmap small = bmp;
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                small.compress(Bitmap.CompressFormat.JPEG, 82, bos);
                bytes = bos.toByteArray();
                name = "phone-" + System.currentTimeMillis() + ".jpg";
                hostPath = new Ref.ObjectRef();
                linuxPath = new Ref.ObjectRef();
                if (title != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        try {
                            File $this$screenshot_u24lambda_u2487_u24lambda_u2486 = new File(ctx.getFilesDir(), "minis-sessions/" + title + "/attachments");
                            $this$screenshot_u24lambda_u2487_u24lambda_u2486.mkdirs();
                            File file = new File($this$screenshot_u24lambda_u2487_u24lambda_u2486, name);
                            Intrinsics.checkNotNull(bytes);
                            FilesKt.writeBytes(file, bytes);
                            hostPath.element = new File($this$screenshot_u24lambda_u2487_u24lambda_u2486, name).getAbsolutePath();
                            linuxPath.element = "/var/minis/attachments/" + name;
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    break;
                }
                int width = small.getWidth();
                int height = small.getHeight();
                it2 = (String) linuxPath.element;
                if (it2 != null && (it3 = " saved to " + it2) != null) {
                    str3 = it3;
                }
                return new ToolExecutionResult("screenshot of display " + id + " (" + width + "x" + height + ")" + str3, true, bytes, Utils.MIME_TYPE_JPEG, title3, null, (String) hostPath.element, (String) linuxPath.element, false, 288, null);
            case 1:
                id3 = c13542.I$0;
                sessionId4 = (String) c13542.L$3;
                sessionId3 = (String) c13542.L$2;
                ctx3 = (Context) c13542.L$1;
                OmegaPhoneApp omegaPhoneApp5 = (OmegaPhoneApp) c13542.L$0;
                ResultKt.throwOnFailure($result);
                omegaPhoneApp3 = omegaPhoneApp5;
                objScreenshotPng = $result;
                it = (byte[]) objScreenshotPng;
                if (it != null) {
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(it, 0, it.length);
                    id = id3;
                    OmegaPhoneApp omegaPhoneApp6 = omegaPhoneApp3;
                    title3 = sessionId4;
                    title = sessionId3;
                    ctx = ctx3;
                    omegaPhoneApp = omegaPhoneApp6;
                } else {
                    id = id3;
                    title2 = sessionId4;
                    title = sessionId3;
                    ctx = ctx3;
                    omegaPhoneApp = omegaPhoneApp3;
                    title3 = title2;
                }
                bmp = bitmapDecodeByteArray;
                if (bmp == null) {
                    return new ToolExecutionResult("截图失败（需要 Android 11+ 的无障碍截图，或虚拟屏还没有画面）。", false, null, null, title3, null, null, null, false, 492, null);
                }
                scale = 1280.0f / Math.max(bmp.getWidth(), bmp.getHeight());
                if (scale < 1.0f) {
                    bmp = Bitmap.createScaledBitmap(bmp, (int) (bmp.getWidth() * scale), (int) (bmp.getHeight() * scale), true);
                }
                Intrinsics.checkNotNull(bmp);
                Bitmap small2 = bmp;
                ByteArrayOutputStream bos2 = new ByteArrayOutputStream();
                small2.compress(Bitmap.CompressFormat.JPEG, 82, bos2);
                bytes = bos2.toByteArray();
                name = "phone-" + System.currentTimeMillis() + ".jpg";
                hostPath = new Ref.ObjectRef();
                linuxPath = new Ref.ObjectRef();
                if (title != null) {
                    Result.Companion companion3 = Result.INSTANCE;
                    File $this$screenshot_u24lambda_u2487_u24lambda_u2487 = new File(ctx.getFilesDir(), "minis-sessions/" + title + "/attachments");
                    $this$screenshot_u24lambda_u2487_u24lambda_u2487.mkdirs();
                    File file2 = new File($this$screenshot_u24lambda_u2487_u24lambda_u2487, name);
                    Intrinsics.checkNotNull(bytes);
                    FilesKt.writeBytes(file2, bytes);
                    hostPath.element = new File($this$screenshot_u24lambda_u2487_u24lambda_u2487, name).getAbsolutePath();
                    linuxPath.element = "/var/minis/attachments/" + name;
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    break;
                }
                int width2 = small2.getWidth();
                int height2 = small2.getHeight();
                it2 = (String) linuxPath.element;
                if (it2 != null) {
                    str3 = it3;
                }
                return new ToolExecutionResult("screenshot of display " + id + " (" + width2 + "x" + height2 + ")" + str3, true, bytes, Utils.MIME_TYPE_JPEG, title3, null, (String) hostPath.element, (String) linuxPath.element, false, 288, null);
            case 2:
                id2 = c13542.I$0;
                sessionId2 = (String) c13542.L$3;
                String sessionId5 = (String) c13542.L$2;
                Context ctx4 = (Context) c13542.L$1;
                OmegaPhoneApp omegaPhoneApp7 = (OmegaPhoneApp) c13542.L$0;
                ResultKt.throwOnFailure($result);
                omegaPhoneApp2 = omegaPhoneApp7;
                ctx2 = ctx4;
                sessionId = sessionId5;
                objWithContext = $result;
                r = (MinisAccessibilityService.ShotResult) objWithContext;
                bitmap = r.getBitmap();
                if (bitmap == null) {
                    String errorCode2 = r.getErrorCode();
                    String errorMessage2 = r.getErrorMessage();
                    return new ToolExecutionResult("截图失败：" + errorCode2 + StringUtils.SPACE + (errorMessage2 != null ? errorMessage2 : "") + "（防截屏页面会是黑的）。", false, null, null, sessionId2, null, null, null, false, 492, null);
                }
                id = id2;
                bitmapDecodeByteArray = bitmap;
                title3 = sessionId2;
                title = sessionId;
                ctx = ctx2;
                omegaPhoneApp = omegaPhoneApp2;
                bmp = bitmapDecodeByteArray;
                if (bmp == null) {
                    return new ToolExecutionResult("截图失败（需要 Android 11+ 的无障碍截图，或虚拟屏还没有画面）。", false, null, null, title3, null, null, null, false, 492, null);
                }
                scale = 1280.0f / Math.max(bmp.getWidth(), bmp.getHeight());
                if (scale < 1.0f) {
                    bmp = Bitmap.createScaledBitmap(bmp, (int) (bmp.getWidth() * scale), (int) (bmp.getHeight() * scale), true);
                }
                Intrinsics.checkNotNull(bmp);
                Bitmap small3 = bmp;
                ByteArrayOutputStream bos3 = new ByteArrayOutputStream();
                small3.compress(Bitmap.CompressFormat.JPEG, 82, bos3);
                bytes = bos3.toByteArray();
                name = "phone-" + System.currentTimeMillis() + ".jpg";
                hostPath = new Ref.ObjectRef();
                linuxPath = new Ref.ObjectRef();
                if (title != null) {
                    Result.Companion companion4 = Result.INSTANCE;
                    File $this$screenshot_u24lambda_u2487_u24lambda_u2488 = new File(ctx.getFilesDir(), "minis-sessions/" + title + "/attachments");
                    $this$screenshot_u24lambda_u2487_u24lambda_u2488.mkdirs();
                    File file3 = new File($this$screenshot_u24lambda_u2487_u24lambda_u2488, name);
                    Intrinsics.checkNotNull(bytes);
                    FilesKt.writeBytes(file3, bytes);
                    hostPath.element = new File($this$screenshot_u24lambda_u2487_u24lambda_u2488, name).getAbsolutePath();
                    linuxPath.element = "/var/minis/attachments/" + name;
                    Result.m13175constructorimpl(Unit.INSTANCE);
                    break;
                }
                int width3 = small3.getWidth();
                int height3 = small3.getHeight();
                it2 = (String) linuxPath.element;
                if (it2 != null) {
                    str3 = it3;
                }
                return new ToolExecutionResult("screenshot of display " + id + " (" + width3 + "x" + height3 + ")" + str3, true, bytes, Utils.MIME_TYPE_JPEG, title3, null, (String) hostPath.element, (String) linuxPath.element, false, 288, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ToolExecutionResult ok(String text, String title) {
        return new ToolExecutionResult(StringsKt.take(text, 24000), true, null, null, title, null, null, null, false, 492, null);
    }
}
