package com.openminis.app.mibot.module;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Module.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\nJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\bJ\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\bJ\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/mibot/module/ModuleRegistry;", "", "<init>", "()V", "_modules", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lcom/openminis/app/mibot/module/ModuleManifest;", "_enabled", "", "modules", "", "getModules", "()Ljava/util/List;", ModuleCapability.REGISTER, "", "m", "all", "byId", "id", "byCapability", "cap", "isEnabled", "", "setEnabled", "on", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModuleRegistry {
    public static final int $stable = 0;
    public static final ModuleRegistry INSTANCE = new ModuleRegistry();
    private static final SnapshotStateList<ModuleManifest> _modules = SnapshotStateKt.mutableStateListOf();
    private static final SnapshotStateList<String> _enabled = SnapshotStateKt.mutableStateListOf();

    private ModuleRegistry() {
    }

    public final List<ModuleManifest> getModules() {
        return _modules;
    }

    public final void register(ModuleManifest m) {
        Intrinsics.checkNotNullParameter(m, "m");
        Iterable $this$none$iv = _modules;
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                ModuleManifest it = (ModuleManifest) element$iv;
                if (Intrinsics.areEqual(it.getId(), m.getId())) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            _modules.add(m);
        }
    }

    public final List<ModuleManifest> all() {
        return _modules;
    }

    public final ModuleManifest byId(String id) {
        ModuleManifest next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<ModuleManifest> it = _modules.iterator();
        while (it.hasNext()) {
            next = it.next();
            ModuleManifest it2 = next;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return next;
            }
        }
        next = null;
        return next;
    }

    public final List<ModuleManifest> byCapability(String cap) {
        Intrinsics.checkNotNullParameter(cap, "cap");
        Iterable $this$filter$iv = _modules;
        Collection destination$iv$iv = new ArrayList();
        for (ModuleManifest moduleManifest : $this$filter$iv) {
            ModuleManifest it = moduleManifest;
            if (it.getCapabilities().contains(cap)) {
                destination$iv$iv.add(moduleManifest);
            }
        }
        return (List) destination$iv$iv;
    }

    public final boolean isEnabled(String id) {
        ModuleManifest it;
        Intrinsics.checkNotNullParameter(id, "id");
        if (_enabled.contains(id)) {
            return true;
        }
        Iterator<ModuleManifest> it2 = _modules.iterator();
        do {
            if (!it2.hasNext()) {
                it = null;
                break;
            }
            it = it2.next();
        } while (!Intrinsics.areEqual(it.getId(), id));
        ModuleManifest it3 = it;
        return it3 != null && _enabled.contains(it3.getId());
    }

    public final void setEnabled(String id, boolean on) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!on) {
            _enabled.remove(id);
        } else if (!_enabled.contains(id)) {
            _enabled.add(id);
        }
    }
}
