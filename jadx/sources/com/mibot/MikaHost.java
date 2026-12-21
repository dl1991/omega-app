package com.mibot;

import com.mibot.settings.AppAccessStore;
import com.mibot.teach.TeachRuntime;
import kotlin.Metadata;

/* JADX INFO: compiled from: MikaHost.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/mibot/MikaHost;", "", "appAccess", "Lcom/mibot/settings/AppAccessStore;", "getAppAccess", "()Lcom/mibot/settings/AppAccessStore;", "teachReady", "", "getTeachReady", "()Z", "teach", "Lcom/mibot/teach/TeachRuntime;", "getTeach", "()Lcom/mibot/teach/TeachRuntime;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MikaHost {
    AppAccessStore getAppAccess();

    TeachRuntime getTeach();

    boolean getTeachReady();

    /* JADX INFO: compiled from: MikaHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getTeachReady(MikaHost $this) {
            return false;
        }
    }
}
