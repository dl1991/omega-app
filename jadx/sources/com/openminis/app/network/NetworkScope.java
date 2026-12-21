package com.openminis.app.network;

import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: NetworkSettings.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/network/NetworkScope;", "", "tag", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "SHELL", "BROWSER", "MCP", "BACKUP", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum NetworkScope {
    SHELL(ShellTransparentNet.SHELL_TAG),
    BROWSER("browser"),
    MCP(Routes.MCP),
    BACKUP("backup");

    private final String tag;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    NetworkScope(String tag) {
        this.tag = tag;
    }

    public final String getTag() {
        return this.tag;
    }

    public static EnumEntries<NetworkScope> getEntries() {
        return $ENTRIES;
    }
}
