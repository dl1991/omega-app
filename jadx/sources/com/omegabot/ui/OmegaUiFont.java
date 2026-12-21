package com.omegabot.ui;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaFonts.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/omegabot/ui/OmegaUiFont;", "", "id", "", ChatSearchUnits.TITLE, "license", "approxMb", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getTitle", "getLicense", "getApproxMb", "()I", "SYSTEM", "HARMONY", "MISANS", "NOTO", "WENKAI", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OmegaUiFont {
    SYSTEM("system", "系统默认", "跟随系统", 0),
    HARMONY("harmony", "HarmonyOS Sans", "华为 HarmonyOS Sans 字体许可协议 · 免费商用", 11),
    MISANS("misans", "MiSans", "小米 MiSans 字体知识产权许可协议 · 免费商用", 11),
    NOTO("noto", "思源黑体 Noto Sans SC", "SIL Open Font License 1.1", 17),
    WENKAI("wenkai", "霞鹜文楷 LXGW WenKai", "SIL Open Font License 1.1", 25);

    private final int approxMb;
    private final String id;
    private final String license;
    private final String title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    OmegaUiFont(String id, String title, String license, int approxMb) {
        this.id = id;
        this.title = title;
        this.license = license;
        this.approxMb = approxMb;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getLicense() {
        return this.license;
    }

    public final int getApproxMb() {
        return this.approxMb;
    }

    /* JADX INFO: compiled from: OmegaFonts.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/ui/OmegaUiFont$Companion;", "", "<init>", "()V", "byId", "Lcom/omegabot/ui/OmegaUiFont;", "id", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OmegaUiFont byId(String id) {
            Object element$iv;
            OmegaUiFont it;
            Iterable $this$firstOrNull$iv = OmegaUiFont.getEntries();
            Iterator<OmegaUiFont> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (OmegaUiFont) element$iv;
            } while (!Intrinsics.areEqual(it.getId(), id));
            OmegaUiFont omegaUiFont = (OmegaUiFont) element$iv;
            return omegaUiFont == null ? OmegaUiFont.SYSTEM : omegaUiFont;
        }
    }

    public static EnumEntries<OmegaUiFont> getEntries() {
        return $ENTRIES;
    }
}
