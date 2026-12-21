package com.openminis.app.mibot.plugins;

import com.mibot.core.cap.phone.PhoneGroupKt;
import com.openminis.app.BuildConfig;
import com.openminis.app.ui.navigation.Routes;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.bm.Rule;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mibot/plugins/PluginCategories;", "", "<init>", "()V", Rule.ALL, "", "tabs", "", "getTabs", "()Ljava/util/List;", "fun_", "life", "dev", "of", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PluginCategories {
    public static final PluginCategories INSTANCE = new PluginCategories();
    public static final String ALL = "全部";
    private static final List<String> tabs = CollectionsKt.listOf((Object[]) new String[]{ALL, "工作流", "开发编程", "知识管理", "AI Agent", "效率", "娱乐", "生活", "其他"});
    private static final List<String> fun_ = CollectionsKt.listOf((Object[]) new String[]{"game", "galgame", "娱乐", "宠物", "鲸鱼娘", "wallpaper", "壁纸", "skin", "皮肤", "换装", "anime", "二次元", "启动动画"});
    private static final List<String> life = CollectionsKt.listOf((Object[]) new String[]{"study", "学习", "bilibili", "b站", "抖音", "douyin", "生活", "health", "健康", "travel", "旅行", "美食", "记账", "resume", "简历", "日报"});
    private static final List<String> dev = CollectionsKt.listOf((Object[]) new String[]{"code", "coding", "developer", "git", "lint", "review", "编程", "代码", "ssh", "devops", "security", "安全", "redteam", "红队", "compiler", BuildConfig.BUILD_TYPE});
    public static final int $stable = 8;

    private PluginCategories() {
    }

    public final List<String> getTabs() {
        return tabs;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x011e, code lost:
    
        if (r4 != false) goto L66;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String of(MarketPlugin p) {
        boolean z;
        boolean z2;
        String it;
        Intrinsics.checkNotNullParameter(p, "p");
        String hay = (p.getName() + StringUtils.SPACE + p.getDescription() + StringUtils.SPACE + CollectionsKt.joinToString$default(p.getTopics(), StringUtils.SPACE, null, null, 0, null, null, 62, null)).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(hay, "toLowerCase(...)");
        if (!Intrinsics.areEqual(p.getCategoryKey(), "fun-dressup")) {
            Iterable $this$any$iv = fun_;
            boolean z3 = true;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = false;
                        break;
                    }
                    Object element$iv = it2.next();
                    String it3 = (String) element$iv;
                    if (StringsKt.contains$default((CharSequence) hay, (CharSequence) it3, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (!z) {
                Iterable $this$any$iv2 = life;
                if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                    Iterator it4 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it4.next();
                        String it5 = (String) element$iv2;
                        if (StringsKt.contains$default((CharSequence) hay, (CharSequence) it5, false, 2, (Object) null)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    return "生活";
                }
                if (!Intrinsics.areEqual(p.getCategoryKey(), "admin-security")) {
                    if (!Intrinsics.areEqual(p.getCategoryKey(), "model-inference")) {
                        Iterable $this$any$iv3 = dev;
                        if (!($this$any$iv3 instanceof Collection) || !((Collection) $this$any$iv3).isEmpty()) {
                            Iterator it6 = $this$any$iv3.iterator();
                            do {
                                if (!it6.hasNext()) {
                                    z3 = false;
                                    break;
                                }
                                Object element$iv3 = it6.next();
                                it = (String) element$iv3;
                            } while (!StringsKt.contains$default((CharSequence) hay, (CharSequence) it, false, 2, (Object) null));
                        } else {
                            z3 = false;
                        }
                    }
                    if (Intrinsics.areEqual(p.getCategoryKey(), "agent-workflow")) {
                        return "工作流";
                    }
                    if (Intrinsics.areEqual(p.getCategoryKey(), "model-inference")) {
                        return "AI Agent";
                    }
                    if (Intrinsics.areEqual(p.getCategoryKey(), Routes.MEMORY)) {
                        return "知识管理";
                    }
                    return (Intrinsics.areEqual(p.getCategoryKey(), "web-tools") || Intrinsics.areEqual(p.getCategoryKey(), "client")) ? "效率" : "其他";
                }
                return "开发编程";
            }
        }
        return "娱乐";
    }
}
