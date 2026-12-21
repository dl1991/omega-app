package com.mibot.cap.phone.setup;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.os.UserManager;
import android.provider.Settings;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.a11y.ScreenAccessibility;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.A11yLoss;
import com.mibot.core.shell.A11yLossRecord;
import com.mibot.core.shell.A11yObservation;
import com.mibot.core.shell.A11yStartCheck;
import com.mibot.core.shell.AccessibilityList;
import com.mibot.core.shell.AccessibilityRepair;
import com.mibot.core.shell.BootRestore;
import com.mibot.core.shell.BuiltinShellControl;
import com.mibot.core.shell.BuiltinShellStatus;
import com.mibot.core.shell.PermissionCommands;
import com.mibot.core.shell.PermissionResult;
import com.mibot.core.shell.RecoveryCapability;
import com.mibot.core.shell.RecoveryConsent;
import com.mibot.core.shell.RecoveryOutcome;
import com.mibot.core.shell.RecoveryPermissions;
import com.mibot.core.shell.RestoreOutcome;
import com.mibot.core.shell.ShellCommandRunner;
import com.mibot.settings.FeatureFlags;
import com.mibot.settings.RecoverySettings;
import com.openminis.app.ui.navigation.Routes;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: BuiltinShellRecovery.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u001d\u001a\u00020\u0012H\u0002J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0082@¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020$J\u000e\u0010.\u001a\b\u0012\u0004\u0012\u00020+0&H\u0002J\u000e\u0010/\u001a\u00020$H\u0086@¢\u0006\u0002\u00100J\u0010\u00101\u001a\u0004\u0018\u000102H\u0086@¢\u0006\u0002\u00100R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\n \r*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR!\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u0018\u001a\u0004\b'\u0010(R!\u0010*\u001a\b\u0012\u0004\u0012\u00020+0&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0018\u001a\u0004\b,\u0010(¨\u00064"}, d2 = {"Lcom/mibot/cap/phone/setup/BuiltinShellRecovery;", "", "context", "Landroid/content/Context;", "runner", "Lcom/mibot/core/shell/ShellCommandRunner;", Routes.SETTINGS, "Lcom/mibot/settings/RecoverySettings;", "control", "Lcom/mibot/core/shell/BuiltinShellControl;", "<init>", "(Landroid/content/Context;Lcom/mibot/core/shell/ShellCommandRunner;Lcom/mibot/settings/RecoverySettings;Lcom/mibot/core/shell/BuiltinShellControl;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "started", "", Routes.PERMISSIONS, "Lcom/mibot/core/shell/RecoveryPermissions;", "getPermissions", "()Lcom/mibot/core/shell/RecoveryPermissions;", "permissions$delegate", "Lkotlin/Lazy;", "accessibilityRepair", "Lcom/mibot/core/shell/AccessibilityRepair;", "getAccessibilityRepair", "()Lcom/mibot/core/shell/AccessibilityRepair;", "canWriteSecure", "restartDirectly", "Lcom/mibot/core/shell/PermissionResult;", "gapMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", RootControl.KEY_START, "", "userUnlocked", "Lkotlinx/coroutines/flow/StateFlow;", "getUserUnlocked", "()Lkotlinx/coroutines/flow/StateFlow;", "userUnlocked$delegate", "accessibility", "Lcom/mibot/core/shell/A11yObservation;", "getAccessibility", "accessibility$delegate", "serviceObservations", "unpair", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreAfterBoot", "Lcom/mibot/core/shell/RestoreOutcome;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuiltinShellRecovery {

    @Deprecated
    public static final long BOOT_BUDGET_MS = 50000;

    /* JADX INFO: renamed from: accessibility$delegate, reason: from kotlin metadata */
    private final Lazy accessibility;
    private final AccessibilityRepair accessibilityRepair;
    private final Context app;
    private final BuiltinShellControl control;

    /* JADX INFO: renamed from: permissions$delegate, reason: from kotlin metadata */
    private final Lazy permissions;
    private final ShellCommandRunner runner;
    private final CoroutineScope scope;
    private final RecoverySettings settings;
    private boolean started;

    /* JADX INFO: renamed from: userUnlocked$delegate, reason: from kotlin metadata */
    private final Lazy userUnlocked;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BootRestore.Gate.values().length];
            try {
                iArr[BootRestore.Gate.Skip.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BootRestore.Gate.PermissionMissing.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BootRestore.Gate.Act.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$restoreAfterBoot$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery", f = "BuiltinShellRecovery.kt", i = {0}, l = {207}, m = "restoreAfterBoot", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellRecovery.this.restoreAfterBoot(this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$unpair$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery", f = "BuiltinShellRecovery.kt", i = {0, 0}, l = {183, 188}, m = "unpair", n = {"this", "a11yApplied"}, s = {"L$0", "Z$0"})
    static final class C09371 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C09371(Continuation<? super C09371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellRecovery.this.unpair(this);
        }
    }

    public BuiltinShellRecovery(Context context, ShellCommandRunner runner, RecoverySettings settings, BuiltinShellControl control) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runner, "runner");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(control, "control");
        this.runner = runner;
        this.settings = settings;
        this.control = control;
        this.app = context.getApplicationContext();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.permissions = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellRecovery.permissions_delegate$lambda$2(this.f$0);
            }
        });
        this.accessibilityRepair = new AccessibilityRepair(new BuiltinShellRecovery$accessibilityRepair$1(this, null), new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellRecovery.accessibilityRepair$lambda$3(this.f$0);
            }
        }, new BuiltinShellRecovery$accessibilityRepair$3(this), null, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BuiltinShellRecovery.accessibilityRepair$lambda$4(this.f$0));
            }
        }, 8, null);
        this.userUnlocked = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellRecovery.userUnlocked_delegate$lambda$7(this.f$0);
            }
        });
        this.accessibility = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.serviceObservations();
            }
        });
    }

    public final RecoveryPermissions getPermissions() {
        return (RecoveryPermissions) this.permissions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoveryPermissions permissions_delegate$lambda$2(final BuiltinShellRecovery this$0) {
        Function0 function0 = new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellRecovery.permissions_delegate$lambda$2$lambda$1(this.f$0);
            }
        };
        RecoverySettings recoverySettings = this$0.settings;
        String packageName = this$0.app.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return new RecoveryPermissions(function0, recoverySettings, packageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ShellCommandRunner permissions_delegate$lambda$2$lambda$1(BuiltinShellRecovery this$0) {
        ShellCommandRunner shellCommandRunner = this$0.runner;
        if (Intrinsics.areEqual(this$0.control.getStatus().getValue(), BuiltinShellStatus.Running.INSTANCE) || this$0.control.getPaired()) {
            return shellCommandRunner;
        }
        return null;
    }

    public final AccessibilityRepair getAccessibilityRepair() {
        return this.accessibilityRepair;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecoveryConsent accessibilityRepair$lambda$3(BuiltinShellRecovery this$0) {
        return this$0.settings.getConsent().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean accessibilityRepair$lambda$4(BuiltinShellRecovery this$0) {
        FeatureFlags.Companion companion = FeatureFlags.INSTANCE;
        Context app = this$0.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return !companion.get(app).quitRequested();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canWriteSecure() {
        return this.app.checkSelfPermission(PermissionCommands.WRITE_SECURE_SETTINGS) == 0;
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$restartDirectly$2, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/shell/PermissionResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$restartDirectly$2", f = "BuiltinShellRecovery.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PermissionResult>, Object> {
        final /* synthetic */ long $gapMs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$gapMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellRecovery.this.new AnonymousClass2(this.$gapMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PermissionResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ContentResolver cr = BuiltinShellRecovery.this.app.getContentResolver();
                        PermissionCommands permissionCommands = PermissionCommands.INSTANCE;
                        String packageName = BuiltinShellRecovery.this.app.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        String me = permissionCommands.accessibilityService(packageName);
                        String current = invokeSuspend$read(cr);
                        if (AccessibilityList.INSTANCE.contains(current, me)) {
                            invokeSuspend$write(cr, AccessibilityList.INSTANCE.without(current, me));
                            this.label = 1;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass1(this.$gapMs, me, cr, current, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            invokeSuspend$write(cr, AccessibilityList.INSTANCE.with(current, me));
                        }
                        return PermissionResult.Done.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return PermissionResult.Done.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = e2.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                return new PermissionResult.Failed(message);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$read(ContentResolver cr) {
            return Settings.Secure.getString(cr, "enabled_accessibility_services");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$write(ContentResolver cr, String list) {
            String str = list;
            if (str.length() == 0) {
                str = null;
            }
            Settings.Secure.putString(cr, "enabled_accessibility_services", str);
            Settings.Secure.putInt(cr, "accessibility_enabled", (list.length() == 0 ? 1 : 0) ^ 1);
        }

        /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$restartDirectly$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$restartDirectly$2$1", f = "BuiltinShellRecovery.kt", i = {0}, l = {98}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ ContentResolver $cr;
            final /* synthetic */ String $current;
            final /* synthetic */ long $gapMs;
            final /* synthetic */ String $me;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(long j, String str, ContentResolver contentResolver, String str2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$gapMs = j;
                this.$me = str;
                this.$cr = contentResolver;
                this.$current = str2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$gapMs, this.$me, this.$cr, this.$current, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) throws Exception {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                        this.L$0 = $this$withContext;
                        this.label = 1;
                        if (DelayKt.delay(this.$gapMs, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    AnonymousClass2.invokeSuspend$write(this.$cr, AccessibilityList.INSTANCE.with(AnonymousClass2.invokeSuspend$read(this.$cr), this.$me));
                    return Unit.INSTANCE;
                } catch (Exception e) {
                    String str = this.$current;
                    ContentResolver contentResolver = this.$cr;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        if (str == null) {
                            str = "";
                        }
                        AnonymousClass2.invokeSuspend$write(contentResolver, str);
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    throw e;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object restartDirectly(long gapMs, Continuation<? super PermissionResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(gapMs, null), continuation);
    }

    public final synchronized void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        FeatureFlags.Companion companion = FeatureFlags.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        final Flow<Boolean> flowQuitChanges = companion.get(app).quitChanges();
        Flow<Boolean> flow = new Flow<Boolean>() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery$start$$inlined$map$1

            /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$start$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$start$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$start$$inlined$map$1$2", f = "BuiltinShellRecovery.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            boolean it = ((Boolean) value).booleanValue();
                            boolean it2 = !it;
                            Boolean boolBoxBoolean = Boxing.boxBoolean(it2);
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation $completion) {
                Object objCollect = flowQuitChanges.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09351(flow, null), 3, null);
        StateFlow<A11yObservation> accessibility = getAccessibility();
        A11yObservation initial = accessibility.getValue();
        boolean seen = this.settings.getAccessibilitySeen();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09362(initial, seen, accessibility, this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass3(accessibility, this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass4(accessibility, flow, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$start$1", f = "BuiltinShellRecovery.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    static final class C09351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<Boolean> $active;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09351(Flow<Boolean> flow, Continuation<? super C09351> continuation) {
            super(2, continuation);
            this.$active = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellRecovery.this.new C09351(this.$active, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuiltinShellRecovery.this.getPermissions().applyWhenRunning(BuiltinShellRecovery.this.control.getStatus(), this.$active, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$start$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$start$2", f = "BuiltinShellRecovery.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    static final class C09362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ A11yObservation $initial;
        final /* synthetic */ boolean $seen;
        final /* synthetic */ StateFlow<A11yObservation> $service;
        int label;
        final /* synthetic */ BuiltinShellRecovery this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09362(A11yObservation a11yObservation, boolean z, StateFlow<A11yObservation> stateFlow, BuiltinShellRecovery builtinShellRecovery, Continuation<? super C09362> continuation) {
            super(2, continuation);
            this.$initial = a11yObservation;
            this.$seen = z;
            this.$service = stateFlow;
            this.this$0 = builtinShellRecovery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C09362(this.$initial, this.$seen, this.$service, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, new BuiltinShellRecovery$start$2$connected$1(this.$service, null), this);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithTimeoutOrNull;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean connected = $result != null;
            A11yStartCheck a11yStartCheck = A11yStartCheck.INSTANCE;
            A11yObservation a11yObservation = this.$initial;
            boolean z = connected;
            boolean connected2 = this.$seen;
            A11yLoss it = a11yStartCheck.loss(a11yObservation, z, connected2);
            if (it != null) {
                this.this$0.settings.recordA11yLoss(new A11yLossRecord(it, System.currentTimeMillis()));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$start$3", f = "BuiltinShellRecovery.kt", i = {}, l = {139}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StateFlow<A11yObservation> $service;
        int label;
        final /* synthetic */ BuiltinShellRecovery this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(StateFlow<A11yObservation> stateFlow, BuiltinShellRecovery builtinShellRecovery, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$service = stateFlow;
            this.this$0 = builtinShellRecovery;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$service, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<A11yObservation> stateFlow = this.$service;
                    final BuiltinShellRecovery builtinShellRecovery = this.this$0;
                    this.label = 1;
                    if (stateFlow.collect(new FlowCollector() { // from class: com.mibot.cap.phone.setup.BuiltinShellRecovery.start.3.1
                        public final Object emit(A11yObservation it, Continuation<? super Unit> continuation) {
                            if (it.getConnected()) {
                                builtinShellRecovery.settings.setAccessibilitySeen(true);
                            }
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((A11yObservation) value, (Continuation<? super Unit>) $completion);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$start$4", f = "BuiltinShellRecovery.kt", i = {}, l = {140}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<Boolean> $active;
        final /* synthetic */ StateFlow<A11yObservation> $service;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(StateFlow<A11yObservation> stateFlow, Flow<Boolean> flow, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$service = stateFlow;
            this.$active = flow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BuiltinShellRecovery.this.new AnonymousClass4(this.$service, this.$active, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuiltinShellRecovery.this.getAccessibilityRepair().watch(this.$service, BuiltinShellRecovery.this.control.getStatus(), BuiltinShellRecovery.this.getUserUnlocked(), this.$active, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StateFlow<Boolean> getUserUnlocked() {
        return (StateFlow) this.userUnlocked.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean userUnlocked_delegate$lambda$7$read(BuiltinShellRecovery this$0) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            UserManager userManager = (UserManager) this$0.app.getSystemService(UserManager.class);
            objM13175constructorimpl = Result.m13175constructorimpl(userManager != null ? Boolean.valueOf(userManager.isUserUnlocked()) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return !Intrinsics.areEqual(Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl, (Object) false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StateFlow userUnlocked_delegate$lambda$7(BuiltinShellRecovery this$0) {
        return FlowKt.stateIn(FlowKt.callbackFlow(new BuiltinShellRecovery$userUnlocked$2$1(this$0, null)), this$0.scope, SharingStarted.INSTANCE.getEagerly(), Boolean.valueOf(userUnlocked_delegate$lambda$7$read(this$0)));
    }

    public final StateFlow<A11yObservation> getAccessibility() {
        return (StateFlow) this.accessibility.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StateFlow<A11yObservation> serviceObservations() {
        ContentResolver cr = this.app.getContentResolver();
        PermissionCommands permissionCommands = PermissionCommands.INSTANCE;
        String packageName = this.app.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String me = permissionCommands.accessibilityService(packageName);
        Flow listChanges = FlowKt.callbackFlow(new BuiltinShellRecovery$serviceObservations$listChanges$1(cr, null));
        return FlowKt.stateIn(FlowKt.combine(listChanges, ScreenAccessibility.INSTANCE.getInstance(), new C09341(cr, me, null)), this.scope, SharingStarted.INSTANCE.getEagerly(), new A11yObservation(serviceObservations$enabled(cr, me), ScreenAccessibility.INSTANCE.getInstance().getValue() != null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean serviceObservations$enabled(ContentResolver cr, String me) {
        return AccessibilityList.INSTANCE.contains(Settings.Secure.getString(cr, "enabled_accessibility_services"), me);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellRecovery$serviceObservations$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/shell/A11yObservation;", "<unused var>", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/cap/phone/a11y/ScreenAccessibility;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellRecovery$serviceObservations$1", f = "BuiltinShellRecovery.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09341 extends SuspendLambda implements Function3<Unit, ScreenAccessibility, Continuation<? super A11yObservation>, Object> {
        final /* synthetic */ ContentResolver $cr;
        final /* synthetic */ String $me;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C09341(ContentResolver contentResolver, String str, Continuation<? super C09341> continuation) {
            super(3, continuation);
            this.$cr = contentResolver;
            this.$me = str;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Unit unit, ScreenAccessibility screenAccessibility, Continuation<? super A11yObservation> continuation) {
            C09341 c09341 = new C09341(this.$cr, this.$me, continuation);
            c09341.L$0 = screenAccessibility;
            return c09341.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ScreenAccessibility service = (ScreenAccessibility) this.L$0;
                    return new A11yObservation(BuiltinShellRecovery.serviceObservations$enabled(this.$cr, this.$me), service != null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:20:0x0071, B:22:0x0085, B:24:0x008c), top: B:33:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object unpair(Continuation<? super Unit> continuation) {
        C09371 c09371;
        BuiltinShellRecovery builtinShellRecovery;
        boolean a11yApplied;
        Object objRevokeAll;
        PermissionResult result;
        BuiltinShellControl builtinShellControl;
        ScreenAccessibility value;
        Unit unit;
        if (continuation instanceof C09371) {
            c09371 = (C09371) continuation;
            if ((c09371.label & Integer.MIN_VALUE) != 0) {
                c09371.label -= Integer.MIN_VALUE;
            } else {
                c09371 = new C09371(continuation);
            }
        } else {
            c09371 = new C09371(continuation);
        }
        Object $result = c09371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c09371.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                builtinShellRecovery = this;
                a11yApplied = builtinShellRecovery.settings.getConsent().getValue().isApplied(RecoveryCapability.Accessibility);
                RecoveryPermissions permissions = builtinShellRecovery.getPermissions();
                c09371.L$0 = builtinShellRecovery;
                c09371.Z$0 = a11yApplied;
                c09371.label = 1;
                objRevokeAll = permissions.revokeAll(c09371);
                if (objRevokeAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                result = (PermissionResult) objRevokeAll;
                if (!Intrinsics.areEqual(result, PermissionResult.Done.INSTANCE) && a11yApplied) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        value = ScreenAccessibility.INSTANCE.getInstance().getValue();
                        if (value != null) {
                            value.disableSelf();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m13175constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    break;
                }
                builtinShellControl = builtinShellRecovery.control;
                c09371.L$0 = null;
                c09371.label = 2;
                if (builtinShellControl.unpair(c09371) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                a11yApplied = c09371.Z$0;
                builtinShellRecovery = (BuiltinShellRecovery) c09371.L$0;
                ResultKt.throwOnFailure($result);
                objRevokeAll = $result;
                result = (PermissionResult) objRevokeAll;
                if (!Intrinsics.areEqual(result, PermissionResult.Done.INSTANCE)) {
                    Result.Companion companion3 = Result.INSTANCE;
                    value = ScreenAccessibility.INSTANCE.getInstance().getValue();
                    if (value != null) {
                        value.disableSelf();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m13175constructorimpl(unit);
                    break;
                }
                builtinShellControl = builtinShellRecovery.control;
                c09371.L$0 = null;
                c09371.label = 2;
                if (builtinShellControl.unpair(c09371) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object restoreAfterBoot(Continuation<? super RestoreOutcome> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
        BuiltinShellRecovery builtinShellRecovery;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = false;
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!this.control.getPaired() || this.control.getRootStart()) {
                    return null;
                }
                boolean holds = this.app.checkSelfPermission(PermissionCommands.WRITE_SECURE_SETTINGS) == 0;
                BootRestore bootRestore = BootRestore.INSTANCE;
                int i = Build.VERSION.SDK_INT;
                RecoveryConsent value = this.settings.getConsent().getValue();
                boolean holds2 = holds;
                switch (WhenMappings.$EnumSwitchMapping$0[bootRestore.gate(i, value, holds2).ordinal()]) {
                    case 1:
                        return null;
                    case 2:
                        RestoreOutcome p0 = RestoreOutcome.PermissionMissing;
                        this.settings.recordRestore(p0);
                        return p0;
                    case 3:
                        ContentResolver cr = this.app.getContentResolver();
                        DeveloperSettings developerSettings = DeveloperSettings.INSTANCE;
                        Intrinsics.checkNotNull(cr);
                        boolean written = developerSettings.turnOnWirelessDebugging(cr) && DeveloperSettings.INSTANCE.wirelessDebugging(cr);
                        if (!written) {
                            RestoreOutcome p1 = RestoreOutcome.SettingUnavailable;
                            this.settings.recordRestore(p1);
                            return p1;
                        }
                        BuiltinShellRecovery$restoreAfterBoot$outcome$1 builtinShellRecovery$restoreAfterBoot$outcome$1 = new BuiltinShellRecovery$restoreAfterBoot$outcome$1(this, cr, null);
                        anonymousClass1.L$0 = this;
                        anonymousClass1.label = 1;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(BOOT_BUDGET_MS, builtinShellRecovery$restoreAfterBoot$outcome$1, anonymousClass1);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        builtinShellRecovery = this;
                        break;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                break;
            case 1:
                builtinShellRecovery = (BuiltinShellRecovery) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        RecoveryOutcome outcome = (RecoveryOutcome) objWithTimeoutOrNull;
        if (outcome != null && outcome.getRecovered()) {
            z = true;
        }
        RestoreOutcome result = z ? RestoreOutcome.Restored : RestoreOutcome.NotRecovered;
        builtinShellRecovery.settings.recordRestore(result);
        return result;
    }

    /* JADX INFO: compiled from: BuiltinShellRecovery.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/phone/setup/BuiltinShellRecovery$Companion;", "", "<init>", "()V", "BOOT_BUDGET_MS", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
