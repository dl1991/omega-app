package com.openminis.app.mibot.mail;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MailScreens.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/mibot/mail/MailRoutes;", "", "<init>", "()V", "LEDGER", "", "BOX", "box", "id", "pendingCli", "getPendingCli", "()Ljava/lang/String;", "setPendingCli", "(Ljava/lang/String;)V", "pendingTab", "getPendingTab", "setPendingTab", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MailRoutes {
    public static final String BOX = "mibot_mail_box/{id}";
    public static final String LEDGER = "mibot_mail";
    private static volatile String pendingCli;
    private static volatile String pendingTab;
    public static final MailRoutes INSTANCE = new MailRoutes();
    public static final int $stable = 8;

    private MailRoutes() {
    }

    public final String box(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "mibot_mail_box/" + id;
    }

    public final String getPendingCli() {
        return pendingCli;
    }

    public final void setPendingCli(String str) {
        pendingCli = str;
    }

    public final String getPendingTab() {
        return pendingTab;
    }

    public final void setPendingTab(String str) {
        pendingTab = str;
    }
}
