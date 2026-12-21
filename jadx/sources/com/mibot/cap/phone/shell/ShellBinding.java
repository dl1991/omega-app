package com.mibot.cap.phone.shell;

import com.mibot.shell.IMikaShell;
import com.openminis.app.network.ShellTransparentNet;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ShellBinding.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\u000bH&J\b\u0010\r\u001a\u00020\u000bH&R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/mibot/cap/phone/shell/ShellBinding;", "", ShellTransparentNet.SHELL_TAG, "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/mibot/shell/IMikaShell;", "getShell", "()Lkotlinx/coroutines/flow/StateFlow;", "dropped", "", "getDropped", "bind", "", "unbind", "reconnect", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ShellBinding {
    void bind();

    StateFlow<Boolean> getDropped();

    StateFlow<IMikaShell> getShell();

    void reconnect();

    void unbind();
}
