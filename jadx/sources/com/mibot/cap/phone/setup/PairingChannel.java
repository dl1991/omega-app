package com.mibot.cap.phone.setup;

import com.mibot.core.shell.PairingChannelHealth;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PairingNotifier.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mibot/cap/phone/setup/PairingChannel;", "", "<init>", "()V", "IDS", "", "", "getIDS", "()Ljava/util/List;", "LEGACY", "plan", "Lcom/mibot/cap/phone/setup/ChannelPlan;", "existing", "Lcom/mibot/cap/phone/setup/ChannelSnapshot;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PairingChannel {
    public static final String LEGACY = "pairing";
    public static final PairingChannel INSTANCE = new PairingChannel();
    private static final List<String> IDS = CollectionsKt.listOf((Object[]) new String[]{PairingNotifier.KEY_CODE, "pairing_alert"});
    public static final int $stable = 8;

    private PairingChannel() {
    }

    public final List<String> getIDS() {
        return IDS;
    }

    public final ChannelPlan plan(List<ChannelSnapshot> existing) {
        Object maxElem$iv;
        Intrinsics.checkNotNullParameter(existing, "existing");
        List<ChannelSnapshot> $this$filter$iv = existing;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ChannelSnapshot it = (ChannelSnapshot) element$iv$iv;
            if (IDS.contains(it.getId())) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                ChannelSnapshot it2 = (ChannelSnapshot) maxElem$iv;
                int maxValue$iv = IDS.indexOf(it2.getId());
                do {
                    Object e$iv = iterator$iv.next();
                    ChannelSnapshot it3 = (ChannelSnapshot) e$iv;
                    int v$iv = IDS.indexOf(it3.getId());
                    if (maxValue$iv < v$iv) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            maxElem$iv = null;
        }
        ChannelSnapshot current = (ChannelSnapshot) maxElem$iv;
        if (current == null) {
            return new ChannelPlan.Create((String) CollectionsKt.last((List) IDS));
        }
        String newer = (String) CollectionsKt.getOrNull(IDS, IDS.indexOf(current.getId()) + 1);
        if (current.getImportance() == 0) {
            return new ChannelPlan.Use(current.getId(), PairingChannelHealth.Off);
        }
        if (current.getImportance() >= 4) {
            return new ChannelPlan.Use(current.getId(), PairingChannelHealth.Ready);
        }
        if (current.getUserSet()) {
            return new ChannelPlan.Use(current.getId(), PairingChannelHealth.Lowered);
        }
        return newer != null ? new ChannelPlan.Create(newer) : new ChannelPlan.Use(current.getId(), PairingChannelHealth.Lowered);
    }
}
