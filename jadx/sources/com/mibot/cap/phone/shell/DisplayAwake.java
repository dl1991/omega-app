package com.mibot.cap.phone.shell;

import com.mibot.cap.phone.setup.RootControl;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayAwake.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B5\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\tJ\b\u0010\u0014\u001a\u00020\tH\u0002R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\f\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\rj\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/phone/shell/DisplayAwake;", "", "poke", "Lkotlin/Function1;", "", "", "repeat", "Ljava/lang/Runnable;", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "running", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "unavailable", RootControl.KEY_START, "displayId", "stop", "stopAll", "giveUp", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DisplayAwake {
    private static final int DEFAULT_DISPLAY_GROUP = 0;
    public static final int EVENT_TOUCH = 2;
    public static final long PERIOD_MS = 4000;
    private static final Class<?>[] PER_DISPLAY;
    private final Function1<Integer, Boolean> poke;
    private final Function1<Runnable, Function0<Unit>> repeat;
    private final HashMap<Integer, Function0<Unit>> running;
    private volatile boolean unavailable;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public DisplayAwake(Function1<? super Integer, Boolean> poke, Function1<? super Runnable, ? extends Function0<Unit>> repeat) {
        Intrinsics.checkNotNullParameter(poke, "poke");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        this.poke = poke;
        this.repeat = repeat;
        this.running = new HashMap<>();
    }

    public final void start(final int displayId) {
        Function0<Unit> function0Put;
        if (this.unavailable) {
            return;
        }
        Function0<Unit> function0Invoke = this.repeat.invoke(new Runnable() { // from class: com.mibot.cap.phone.shell.DisplayAwake$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                DisplayAwake.start$lambda$0(this.f$0, displayId);
            }
        });
        synchronized (this.running) {
            function0Put = this.running.put(Integer.valueOf(displayId), function0Invoke);
        }
        if (function0Put != null) {
            function0Put.invoke();
        }
        if (this.unavailable) {
            stopAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(DisplayAwake this$0, int $displayId) {
        if (this$0.poke.invoke(Integer.valueOf($displayId)).booleanValue()) {
            return;
        }
        this$0.giveUp();
    }

    public final void stop(int displayId) {
        Function0<Unit> function0Remove;
        synchronized (this.running) {
            function0Remove = this.running.remove(Integer.valueOf(displayId));
        }
        if (function0Remove != null) {
            function0Remove.invoke();
        }
    }

    public final void stopAll() {
        Iterable list;
        synchronized (this.running) {
            Collection<Function0<Unit>> collectionValues = this.running.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            list = CollectionsKt.toList(collectionValues);
            this.running.clear();
        }
        Iterable $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            Function0 it = (Function0) element$iv;
            it.invoke();
        }
    }

    private final void giveUp() {
        this.unavailable = true;
        stopAll();
    }

    /* JADX INFO: compiled from: DisplayAwake.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/phone/shell/DisplayAwake$Companion;", "", "<init>", "()V", "PERIOD_MS", "", "EVENT_TOUCH", "", "DEFAULT_DISPLAY_GROUP", "needed", "", "flags", "ownGroupFlag", "groupId", "(IILjava/lang/Integer;)Z", "userActivityMethod", "Ljava/lang/reflect/Method;", "cls", "Ljava/lang/Class;", "PER_DISPLAY", "", "[Ljava/lang/Class;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean needed(int flags, int ownGroupFlag, Integer groupId) {
            return (flags & ownGroupFlag) != 0 && (groupId == null || groupId.intValue() != 0);
        }

        public final Method userActivityMethod(Class<?> cls) {
            Object element$iv;
            Intrinsics.checkNotNullParameter(cls, "cls");
            Object[] methods = cls.getMethods();
            Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
            Object[] $this$firstOrNull$iv = methods;
            int length = $this$firstOrNull$iv.length;
            for (int i = 0; i < length; i++) {
                element$iv = $this$firstOrNull$iv[i];
                Method it = (Method) element$iv;
                if (Intrinsics.areEqual(it.getName(), "userActivity") && Arrays.equals(it.getParameterTypes(), DisplayAwake.PER_DISPLAY)) {
                    return (Method) element$iv;
                }
            }
            element$iv = null;
            return (Method) element$iv;
        }
    }

    static {
        Class<?> cls = Integer.TYPE;
        Intrinsics.checkNotNull(cls);
        Class<?> cls2 = Long.TYPE;
        Intrinsics.checkNotNull(cls2);
        Class<?> cls3 = Integer.TYPE;
        Intrinsics.checkNotNull(cls3);
        Class<?> cls4 = Integer.TYPE;
        Intrinsics.checkNotNull(cls4);
        PER_DISPLAY = new Class[]{cls, cls2, cls3, cls4};
    }
}
