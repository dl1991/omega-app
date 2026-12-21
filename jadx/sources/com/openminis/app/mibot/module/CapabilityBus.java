package com.openminis.app.mibot.module;

import androidx.core.app.NotificationCompat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Module.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00062\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\u001c\u0010\f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0001J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u0006R*\u0010\u0004\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/mibot/module/CapabilityBus;", "", "<init>", "()V", "handlers", "", "", "Lkotlin/Function1;", ModuleCapability.REGISTER, "", "capability", "handler", NotificationCompat.CATEGORY_CALL, "arg", "has", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CapabilityBus {
    public static final CapabilityBus INSTANCE = new CapabilityBus();
    private static final Map<String, Function1<Object, Object>> handlers = new LinkedHashMap();
    public static final int $stable = 8;

    private CapabilityBus() {
    }

    public final void register(String capability, Function1<Object, ? extends Object> handler) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        Intrinsics.checkNotNullParameter(handler, "handler");
        handlers.put(capability, handler);
    }

    public static /* synthetic */ Object call$default(CapabilityBus capabilityBus, String str, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return capabilityBus.call(str, obj);
    }

    public final Object call(String capability, Object arg) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        Function1<Object, Object> function1 = handlers.get(capability);
        if (function1 != null) {
            return function1.invoke(arg);
        }
        return null;
    }

    public final boolean has(String capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        return handlers.containsKey(capability);
    }
}
