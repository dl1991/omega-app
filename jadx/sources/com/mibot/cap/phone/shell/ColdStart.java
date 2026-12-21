package com.mibot.cap.phone.shell;

import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColdStart.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/shell/ColdStart;", "", "<init>", "(Ljava/lang/String;I)V", "RESTART", "WARM", "IN_USE", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum ColdStart {
    RESTART,
    WARM,
    IN_USE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: ColdStart.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/shell/ColdStart$Companion;", "", "<init>", "()V", "decide", "Lcom/mibot/cap/phone/shell/ColdStart;", "taskDisplays", "", "", "agentDisplay", "visibleOnMain", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ColdStart decide(List<Integer> taskDisplays, int agentDisplay, boolean visibleOnMain) {
            Intrinsics.checkNotNullParameter(taskDisplays, "taskDisplays");
            if (visibleOnMain) {
                return ColdStart.IN_USE;
            }
            List<Integer> $this$any$iv = taskDisplays;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                for (Object element$iv : $this$any$iv) {
                    int it = ((Number) element$iv).intValue();
                    int it2 = it != agentDisplay ? 1 : 0;
                    if (it2 != 0) {
                        z = true;
                        break;
                    }
                }
            }
            return z ? ColdStart.WARM : ColdStart.RESTART;
        }
    }

    public static EnumEntries<ColdStart> getEntries() {
        return $ENTRIES;
    }
}
