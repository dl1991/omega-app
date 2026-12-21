package com.mibot.core.uistate;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.access.AppAccessDenied;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppAccessFallback.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003H\u0000\u001a$\u0010\u0004\u001a\u0004\u0018\u0001H\u0005\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0080H¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"rethrowAppAccess", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "screenAttempt", ExifInterface.GPS_DIRECTION_TRUE, ChatSearchUnits.BODY, "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AppAccessFallbackKt {
    public static final void rethrowAppAccess(Exception $this$rethrowAppAccess) throws Exception {
        Intrinsics.checkNotNullParameter($this$rethrowAppAccess, "<this>");
        if ($this$rethrowAppAccess instanceof AppAccessDenied) {
            throw $this$rethrowAppAccess;
        }
    }

    public static final <T> Object screenAttempt(Function0<? extends T> function0, Continuation<? super T> continuation) throws Exception {
        try {
            return function0.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            rethrowAppAccess(e2);
            return null;
        }
    }

    private static final <T> Object screenAttempt$$forInline(Function0<? extends T> function0, Continuation<? super T> continuation) throws Exception {
        try {
            return function0.invoke();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            rethrowAppAccess(e2);
            return null;
        }
    }
}
