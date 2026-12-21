package com.mibot.cap.phone.shell;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.remote.RemoteOwnership;
import com.mibot.core.shell.HandoffNonces;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.shell.HelperRestoreReport;
import com.mibot.core.shell.NonceSlots;
import com.mibot.core.shell.NonceStore;
import com.mibot.shell.IMikaShell;
import com.openminis.app.network.ShellTransparentNet;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: HelperHub.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 32\u00020\u0001:\u000234B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0015J\u0006\u0010$\u001a\u00020\u0015J\u0006\u0010%\u001a\u00020\u0015J\u0006\u0010)\u001a\u00020*J \u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020'J\u0010\u00100\u001a\u00020,2\u0006\u00101\u001a\u000202H\u0002R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\"\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\r8F¢\u0006\u0006\u001a\u0004\b(\u0010\u000f¨\u00065"}, d2 = {"Lcom/mibot/cap/phone/shell/HelperHub;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "_shell", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mibot/shell/IMikaShell;", ShellTransparentNet.SHELL_TAG, "Lkotlinx/coroutines/flow/StateFlow;", "getShell", "()Lkotlinx/coroutines/flow/StateFlow;", "_restores", "Lcom/mibot/core/shell/HelperRestoreReport;", HelperHandoff.KEY_RESTORES, "getRestores", "value", "", "lastHandoffRejection", "getLastHandoffRejection", "()Ljava/lang/String;", "openDevtoolsSocket", "Landroid/os/ParcelFileDescriptor;", "endpoint", HelperHandoff.KEY_TOKEN, "Landroid/os/Binder;", "nonces", "Lcom/mibot/core/shell/HandoffNonces;", "getNonces", "()Lcom/mibot/core/shell/HandoffNonces;", "nonces$delegate", "Lkotlin/Lazy;", "issueLaunchNonce", "usbNonce", "nonceResets", "", "getNonceResets", "forget", "", "offer", "Landroid/os/Bundle;", "extras", "callingUid", "callingPid", "reject", "why", "Lcom/mibot/core/shell/HelperHandoff$Reject;", "Companion", "PrefsNonceStore", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelperHub {

    @Deprecated
    public static final String PREFS = "builtin_helper";

    @Deprecated
    public static final String TAG = "MikaHelperHub";
    private final MutableStateFlow<HelperRestoreReport> _restores;
    private final MutableStateFlow<IMikaShell> _shell;
    private final Context app;
    private volatile String lastHandoffRejection;

    /* JADX INFO: renamed from: nonces$delegate, reason: from kotlin metadata */
    private final Lazy nonces;
    private final StateFlow<HelperRestoreReport> restores;
    private final StateFlow<IMikaShell> shell;
    private final Binder token;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public HelperHub(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.app = context.getApplicationContext();
        this._shell = StateFlowKt.MutableStateFlow(null);
        this.shell = FlowKt.asStateFlow(this._shell);
        this._restores = StateFlowKt.MutableStateFlow(null);
        this.restores = FlowKt.asStateFlow(this._restores);
        this.token = new Binder();
        this.nonces = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.shell.HelperHub$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HelperHub.nonces_delegate$lambda$0(this.f$0);
            }
        });
    }

    public final StateFlow<IMikaShell> getShell() {
        return this.shell;
    }

    public final StateFlow<HelperRestoreReport> getRestores() {
        return this.restores;
    }

    public final String getLastHandoffRejection() {
        return this.lastHandoffRejection;
    }

    public final ParcelFileDescriptor openDevtoolsSocket(String endpoint) throws IOException {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        IMikaShell sh2 = this.shell.getValue();
        if (sh2 == null) {
            throw new IOException("phone helper is not running");
        }
        return sh2.openDevtoolsSocket(endpoint);
    }

    private final HandoffNonces getNonces() {
        return (HandoffNonces) this.nonces.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HandoffNonces nonces_delegate$lambda$0(HelperHub this$0) {
        Context app = this$0.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new HandoffNonces(new PrefsNonceStore(app), HelperHub$nonces$2$1.INSTANCE, HelperHub$nonces$2$2.INSTANCE, null, 8, null);
    }

    public final String issueLaunchNonce() {
        return getNonces().issueLaunch();
    }

    public final String usbNonce() {
        return getNonces().usbNonce();
    }

    public final StateFlow<Integer> getNonceResets() {
        return getNonces().getResets();
    }

    public final void forget() {
        getNonces().clear();
        this._shell.setValue(null);
    }

    public final synchronized Bundle offer(Bundle extras, int callingUid, int callingPid) {
        IBinder binder;
        Object objM13175constructorimpl;
        Object obj = null;
        if (extras != null) {
            try {
                binder = extras.getBinder(HelperHandoff.KEY_BINDER);
            } catch (Throwable th) {
                throw th;
            }
        } else {
            binder = null;
        }
        IBinder binder2 = binder;
        HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
        int i = extras != null ? extras.getInt(HelperHandoff.KEY_UID, -1) : -1;
        int i2 = extras != null ? extras.getInt(HelperHandoff.KEY_PID, -1) : -1;
        String string = extras != null ? extras.getString("apk") : null;
        String sourceDir = this.app.getApplicationInfo().sourceDir;
        Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
        boolean z = false;
        HelperHandoff.Reject it = helperHandoff.check(callingUid, callingPid, i, i2, string, sourceDir, binder2 != null);
        if (it != null) {
            return reject(it);
        }
        HandoffNonces gate = getNonces();
        String nonce = extras != null ? extras.getString(HelperHandoff.KEY_NONCE) : null;
        if (!gate.matches(nonce)) {
            return reject(HelperHandoff.Reject.BadNonce);
        }
        Intrinsics.checkNotNull(binder2);
        final IMikaShell shell = IMikaShell.Stub.asInterface(binder2);
        try {
            Result.Companion companion = Result.INSTANCE;
            HelperHub helperHub = this;
            objM13175constructorimpl = Result.m13175constructorimpl(shell.identity());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (!Result.m13181isFailureimpl(objM13175constructorimpl)) {
            obj = objM13175constructorimpl;
        }
        int[] ids = (int[]) obj;
        if (ids != null && ids.length >= 2) {
            if (ids[0] == callingUid && ids[1] == callingPid) {
                String next = gate.accept(nonce);
                if (next == null) {
                    return reject(HelperHandoff.Reject.BadNonce);
                }
                try {
                    binder2.linkToDeath(new IBinder.DeathRecipient() { // from class: com.mibot.cap.phone.shell.HelperHub$$ExternalSyntheticLambda1
                        @Override // android.os.IBinder.DeathRecipient
                        public final void binderDied() {
                            HelperHub.offer$lambda$3(this.f$0, shell);
                        }
                    }, 0);
                    this._shell.setValue(shell);
                    if (extras != null && extras.containsKey(HelperHandoff.KEY_RESTORED_AT)) {
                        z = true;
                    }
                    if (z) {
                        this._restores.setValue(new HelperRestoreReport(extras.getLong(HelperHandoff.KEY_RESTORED_AT), extras.getInt(HelperHandoff.KEY_RESTORES), extras.getLong(HelperHandoff.KEY_GAVE_UP_AT)));
                    }
                    Log.i(TAG, "helper pid " + callingPid + " handed off");
                    Bundle $this$offer_u24lambda_u244 = new Bundle();
                    $this$offer_u24lambda_u244.putBoolean(HelperHandoff.KEY_ACCEPTED, true);
                    $this$offer_u24lambda_u244.putString(HelperHandoff.KEY_NEXT, next);
                    $this$offer_u24lambda_u244.putBinder(HelperHandoff.KEY_TOKEN, this.token);
                    return $this$offer_u24lambda_u244;
                } catch (Exception e) {
                    return reject(HelperHandoff.Reject.NoBinder);
                }
            }
        }
        return reject(HelperHandoff.Reject.BinderElsewhere);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void offer$lambda$3(HelperHub this$0, IMikaShell $shell) {
        this$0._shell.compareAndSet($shell, null);
    }

    private final Bundle reject(HelperHandoff.Reject why) {
        this.lastHandoffRejection = why.name();
        Log.w(TAG, "helper handoff rejected: " + why);
        Bundle $this$reject_u24lambda_u245 = new Bundle();
        $this$reject_u24lambda_u245.putBoolean(HelperHandoff.KEY_ACCEPTED, false);
        $this$reject_u24lambda_u245.putString(HelperHandoff.KEY_REASON, why.name());
        return $this$reject_u24lambda_u245;
    }

    /* JADX INFO: compiled from: HelperHub.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/mibot/cap/phone/shell/HelperHub$Companion;", "", "<init>", "()V", "TAG", "", "PREFS", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HelperHub.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/mibot/cap/phone/shell/HelperHub$PrefsNonceStore;", "Lcom/mibot/core/shell/NonceStore;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "load", "Lcom/mibot/core/shell/NonceSlots;", "save", "", "slots", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class PrefsNonceStore implements NonceStore {
        private final SharedPreferences prefs;

        public PrefsNonceStore(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.prefs = context.getSharedPreferences(HelperHub.PREFS, 0);
        }

        @Override // com.mibot.core.shell.NonceStore
        public NonceSlots load() {
            return new NonceSlots(this.prefs.getString("resume", null), this.prefs.getString("launch", null), this.prefs.getLong("launchAt", 0L), this.prefs.getString(RemoteOwnership.USB, null), this.prefs.getLong("usbAt", 0L));
        }

        @Override // com.mibot.core.shell.NonceStore
        public void save(NonceSlots slots) {
            Intrinsics.checkNotNullParameter(slots, "slots");
            this.prefs.edit().putString("resume", slots.getResume()).putString("launch", slots.getLaunch()).putLong("launchAt", slots.getLaunchAt()).putString(RemoteOwnership.USB, slots.getUsb()).putLong("usbAt", slots.getUsbAt()).commit();
        }
    }
}
