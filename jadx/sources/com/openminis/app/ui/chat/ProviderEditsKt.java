package com.openminis.app.ui.chat;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.data.model.ProviderInstance;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderEdits.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a6\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¨\u0006\u0007"}, d2 = {"editedProviderInstanceIds", "", "", "before", "", "Lcom/openminis/app/data/model/ProviderInstance;", MainScreenWatch.KEY_NOW, "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ProviderEditsKt {
    public static final Set<String> editedProviderInstanceIds(Map<String, ProviderInstance> before, Map<String, ProviderInstance> now) {
        Intrinsics.checkNotNullParameter(before, "before");
        Intrinsics.checkNotNullParameter(now, "now");
        Map destination$iv$iv = new LinkedHashMap();
        for (Map.Entry<String, ProviderInstance> entry : now.entrySet()) {
            String id = entry.getKey();
            ProviderInstance inst = entry.getValue();
            if ((before.get(id) == null || Intrinsics.areEqual(before.get(id), inst)) ? false : true) {
                destination$iv$iv.put(entry.getKey(), entry.getValue());
            }
        }
        return destination$iv$iv.keySet();
    }
}
