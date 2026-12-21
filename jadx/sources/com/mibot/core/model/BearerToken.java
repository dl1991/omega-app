package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: ResponsesModel.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nJ\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\tR\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/mibot/core/model/BearerToken;", "", "refreshable", "", "getRefreshable", "()Z", "get", "", "fresh", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BearerToken {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    Object get(boolean z, Continuation<? super String> continuation);

    boolean getRefreshable();

    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getRefreshable(BearerToken $this) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ResponsesModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/model/BearerToken$Companion;", "", "<init>", "()V", "fixed", "Lcom/mibot/core/model/BearerToken;", "key", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final BearerToken fixed(final String key) {
            return new BearerToken() { // from class: com.mibot.core.model.BearerToken$Companion$fixed$1
                @Override // com.mibot.core.model.BearerToken
                public boolean getRefreshable() {
                    return BearerToken.DefaultImpls.getRefreshable(this);
                }

                @Override // com.mibot.core.model.BearerToken
                public Object get(boolean fresh, Continuation<? super String> continuation) {
                    return key;
                }
            };
        }
    }
}
