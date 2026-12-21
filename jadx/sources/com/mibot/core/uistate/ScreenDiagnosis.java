package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ScreenDiagnosis.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/uistate/ScreenDiagnosis;", "", "<init>", "()V", "NO_WINDOW", "", "UNREADABLE_WINDOW", "DISPLAY_CAPTURE_UNAVAILABLE", "DISPLAY_CAPTURE", "UNSUPPORTED_BROWSER", "CAPTCHA", "", "PAYMENT", "SMS_CODE", "paymentText", "texts", "classify", "Lcom/mibot/core/uistate/ScreenCheck;", "f", "Lcom/mibot/core/uistate/ScreenFacts;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScreenDiagnosis {
    public static final String DISPLAY_CAPTURE = "display_capture";
    public static final String DISPLAY_CAPTURE_UNAVAILABLE = "display_capture_unavailable";
    public static final String NO_WINDOW = "no window";
    public static final String UNREADABLE_WINDOW = "unreadable window";
    public static final String UNSUPPORTED_BROWSER = "unsupported_browser";
    public static final ScreenDiagnosis INSTANCE = new ScreenDiagnosis();
    private static final List<String> CAPTCHA = CollectionsKt.listOf((Object[]) new String[]{"captcha", "人机验证", "安全验证", "滑块验证", "拖动滑块", "向右滑动完成", "请完成验证", "verify you are human", "not a robot"});
    private static final List<String> PAYMENT = CollectionsKt.listOf((Object[]) new String[]{"支付密码", "确认支付", "确认付款", "立即支付", "输入密码支付", "payment password", "confirm payment", "pay now"});
    private static final List<String> SMS_CODE = CollectionsKt.listOf((Object[]) new String[]{"获取验证码", "发送验证码", "短信验证码", "get code", "send code", "verification code"});

    private ScreenDiagnosis() {
    }

    public final String paymentText(List<String> texts) {
        Object obj;
        Object element$iv;
        String it;
        Intrinsics.checkNotNullParameter(texts, "texts");
        String text = Hant.INSTANCE.fold(CollectionsKt.joinToString$default(texts, StringUtils.LF, null, null, 0, null, null, 62, null)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
        Iterable $this$firstOrNull$iv = PAYMENT;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                element$iv = it2.next();
                it = (String) element$iv;
            }
            return (String) obj;
        } while (!StringsKt.contains$default((CharSequence) text, (CharSequence) it, false, 2, (Object) null));
        obj = element$iv;
        return (String) obj;
    }

    public final ScreenCheck classify(ScreenFacts f) {
        Pair human;
        boolean z;
        String cause;
        boolean z2;
        Intrinsics.checkNotNullParameter(f, "f");
        String text = Hant.INSTANCE.fold(CollectionsKt.joinToString$default(f.getTexts(), StringUtils.LF, null, null, 0, null, null, 62, null)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(text, "toLowerCase(...)");
        boolean needsHuman = true;
        if (f.getChanging()) {
            Iterable $this$any$iv = f.getBlackFrames();
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        boolean it2 = ((Boolean) element$iv).booleanValue();
                        if (it2) {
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
                return new ScreenCheck(ScreenState.LOADING, f.getCurrentApp(), false, null, "black frame while the screen keeps changing", 8, null);
            }
        }
        String str = null;
        if (classify$hit(text, CAPTCHA) != null) {
            human = TuplesKt.to("captcha", "captcha text: " + classify$hit(text, CAPTCHA));
        } else if (classify$hit(text, PAYMENT) != null) {
            human = TuplesKt.to("payment", "payment text: " + classify$hit(text, PAYMENT));
        } else if (f.getPasswordField()) {
            human = TuplesKt.to("login", "password field");
        } else {
            human = classify$hit(text, SMS_CODE) != null ? TuplesKt.to("login", "verification code text: " + classify$hit(text, SMS_CODE)) : null;
        }
        if ((f.getHasWindow() || f.getAnyWindow() || f.getForegroundApp() != null) && f.getBlackFrames().size() >= 2) {
            Iterable $this$all$iv = f.getBlackFrames();
            if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                Iterator it3 = $this$all$iv.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object element$iv2 = it3.next();
                        boolean it4 = ((Boolean) element$iv2).booleanValue();
                        if (!it4) {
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
                if (human == null && f.getReadableElements() != 0) {
                    needsHuman = false;
                }
                ScreenState screenState = ScreenState.CAPTURE_UNAVAILABLE;
                String currentApp = f.getCurrentApp();
                if (currentApp == null) {
                    currentApp = f.getForegroundApp();
                }
                String str2 = currentApp;
                if (needsHuman && (human == null || (str = (String) human.getFirst()) == null)) {
                    str = DISPLAY_CAPTURE;
                }
                return new ScreenCheck(screenState, str2, needsHuman, str, "frames stay black; secure window and display rendering failure cannot be distinguished");
            }
        }
        if (human != null) {
            String reason = (String) human.component1();
            String cause2 = (String) human.component2();
            return classify$human(f, reason, cause2);
        }
        if (f.getChanging() && (!f.getHasWindow() || f.getReadableElements() == 0)) {
            return new ScreenCheck(ScreenState.LOADING, f.getCurrentApp(), false, null, "screen keeps changing without readable content", 8, null);
        }
        if (!f.getHasWindow() || f.getReadableElements() == 0) {
            if (f.getHasWindow()) {
                cause = "no readable elements";
            } else if (f.getAnyWindow() || f.getForegroundApp() != null) {
                cause = UNREADABLE_WINDOW;
            } else {
                cause = NO_WINDOW;
            }
            ScreenState screenState2 = ScreenState.BLANK;
            String currentApp2 = f.getCurrentApp();
            if (currentApp2 == null) {
                currentApp2 = f.getForegroundApp();
            }
            return new ScreenCheck(screenState2, currentApp2, false, null, cause, 8, null);
        }
        return new ScreenCheck(ScreenState.NORMAL, f.getCurrentApp(), false, null, null, 24, null);
    }

    private static final String classify$hit(String text, List<String> list) {
        Object obj;
        Object element$iv;
        String it;
        List<String> $this$firstOrNull$iv = list;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            obj = null;
            if (it2.hasNext()) {
                element$iv = it2.next();
                it = (String) element$iv;
            }
            return (String) obj;
        } while (!StringsKt.contains$default((CharSequence) text, (CharSequence) it, false, 2, (Object) null));
        obj = element$iv;
        return (String) obj;
    }

    private static final ScreenCheck classify$human(ScreenFacts $f, String reason, String cause) {
        return new ScreenCheck(ScreenState.NEEDS_HUMAN, $f.getCurrentApp(), true, reason, cause);
    }
}
