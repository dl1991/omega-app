package com.mibot.cap.phone.shell;

import android.os.RemoteException;
import com.mibot.core.shell.HelperLink;
import com.mibot.shell.IMikaShell;
import com.openminis.app.network.ShellTransparentNet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BuiltinShellConnection.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0013\u001a\u00020\u0006H\u0016J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/phone/shell/BuiltinShellConnection;", "Lcom/mibot/cap/phone/shell/ShellBinding;", "hub", "Lcom/mibot/cap/phone/shell/HelperHub;", "need", "Lkotlin/Function0;", "", "<init>", "(Lcom/mibot/cap/phone/shell/HelperHub;Lkotlin/jvm/functions/Function0;)V", "link", "Lcom/mibot/core/shell/HelperLink;", "Lcom/mibot/shell/IMikaShell;", ShellTransparentNet.SHELL_TAG, "Lkotlinx/coroutines/flow/StateFlow;", "getShell", "()Lkotlinx/coroutines/flow/StateFlow;", "dropped", "", "getDropped", "bind", "unbind", "reconnect", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuiltinShellConnection implements ShellBinding {
    public static final int $stable = 8;
    private final HelperLink<IMikaShell> link;

    public BuiltinShellConnection(HelperHub hub, Function0<Unit> need) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(need, "need");
        this.link = new HelperLink<>(hub.getShell(), CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(CoroutineDispatcher.limitedParallelism$default(Dispatchers.getIO(), 1, null, 2, null))), new Function1() { // from class: com.mibot.cap.phone.shell.BuiltinShellConnection$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BuiltinShellConnection.link$lambda$0((IMikaShell) obj);
            }
        }, need);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit link$lambda$0(IMikaShell it) throws RemoteException {
        Intrinsics.checkNotNullParameter(it, "it");
        it.releaseAll();
        return Unit.INSTANCE;
    }

    @Override // com.mibot.cap.phone.shell.ShellBinding
    public StateFlow<IMikaShell> getShell() {
        return this.link.getShell();
    }

    @Override // com.mibot.cap.phone.shell.ShellBinding
    public StateFlow<Boolean> getDropped() {
        return this.link.getDropped();
    }

    @Override // com.mibot.cap.phone.shell.ShellBinding
    public void bind() {
        this.link.bind();
    }

    @Override // com.mibot.cap.phone.shell.ShellBinding
    public void unbind() {
        this.link.unbind();
    }

    @Override // com.mibot.cap.phone.shell.ShellBinding
    public void reconnect() {
        this.link.reconnect();
    }
}
