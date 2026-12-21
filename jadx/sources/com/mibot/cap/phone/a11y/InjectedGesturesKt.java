package com.mibot.cap.phone.a11y;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InjectedGestures.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\u001a0\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u0006H\u0000¨\u0006\u0007"}, d2 = {"forEachGestureWindow", "", ExifInterface.GPS_DIRECTION_TRUE, "windows", "", "update", "Lkotlin/Function1;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InjectedGesturesKt {
    public static final <T> void forEachGestureWindow(List<? extends T> windows, Function1<? super T, Unit> update) throws Throwable {
        Intrinsics.checkNotNullParameter(windows, "windows");
        Intrinsics.checkNotNullParameter(update, "update");
        Throwable failure = null;
        for (Object window : windows) {
            try {
                update.invoke(window);
            } catch (Throwable t) {
                Throwable first = failure;
                if (first == null) {
                    failure = t;
                } else if (first != t) {
                    ExceptionsKt.addSuppressed(first, t);
                }
            }
        }
        if (failure != null) {
            Throwable it = failure;
            throw it;
        }
    }
}
