package com.mibot.core.shell;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.network.ShellTransparentNet;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelperRestore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B!\u0012\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u0005¢\u0006\u0002\u0010\u0010R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/shell/RestoreWishSender;", ExifInterface.GPS_DIRECTION_TRUE, "", "send", "Lkotlin/Function2;", "Lcom/mibot/core/shell/RestoreWish;", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", ShellTransparentNet.SHELL_TAG, "Ljava/lang/Object;", "sent", "update", "", "current", "wish", "(Ljava/lang/Object;Lcom/mibot/core/shell/RestoreWish;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RestoreWishSender<T> {
    private final Function2<T, RestoreWish, Boolean> send;
    private RestoreWish sent;
    private T shell;

    /* JADX WARN: Multi-variable type inference failed */
    public RestoreWishSender(Function2<? super T, ? super RestoreWish, Boolean> send) {
        Intrinsics.checkNotNullParameter(send, "send");
        this.send = send;
    }

    public final synchronized void update(T current, RestoreWish wish) {
        Intrinsics.checkNotNullParameter(wish, "wish");
        if (current == null) {
            this.shell = null;
            this.sent = null;
        } else {
            if (current == this.shell && Intrinsics.areEqual(wish, this.sent)) {
                return;
            }
            if (this.send.invoke(current, wish).booleanValue()) {
                this.shell = current;
                this.sent = wish;
            } else {
                this.shell = null;
                this.sent = null;
            }
        }
    }
}
