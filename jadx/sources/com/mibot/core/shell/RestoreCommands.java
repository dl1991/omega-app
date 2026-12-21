package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperRestore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mibot/core/shell/RestoreCommands;", "", "<init>", "()V", "ENABLE_ACCESSIBILITY", "", "accessibility", "", "current", "component", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RestoreCommands {
    public static final String ENABLE_ACCESSIBILITY = "settings put secure accessibility_enabled 1";
    public static final RestoreCommands INSTANCE = new RestoreCommands();

    private RestoreCommands() {
    }

    public final List<String> accessibility(String current, String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return AccessibilityList.INSTANCE.contains(current, component) ? CollectionsKt.listOf(ENABLE_ACCESSIBILITY) : PermissionCommands.INSTANCE.writeAccessibility(AccessibilityList.INSTANCE.with(current, component));
    }
}
