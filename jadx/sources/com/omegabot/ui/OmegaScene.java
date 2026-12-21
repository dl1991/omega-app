package com.omegabot.ui;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0010B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0011"}, d2 = {"Lcom/omegabot/ui/OmegaScene;", "", "id", "", ChatSearchUnits.TITLE, "desc", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getDesc", AppKnowledgeDrafter.NOTHING, "DUNES", "NIGHT", "AURORA", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum OmegaScene {
    NONE(VoiceRole.NONE, "无", "纯色背景"),
    DUNES("dunes", "沙丘", "暖色低多边形沙丘，压在画面下方"),
    NIGHT("night", "星夜", "稀疏星点 + 一点蓝紫天光"),
    AURORA("aurora", "极光", "皮肤主色的柔光在顶部流动");

    private final String desc;
    private final String id;
    private final String title;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    OmegaScene(String id, String title, String desc) {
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

    /* JADX INFO: compiled from: OmegaOpenBot.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/omegabot/ui/OmegaScene$Companion;", "", "<init>", "()V", "byId", "Lcom/omegabot/ui/OmegaScene;", "id", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final OmegaScene byId(String id) {
            Object element$iv;
            OmegaScene it;
            Iterable $this$firstOrNull$iv = OmegaScene.getEntries();
            Iterator<OmegaScene> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (OmegaScene) element$iv;
            } while (!Intrinsics.areEqual(it.getId(), id));
            OmegaScene omegaScene = (OmegaScene) element$iv;
            return omegaScene == null ? OmegaScene.NONE : omegaScene;
        }
    }

    public static EnumEntries<OmegaScene> getEntries() {
        return $ENTRIES;
    }
}
