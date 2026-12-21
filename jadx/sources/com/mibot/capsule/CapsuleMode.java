package com.mibot.capsule;

import androidx.autofill.HintConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapsuleMode.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/mibot/capsule/CapsuleMode;", "", "<init>", "(Ljava/lang/String;I)V", "Off", "DuringTasks", "Always", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CapsuleMode {
    Off,
    DuringTasks,
    Always;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final CapsuleMode DEFAULT = Always;

    /* JADX INFO: compiled from: CapsuleMode.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/mibot/capsule/CapsuleMode$Companion;", "", "<init>", "()V", "DEFAULT", "Lcom/mibot/capsule/CapsuleMode;", "getDEFAULT", "()Lcom/mibot/capsule/CapsuleMode;", "parse", HintConstants.AUTOFILL_HINT_NAME, "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CapsuleMode getDEFAULT() {
            return CapsuleMode.DEFAULT;
        }

        public final CapsuleMode parse(String name) {
            Object element$iv;
            CapsuleMode it;
            Iterable $this$firstOrNull$iv = CapsuleMode.getEntries();
            Iterator<CapsuleMode> it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it2.next();
                it = (CapsuleMode) element$iv;
            } while (!Intrinsics.areEqual(it.name(), name));
            CapsuleMode capsuleMode = (CapsuleMode) element$iv;
            return capsuleMode == null ? getDEFAULT() : capsuleMode;
        }
    }

    public static EnumEntries<CapsuleMode> getEntries() {
        return $ENTRIES;
    }
}
