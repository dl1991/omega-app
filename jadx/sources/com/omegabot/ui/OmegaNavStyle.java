package com.omegabot.ui;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaNavBars.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/omegabot/ui/OmegaNavStyle;", "", "id", "", ChatSearchUnits.TITLE, "desc", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDesc", "OPENBOT", "GRADIENT_CAPSULE", "GLASS", "MINIMAL_DARK", "FLOATING_CAPSULE", "SLIDING_LINE", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OmegaNavStyle {
    OPENBOT("openbot", "OpenBot 平铺", "默认：贴底的平铺底栏，顶部一条细线，选中项图标后有浅色小胶囊"),
    GRADIENT_CAPSULE("gradient_capsule", "渐变胶囊", "蓝灰到暖橙的渐变描边，深色毛玻璃，选中项为浅色实心胶囊"),
    GLASS("glass", "玻璃胶囊", "半透明玻璃标签栏，选中项有胶囊高亮"),
    MINIMAL_DARK("minimal_dark", "极简深色", "纯黑圆角底栏，四个等宽入口，任务上有红色角标"),
    FLOATING_CAPSULE("floating_capsule", "悬浮胶囊", "中间黑色圆形 + 号，点开毛玻璃面板快速发起任务"),
    SLIDING_LINE("sliding_line", "滑动指示线", "顶部细线在 320ms 内平滑滑到当前标签");

    private final String desc;
    private final String id;
    private final String title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    OmegaNavStyle(String id, String title, String desc) {
        this.id = id;
        this.title = title;
        this.desc = desc;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: compiled from: OmegaNavBars.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/ui/OmegaNavStyle$Companion;", "", "<init>", "()V", "byId", "Lcom/omegabot/ui/OmegaNavStyle;", "id", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OmegaNavStyle byId(String id) {
            Object element$iv;
            OmegaNavStyle it;
            Iterable $this$firstOrNull$iv = OmegaNavStyle.getEntries();
            Iterator<OmegaNavStyle> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (OmegaNavStyle) element$iv;
            } while (!Intrinsics.areEqual(it.getId(), id));
            OmegaNavStyle omegaNavStyle = (OmegaNavStyle) element$iv;
            return omegaNavStyle == null ? OmegaNavStyle.OPENBOT : omegaNavStyle;
        }
    }

    public static EnumEntries<OmegaNavStyle> getEntries() {
        return $ENTRIES;
    }
}
