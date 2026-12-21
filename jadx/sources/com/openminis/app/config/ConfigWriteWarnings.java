package com.openminis.app.config;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigWriteWarnings.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J,\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u0002H\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000e0\f\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0010R\u001c\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/ConfigWriteWarnings;", "", "<init>", "()V", "current", "Ljava/lang/ThreadLocal;", "", "", "add", "", "message", "collect", "Lkotlin/Pair;", ExifInterface.GPS_DIRECTION_TRUE, "", "block", "Lkotlin/Function0;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConfigWriteWarnings {
    public static final ConfigWriteWarnings INSTANCE = new ConfigWriteWarnings();
    private static final ThreadLocal<List<String>> current = new ThreadLocal<>();
    public static final int $stable = 8;

    private ConfigWriteWarnings() {
    }

    public final void add(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        List<String> list = current.get();
        if (list != null) {
            list.add(message);
        }
    }

    public final <T> Pair<T, List<String>> collect(Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        List<String> list = current.get();
        ArrayList list2 = new ArrayList();
        current.set(list2);
        try {
            return TuplesKt.to(block.invoke(), CollectionsKt.distinct(list2));
        } finally {
            current.set(list);
        }
    }
}
