package com.openminis.app.backup;

import com.google.android.gms.common.internal.ImagesContract;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupCredentialRestore.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0005J\"\u0010\f\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/backup/BackupCredentialRestore;", "", "<init>", "()V", "shouldWrite", "", "slot", "Lcom/openminis/app/backup/BackupCredentialRestore$Slot;", ImagesContract.LOCAL, "", "backup", "replaceLogin", "restore", "", "store", "Lcom/openminis/app/backup/BackupCredentialRestore$Store;", "Kind", "Slot", "Store", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupCredentialRestore {
    public static final int $stable = 0;
    public static final BackupCredentialRestore INSTANCE = new BackupCredentialRestore();

    /* JADX INFO: compiled from: BackupCredentialRestore.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lcom/openminis/app/backup/BackupCredentialRestore$Store;", "", "supports", "", "slot", "Lcom/openminis/app/backup/BackupCredentialRestore$Slot;", "read", "", "write", "", "value", "oauthNeedsReauth", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Store {
        boolean oauthNeedsReauth();

        String read(Slot slot);

        boolean supports(Slot slot);

        void write(Slot slot, String value);
    }

    /* JADX INFO: compiled from: BackupCredentialRestore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.API_KEY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Kind.OAUTH.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: BackupCredentialRestore.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/backup/BackupCredentialRestore$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "API_KEY", "OAUTH", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        API_KEY,
        OAUTH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    private BackupCredentialRestore() {
    }

    /* JADX INFO: compiled from: BackupCredentialRestore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/openminis/app/backup/BackupCredentialRestore$Slot;", "", "kind", "Lcom/openminis/app/backup/BackupCredentialRestore$Kind;", "<init>", "(Ljava/lang/String;ILcom/openminis/app/backup/BackupCredentialRestore$Kind;)V", "getKind", "()Lcom/openminis/app/backup/BackupCredentialRestore$Kind;", "API_KEY", "MANUAL_OAUTH_TOKEN", "OAUTH_TOKEN", "OAUTH_EMAIL", "OAUTH_GCP_PROJECT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Slot {
        API_KEY(Kind.API_KEY),
        MANUAL_OAUTH_TOKEN(Kind.API_KEY),
        OAUTH_TOKEN(Kind.OAUTH),
        OAUTH_EMAIL(Kind.OAUTH),
        OAUTH_GCP_PROJECT(Kind.OAUTH);

        private final Kind kind;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Slot(Kind kind) {
            this.kind = kind;
        }

        public final Kind getKind() {
            return this.kind;
        }

        public static EnumEntries<Slot> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean shouldWrite(Slot slot, String local, String backup, boolean replaceLogin) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(backup, "backup");
        String str = local;
        if (str == null || str.length() == 0) {
            return true;
        }
        if (Intrinsics.areEqual(local, backup)) {
            return false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[slot.getKind().ordinal()]) {
            case 1:
                return true;
            case 2:
                return replaceLogin;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    public final boolean restore(Map<Slot, String> backup, Store store) {
        boolean hasOAuth;
        boolean replaceLogin;
        Intrinsics.checkNotNullParameter(backup, "backup");
        Intrinsics.checkNotNullParameter(store, "store");
        Iterable $this$any$iv = backup.keySet();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object element$iv = it.next();
                    Slot it2 = (Slot) element$iv;
                    if (it2.getKind() == Kind.OAUTH) {
                        hasOAuth = true;
                        break;
                    }
                } else {
                    hasOAuth = false;
                    break;
                }
            }
        } else {
            hasOAuth = false;
        }
        boolean needsReauth = hasOAuth && store.oauthNeedsReauth();
        if (hasOAuth) {
            if (!needsReauth) {
                String str = store.read(Slot.OAUTH_TOKEN);
                if (!(str == null || str.length() == 0)) {
                    replaceLogin = false;
                }
            }
            replaceLogin = true;
        } else {
            replaceLogin = false;
        }
        boolean wrote = false;
        for (Slot slot : Slot.getEntries()) {
            String value = backup.get(slot);
            if (value != null && store.supports(slot)) {
                if (shouldWrite(slot, store.read(slot), value, slot.getKind() == Kind.OAUTH && replaceLogin)) {
                    store.write(slot, value);
                    wrote = true;
                }
            }
        }
        return wrote;
    }
}
