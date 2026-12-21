package com.omegabot.ui;

import androidx.compose.ui.graphics.ColorKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/omegabot/ui/OmegaChatColor;", "", "id", "", ChatSearchUnits.TITLE, "color", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getTitle", "getColor-0d7_KjU", "()J", "J", "MAGENTA", "LILAC", "BLUE", "GREEN", "ORANGE", "GRAPHITE", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OmegaChatColor {
    MAGENTA("magenta", "品红", ColorKt.Color(4291774142L)),
    LILAC("lilac", "丁香紫", ColorKt.Color(4287257830L)),
    BLUE("blue", "海蓝", ColorKt.Color(4282347496L)),
    GREEN("green", "青绿", ColorKt.Color(4280262251L)),
    ORANGE("orange", "暖橙", ColorKt.Color(4292438315L)),
    GRAPHITE("graphite", "石墨", ColorKt.Color(4282006080L));

    private final long color;
    private final String id;
    private final String title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    OmegaChatColor(String id, String title, long color) {
        this.id = id;
        this.title = title;
        this.color = color;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: compiled from: OmegaOpenBot.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/ui/OmegaChatColor$Companion;", "", "<init>", "()V", "byId", "Lcom/omegabot/ui/OmegaChatColor;", "id", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OmegaChatColor byId(String id) {
            Object element$iv;
            OmegaChatColor it;
            Iterable $this$firstOrNull$iv = OmegaChatColor.getEntries();
            Iterator<OmegaChatColor> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (OmegaChatColor) element$iv;
            } while (!Intrinsics.areEqual(it.getId(), id));
            OmegaChatColor omegaChatColor = (OmegaChatColor) element$iv;
            return omegaChatColor == null ? OmegaChatColor.MAGENTA : omegaChatColor;
        }
    }

    public static EnumEntries<OmegaChatColor> getEntries() {
        return $ENTRIES;
    }
}
