package com.openminis.app.speech.correction;

import java.io.IOException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CorrectionContextBuilder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ$\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0015J\f\u0010\u0016\u001a\u00020\u000e*\u00020\fH\u0002J\f\u0010\u0017\u001a\u00020\u000e*\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/speech/correction/RareContentScorer;", "", "<init>", "()V", "DIGEST_THRESHOLD", "", "STRONG_THRESHOLD", "PLAIN_LATIN_SCORE", "RECURRING_LATIN_SCORE", "RECURRING_LATIN_MIN_COUNT", "COMMON_HANZI", "", "", "isCjk", "", "c", "isRareCjkChar", "score", "term", "", "rank", "Lkotlin/Function1;", "isAsciiLetter", "isAsciiDigit", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RareContentScorer {
    public static final int $stable;
    private static final Set<Character> COMMON_HANZI;
    public static final int DIGEST_THRESHOLD = 40;
    public static final RareContentScorer INSTANCE = new RareContentScorer();
    public static final int PLAIN_LATIN_SCORE = 20;
    public static final int RECURRING_LATIN_MIN_COUNT = 3;
    public static final int RECURRING_LATIN_SCORE = 50;
    public static final int STRONG_THRESHOLD = 60;

    private RareContentScorer() {
    }

    static {
        Set $this$COMMON_HANZI_u24lambda_u242 = SetsKt.createSetBuilder();
        int i = 0;
        Iterable chunks = CollectionsKt.listOf((Object[]) new String[]{"的一是了我不人在他有这个上们来到时大地为子中你说生国年着就那和要她出也得里后自以会家可下而过天去能对小多然于心学么之都好看起发当没成只如事把还用第样道想作种开美总从无情己面最女但现前些所同日手又行意动方期它头经长儿回位分爱老因很给名法间知世什两次使身者被高已亲其进此话常与活正感", "见明问力理点文几定本公特做外孩相西果走将月十实向声车全信重三机工物气每并别真打太新比才便夫再书部水像眼等体却加电主界门利海受听表德少克代员许先口由死安写性马光白或住难望教命花结乐色更拉东神记处让母父应直字场平报友关放至张认接告入笑内英军候民岁往何度山觉路带万男边风解叫任金快原吃妈变通师立象数四失满战远格士音轻目条呢", "病始达深完今提求清王化空业思切怎非找片罗钱语元喜曾离飞科言干流欢约各即指合反题必该论交终林请医晚制球决传画保读运及则房早院量苦火布品近坐产答星精视五连司巴奇管类未朋且婚台夜青北队久乎越观落尽形影红爸百令周吧识步希亚术留市半热送兴造谈容极随演收首根讲整式取照办强石古华拿计您装似足双妻尼转诉米称丽客南领节衣站黑刻统断", "福城故历惊脸选包紧争另建维绝树系伤示愿持千史谁准联妇纪基买志静阿诗独复痛消社算义竟确酒需单治卡幸兰念举仅钟怕共毛句息功官待究跟穿室易游程号居考突皮哪费倒价图具刚脑永歌响商礼细专黄块脚线怪按顾泪央曲牌秀要迷夏漂坏烟余雪托兄弟斗智排供香吸尝奶推雨类顶层楼灯洗牛左右初旁鱼低店油器假隔简卖爷帮航草叶伸投纸叹听份妹沙软吹", "呀园杀汽冷弄绍导族桌纯攻误修复测试代码文件版本网络服务器数据配置环境系统功能问题项目模型语音识别浏览设备设置权限支持切换启录音频视频消播放暂停继续退出登录账户密码搜索下载安装更新升级删除添加编辑保存取消确认提交发送接收显示隐藏打开关闭", "闪挂载屏幕键盘触摸滑按钮菜单窗口标签页链接地址邮箱脑软硬件程序停止恢复崩溃错警告提示格式类型参数函数变量组列表典循环判断条件返调接口请求响应超缓存队列线程进内盘"});
        for (Object element$iv : chunks) {
            CharSequence chunk = (String) element$iv;
            CharSequence $this$forEach$iv = chunk;
            for (int i2 = i; i2 < $this$forEach$iv.length(); i2++) {
                char element$iv2 = $this$forEach$iv.charAt(i2);
                $this$COMMON_HANZI_u24lambda_u242.add(Character.valueOf(element$iv2));
            }
            i = 0;
        }
        COMMON_HANZI = SetsKt.build($this$COMMON_HANZI_u24lambda_u242);
        $stable = 8;
    }

    public final boolean isCjk(char c) {
        return 19968 <= c && c < 40960;
    }

    public final boolean isRareCjkChar(char c) {
        return isCjk(c) && !COMMON_HANZI.contains(Character.valueOf(c));
    }

    /* JADX WARN: Code duplicated, block: B:84:0x015d  */
    public final int score(String term, Function1<? super String, Integer> rank) throws IOException {
        boolean z;
        boolean hasDigit;
        boolean interiorUpper;
        boolean allCaps;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(rank, "rank");
        String t = StringsKt.trim((CharSequence) term).toString();
        if (!(t.length() == 0) && t.length() <= 24) {
            String $this$any$iv = t;
            int i = 0;
            while (true) {
                if (i < $this$any$iv.length()) {
                    char element$iv = $this$any$iv.charAt(i);
                    char it = (Character.isLetter(element$iv) || INSTANCE.isCjk(element$iv)) ? (char) 1 : (char) 0;
                    if (it != 0) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    z = false;
                    break;
                }
            }
            if (!z || rank.invoke(t) != null) {
                return 0;
            }
            String $this$filterTo$iv$iv = t;
            Appendable destination$iv$iv = new StringBuilder();
            int length = $this$filterTo$iv$iv.length();
            for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
                char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
                if (INSTANCE.isCjk(element$iv$iv)) {
                    destination$iv$iv.append(element$iv$iv);
                }
            }
            String $this$filter$iv = ((StringBuilder) destination$iv$iv).toString();
            boolean hasCjk = $this$filter$iv.length() > 0;
            String $this$filterTo$iv$iv2 = t;
            Appendable destination$iv$iv2 = new StringBuilder();
            int length2 = $this$filterTo$iv$iv2.length();
            for (int index$iv$iv2 = 0; index$iv$iv2 < length2; index$iv$iv2++) {
                char element$iv$iv2 = $this$filterTo$iv$iv2.charAt(index$iv$iv2);
                if (INSTANCE.isAsciiLetter(element$iv$iv2)) {
                    destination$iv$iv2.append(element$iv$iv2);
                }
            }
            String letters = ((StringBuilder) destination$iv$iv2).toString();
            boolean hasLatin = letters.length() > 0;
            String $this$any$iv2 = t;
            int i2 = 0;
            while (true) {
                if (i2 < $this$any$iv2.length()) {
                    char element$iv2 = $this$any$iv2.charAt(i2);
                    if (INSTANCE.isAsciiDigit(element$iv2)) {
                        hasDigit = true;
                        break;
                    }
                    i2++;
                } else {
                    hasDigit = false;
                    break;
                }
            }
            if (hasCjk && hasLatin) {
                return 90;
            }
            if (!hasLatin) {
                if (!hasCjk) {
                    return 0;
                }
                String $this$count$iv = $this$filter$iv;
                int count$iv = 0;
                for (int count$iv2 = 0; count$iv2 < $this$count$iv.length(); count$iv2++) {
                    char element$iv3 = $this$count$iv.charAt(count$iv2);
                    if (!COMMON_HANZI.contains(Character.valueOf(element$iv3))) {
                        count$iv++;
                    }
                }
                int rareCount = count$iv;
                if ($this$filter$iv.length() == 1) {
                    return rareCount == 1 ? 75 : 0;
                }
                double ratio = ((double) rareCount) / ((double) $this$filter$iv.length());
                return ((int) Math.round(50.0d * ratio)) + 40;
            }
            if (hasDigit) {
                return 90;
            }
            CharSequence $this$any$iv3 = StringsKt.drop(letters, 1);
            int i3 = 0;
            while (true) {
                if (i3 < $this$any$iv3.length()) {
                    char element$iv4 = $this$any$iv3.charAt(i3);
                    if (Character.isUpperCase(element$iv4)) {
                        interiorUpper = true;
                        break;
                    }
                    i3++;
                } else {
                    interiorUpper = false;
                    break;
                }
            }
            if (letters.length() >= 2) {
                String $this$all$iv = letters;
                int i4 = 0;
                while (true) {
                    if (i4 < $this$all$iv.length()) {
                        char element$iv5 = $this$all$iv.charAt(i4);
                        if (!Character.isUpperCase(element$iv5)) {
                            z3 = false;
                            break;
                        }
                        i4++;
                    } else {
                        z3 = true;
                        break;
                    }
                }
                if (z3) {
                    allCaps = true;
                } else {
                    allCaps = false;
                }
            } else {
                allCaps = false;
            }
            String $this$any$iv4 = t;
            int i5 = 0;
            while (true) {
                if (i5 >= $this$any$iv4.length()) {
                    z2 = false;
                    break;
                }
                char element$iv6 = $this$any$iv4.charAt(i5);
                String t2 = t;
                if (StringsKt.contains$default((CharSequence) "-_./", element$iv6, false, 2, (Object) null)) {
                    z2 = true;
                    break;
                }
                i5++;
                t = t2;
            }
            boolean hasJoiner = z2;
            if (interiorUpper || allCaps || hasJoiner) {
                return 90;
            }
            return 20;
        }
        return 0;
    }

    private final boolean isAsciiLetter(char $this$isAsciiLetter) {
        if ('a' <= $this$isAsciiLetter && $this$isAsciiLetter < '{') {
            return true;
        }
        return 'A' <= $this$isAsciiLetter && $this$isAsciiLetter < '[';
    }

    private final boolean isAsciiDigit(char $this$isAsciiDigit) {
        return '0' <= $this$isAsciiDigit && $this$isAsciiDigit < ':';
    }
}
