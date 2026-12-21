package com.mibot.core.access;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppAccess.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/mibot/core/access/AppAccessPolicy;", "", "current", "Lcom/mibot/core/access/AppAccessState;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AppAccessPolicy {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    AppAccessState current();

    /* JADX INFO: compiled from: AppAccess.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/access/AppAccessPolicy$Companion;", "", "<init>", "()V", "ALLOW", "Lcom/mibot/core/access/AppAccessPolicy;", "getALLOW", "()Lcom/mibot/core/access/AppAccessPolicy;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final AppAccessPolicy ALLOW = new AppAccessPolicy() { // from class: com.mibot.core.access.AppAccessPolicy$Companion$$ExternalSyntheticLambda0
            @Override // com.mibot.core.access.AppAccessPolicy
            public final AppAccessState current() {
                return AppAccessPolicy.Companion.ALLOW$lambda$0();
            }
        };

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AppAccessState ALLOW$lambda$0() {
            return new AppAccessState(null, null, null, false, 0L, 31, null);
        }

        public final AppAccessPolicy getALLOW() {
            return ALLOW;
        }
    }
}
