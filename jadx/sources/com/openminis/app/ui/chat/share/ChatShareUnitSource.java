package com.openminis.app.ui.chat.share;

import com.mibot.core.uistate.InterfacesKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatShareModel.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareUnitSource;", "", "id", "", InterfacesKt.DESCRIBED_ROLE, "Lcom/openminis/app/ui/chat/share/ChatShareUnitSource$Role;", "isCallback", "", "isHidden", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/chat/share/ChatShareUnitSource$Role;ZZ)V", "getId", "()Ljava/lang/String;", "getRole", "()Lcom/openminis/app/ui/chat/share/ChatShareUnitSource$Role;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Role", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatShareUnitSource {
    public static final int $stable = 0;
    private final String id;
    private final boolean isCallback;
    private final boolean isHidden;
    private final Role role;

    public static /* synthetic */ ChatShareUnitSource copy$default(ChatShareUnitSource chatShareUnitSource, String str, Role role, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatShareUnitSource.id;
        }
        if ((i & 2) != 0) {
            role = chatShareUnitSource.role;
        }
        if ((i & 4) != 0) {
            z = chatShareUnitSource.isCallback;
        }
        if ((i & 8) != 0) {
            z2 = chatShareUnitSource.isHidden;
        }
        return chatShareUnitSource.copy(str, role, z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Role getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsCallback() {
        return this.isCallback;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsHidden() {
        return this.isHidden;
    }

    public final ChatShareUnitSource copy(String id, Role role, boolean isCallback, boolean isHidden) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        return new ChatShareUnitSource(id, role, isCallback, isHidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatShareUnitSource)) {
            return false;
        }
        ChatShareUnitSource chatShareUnitSource = (ChatShareUnitSource) other;
        return Intrinsics.areEqual(this.id, chatShareUnitSource.id) && this.role == chatShareUnitSource.role && this.isCallback == chatShareUnitSource.isCallback && this.isHidden == chatShareUnitSource.isHidden;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.role.hashCode()) * 31) + Boolean.hashCode(this.isCallback)) * 31) + Boolean.hashCode(this.isHidden);
    }

    public String toString() {
        return "ChatShareUnitSource(id=" + this.id + ", role=" + this.role + ", isCallback=" + this.isCallback + ", isHidden=" + this.isHidden + ")";
    }

    public ChatShareUnitSource(String id, Role role, boolean isCallback, boolean isHidden) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(role, "role");
        this.id = id;
        this.role = role;
        this.isCallback = isCallback;
        this.isHidden = isHidden;
    }

    public final String getId() {
        return this.id;
    }

    public final Role getRole() {
        return this.role;
    }

    public final boolean isCallback() {
        return this.isCallback;
    }

    public final boolean isHidden() {
        return this.isHidden;
    }

    /* JADX INFO: compiled from: ChatShareModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatShareUnitSource$Role;", "", "<init>", "(Ljava/lang/String;I)V", "USER", "ASSISTANT", "OTHER", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Role {
        USER,
        ASSISTANT,
        OTHER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Role> getEntries() {
            return $ENTRIES;
        }
    }
}
