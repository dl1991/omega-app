package com.omegabot.ui;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaIconStyles.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, d2 = {"Lcom/omegabot/ui/OmegaIconStyle;", "", "id", "", ChatSearchUnits.TITLE, "desc", "credit", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDesc", "getCredit", "OMEGA", "LUCIDE", "TABLER", "PHOSPHOR", "MATERIAL", "CLASSIC", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OmegaIconStyle {
    OMEGA("omega", "Omega 签名", "双色调 · 1.6 线 + 25% 柔和填充，选中为导航渐变", "OmegaBot 原创"),
    LUCIDE("lucide", "细线", "1.25 极细线，永不填充，选中只变色", "lucide-static · ISC"),
    TABLER("tabler", "粗线", "2.3 粗线 · 圆头圆角", "@tabler/icons · MIT"),
    PHOSPHOR("phosphor", "双色", "Phosphor Duotone · 主题色填充层 + 线条", "@phosphor-icons/core · MIT"),
    MATERIAL("material", "实心", "Material Symbols Rounded · 全部实心", "@material-symbols/svg-300 · Apache-2.0"),
    CLASSIC("classic", "彩色方块", "白色图标 + 各自彩色圆角方块（类 iOS 设置）", "OmegaBot 原创");

    private final String credit;
    private final String desc;
    private final String id;
    private final String title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    OmegaIconStyle(String id, String title, String desc, String credit) {
        this.id = id;
        this.title = title;
        this.desc = desc;
        this.credit = credit;
    }

    public final String getCredit() {
        return this.credit;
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

    /* JADX INFO: compiled from: OmegaIconStyles.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/ui/OmegaIconStyle$Companion;", "", "<init>", "()V", "byId", "Lcom/omegabot/ui/OmegaIconStyle;", "id", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OmegaIconStyle byId(String id) {
            Object element$iv;
            OmegaIconStyle it;
            Iterable $this$firstOrNull$iv = OmegaIconStyle.getEntries();
            Iterator<OmegaIconStyle> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (OmegaIconStyle) element$iv;
            } while (!Intrinsics.areEqual(it.getId(), id));
            OmegaIconStyle omegaIconStyle = (OmegaIconStyle) element$iv;
            return omegaIconStyle == null ? OmegaIconStyle.OMEGA : omegaIconStyle;
        }
    }

    public static EnumEntries<OmegaIconStyle> getEntries() {
        return $ENTRIES;
    }
}
