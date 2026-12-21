package com.mibot.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mibot.capsule.CapsuleDock;
import com.mibot.capsule.CapsuleIdleOpacity;
import com.mibot.capsule.CapsuleMode;
import com.mibot.capsule.DockSide;
import com.mibot.core.agent.SpeedFlags;
import com.mibot.core.cap.phone.OperatingPace;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: FeatureFlags.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ\r\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!J\u000e\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001fJ\u0006\u0010$\u001a\u00020\u0015J\u000e\u0010%\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020\t2\u0006\u0010#\u001a\u00020'J\f\u0010)\u001a\b\u0012\u0004\u0012\u00020'0!J\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020+J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020+0!J\u0006\u0010/\u001a\u00020\u0015J\u000e\u00100\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0015J\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00150!J\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\u00020\t2\u0006\u00105\u001a\u000203J\u0006\u00106\u001a\u000207J\u000e\u00108\u001a\u00020\t2\u0006\u00109\u001a\u000207R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/mibot/settings/FeatureFlags;", "", "prefs", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "speedFlags", "Lcom/mibot/core/agent/SpeedFlags;", "setSpeed", "", "flags", "parallelMax", "", "setParallelMax", "max", "taskStepLimit", "()Ljava/lang/Integer;", "setTaskStepLimit", "limit", "(Ljava/lang/Integer;)V", "keepScreenOn", "", "setKeepScreenOn", "on", "muteTarget", "setMuteTarget", "operatingPace", "Lcom/mibot/core/cap/phone/OperatingPace;", "setOperatingPace", "pace", "themeMode", "Lcom/mibot/settings/ThemeMode;", "themeModeChanges", "Lkotlinx/coroutines/flow/Flow;", "setThemeMode", "mode", "selfConfig", "setSelfConfig", "capsuleMode", "Lcom/mibot/capsule/CapsuleMode;", "setCapsuleMode", "capsuleModeChanges", "capsuleIdleOpacity", "Lcom/mibot/capsule/CapsuleIdleOpacity;", "setCapsuleIdleOpacity", "opacity", "capsuleIdleOpacityChanges", "quitRequested", "setQuitRequested", "quitChanges", "capsuleDock", "Lcom/mibot/capsule/CapsuleDock;", "setCapsuleDock", "dock", "capsuleCardFraction", "", "setCapsuleCardFraction", "fraction", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FeatureFlags {
    private static final String CAPSULE_CARD_HEIGHT = "capsule_card_height";
    private static final String CAPSULE_HEIGHT = "capsule_height";
    private static final String CAPSULE_IDLE_OPACITY = "capsule_idle_opacity";
    private static final String CAPSULE_MODE = "capsule_mode";
    private static final String CAPSULE_SIDE = "capsule_side";
    private static final String KEEP_SCREEN_ON = "keep_screen_on";
    public static final int MAX_TASK_STEP_LIMIT = 500;
    private static final String MUTE_TARGET = "mute_target";
    private static final String OPERATING_PACE = "operating_pace";
    private static final String PARALLEL_MAX = "parallel_max";
    public static final String PREFS = "feature_flags";
    private static final String QUIT_REQUESTED = "quit_requested";
    private static final String SELF_CONFIG = "self_config";
    private static final String SPEED_FLAGS = "speed_flags";
    private static final String TASK_STEP_LIMIT = "task_step_limit";
    private static final String THEME_MODE = "theme_mode";
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<Pair<String, Function1<SpeedFlags, SpeedFlags>>> SPEED_UPGRADES = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("speed_defaults_applied_v2", new Function1() { // from class: com.mibot.settings.FeatureFlags$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FeatureFlags.SPEED_UPGRADES$lambda$6((SpeedFlags) obj);
        }
    }), TuplesKt.to("speed_defaults_applied_v3", new Function1() { // from class: com.mibot.settings.FeatureFlags$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return FeatureFlags.SPEED_UPGRADES$lambda$7((SpeedFlags) obj);
        }
    })});

    public FeatureFlags(SharedPreferences prefs) {
        Intrinsics.checkNotNullParameter(prefs, "prefs");
        this.prefs = prefs;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    public final SpeedFlags speedFlags() {
        SpeedFlags off;
        Object objM13175constructorimpl;
        String it = this.prefs.getString(SPEED_FLAGS, null);
        if (it != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                FeatureFlags featureFlags = this;
                objM13175constructorimpl = Result.m13175constructorimpl(SpeedFlags.INSTANCE.parse(it));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            off = (SpeedFlags) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            if (off == null) {
                off = SpeedFlags.INSTANCE.getOFF();
            }
        } else {
            off = SpeedFlags.INSTANCE.getOFF();
        }
        SpeedFlags flags = off;
        Iterable $this$filter$iv = SPEED_UPGRADES;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String key = (String) ((Pair) element$iv$iv).component1();
            if (!this.prefs.getBoolean(key, false)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List pending = (List) destination$iv$iv;
        if (pending.isEmpty()) {
            return flags;
        }
        List $this$fold$iv = pending;
        SpeedFlags speedFlags = flags;
        for (Object element$iv : $this$fold$iv) {
            SpeedFlags f = speedFlags;
            Function1 upgrade = (Function1) ((Pair) element$iv).component2();
            speedFlags = (SpeedFlags) upgrade.invoke(f);
        }
        SpeedFlags upgraded = speedFlags;
        setSpeed(upgraded);
        return upgraded;
    }

    public final void setSpeed(SpeedFlags flags) {
        Intrinsics.checkNotNullParameter(flags, "flags");
        SharedPreferences.Editor edit = this.prefs.edit().putString(SPEED_FLAGS, flags.describe());
        Iterable $this$forEach$iv = SPEED_UPGRADES;
        for (Object element$iv : $this$forEach$iv) {
            String key = (String) ((Pair) element$iv).component1();
            edit.putBoolean(key, true);
        }
        edit.commit();
    }

    public final int parallelMax() {
        return this.prefs.getInt(PARALLEL_MAX, 2);
    }

    public final void setParallelMax(int max) {
        this.prefs.edit().putInt(PARALLEL_MAX, max).commit();
    }

    public final Integer taskStepLimit() {
        boolean z = false;
        Integer numValueOf = Integer.valueOf(this.prefs.getInt(TASK_STEP_LIMIT, 0));
        int it = numValueOf.intValue();
        if (1 <= it && it < 501) {
            z = true;
        }
        if (z) {
            return numValueOf;
        }
        return null;
    }

    public final void setTaskStepLimit(Integer limit) {
        this.prefs.edit().putInt(TASK_STEP_LIMIT, RangesKt.coerceIn(limit != null ? limit.intValue() : 0, 0, 500)).commit();
    }

    public final boolean keepScreenOn() {
        return this.prefs.getBoolean(KEEP_SCREEN_ON, true);
    }

    public final void setKeepScreenOn(boolean on) {
        this.prefs.edit().putBoolean(KEEP_SCREEN_ON, on).commit();
    }

    public final boolean muteTarget() {
        return this.prefs.getBoolean(MUTE_TARGET, true);
    }

    public final void setMuteTarget(boolean on) {
        this.prefs.edit().putBoolean(MUTE_TARGET, on).commit();
    }

    public final OperatingPace operatingPace() {
        OperatingPace operatingPace = OperatingPace.INSTANCE.parse(this.prefs.getString(OPERATING_PACE, null));
        return operatingPace == null ? OperatingPace.INSTANCE.getDEFAULT() : operatingPace;
    }

    public final void setOperatingPace(OperatingPace pace) {
        Intrinsics.checkNotNullParameter(pace, "pace");
        this.prefs.edit().putString(OPERATING_PACE, pace.name()).commit();
    }

    public final ThemeMode themeMode() {
        return ThemeMode.INSTANCE.parse(this.prefs.getString("theme_mode", null));
    }

    /* JADX INFO: renamed from: com.mibot.settings.FeatureFlags$themeModeChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/mibot/settings/ThemeMode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.settings.FeatureFlags$themeModeChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {80, 81}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C13501 extends SuspendLambda implements Function2<ProducerScope<? super ThemeMode>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C13501(Continuation<? super C13501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13501 c13501 = FeatureFlags.this.new C13501(continuation);
            c13501.L$0 = obj;
            return c13501;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super ThemeMode> producerScope, Continuation<? super Unit> continuation) {
            return ((C13501) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0069 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            final ProducerScope $this$callbackFlow;
            final SharedPreferences.OnSharedPreferenceChangeListener listener;
            final FeatureFlags featureFlags;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$callbackFlow = (ProducerScope) this.L$0;
                    final FeatureFlags featureFlags2 = FeatureFlags.this;
                    listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.mibot.settings.FeatureFlags$themeModeChanges$1$$ExternalSyntheticLambda0
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                            FeatureFlags.C13501.invokeSuspend$lambda$0($this$callbackFlow, featureFlags2, sharedPreferences, str);
                        }
                    };
                    FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(listener);
                    this.L$0 = $this$callbackFlow;
                    this.L$1 = listener;
                    this.label = 1;
                    if ($this$callbackFlow.send(FeatureFlags.this.themeMode(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    featureFlags = FeatureFlags.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.settings.FeatureFlags$themeModeChanges$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureFlags.C13501.invokeSuspend$lambda$1(featureFlags, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    listener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    $this$callbackFlow = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    featureFlags = FeatureFlags.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.settings.FeatureFlags$themeModeChanges$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureFlags.C13501.invokeSuspend$lambda$1(featureFlags, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void invokeSuspend$lambda$0(ProducerScope $$this$callbackFlow, FeatureFlags this$0, SharedPreferences sharedPreferences, String key) {
            if (key != null) {
                switch (key.hashCode()) {
                    case 549040729:
                        if (!key.equals("theme_mode")) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
            $$this$callbackFlow.mo14678trySendJP2dKIU(this$0.themeMode());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags this$0, SharedPreferences.OnSharedPreferenceChangeListener $listener) {
            this$0.prefs.unregisterOnSharedPreferenceChangeListener($listener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<ThemeMode> themeModeChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C13501(null)));
    }

    public final void setThemeMode(ThemeMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.prefs.edit().putString("theme_mode", mode.name()).commit();
    }

    public final boolean selfConfig() {
        return this.prefs.getBoolean(SELF_CONFIG, false);
    }

    public final void setSelfConfig(boolean on) {
        this.prefs.edit().putBoolean(SELF_CONFIG, on).commit();
    }

    public final CapsuleMode capsuleMode() {
        return CapsuleMode.INSTANCE.parse(this.prefs.getString(CAPSULE_MODE, null));
    }

    public final void setCapsuleMode(CapsuleMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.prefs.edit().putString(CAPSULE_MODE, mode.name()).commit();
    }

    /* JADX INFO: renamed from: com.mibot.settings.FeatureFlags$capsuleModeChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/mibot/capsule/CapsuleMode;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.settings.FeatureFlags$capsuleModeChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {112, 113}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C13481 extends SuspendLambda implements Function2<ProducerScope<? super CapsuleMode>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C13481(Continuation<? super C13481> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13481 c13481 = FeatureFlags.this.new C13481(continuation);
            c13481.L$0 = obj;
            return c13481;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super CapsuleMode> producerScope, Continuation<? super Unit> continuation) {
            return ((C13481) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0069 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            final ProducerScope $this$callbackFlow;
            final SharedPreferences.OnSharedPreferenceChangeListener listener;
            final FeatureFlags featureFlags;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$callbackFlow = (ProducerScope) this.L$0;
                    final FeatureFlags featureFlags2 = FeatureFlags.this;
                    listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.mibot.settings.FeatureFlags$capsuleModeChanges$1$$ExternalSyntheticLambda0
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                            FeatureFlags.C13481.invokeSuspend$lambda$0($this$callbackFlow, featureFlags2, sharedPreferences, str);
                        }
                    };
                    FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(listener);
                    this.L$0 = $this$callbackFlow;
                    this.L$1 = listener;
                    this.label = 1;
                    if ($this$callbackFlow.send(FeatureFlags.this.capsuleMode(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    featureFlags = FeatureFlags.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.settings.FeatureFlags$capsuleModeChanges$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureFlags.C13481.invokeSuspend$lambda$1(featureFlags, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    listener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    $this$callbackFlow = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    featureFlags = FeatureFlags.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.settings.FeatureFlags$capsuleModeChanges$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureFlags.C13481.invokeSuspend$lambda$1(featureFlags, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void invokeSuspend$lambda$0(ProducerScope $$this$callbackFlow, FeatureFlags this$0, SharedPreferences sharedPreferences, String key) {
            if (key != null) {
                switch (key.hashCode()) {
                    case 1544287349:
                        if (!key.equals(FeatureFlags.CAPSULE_MODE)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
            $$this$callbackFlow.mo14678trySendJP2dKIU(this$0.capsuleMode());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags this$0, SharedPreferences.OnSharedPreferenceChangeListener $listener) {
            this$0.prefs.unregisterOnSharedPreferenceChangeListener($listener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<CapsuleMode> capsuleModeChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C13481(null)));
    }

    public final CapsuleIdleOpacity capsuleIdleOpacity() {
        return CapsuleIdleOpacity.INSTANCE.parse(this.prefs.getInt(CAPSULE_IDLE_OPACITY, CapsuleIdleOpacity.INSTANCE.getDEFAULT().getPercent()));
    }

    public final void setCapsuleIdleOpacity(CapsuleIdleOpacity opacity) {
        Intrinsics.checkNotNullParameter(opacity, "opacity");
        this.prefs.edit().putInt(CAPSULE_IDLE_OPACITY, opacity.getPercent()).commit();
    }

    /* JADX INFO: renamed from: com.mibot.settings.FeatureFlags$capsuleIdleOpacityChanges$1, reason: invalid class name */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/mibot/capsule/CapsuleIdleOpacity;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.settings.FeatureFlags$capsuleIdleOpacityChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {128, 129}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super CapsuleIdleOpacity>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = FeatureFlags.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super CapsuleIdleOpacity> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0069 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            final ProducerScope $this$callbackFlow;
            final SharedPreferences.OnSharedPreferenceChangeListener listener;
            final FeatureFlags featureFlags;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$callbackFlow = (ProducerScope) this.L$0;
                    final FeatureFlags featureFlags2 = FeatureFlags.this;
                    listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.mibot.settings.FeatureFlags$capsuleIdleOpacityChanges$1$$ExternalSyntheticLambda0
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                            FeatureFlags.AnonymousClass1.invokeSuspend$lambda$0($this$callbackFlow, featureFlags2, sharedPreferences, str);
                        }
                    };
                    FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(listener);
                    this.L$0 = $this$callbackFlow;
                    this.L$1 = listener;
                    this.label = 1;
                    if ($this$callbackFlow.send(FeatureFlags.this.capsuleIdleOpacity(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    featureFlags = FeatureFlags.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.settings.FeatureFlags$capsuleIdleOpacityChanges$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureFlags.AnonymousClass1.invokeSuspend$lambda$1(featureFlags, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    listener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    $this$callbackFlow = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    featureFlags = FeatureFlags.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.settings.FeatureFlags$capsuleIdleOpacityChanges$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureFlags.AnonymousClass1.invokeSuspend$lambda$1(featureFlags, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void invokeSuspend$lambda$0(ProducerScope $$this$callbackFlow, FeatureFlags this$0, SharedPreferences sharedPreferences, String key) {
            if (key != null) {
                switch (key.hashCode()) {
                    case 2094502770:
                        if (!key.equals(FeatureFlags.CAPSULE_IDLE_OPACITY)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
            $$this$callbackFlow.mo14678trySendJP2dKIU(this$0.capsuleIdleOpacity());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags this$0, SharedPreferences.OnSharedPreferenceChangeListener $listener) {
            this$0.prefs.unregisterOnSharedPreferenceChangeListener($listener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<CapsuleIdleOpacity> capsuleIdleOpacityChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new AnonymousClass1(null)));
    }

    public final boolean quitRequested() {
        return this.prefs.getBoolean(QUIT_REQUESTED, false);
    }

    public final void setQuitRequested(boolean on) {
        this.prefs.edit().putBoolean(QUIT_REQUESTED, on).commit();
    }

    /* JADX INFO: renamed from: com.mibot.settings.FeatureFlags$quitChanges$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.settings.FeatureFlags$quitChanges$1", f = "FeatureFlags.kt", i = {0, 0}, l = {TarConstants.CHKSUM_OFFSET, 149}, m = "invokeSuspend", n = {"$this$callbackFlow", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER}, s = {"L$0", "L$1"})
    static final class C13491 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C13491(Continuation<? super C13491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C13491 c13491 = FeatureFlags.this.new C13491(continuation);
            c13491.L$0 = obj;
            return c13491;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((C13491) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x006d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            final ProducerScope $this$callbackFlow;
            final SharedPreferences.OnSharedPreferenceChangeListener listener;
            final FeatureFlags featureFlags;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$callbackFlow = (ProducerScope) this.L$0;
                    final FeatureFlags featureFlags2 = FeatureFlags.this;
                    listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.mibot.settings.FeatureFlags$quitChanges$1$$ExternalSyntheticLambda0
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                            FeatureFlags.C13491.invokeSuspend$lambda$0($this$callbackFlow, featureFlags2, sharedPreferences, str);
                        }
                    };
                    FeatureFlags.this.prefs.registerOnSharedPreferenceChangeListener(listener);
                    this.L$0 = $this$callbackFlow;
                    this.L$1 = listener;
                    this.label = 1;
                    if ($this$callbackFlow.send(Boxing.boxBoolean(FeatureFlags.this.quitRequested()), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    featureFlags = FeatureFlags.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.settings.FeatureFlags$quitChanges$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureFlags.C13491.invokeSuspend$lambda$1(featureFlags, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    listener = (SharedPreferences.OnSharedPreferenceChangeListener) this.L$1;
                    $this$callbackFlow = (ProducerScope) this.L$0;
                    ResultKt.throwOnFailure($result);
                    featureFlags = FeatureFlags.this;
                    this.L$0 = null;
                    this.L$1 = null;
                    this.label = 2;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.mibot.settings.FeatureFlags$quitChanges$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FeatureFlags.C13491.invokeSuspend$lambda$1(featureFlags, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void invokeSuspend$lambda$0(ProducerScope $$this$callbackFlow, FeatureFlags this$0, SharedPreferences sharedPreferences, String key) {
            if (key != null) {
                switch (key.hashCode()) {
                    case 618880382:
                        if (!key.equals(FeatureFlags.QUIT_REQUESTED)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
            $$this$callbackFlow.mo14678trySendJP2dKIU(Boolean.valueOf(this$0.quitRequested()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(FeatureFlags this$0, SharedPreferences.OnSharedPreferenceChangeListener $listener) {
            this$0.prefs.unregisterOnSharedPreferenceChangeListener($listener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<Boolean> quitChanges() {
        return FlowKt.distinctUntilChanged(FlowKt.callbackFlow(new C13491(null)));
    }

    public final CapsuleDock capsuleDock() {
        return new CapsuleDock(Intrinsics.areEqual(this.prefs.getString(CAPSULE_SIDE, null), "Left") ? DockSide.Left : DockSide.Right, RangesKt.coerceIn(this.prefs.getFloat(CAPSULE_HEIGHT, 0.0f), 0.0f, 1.0f));
    }

    public final void setCapsuleDock(CapsuleDock dock) {
        Intrinsics.checkNotNullParameter(dock, "dock");
        this.prefs.edit().putString(CAPSULE_SIDE, dock.getSide().name()).putFloat(CAPSULE_HEIGHT, dock.getFraction()).apply();
    }

    public final float capsuleCardFraction() {
        return RangesKt.coerceIn(this.prefs.getFloat(CAPSULE_CARD_HEIGHT, 0.5f), 0.0f, 1.0f);
    }

    public final void setCapsuleCardFraction(float fraction) {
        this.prefs.edit().putFloat(CAPSULE_CARD_HEIGHT, RangesKt.coerceIn(fraction, 0.0f, 1.0f)).apply();
    }

    /* JADX INFO: compiled from: FeatureFlags.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R,\u0010\t\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/mibot/settings/FeatureFlags$Companion;", "", "<init>", "()V", "PREFS", "", "MAX_TASK_STEP_LIMIT", "", "SPEED_FLAGS", "SPEED_UPGRADES", "", "Lkotlin/Pair;", "Lkotlin/Function1;", "Lcom/mibot/core/agent/SpeedFlags;", "PARALLEL_MAX", "TASK_STEP_LIMIT", "KEEP_SCREEN_ON", "MUTE_TARGET", "OPERATING_PACE", "SELF_CONFIG", "THEME_MODE", "CAPSULE_MODE", "CAPSULE_IDLE_OPACITY", "QUIT_REQUESTED", "CAPSULE_SIDE", "CAPSULE_HEIGHT", "CAPSULE_CARD_HEIGHT", "get", "Lcom/mibot/settings/FeatureFlags;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FeatureFlags get(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(FeatureFlags.PREFS, 0);
            Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
            return new FeatureFlags(sharedPreferences);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags SPEED_UPGRADES$lambda$6(SpeedFlags f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f.copy((ConfigOffloadHandler.EXIT_TIMEOUT & 1) != 0 ? f.inlineScreen : true, (ConfigOffloadHandler.EXIT_TIMEOUT & 2) != 0 ? f.batchSteps : true, (ConfigOffloadHandler.EXIT_TIMEOUT & 4) != 0 ? f.replay : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 8) != 0 ? f.deepLinks : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 16) != 0 ? f.lightSteps : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 32) != 0 ? f.parallelTasks : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 64) != 0 ? f.structuredCompaction : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 128) != 0 ? f.adaptiveVision : true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedFlags SPEED_UPGRADES$lambda$7(SpeedFlags f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f.copy((ConfigOffloadHandler.EXIT_TIMEOUT & 1) != 0 ? f.inlineScreen : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 2) != 0 ? f.batchSteps : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 4) != 0 ? f.replay : true, (ConfigOffloadHandler.EXIT_TIMEOUT & 8) != 0 ? f.deepLinks : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 16) != 0 ? f.lightSteps : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 32) != 0 ? f.parallelTasks : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 64) != 0 ? f.structuredCompaction : false, (ConfigOffloadHandler.EXIT_TIMEOUT & 128) != 0 ? f.adaptiveVision : false);
    }
}
