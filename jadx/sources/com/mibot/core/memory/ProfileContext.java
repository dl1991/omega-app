package com.mibot.core.memory;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ProfileStore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/mibot/core/memory/ProfileContext;", "", "<init>", "()V", "render", "", "snapshot", "", "Lcom/mibot/core/memory/ProfileEntry;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProfileContext {
    public static final ProfileContext INSTANCE = new ProfileContext();

    private ProfileContext() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence render$lambda$1(ProfileEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "- " + it.getText();
    }

    public final String render(List<ProfileEntry> snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        List<ProfileEntry> list = !snapshot.isEmpty() ? snapshot : null;
        if (list != null) {
            return CollectionsKt.joinToString$default(list, StringUtils.LF, "User profile (for reference only; what the user says in this turn takes precedence):\n", null, 0, null, new Function1() { // from class: com.mibot.core.memory.ProfileContext$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProfileContext.render$lambda$1((ProfileEntry) obj);
                }
            }, 28, null);
        }
        return null;
    }
}
