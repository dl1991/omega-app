package com.mibot.core.knowledge;

import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: KnowledgeStore.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"GENERIC", "", "", "GENERIC_ZH", "NAMING_PREFIXES", "", "APP_KINDS", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class KnowledgeStoreKt {
    private static final Set<String> GENERIC = SetsKt.setOf((Object[]) new String[]{KnowledgeIndex.APP, "apps", WebToolKt.WEB, "www", KnowledgeIndex.SITE, "browser"});
    private static final Set<String> GENERIC_ZH = SetsKt.setOf((Object[]) new String[]{"设置", "浏览器", "搜索", "地图", "相机", "相册", "日历", "时钟", "天气", "音乐", "视频", "文件", "短信", "电话", "邮件", "商城", "应用", "手机"});
    private static final List<String> NAMING_PREFIXES = CollectionsKt.listOf((Object[]) new String[]{"打开", "进入", "去"});
    private static final List<String> APP_KINDS = CollectionsKt.listOf((Object[]) new String[]{"应用市场", "应用商店", "浏览器", "钱包", "日历", "时钟", "相机", "图库", "文件管理", "主题", "云空间", "运动健康", "计算器", "便签", "备忘录", "录音机", "游戏中心", "手机管家", "天气"});
}
