package com.mibot.cap.phone;

import android.content.Context;
import com.mibot.cap.phone.setup.BuiltinShellManager;
import com.mibot.cap.phone.setup.BuiltinShellRecovery;
import com.mibot.cap.phone.setup.PairingChannel;
import com.mibot.cap.phone.setup.PairingCoordinator;
import com.mibot.cap.phone.setup.PhoneSetupPrompt;
import com.mibot.cap.phone.shell.BuiltinShellConnection;
import com.mibot.cap.phone.shell.HelperHub;
import com.mibot.cap.phone.shell.SharedShell;
import com.mibot.cap.phone.shell.ShellBinding;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.BuiltinShellControl;
import com.mibot.core.shell.RecoveryConsent;
import com.mibot.settings.RecoverySettings;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhoneServices.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002-.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u001b\u0010$\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u001a\u001a\u0004\b&\u0010'R\u0011\u0010)\u001a\u00020*¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/mibot/cap/phone/PhoneServices;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "hub", "Lcom/mibot/cap/phone/shell/HelperHub;", "getHub", "()Lcom/mibot/cap/phone/shell/HelperHub;", "shellManager", "Lcom/mibot/cap/phone/setup/BuiltinShellManager;", "getShellManager", "()Lcom/mibot/cap/phone/setup/BuiltinShellManager;", "shellControl", "Lcom/mibot/core/shell/BuiltinShellControl;", "getShellControl", "()Lcom/mibot/core/shell/BuiltinShellControl;", "recoverySettings", "Lcom/mibot/settings/RecoverySettings;", "getRecoverySettings", "()Lcom/mibot/settings/RecoverySettings;", "recoverySettings$delegate", "Lkotlin/Lazy;", "recovery", "Lcom/mibot/cap/phone/setup/BuiltinShellRecovery;", "getRecovery", "()Lcom/mibot/cap/phone/setup/BuiltinShellRecovery;", "recovery$delegate", "sharedShell", "Lcom/mibot/cap/phone/shell/SharedShell;", "getSharedShell", "()Lcom/mibot/cap/phone/shell/SharedShell;", PairingChannel.LEGACY, "Lcom/mibot/cap/phone/setup/PairingCoordinator;", "getPairing", "()Lcom/mibot/cap/phone/setup/PairingCoordinator;", "pairing$delegate", "setupPrompt", "Lcom/mibot/cap/phone/setup/PhoneSetupPrompt;", "getSetupPrompt", "()Lcom/mibot/cap/phone/setup/PhoneSetupPrompt;", "Owner", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoneServices {
    private final Context app;
    private final HelperHub hub;

    /* JADX INFO: renamed from: pairing$delegate, reason: from kotlin metadata */
    private final Lazy pairing;

    /* JADX INFO: renamed from: recovery$delegate, reason: from kotlin metadata */
    private final Lazy recovery;

    /* JADX INFO: renamed from: recoverySettings$delegate, reason: from kotlin metadata */
    private final Lazy recoverySettings;
    private final PhoneSetupPrompt setupPrompt;
    private final SharedShell sharedShell;
    private final BuiltinShellManager shellManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: PhoneServices.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/phone/PhoneServices$Owner;", "", "phone", "Lcom/mibot/cap/phone/PhoneServices;", "getPhone", "()Lcom/mibot/cap/phone/PhoneServices;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Owner {
        PhoneServices getPhone();
    }

    public PhoneServices(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.app = context.getApplicationContext();
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.hub = new HelperHub(app);
        Context app2 = this.app;
        Intrinsics.checkNotNullExpressionValue(app2, "app");
        this.shellManager = new BuiltinShellManager(app2, this.hub, new Function0() { // from class: com.mibot.cap.phone.PhoneServices$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.shellManager$lambda$0(this.f$0);
            }
        });
        this.recoverySettings = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.PhoneServices$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.recoverySettings_delegate$lambda$1(this.f$0);
            }
        });
        this.recovery = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.PhoneServices$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.recovery_delegate$lambda$2(this.f$0);
            }
        });
        this.sharedShell = new SharedShell(new Function0() { // from class: com.mibot.cap.phone.PhoneServices$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.sharedShell$lambda$4(this.f$0);
            }
        });
        this.pairing = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.PhoneServices$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.pairing_delegate$lambda$5(this.f$0);
            }
        });
        Context app3 = this.app;
        Intrinsics.checkNotNullExpressionValue(app3, "app");
        this.setupPrompt = new PhoneSetupPrompt(app3);
    }

    public final HelperHub getHub() {
        return this.hub;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoveryConsent shellManager$lambda$0(PhoneServices this$0) {
        return this$0.getRecoverySettings().getConsent().getValue();
    }

    public final BuiltinShellManager getShellManager() {
        return this.shellManager;
    }

    public final BuiltinShellControl getShellControl() {
        return this.shellManager.getEngine();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoverySettings recoverySettings_delegate$lambda$1(PhoneServices this$0) {
        RecoverySettings.Companion companion = RecoverySettings.INSTANCE;
        Context app = this$0.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new RecoverySettings(companion.prefs(app));
    }

    public final RecoverySettings getRecoverySettings() {
        return (RecoverySettings) this.recoverySettings.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BuiltinShellRecovery recovery_delegate$lambda$2(PhoneServices this$0) {
        Context app = this$0.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new BuiltinShellRecovery(app, this$0.shellManager.getCommandRunner(), this$0.getRecoverySettings(), this$0.getShellControl());
    }

    public final BuiltinShellRecovery getRecovery() {
        return (BuiltinShellRecovery) this.recovery.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShellBinding sharedShell$lambda$4(final PhoneServices this$0) {
        return new BuiltinShellConnection(this$0.hub, new Function0() { // from class: com.mibot.cap.phone.PhoneServices$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoneServices.sharedShell$lambda$4$lambda$3(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sharedShell$lambda$4$lambda$3(PhoneServices this$0) {
        this$0.shellManager.need();
        return Unit.INSTANCE;
    }

    public final SharedShell getSharedShell() {
        return this.sharedShell;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PairingCoordinator pairing_delegate$lambda$5(PhoneServices this$0) {
        Context app = this$0.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new PairingCoordinator(app, this$0.getShellControl());
    }

    public final PairingCoordinator getPairing() {
        return (PairingCoordinator) this.pairing.getValue();
    }

    public final PhoneSetupPrompt getSetupPrompt() {
        return this.setupPrompt;
    }

    /* JADX INFO: compiled from: PhoneServices.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/phone/PhoneServices$Companion;", "", "<init>", "()V", "of", "Lcom/mibot/cap/phone/PhoneServices;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PhoneServices of(Context context) {
            PhoneServices phone;
            Intrinsics.checkNotNullParameter(context, "context");
            Object applicationContext = context.getApplicationContext();
            Owner owner = applicationContext instanceof Owner ? (Owner) applicationContext : null;
            if (owner == null || (phone = owner.getPhone()) == null) {
                throw new IllegalStateException(("the Application (" + context.getApplicationContext().getClass().getName() + ") must implement PhoneServices.Owner to give the phone's shared services").toString());
            }
            return phone;
        }
    }
}
