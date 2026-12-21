package com.openminis.app.speech;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.agent.userask.UserAskDeferred;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReentrantSafeRelease.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010J\u001a\u0010\u0011\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004J\u0006\u0010\u0013\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/speech/ReentrantSafeRelease;", ExifInterface.GPS_DIRECTION_TRUE, "", "release", "Lkotlin/Function1;", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "lock", "live", "Ljava/lang/Object;", "inCall", "", UserAskDeferred.STATUS, HelperHandoff.METHOD_ATTACH, "value", "(Ljava/lang/Object;)V", NotificationCompat.CATEGORY_CALL, "block", "tearDown", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReentrantSafeRelease<T> {
    public static final int $stable = 8;
    private T deferred;
    private boolean inCall;
    private T live;
    private final Object lock;
    private final Function1<T, Unit> release;

    /* JADX WARN: Multi-variable type inference failed */
    public ReentrantSafeRelease(Function1<? super T, Unit> release) {
        Intrinsics.checkNotNullParameter(release, "release");
        this.release = release;
        this.lock = new Object();
    }

    public final void attach(T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.lock) {
            this.live = value;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean call(Function1<? super T, Unit> block) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this.lock) {
            Object target = this.live;
            if (target == null) {
                return false;
            }
            this.inCall = true;
            try {
                block.invoke(target);
                this.inCall = false;
                T t = this.deferred;
                if (t != null) {
                    this.deferred = null;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        this.release.invoke(t);
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Result.m13174boximpl(objM13175constructorimpl2);
                }
                return this.live != null;
            } catch (Throwable th2) {
                this.inCall = false;
                T t2 = this.deferred;
                if (t2 != null) {
                    this.deferred = null;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        this.release.invoke(t2);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                    }
                    Result.m13174boximpl(objM13175constructorimpl);
                }
                throw th2;
            }
        }
    }

    public final void tearDown() {
        Object objM13175constructorimpl;
        synchronized (this.lock) {
            T t = this.live;
            if (t == null) {
                return;
            }
            this.live = null;
            if (this.inCall) {
                this.deferred = t;
                Unit unit = Unit.INSTANCE;
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.release.invoke(t);
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                Result.m13174boximpl(objM13175constructorimpl);
            }
        }
    }
}
