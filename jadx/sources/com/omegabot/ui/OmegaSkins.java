package com.omegabot.ui;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaSkins.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/omegabot/ui/OmegaSkins;", "", "<init>", "()V", "Mono", "Lcom/omegabot/ui/OmegaSkin;", "getMono", "()Lcom/omegabot/ui/OmegaSkin;", "Aurora", "getAurora", "ObsidianGold", "getObsidianGold", "Midnight", "getMidnight", "Jade", "getJade", "Paper", "getPaper", "Ember", "getEmber", "OpenBot", "getOpenBot", "OpenBotDay", "getOpenBotDay", "all", "", "getAll", "()Ljava/util/List;", "byId", "id", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaSkins {
    private static final OmegaSkin Aurora;
    private static final OmegaSkin Jade;
    private static final OmegaSkin Midnight;
    private static final OmegaSkin Mono;
    private static final OmegaSkin ObsidianGold;
    private static final List<OmegaSkin> all;
    public static final OmegaSkins INSTANCE = new OmegaSkins();
    private static final OmegaSkin Paper = new OmegaSkin("paper", "纸白", "象牙白 · 墨黑 · 一点朱", false, ColorKt.Color(4294440174L), ColorKt.Color(4294967295L), ColorKt.Color(4293979364L), ColorKt.Color(4293058002L), ColorKt.Color(4279505940L), ColorKt.Color(4285426275L), ColorKt.Color(4282005556L), ColorKt.Color(4279505940L), ColorKt.Color(4291314735L), Color.INSTANCE.m5240getWhite0d7_KjU(), ColorKt.Color(4281240407L), ColorKt.Color(4290214175L), ColorKt.Color(4291314735L), null);
    private static final OmegaSkin Ember = new OmegaSkin("ember", "赤陶", "暖黑 · 赤陶橙", true, ColorKt.Color(4279373067L), ColorKt.Color(4279964689L), ColorKt.Color(4280424725L), ColorKt.Color(4281542175L), ColorKt.Color(4294372839L), ColorKt.Color(4288514944L), ColorKt.Color(4292396988L), ColorKt.Color(4292901455L), ColorKt.Color(4294096012L), ColorKt.Color(4280159493L), 0, 0, 0, 114688, null);
    private static final OmegaSkin OpenBot = new OmegaSkin("openbot", "OpenBot 夜", "柔黑 · 灰卡片 · 丁香紫", true, ColorKt.Color(4279374354L), ColorKt.Color(4279966492L), ColorKt.Color(4280558630L), ColorKt.Color(4281348147L), ColorKt.Color(4294309366L), ColorKt.Color(4288519587L), ColorKt.Color(4292006614L), ColorKt.Color(4291406069L), ColorKt.Color(4288379887L), ColorKt.Color(4279898148L), 0, 0, 0, 114688, null);
    private static final OmegaSkin OpenBotDay = new OmegaSkin("openbot_light", "OpenBot 昼", "浅灰底 · 白卡片 · 紫", false, ColorKt.Color(4294243574L), ColorKt.Color(4294967295L), ColorKt.Color(4293585645L), ColorKt.Color(4292532959L), ColorKt.Color(4279374356L), ColorKt.Color(4285295730L), ColorKt.Color(4282006078L), ColorKt.Color(4286336475L), ColorKt.Color(4289759984L), Color.INSTANCE.m5240getWhite0d7_KjU(), ColorKt.Color(4280262231L), ColorKt.Color(4290214175L), ColorKt.Color(4292294443L), null);
    public static final int $stable = 8;

    private OmegaSkins() {
    }

    static {
        int i = 114688;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z = true;
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        Mono = new OmegaSkin("mono", "纯黑", "纯黑 · 一点白", z, ColorKt.Color(4278190080L), ColorKt.Color(4279308563L), ColorKt.Color(4279769115L), ColorKt.Color(4280756010L), ColorKt.Color(4294309367L), ColorKt.Color(4287532691L), ColorKt.Color(4291282892L), ColorKt.Color(4294309367L), ColorKt.Color(4288782762L), ColorKt.Color(4278848010L), j, j2, j3, i, defaultConstructorMarker);
        long j4 = 0;
        Aurora = new OmegaSkin("aurora", "极光", "黑底 · 电紫到青", true, ColorKt.Color(4278190080L), ColorKt.Color(4279308564L), ColorKt.Color(4279703324L), ColorKt.Color(4280690222L), ColorKt.Color(4294309367L), ColorKt.Color(4287532696L), ColorKt.Color(4291414481L), ColorKt.Color(4286340351L), ColorKt.Color(4280472558L), Color.INSTANCE.m5240getWhite0d7_KjU(), j4, 0L, 0L, 114688, null);
        ObsidianGold = new OmegaSkin("obsidian", "曜石金", "曜石黑 · 香槟金", z, ColorKt.Color(4278519045L), ColorKt.Color(4279374096L), ColorKt.Color(4279834388L), ColorKt.Color(4280952353L), ColorKt.Color(4294176743L), ColorKt.Color(4287925374L), ColorKt.Color(4291806902L), ColorKt.Color(4291405930L), ColorKt.Color(4293448610L), ColorKt.Color(4279899144L), j, j2, j3, i, defaultConstructorMarker);
        Midnight = new OmegaSkin("midnight", "午夜蓝", "深海军蓝 · 冰蓝", true, ColorKt.Color(4278915104L), ColorKt.Color(4279376430L), ColorKt.Color(4279705656L), ColorKt.Color(4280561746L), ColorKt.Color(4293587199L), ColorKt.Color(4286943923L), ColorKt.Color(4291022052L), ColorKt.Color(4287613183L), ColorKt.Color(4290307839L), ColorKt.Color(4278653994L), 0L, 0L, j4, 114688, null);
        Jade = new OmegaSkin("jade", "墨玉", "炭灰 · 玉绿", z, ColorKt.Color(4279111952L), ColorKt.Color(4279638552L), ColorKt.Color(4280033567L), ColorKt.Color(4280954925L), ColorKt.Color(4293784560L), ColorKt.Color(4287272592L), ColorKt.Color(4291219915L), ColorKt.Color(4282365579L), ColorKt.Color(4287551929L), ColorKt.Color(4278457357L), j, j2, j3, i, defaultConstructorMarker);
        all = CollectionsKt.listOf((Object[]) new OmegaSkin[]{OpenBot, OpenBotDay, Mono, Aurora, ObsidianGold, Midnight, Jade, Paper, Ember});
    }

    public final OmegaSkin getMono() {
        return Mono;
    }

    public final OmegaSkin getAurora() {
        return Aurora;
    }

    public final OmegaSkin getObsidianGold() {
        return ObsidianGold;
    }

    public final OmegaSkin getMidnight() {
        return Midnight;
    }

    public final OmegaSkin getJade() {
        return Jade;
    }

    public final OmegaSkin getPaper() {
        return Paper;
    }

    public final OmegaSkin getEmber() {
        return Ember;
    }

    public final OmegaSkin getOpenBot() {
        return OpenBot;
    }

    public final OmegaSkin getOpenBotDay() {
        return OpenBotDay;
    }

    public final List<OmegaSkin> getAll() {
        return all;
    }

    public final OmegaSkin byId(String id) {
        Object element$iv;
        OmegaSkin it;
        Iterable $this$firstOrNull$iv = all;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (OmegaSkin) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), id));
        OmegaSkin omegaSkin = (OmegaSkin) element$iv;
        return omegaSkin == null ? OpenBot : omegaSkin;
    }
}
