package com.openminis.app.ui.sessions;

import com.mibot.core.uistate.UiStates;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListViewModel.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¨\u0006\u0006"}, d2 = {"allShownSelected", "", UiStates.SELECTED, "", "", "shown", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SessionListViewModelKt {
    public static final boolean allShownSelected(Set<String> selected, Set<String> shown) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(shown, "shown");
        return !shown.isEmpty() && selected.containsAll(shown);
    }
}
