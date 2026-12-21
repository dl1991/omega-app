package com.openminis.app.mibot.vault;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VaultScreens.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultRoutes;", "", "<init>", "()V", "LIST", "", "EDIT", "AUDIT", "DISCOVER", "SERVICE", "edit", "id", NotificationCompat.CATEGORY_SERVICE, "sid", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VaultRoutes {
    public static final int $stable = 0;
    public static final String AUDIT = "mibot_vault_audit";
    public static final String DISCOVER = "mibot_vault_discover";
    public static final String EDIT = "mibot_vault_edit/{id}";
    public static final VaultRoutes INSTANCE = new VaultRoutes();
    public static final String LIST = "mibot_vault";
    public static final String SERVICE = "mibot_vault_service/{sid}";

    private VaultRoutes() {
    }

    public final String edit(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "mibot_vault_edit/" + id;
    }

    public final String service(String sid) {
        Intrinsics.checkNotNullParameter(sid, "sid");
        return "mibot_vault_service/" + Uri.encode(sid);
    }
}
