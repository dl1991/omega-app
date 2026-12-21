package com.openminis.app.speech;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.module.ModuleCapability;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReadAloudAudioFocus.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u0000 -2\u00020\u0001:\u0005)*+,-BC\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\f0\u0014J\u0018\u0010 \u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\u0007J\u000e\u0010\"\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0001J\u0018\u0010#\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u000bH\u0002J\u0010\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u000bH\u0002J\b\u0010&\u001a\u00020\fH\u0002J\u0010\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0011`\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006."}, d2 = {"Lcom/openminis/app/speech/ReadAloudAudioFocus;", "", ModuleCapability.GATEWAY, "Lcom/openminis/app/speech/ReadAloudAudioFocus$Gateway;", "scheduler", "Lcom/openminis/app/speech/ReadAloudAudioFocus$Scheduler;", "graceMs", "", "maxHoldMs", "log", "Lkotlin/Function1;", "", "", "<init>", "(Lcom/openminis/app/speech/ReadAloudAudioFocus$Gateway;Lcom/openminis/app/speech/ReadAloudAudioFocus$Scheduler;JJLkotlin/jvm/functions/Function1;)V", "owners", "Ljava/util/LinkedHashMap;", "Lcom/openminis/app/speech/ReadAloudAudioFocus$Owner;", "Lkotlin/collections/LinkedHashMap;", "cancelWatchdog", "Lkotlin/Function0;", "value", "", "isHeld", "()Z", "ownerCount", "", "getOwnerCount", "()I", "acquire", "owner", "onLost", "releaseSoon", "delayMs", "releaseNow", "remove", HelperHandoff.KEY_REASON, "abandon", "armWatchdog", "onFocusChange", "change", "Gateway", "Scheduler", "Owner", "PlatformGateway", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReadAloudAudioFocus {
    private static final AudioAttributes ATTRIBUTES;
    public static final long GRACE_MS = 2500;
    public static final long MAX_HOLD_MS = 300000;
    public static final long SYNTH_WAIT_MS = 8000;
    private static final String TAG = "ReadAloudFocus";
    private static volatile ReadAloudAudioFocus shared;
    private Function0<Unit> cancelWatchdog;
    private final Gateway gateway;
    private final long graceMs;
    private boolean isHeld;
    private final Function1<String, Unit> log;
    private final long maxHoldMs;
    private final LinkedHashMap<Object, Owner> owners;
    private final Scheduler scheduler;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ReadAloudAudioFocus.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u0004H&J\b\u0010\u000b\u001a\u00020\u0005H&R$\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/openminis/app/speech/ReadAloudAudioFocus$Gateway;", "", "onFocusChange", "Lkotlin/Function1;", "", "", "getOnFocusChange", "()Lkotlin/jvm/functions/Function1;", "setOnFocusChange", "(Lkotlin/jvm/functions/Function1;)V", "request", "abandon", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Gateway {
        void abandon();

        Function1<Integer, Unit> getOnFocusChange();

        int request();

        void setOnFocusChange(Function1<? super Integer, Unit> function1);
    }

    /* JADX INFO: compiled from: ReadAloudAudioFocus.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\b"}, d2 = {"Lcom/openminis/app/speech/ReadAloudAudioFocus$Scheduler;", "", "schedule", "Lkotlin/Function0;", "", "delayMs", "", "block", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Scheduler {
        Function0<Unit> schedule(long delayMs, Function0<Unit> block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadAloudAudioFocus(Gateway gateway, Scheduler scheduler, long graceMs, long maxHoldMs, Function1<? super String, Unit> log) {
        Intrinsics.checkNotNullParameter(gateway, "gateway");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        Intrinsics.checkNotNullParameter(log, "log");
        this.gateway = gateway;
        this.scheduler = scheduler;
        this.graceMs = graceMs;
        this.maxHoldMs = maxHoldMs;
        this.log = log;
        this.owners = new LinkedHashMap<>();
        this.gateway.setOnFocusChange(new AnonymousClass2(this));
    }

    public /* synthetic */ ReadAloudAudioFocus(Gateway gateway, Scheduler scheduler, long j, long j2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(gateway, scheduler, (i & 4) != 0 ? 2500L : j, (i & 8) != 0 ? 300000L : j2, (i & 16) != 0 ? new Function1() { // from class: com.openminis.app.speech.ReadAloudAudioFocus$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReadAloudAudioFocus._init_$lambda$0((String) obj);
            }
        } : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AppLogger.INSTANCE.info(TAG, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReadAloudAudioFocus.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/openminis/app/speech/ReadAloudAudioFocus$Owner;", "", "onLost", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "getOnLost", "()Lkotlin/jvm/functions/Function0;", "setOnLost", "cancelGrace", "getCancelGrace", "setCancelGrace", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Owner {
        private Function0<Unit> cancelGrace;
        private Function0<Unit> onLost;

        public Owner(Function0<Unit> onLost) {
            Intrinsics.checkNotNullParameter(onLost, "onLost");
            this.onLost = onLost;
        }

        public final Function0<Unit> getOnLost() {
            return this.onLost;
        }

        public final void setOnLost(Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(function0, "<set-?>");
            this.onLost = function0;
        }

        public final Function0<Unit> getCancelGrace() {
            return this.cancelGrace;
        }

        public final void setCancelGrace(Function0<Unit> function0) {
            this.cancelGrace = function0;
        }
    }

    /* JADX INFO: renamed from: isHeld, reason: from getter */
    public final boolean getIsHeld() {
        return this.isHeld;
    }

    public final int getOwnerCount() {
        return this.owners.size();
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.ReadAloudAudioFocus$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReadAloudAudioFocus.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, ReadAloudAudioFocus.class, "onFocusChange", "onFocusChange(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int p0) {
            ((ReadAloudAudioFocus) this.receiver).onFocusChange(p0);
        }
    }

    public final void acquire(Object owner, Function0<Unit> onLost) {
        Owner owner2;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onLost, "onLost");
        Map $this$getOrPut$iv = this.owners;
        Owner owner3 = $this$getOrPut$iv.get(owner);
        if (owner3 == null) {
            owner2 = new Owner(onLost);
            $this$getOrPut$iv.put(owner, owner2);
        } else {
            owner2 = owner3;
        }
        Owner entry = owner2;
        entry.setOnLost(onLost);
        Function0<Unit> cancelGrace = entry.getCancelGrace();
        if (cancelGrace != null) {
            cancelGrace.invoke();
        }
        entry.setCancelGrace(null);
        armWatchdog();
        if (this.isHeld) {
            return;
        }
        int rc = this.gateway.request();
        this.isHeld = rc == 1;
        this.log.invoke("request MAY_DUCK -> " + (this.isHeld ? "granted" : "not granted (" + rc + "), playing anyway") + " owners=" + this.owners.size());
    }

    public static /* synthetic */ void releaseSoon$default(ReadAloudAudioFocus readAloudAudioFocus, Object obj, long j, int i, Object obj2) {
        if ((i & 2) != 0) {
            j = readAloudAudioFocus.graceMs;
        }
        readAloudAudioFocus.releaseSoon(obj, j);
    }

    public final void releaseSoon(final Object owner, final long delayMs) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        final Owner entry = this.owners.get(owner);
        if (entry == null) {
            return;
        }
        Function0<Unit> cancelGrace = entry.getCancelGrace();
        if (cancelGrace != null) {
            cancelGrace.invoke();
        }
        entry.setCancelGrace(this.scheduler.schedule(delayMs, new Function0() { // from class: com.openminis.app.speech.ReadAloudAudioFocus$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReadAloudAudioFocus.releaseSoon$lambda$2(this.f$0, owner, entry, delayMs);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit releaseSoon$lambda$2(ReadAloudAudioFocus this$0, Object $owner, Owner $entry, long $delayMs) {
        if (this$0.owners.get($owner) == $entry) {
            $entry.setCancelGrace(null);
            this$0.remove($owner, "idle " + $delayMs + "ms");
        }
        return Unit.INSTANCE;
    }

    public final void releaseNow(Object owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Owner entry = this.owners.get(owner);
        if (entry == null) {
            return;
        }
        Function0<Unit> cancelGrace = entry.getCancelGrace();
        if (cancelGrace != null) {
            cancelGrace.invoke();
        }
        remove(owner, "released");
    }

    private final void remove(Object owner, String reason) {
        this.owners.remove(owner);
        if (this.owners.isEmpty()) {
            abandon(reason);
        }
    }

    private final void abandon(String reason) {
        Function0<Unit> function0 = this.cancelWatchdog;
        if (function0 != null) {
            function0.invoke();
        }
        this.cancelWatchdog = null;
        Iterable iterableValues = this.owners.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            Owner it = (Owner) element$iv;
            Function0<Unit> cancelGrace = it.getCancelGrace();
            if (cancelGrace != null) {
                cancelGrace.invoke();
            }
        }
        this.owners.clear();
        if (this.isHeld) {
            this.isHeld = false;
            this.gateway.abandon();
            this.log.invoke("abandon (" + reason + ")");
        }
    }

    private final void armWatchdog() {
        Function0<Unit> function0 = this.cancelWatchdog;
        if (function0 != null) {
            function0.invoke();
        }
        this.cancelWatchdog = this.scheduler.schedule(this.maxHoldMs, new Function0() { // from class: com.openminis.app.speech.ReadAloudAudioFocus$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReadAloudAudioFocus.armWatchdog$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit armWatchdog$lambda$4(ReadAloudAudioFocus this$0) {
        this$0.cancelWatchdog = null;
        this$0.log.invoke("watchdog: no speech started for " + this$0.maxHoldMs + "ms with focus held — forcing release");
        this$0.abandon("watchdog");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFocusChange(int change) {
        switch (change) {
            case -3:
                this.log.invoke("transient duck request — continuing");
                break;
            case -2:
            case -1:
                this.log.invoke("focus lost (" + change + ") — stopping read-aloud");
                Iterable iterableValues = this.owners.values();
                Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
                Iterable $this$map$iv = iterableValues;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Owner it = (Owner) item$iv$iv;
                    destination$iv$iv.add(it.getOnLost());
                }
                Iterable lost = (List) destination$iv$iv;
                Iterable $this$forEach$iv = lost;
                for (Object element$iv : $this$forEach$iv) {
                    Function0 it2 = (Function0) element$iv;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        ReadAloudAudioFocus readAloudAudioFocus = this;
                        it2.invoke();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                }
                abandon("lost " + change);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ReadAloudAudioFocus.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/speech/ReadAloudAudioFocus$PlatformGateway;", "Lcom/openminis/app/speech/ReadAloudAudioFocus$Gateway;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "audioManager", "Landroid/media/AudioManager;", "onFocusChange", "Lkotlin/Function1;", "", "", "getOnFocusChange", "()Lkotlin/jvm/functions/Function1;", "setOnFocusChange", "(Lkotlin/jvm/functions/Function1;)V", "request", "Landroid/media/AudioFocusRequest;", "kotlin.jvm.PlatformType", "Landroid/media/AudioFocusRequest;", "abandon", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class PlatformGateway implements Gateway {
        private final AudioManager audioManager;
        private Function1<? super Integer, Unit> onFocusChange;
        private final AudioFocusRequest request;

        public PlatformGateway(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            this.audioManager = (AudioManager) systemService;
            this.onFocusChange = new Function1() { // from class: com.openminis.app.speech.ReadAloudAudioFocus$PlatformGateway$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReadAloudAudioFocus.PlatformGateway.onFocusChange$lambda$0(((Integer) obj).intValue());
                }
            };
            this.request = new AudioFocusRequest.Builder(3).setAudioAttributes(ReadAloudAudioFocus.INSTANCE.getATTRIBUTES()).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.openminis.app.speech.ReadAloudAudioFocus$PlatformGateway$$ExternalSyntheticLambda1
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final void onAudioFocusChange(int i) {
                    ReadAloudAudioFocus.PlatformGateway.request$lambda$1(this.f$0, i);
                }
            }, new Handler(Looper.getMainLooper())).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onFocusChange$lambda$0(int it) {
            return Unit.INSTANCE;
        }

        @Override // com.openminis.app.speech.ReadAloudAudioFocus.Gateway
        public Function1<Integer, Unit> getOnFocusChange() {
            return this.onFocusChange;
        }

        @Override // com.openminis.app.speech.ReadAloudAudioFocus.Gateway
        public void setOnFocusChange(Function1<? super Integer, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.onFocusChange = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void request$lambda$1(PlatformGateway this$0, int it) {
            this$0.getOnFocusChange().invoke(Integer.valueOf(it));
        }

        @Override // com.openminis.app.speech.ReadAloudAudioFocus.Gateway
        public int request() {
            return this.audioManager.requestAudioFocus(this.request);
        }

        @Override // com.openminis.app.speech.ReadAloudAudioFocus.Gateway
        public void abandon() {
            this.audioManager.abandonAudioFocusRequest(this.request);
        }
    }

    /* JADX INFO: compiled from: ReadAloudAudioFocus.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/speech/ReadAloudAudioFocus$Companion;", "", "<init>", "()V", "TAG", "", "GRACE_MS", "", "SYNTH_WAIT_MS", "MAX_HOLD_MS", "ATTRIBUTES", "Landroid/media/AudioAttributes;", "getATTRIBUTES", "()Landroid/media/AudioAttributes;", WebAppShortcutRepository.SCOPE_SHARED, "Lcom/openminis/app/speech/ReadAloudAudioFocus;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final AudioAttributes getATTRIBUTES() {
            return ReadAloudAudioFocus.ATTRIBUTES;
        }

        public final ReadAloudAudioFocus shared(Context context) {
            ReadAloudAudioFocus it;
            Intrinsics.checkNotNullParameter(context, "context");
            ReadAloudAudioFocus readAloudAudioFocus = ReadAloudAudioFocus.shared;
            if (readAloudAudioFocus == null) {
                synchronized (this) {
                    ReadAloudAudioFocus readAloudAudioFocus2 = ReadAloudAudioFocus.shared;
                    if (readAloudAudioFocus2 != null) {
                        it = readAloudAudioFocus2;
                    } else {
                        Companion companion = ReadAloudAudioFocus.INSTANCE;
                        final Handler main = new Handler(Looper.getMainLooper());
                        Context applicationContext = context.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                        it = new ReadAloudAudioFocus(new PlatformGateway(applicationContext), new Scheduler() { // from class: com.openminis.app.speech.ReadAloudAudioFocus$Companion$$ExternalSyntheticLambda2
                            @Override // com.openminis.app.speech.ReadAloudAudioFocus.Scheduler
                            public final Function0 schedule(long j, Function0 function0) {
                                return ReadAloudAudioFocus.Companion.shared$lambda$5$lambda$3$lambda$2(main, j, function0);
                            }
                        }, 0L, 0L, null, 28, null);
                        Companion companion2 = ReadAloudAudioFocus.INSTANCE;
                        ReadAloudAudioFocus.shared = it;
                    }
                }
                return it;
            }
            return readAloudAudioFocus;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Function0 shared$lambda$5$lambda$3$lambda$2(final Handler $main, long delayMs, final Function0 block) {
            Intrinsics.checkNotNullParameter(block, "block");
            final Runnable r = new Runnable() { // from class: com.openminis.app.speech.ReadAloudAudioFocus$Companion$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    block.invoke();
                }
            };
            $main.postDelayed(r, delayMs);
            return new Function0() { // from class: com.openminis.app.speech.ReadAloudAudioFocus$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReadAloudAudioFocus.Companion.shared$lambda$5$lambda$3$lambda$2$lambda$1($main, r);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit shared$lambda$5$lambda$3$lambda$2$lambda$1(Handler $main, Runnable $r) {
            $main.removeCallbacks($r);
            return Unit.INSTANCE;
        }
    }

    static {
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(1).setContentType(1).build();
        Intrinsics.checkNotNullExpressionValue(audioAttributesBuild, "build(...)");
        ATTRIBUTES = audioAttributesBuild;
    }
}
