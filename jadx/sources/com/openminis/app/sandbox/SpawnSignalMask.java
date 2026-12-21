package com.openminis.app.sandbox;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.setup.RootControl;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpawnSignalMask.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u001a\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\u001f\u0010\u0015\u001a\u0002H\u0016\"\u0004\b\u0000\u0010\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0018¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/sandbox/SpawnSignalMask;", "", "<init>", "()V", "TAG", "", "WAS_BLOCKED", "", "DISPOSITION_IGNORED", "native", "Lcom/openminis/app/sandbox/SpawnSignalMask$Native;", "getNative$app_githubDebug", "()Lcom/openminis/app/sandbox/SpawnSignalMask$Native;", "setNative$app_githubDebug", "(Lcom/openminis/app/sandbox/SpawnSignalMask$Native;)V", "ignoredLogged", "", RootControl.KEY_START, "Ljava/lang/Process;", "pb", "Ljava/lang/ProcessBuilder;", "withSigpipeUnblocked", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Native", "PtyNative", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpawnSignalMask {
    public static final int DISPOSITION_IGNORED = 2;
    private static final String TAG = "SpawnSignalMask";
    public static final int WAS_BLOCKED = 1;
    private static volatile boolean ignoredLogged;
    public static final SpawnSignalMask INSTANCE = new SpawnSignalMask();
    private static volatile Native native = PtyNative.INSTANCE;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: SpawnSignalMask.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/openminis/app/sandbox/SpawnSignalMask$Native;", "", "unblockSigpipe", "", "blockSigpipe", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Native {
        int blockSigpipe();

        int unblockSigpipe();
    }

    private SpawnSignalMask() {
    }

    /* JADX INFO: compiled from: SpawnSignalMask.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/sandbox/SpawnSignalMask$PtyNative;", "Lcom/openminis/app/sandbox/SpawnSignalMask$Native;", "<init>", "()V", "unblockSigpipe", "", "blockSigpipe", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class PtyNative implements Native {
        public static final PtyNative INSTANCE = new PtyNative();

        private PtyNative() {
        }

        @Override // com.openminis.app.sandbox.SpawnSignalMask.Native
        public int unblockSigpipe() {
            return PtyBridge.unblockSigpipe();
        }

        @Override // com.openminis.app.sandbox.SpawnSignalMask.Native
        public int blockSigpipe() {
            return PtyBridge.blockSigpipe();
        }
    }

    public final Native getNative$app_githubDebug() {
        return native;
    }

    public final void setNative$app_githubDebug(Native r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        native = r2;
    }

    public final Process start(final ProcessBuilder pb) {
        Intrinsics.checkNotNullParameter(pb, "pb");
        Object objWithSigpipeUnblocked = withSigpipeUnblocked(new Function0() { // from class: com.openminis.app.sandbox.SpawnSignalMask$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return pb.start();
            }
        });
        Intrinsics.checkNotNullExpressionValue(objWithSigpipeUnblocked, "withSigpipeUnblocked(...)");
        return (Process) objWithSigpipeUnblocked;
    }

    public final <T> T withSigpipeUnblocked(Function0<? extends T> block) {
        int state;
        Object objM13175constructorimpl;
        int i;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            state = native.unblockSigpipe();
        } catch (Throwable t) {
            Log.w(TAG, "SIGPIPE unblock unavailable: " + t.getClass().getSimpleName() + ": " + t.getMessage());
            state = -1;
        }
        if (state < 0) {
            Log.w(TAG, "SIGPIPE unblock failed (" + state + "); spawning with the inherited mask");
        }
        if (state >= 0 && (state & 2) != 0 && !ignoredLogged) {
            ignoredLogged = true;
            Log.w(TAG, "SIGPIPE is SIG_IGN in this process; children inherit it and `yes | head` can still hang");
        }
        try {
            T tInvoke = block.invoke();
            if (state >= 0) {
                if (i != 0) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        SpawnSignalMask spawnSignalMask = this;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Integer.valueOf(native.blockSigpipe()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl2) != null) {
                        objM13175constructorimpl2 = -1;
                    }
                }
            }
            return tInvoke;
        } finally {
            if (state >= 0 && (state & 1) != 0) {
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(native.blockSigpipe()));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                    objM13175constructorimpl = -1;
                }
                int rc = ((Number) objM13175constructorimpl).intValue();
                if (rc != 0) {
                    Log.e(TAG, "SIGPIPE re-block failed (" + rc + ")");
                }
            }
        }
    }
}
