package com.openminis.app.mcp.oauth;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MCPOAuthDiscovery.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0011B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/mcp/oauth/McpDiscoveryException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "kind", "Lcom/openminis/app/mcp/oauth/McpDiscoveryException$Kind;", "detail", "", NotificationCompat.CATEGORY_STATUS, "", "<init>", "(Lcom/openminis/app/mcp/oauth/McpDiscoveryException$Kind;Ljava/lang/String;I)V", "getKind", "()Lcom/openminis/app/mcp/oauth/McpDiscoveryException$Kind;", "getDetail", "()Ljava/lang/String;", "getStatus", "()I", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class McpDiscoveryException extends Exception {
    public static final int $stable = 0;
    private final String detail;
    private final Kind kind;
    private final int status;

    public /* synthetic */ McpDiscoveryException(Kind kind, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(kind, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? 0 : i);
    }

    public final Kind getKind() {
        return this.kind;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final int getStatus() {
        return this.status;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public McpDiscoveryException(Kind kind, String detail, int status) {
        String it;
        Intrinsics.checkNotNullParameter(kind, "kind");
        super(kind.name() + ((detail == null || (it = new StringBuilder().append(": ").append(detail).toString()) == null) ? "" : it) + (status != 0 ? " (HTTP " + status + ")" : ""));
        this.kind = kind;
        this.detail = detail;
        this.status = status;
    }

    /* JADX INFO: compiled from: MCPOAuthDiscovery.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/mcp/oauth/McpDiscoveryException$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "DCR_UNSUPPORTED", "NOT_PROTECTED", "BAD_SERVER_URL", "NO_AUTHORIZATION_SERVER", "BAD_AUTHORIZATION_SERVER_URL", "METADATA_INCOMPLETE", "METADATA_UNREADABLE", "NO_PKCE", "BAD_REGISTRATION_ENDPOINT", "REGISTRATION_REJECTED", "REGISTRATION_UNREADABLE", "HTTP_STATUS", "UNREADABLE", "NETWORK", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        DCR_UNSUPPORTED,
        NOT_PROTECTED,
        BAD_SERVER_URL,
        NO_AUTHORIZATION_SERVER,
        BAD_AUTHORIZATION_SERVER_URL,
        METADATA_INCOMPLETE,
        METADATA_UNREADABLE,
        NO_PKCE,
        BAD_REGISTRATION_ENDPOINT,
        REGISTRATION_REJECTED,
        REGISTRATION_UNREADABLE,
        HTTP_STATUS,
        UNREADABLE,
        NETWORK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }
}
