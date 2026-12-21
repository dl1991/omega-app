package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.ToolTextTail;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ToolContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¨\u0006\u0003"}, d2 = {"capField", "", "s", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ToolContextKt {
    public static final String capField(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String it = StringsKt.trim((CharSequence) s).toString();
        if (it.length() <= 200) {
            return it;
        }
        return StringsKt.take(it, 199) + ToolTextTail.ELLIPSIS;
    }
}
