package com.openminis.app.mibot.mail;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: MailCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/mibot/mail/ProbeStatus;", "", "zh", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getZh", "()Ljava/lang/String;", "OK", "TOKEN_EXPIRED", "PLATFORM_DOWN", "DELETED", "RATE_LIMITED", "NEEDS_CONFIG", "ERROR", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ProbeStatus {
    OK("正常"),
    TOKEN_EXPIRED("token过期"),
    PLATFORM_DOWN("平台不可用"),
    DELETED("邮箱被删"),
    RATE_LIMITED("被限流"),
    NEEDS_CONFIG("需配置"),
    ERROR("出错");

    private final String zh;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    ProbeStatus(String zh) {
        this.zh = zh;
    }

    public final String getZh() {
        return this.zh;
    }

    public static EnumEntries<ProbeStatus> getEntries() {
        return $ENTRIES;
    }
}
