package com.openminis.app.webapp;

import android.content.Context;
import com.openminis.app.data.db.WebAppShortcutEntity;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.sandbox.PRootKernel;
import java.io.File;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: WebAppPathResolver.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ$\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0005J\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/webapp/WebAppPathResolver;", "", "<init>", "()V", "resolve", "Ljava/io/File;", "context", "Landroid/content/Context;", "shortcut", "Lcom/openminis/app/data/db/WebAppShortcutEntity;", "inferScope", "Lkotlin/Triple;", "", "hostFile", "resolveSession", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebAppPathResolver {
    public static final int $stable = 0;
    public static final WebAppPathResolver INSTANCE = new WebAppPathResolver();

    private WebAppPathResolver() {
    }

    public final File resolve(Context context, WebAppShortcutEntity shortcut) {
        File file;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortcut, "shortcut");
        switch (shortcut.getPathScope()) {
            case "shared":
                file = PRootKernel.INSTANCE.resolveHostPath(shortcut.getHtmlPath());
                break;
            case "session_attachment":
                file = resolveSession(context, shortcut);
                break;
            case "mount":
                file = PRootKernel.INSTANCE.resolveHostPath(shortcut.getHtmlPath());
                break;
            default:
                file = null;
                break;
        }
        if (file == null) {
            return null;
        }
        File it = file;
        if (it.exists() && it.isFile()) {
            return file;
        }
        return null;
    }

    public final Triple<String, String, String> inferScope(File hostFile) {
        Intrinsics.checkNotNullParameter(hostFile, "hostFile");
        String hostAbs = hostFile.getAbsolutePath();
        Iterable $this$sortedByDescending$iv = PRootKernel.INSTANCE.getBindMounts().entrySet();
        List<Map.Entry> sorted = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.webapp.WebAppPathResolver$inferScope$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map.Entry it = (Map.Entry) t2;
                Map.Entry it2 = (Map.Entry) t;
                return ComparisonsKt.compareValues(Integer.valueOf(((String) it.getValue()).length()), Integer.valueOf(((String) it2.getValue()).length()));
            }
        });
        for (Map.Entry entry : sorted) {
            String linuxPrefix = (String) entry.getKey();
            String hostBase = (String) entry.getValue();
            String baseNorm = StringsKt.trimEnd(hostBase, IOUtils.DIR_SEPARATOR_UNIX);
            if (!Intrinsics.areEqual(hostAbs, baseNorm)) {
                Intrinsics.checkNotNull(hostAbs);
                if (StringsKt.startsWith$default(hostAbs, baseNorm + "/", false, 2, (Object) null)) {
                }
            }
            Intrinsics.checkNotNull(hostAbs);
            String tail = StringsKt.removePrefix(StringsKt.removePrefix(hostAbs, (CharSequence) baseNorm), (CharSequence) "/");
            String linuxPath = tail.length() == 0 ? linuxPrefix : linuxPrefix + "/" + tail;
            if (Intrinsics.areEqual(linuxPrefix, "/var/minis/shared")) {
                return new Triple<>(WebAppShortcutRepository.SCOPE_SHARED, null, linuxPath);
            }
            if (!StringsKt.startsWith$default(linuxPrefix, "/var/minis/mounts/", false, 2, (Object) null)) {
                return null;
            }
            String mountName = StringsKt.substringBefore$default(StringsKt.removePrefix(linuxPrefix, (CharSequence) "/var/minis/mounts/"), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            return new Triple<>(WebAppShortcutRepository.SCOPE_MOUNT, mountName, linuxPath);
        }
        return null;
    }

    private final File resolveSession(Context context, WebAppShortcutEntity shortcut) {
        String sessionId = shortcut.getScopeContext();
        if (sessionId == null) {
            return null;
        }
        if (StringsKt.startsWith$default(shortcut.getHtmlPath(), "/var/minis/", false, 2, (Object) null)) {
            return PRootKernel.INSTANCE.resolveSessionHostPath(sessionId, shortcut.getHtmlPath(), context);
        }
        File attachmentsDir = new File(context.getFilesDir(), "sessions/" + sessionId + "/attachments");
        return new File(attachmentsDir, shortcut.getHtmlPath());
    }
}
