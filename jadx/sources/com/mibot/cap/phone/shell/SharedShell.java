package com.mibot.cap.phone.shell;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedShell.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\f\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0016\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/mibot/cap/phone/shell/SharedShell;", "", "create", "Lkotlin/Function0;", "Lcom/mibot/cap/phone/shell/ShellBinding;", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "connection", ShellService.KEY_COPY_USERS, "", "main", "Landroid/os/Handler;", "acquire", "release", "", "reconnect", "onMain", "block", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedShell {
    public static final int $stable = 8;
    private ShellBinding connection;
    private final Function0<ShellBinding> create;
    private final Handler main;
    private int users;

    /* JADX WARN: Multi-variable type inference failed */
    public SharedShell(Function0<? extends ShellBinding> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.create = create;
        this.main = new Handler(Looper.getMainLooper());
    }

    public final synchronized ShellBinding acquire() {
        final ShellBinding c;
        c = this.connection;
        if (c == null) {
            ShellBinding shellBindingInvoke = this.create.invoke();
            ShellBinding it = shellBindingInvoke;
            this.connection = it;
            c = shellBindingInvoke;
        }
        int i = this.users;
        this.users = i + 1;
        if (i == 0) {
            onMain(new Function0() { // from class: com.mibot.cap.phone.shell.SharedShell$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SharedShell.acquire$lambda$1(c);
                }
            });
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit acquire$lambda$1(ShellBinding $c) {
        $c.bind();
        return Unit.INSTANCE;
    }

    public final synchronized void release() {
        if (!(this.users > 0)) {
            throw new IllegalStateException("release without acquire".toString());
        }
        this.users--;
        if (this.users == 0) {
            final ShellBinding c = this.connection;
            onMain(new Function0() { // from class: com.mibot.cap.phone.shell.SharedShell$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SharedShell.release$lambda$4(this.f$0, c);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit release$lambda$4(SharedShell this$0, ShellBinding $c) {
        synchronized (this$0) {
            if (this$0.users == 0 && $c != null) {
                $c.unbind();
            }
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    public final synchronized void reconnect() {
        ShellBinding shellBinding = this.connection;
        if (shellBinding != null) {
            if (!(this.users > 0)) {
                shellBinding = null;
            }
            if (shellBinding != null) {
                shellBinding.reconnect();
            }
        }
    }

    private final void onMain(final Function0<Unit> block) {
        if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            block.invoke();
        } else {
            this.main.post(new Runnable() { // from class: com.mibot.cap.phone.shell.SharedShell$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            });
        }
    }
}
