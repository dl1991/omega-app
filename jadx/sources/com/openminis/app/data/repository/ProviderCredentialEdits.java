package com.openminis.app.data.repository;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: ProviderRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/data/repository/ProviderCredentialEdits;", "", "<init>", "()V", "_ids", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "ids", "Lkotlinx/coroutines/flow/SharedFlow;", "getIds", "()Lkotlinx/coroutines/flow/SharedFlow;", "changed", "", "instanceId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderCredentialEdits {
    public static final ProviderCredentialEdits INSTANCE = new ProviderCredentialEdits();
    private static final MutableSharedFlow<String> _ids = SharedFlowKt.MutableSharedFlow$default(0, 64, null, 5, null);
    private static final SharedFlow<String> ids = _ids;
    public static final int $stable = 8;

    private ProviderCredentialEdits() {
    }

    public final SharedFlow<String> getIds() {
        return ids;
    }

    public final void changed(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        _ids.tryEmit(instanceId);
    }
}
