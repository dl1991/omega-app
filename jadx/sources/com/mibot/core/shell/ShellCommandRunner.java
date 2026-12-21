package com.mibot.core.shell;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RecoveryPermissions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/shell/ShellCommandRunner;", "", "exec", "", DshToolRegistry.COMMAND_TOOL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ShellCommandRunner {
    Object exec(String str, Continuation<? super String> continuation);
}
