package com.openminis.app.backup;

import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/backup/BackupCategory;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "CHATS", "SHARED_FILES", "SKILLS", "MEMORY", "PROVIDERS", "MCP_SERVERS", "VOICE_CORRECTIONS", "ENVIRONMENT_VARIABLES", "carriesFileTree", "", "getCarriesFileTree", "()Z", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum BackupCategory {
    CHATS("chats"),
    SHARED_FILES("shared_files"),
    SKILLS(Routes.SKILLS),
    MEMORY(Routes.MEMORY),
    PROVIDERS(Routes.PROVIDER_LIST),
    MCP_SERVERS("mcp_servers"),
    VOICE_CORRECTIONS("voice_corrections"),
    ENVIRONMENT_VARIABLES("environment_variables");

    private final String key;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: BackupFormat.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BackupCategory.values().length];
            try {
                iArr[BackupCategory.CHATS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BackupCategory.SHARED_FILES.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BackupCategory.SKILLS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[BackupCategory.MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[BackupCategory.PROVIDERS.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[BackupCategory.MCP_SERVERS.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[BackupCategory.VOICE_CORRECTIONS.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[BackupCategory.ENVIRONMENT_VARIABLES.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    BackupCategory(String key) {
        this.key = key;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getCarriesFileTree() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
                return true;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/backup/BackupCategory$Companion;", "", "<init>", "()V", "fromKey", "Lcom/openminis/app/backup/BackupCategory;", "key", "", "backupable", "", "getBackupable", "()Ljava/util/List;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BackupCategory fromKey(String key) {
            Object element$iv;
            Intrinsics.checkNotNullParameter(key, "key");
            Iterable $this$firstOrNull$iv = BackupCategory.getEntries();
            Iterator<BackupCategory> it = $this$firstOrNull$iv.iterator();
            while (it.hasNext()) {
                element$iv = it.next();
                BackupCategory it2 = (BackupCategory) element$iv;
                if (Intrinsics.areEqual(it2.getKey(), key)) {
                    return (BackupCategory) element$iv;
                }
            }
            element$iv = null;
            return (BackupCategory) element$iv;
        }

        public final List<BackupCategory> getBackupable() {
            Iterable $this$filter$iv = BackupCategory.getEntries();
            Collection destination$iv$iv = new ArrayList();
            for (BackupCategory backupCategory : $this$filter$iv) {
                BackupCategory it = backupCategory;
                if (it != BackupCategory.VOICE_CORRECTIONS) {
                    destination$iv$iv.add(backupCategory);
                }
            }
            return (List) destination$iv$iv;
        }
    }

    public static EnumEntries<BackupCategory> getEntries() {
        return $ENTRIES;
    }
}
