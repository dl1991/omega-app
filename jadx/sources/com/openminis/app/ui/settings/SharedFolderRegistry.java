package com.openminis.app.ui.settings;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.ui.graphics.ColorKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.ui.navigation.Routes;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedFoldersScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/settings/SharedFolderRegistry;", "", "<init>", "()V", "entries", "", "Lcom/openminis/app/ui/settings/SharedFolderEntry;", "getEntries", "()Ljava/util/List;", "find", "id", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedFolderRegistry {
    public static final SharedFolderRegistry INSTANCE = new SharedFolderRegistry();
    private static final List<SharedFolderEntry> entries = CollectionsKt.listOf((Object[]) new SharedFolderEntry[]{new SharedFolderEntry(WebAppShortcutRepository.SCOPE_SHARED, R.string.shared_folder_name_shared, "/var/minis/shared", true, FolderKt.getFolder(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9409getAccent0d7_KjU(), null), new SharedFolderEntry(Routes.SKILLS, R.string.shared_folder_name_skills, "/var/minis/skills", false, AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), OmegaTokens.INSTANCE.m9410getAccent20d7_KjU(), null), new SharedFolderEntry(Routes.MEMORY, R.string.shared_folder_name_memory, "/var/minis/memory", false, PsychologyKt.getPsychology(Icons.Outlined.INSTANCE), ColorKt.Color(4294913365L), null)});
    public static final int $stable = 8;

    private SharedFolderRegistry() {
    }

    public final List<SharedFolderEntry> getEntries() {
        return entries;
    }

    public final SharedFolderEntry find(String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = entries;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            SharedFolderEntry it2 = (SharedFolderEntry) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (SharedFolderEntry) element$iv;
            }
        }
        element$iv = null;
        return (SharedFolderEntry) element$iv;
    }
}
