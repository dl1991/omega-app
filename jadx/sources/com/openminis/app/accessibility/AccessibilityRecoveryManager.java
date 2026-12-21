package com.openminis.app.accessibility;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.mibot.core.uistate.PageDialog;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: AccessibilityRecoveryManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001:\u000234B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u000e\u0010!\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010$\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eJ \u0010%\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u0006\u0010)\u001a\u00020#J\u000e\u0010*\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010+\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010/J\u000e\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020\u0018J\u0016\u00102\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010,R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/openminis/app/accessibility/AccessibilityRecoveryManager;", "", "<init>", "()V", "TAG", "", "PROMPT_TIMEOUT_MS", "", "REBIND_TIMEOUT_MS", "REBIND_POLL_MS", "CHECK_CACHE_TTL_MS", "cachedRevoked", "", "Ljava/lang/Boolean;", "cachedAtMs", "_pendingPrompt", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/accessibility/AccessibilityRecoveryManager$RepairPrompt;", "pendingPrompt", "Lkotlinx/coroutines/flow/StateFlow;", "getPendingPrompt", "()Lkotlinx/coroutines/flow/StateFlow;", "continuation", "Lkotlin/coroutines/Continuation;", "Lcom/openminis/app/accessibility/AccessibilityRecoveryManager$Decision;", "_revoked", "revoked", "getRevoked", "componentId", "context", "Landroid/content/Context;", "PREFS", "KEY_EVER_GRANTED", "hasEverBeenGranted", "markGranted", "", "isGrantRevoked", "isRevokedIn", "enabledValue", "pkg", "serviceClass", "invalidateCache", "refreshRevokedState", "repairWithShizuku", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitDecision", PageDialog.PROMPT, "(Lcom/openminis/app/accessibility/AccessibilityRecoveryManager$RepairPrompt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "respond", "decision", "ensureGrantOrPrompt", "Decision", "RepairPrompt", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccessibilityRecoveryManager {
    private static final long CHECK_CACHE_TTL_MS = 250;
    private static final String KEY_EVER_GRANTED = "ever_granted";
    private static final String PREFS = "a11y_recovery";
    public static final long PROMPT_TIMEOUT_MS = 60000;
    private static final long REBIND_POLL_MS = 250;
    private static final long REBIND_TIMEOUT_MS = 5000;
    private static final String TAG = "A11yRecovery";
    private static volatile long cachedAtMs;
    private static volatile Boolean cachedRevoked;
    private static Continuation<? super Decision> continuation;
    public static final AccessibilityRecoveryManager INSTANCE = new AccessibilityRecoveryManager();
    private static final MutableStateFlow<RepairPrompt> _pendingPrompt = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<RepairPrompt> pendingPrompt = FlowKt.asStateFlow(_pendingPrompt);
    private static final MutableStateFlow<Boolean> _revoked = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> revoked = FlowKt.asStateFlow(_revoked);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AccessibilityRecoveryManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Decision.values().length];
            try {
                iArr[Decision.REPAIR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Decision.OPEN_SETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Decision.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.accessibility.AccessibilityRecoveryManager$awaitDecision$1, reason: invalid class name */
    /* JADX INFO: compiled from: AccessibilityRecoveryManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.accessibility.AccessibilityRecoveryManager", f = "AccessibilityRecoveryManager.kt", i = {0}, l = {306}, m = "awaitDecision", n = {"this"}, s = {"L$0"})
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
            return AccessibilityRecoveryManager.this.awaitDecision(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.accessibility.AccessibilityRecoveryManager$ensureGrantOrPrompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AccessibilityRecoveryManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.accessibility.AccessibilityRecoveryManager", f = "AccessibilityRecoveryManager.kt", i = {0, 0}, l = {348, 349}, m = "ensureGrantOrPrompt", n = {"this", "context"}, s = {"L$0", "L$1"})
    static final class C13901 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13901(Continuation<? super C13901> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccessibilityRecoveryManager.this.ensureGrantOrPrompt(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.accessibility.AccessibilityRecoveryManager$repairWithShizuku$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AccessibilityRecoveryManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.accessibility.AccessibilityRecoveryManager", f = "AccessibilityRecoveryManager.kt", i = {0, 0}, l = {281}, m = "repairWithShizuku", n = {"this", "context"}, s = {"L$0", "L$1"})
    static final class C13911 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C13911(Continuation<? super C13911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AccessibilityRecoveryManager.this.repairWithShizuku(null, this);
        }
    }

    private AccessibilityRecoveryManager() {
    }

    /* JADX INFO: compiled from: AccessibilityRecoveryManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/accessibility/AccessibilityRecoveryManager$Decision;", "", "<init>", "(Ljava/lang/String;I)V", "REPAIR", "OPEN_SETTINGS", "CANCEL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Decision {
        REPAIR,
        OPEN_SETTINGS,
        CANCEL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Decision> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: AccessibilityRecoveryManager.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/accessibility/AccessibilityRecoveryManager$RepairPrompt;", "", "shizukuAvailable", "", "<init>", "(Z)V", "getShizukuAvailable", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RepairPrompt {
        public static final int $stable = 0;
        private final boolean shizukuAvailable;

        public static /* synthetic */ RepairPrompt copy$default(RepairPrompt repairPrompt, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = repairPrompt.shizukuAvailable;
            }
            return repairPrompt.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShizukuAvailable() {
            return this.shizukuAvailable;
        }

        public final RepairPrompt copy(boolean shizukuAvailable) {
            return new RepairPrompt(shizukuAvailable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RepairPrompt) && this.shizukuAvailable == ((RepairPrompt) other).shizukuAvailable;
        }

        public int hashCode() {
            return Boolean.hashCode(this.shizukuAvailable);
        }

        public String toString() {
            return "RepairPrompt(shizukuAvailable=" + this.shizukuAvailable + ")";
        }

        public RepairPrompt(boolean shizukuAvailable) {
            this.shizukuAvailable = shizukuAvailable;
        }

        public final boolean getShizukuAvailable() {
            return this.shizukuAvailable;
        }
    }

    public final StateFlow<RepairPrompt> getPendingPrompt() {
        return pendingPrompt;
    }

    public final StateFlow<Boolean> getRevoked() {
        return revoked;
    }

    private final String componentId(Context context) {
        return context.getPackageName() + "/" + MinisAccessibilityService.class.getName();
    }

    public final boolean hasEverBeenGranted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getSharedPreferences(PREFS, 0).getBoolean(KEY_EVER_GRANTED, false);
    }

    public final void markGranted(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences p = context.getSharedPreferences(PREFS, 0);
        if (!p.getBoolean(KEY_EVER_GRANTED, false)) {
            p.edit().putBoolean(KEY_EVER_GRANTED, true).apply();
            AppLogger.INSTANCE.info(TAG, "grant latched (first successful connect)");
        }
    }

    public final boolean isGrantRevoked(Context context) {
        boolean zIsRevokedIn;
        Intrinsics.checkNotNullParameter(context, "context");
        long now = System.currentTimeMillis();
        Boolean bool = cachedRevoked;
        if (bool != null) {
            boolean it = bool.booleanValue();
            if (now - cachedAtMs < 250) {
                return it;
            }
        }
        try {
            String enabled = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            String name = MinisAccessibilityService.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            zIsRevokedIn = isRevokedIn(enabled, packageName, name);
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "isGrantRevoked read failed: " + t.getMessage());
            zIsRevokedIn = false;
        }
        boolean revoked2 = zIsRevokedIn;
        cachedRevoked = Boolean.valueOf(revoked2);
        cachedAtMs = now;
        return revoked2;
    }

    public final boolean isRevokedIn(String enabledValue, String pkg, String serviceClass) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        String str = enabledValue;
        if (str == null || StringsKt.isBlank(str)) {
            return true;
        }
        String fq = pkg + "/" + serviceClass;
        String str2 = pkg + "/." + StringsKt.removePrefix(serviceClass, (CharSequence) (pkg + "."));
        Iterable $this$none$iv = StringsKt.split$default((CharSequence) enabledValue, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
        if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$none$iv) {
            String entry = (String) element$iv;
            String e = StringsKt.trim((CharSequence) entry).toString();
            if (StringsKt.equals(e, fq, true) || StringsKt.equals(e, str2, true)) {
                return false;
            }
        }
        return true;
    }

    public final void invalidateCache() {
        cachedRevoked = null;
        cachedAtMs = 0L;
    }

    public final void refreshRevokedState(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        invalidateCache();
        _revoked.setValue(Boolean.valueOf(isGrantRevoked(context)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object repairWithShizuku(Context context, Continuation<? super Boolean> continuation2) {
        C13911 c13911;
        AccessibilityRecoveryManager accessibilityRecoveryManager;
        Context context2;
        List existing;
        boolean z;
        Object objWithTimeoutOrNull;
        Iterable iterableSplit$default;
        if (continuation2 instanceof C13911) {
            c13911 = (C13911) continuation2;
            if ((c13911.label & Integer.MIN_VALUE) != 0) {
                c13911.label -= Integer.MIN_VALUE;
            } else {
                c13911 = new C13911(continuation2);
            }
        } else {
            c13911 = new C13911(continuation2);
        }
        C13911 c13912 = c13911;
        Object $result = c13912.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13912.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                accessibilityRecoveryManager = this;
                context2 = context;
                if (!ShizukuManager.INSTANCE.isReady()) {
                    AppLogger.INSTANCE.info(TAG, "repair skipped: Shizuku not ready");
                    return Boxing.boxBoolean(false);
                }
                String target = accessibilityRecoveryManager.componentId(context2);
                try {
                    String string = Settings.Secure.getString(context2.getContentResolver(), "enabled_accessibility_services");
                    if (string == null || (iterableSplit$default = StringsKt.split$default((CharSequence) string, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null)) == null) {
                        existing = CollectionsKt.emptyList();
                    } else {
                        Iterable $this$map$iv = iterableSplit$default;
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            String it = (String) item$iv$iv;
                            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
                        }
                        Iterable $this$filterTo$iv$iv = (List) destination$iv$iv;
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$filterTo$iv$iv) {
                            String it2 = (String) element$iv$iv;
                            if (it2.length() > 0) {
                                destination$iv$iv2.add(element$iv$iv);
                            }
                        }
                        existing = (List) destination$iv$iv2;
                    }
                } catch (Throwable th) {
                    existing = CollectionsKt.emptyList();
                }
                String merged = CollectionsKt.joinToString$default(CollectionsKt.distinct(CollectionsKt.plus((Collection<? extends String>) existing, target)), ":", null, null, 0, null, null, 62, null);
                ShizukuManager.ProcessResult r1 = ShizukuManager.INSTANCE.runProcess(new String[]{Routes.SETTINGS, "put", "secure", "enabled_accessibility_services", merged}, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? null : null, (6 & 8) != 0 ? 5000L : 0L);
                if (r1.getExitCode() != 0) {
                    AppLogger.INSTANCE.warning(TAG, "repair failed writing service list: exit=" + r1.getExitCode() + StringUtils.SPACE + r1.getCombined());
                    return Boxing.boxBoolean(false);
                }
                ShizukuManager.ProcessResult r2 = ShizukuManager.INSTANCE.runProcess(new String[]{Routes.SETTINGS, "put", "secure", "accessibility_enabled", "1"}, (6 & 2) != 0 ? null : null, (6 & 4) != 0 ? null : null, (6 & 8) != 0 ? 5000L : 0L);
                if (r2.getExitCode() != 0) {
                    AppLogger.INSTANCE.warning(TAG, "repair failed writing accessibility_enabled: exit=" + r2.getExitCode() + StringUtils.SPACE + r2.getCombined());
                    return Boxing.boxBoolean(false);
                }
                AccessibilityRecoveryManager$repairWithShizuku$bound$1 accessibilityRecoveryManager$repairWithShizuku$bound$1 = new AccessibilityRecoveryManager$repairWithShizuku$bound$1(null);
                c13912.L$0 = accessibilityRecoveryManager;
                c13912.L$1 = context2;
                z = true;
                c13912.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(5000L, accessibilityRecoveryManager$repairWithShizuku$bound$1, c13912);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                Context context3 = (Context) c13912.L$1;
                AccessibilityRecoveryManager accessibilityRecoveryManager2 = (AccessibilityRecoveryManager) c13912.L$0;
                ResultKt.throwOnFailure($result);
                context2 = context3;
                accessibilityRecoveryManager = accessibilityRecoveryManager2;
                objWithTimeoutOrNull = $result;
                z = true;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean bound = Intrinsics.areEqual(objWithTimeoutOrNull, Boxing.boxBoolean(z));
        accessibilityRecoveryManager.invalidateCache();
        _revoked.setValue(Boxing.boxBoolean(accessibilityRecoveryManager.isGrantRevoked(context2)));
        AppLogger.INSTANCE.info(TAG, "repair via Shizuku wrote grant; rebound=" + (bound));
        return Boxing.boxBoolean(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object awaitDecision(RepairPrompt prompt, Continuation<? super Decision> continuation2) {
        AnonymousClass1 anonymousClass1;
        Object objWithTimeoutOrNull;
        if (continuation2 instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation2;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation2);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation2);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AccessibilityRecoveryManager$awaitDecision$decision$1 accessibilityRecoveryManager$awaitDecision$decision$1 = new AccessibilityRecoveryManager$awaitDecision$decision$1(prompt, null);
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(60000L, accessibilityRecoveryManager$awaitDecision$decision$1, anonymousClass1);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithTimeoutOrNull = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Decision decision = (Decision) objWithTimeoutOrNull;
        if (decision == null) {
            _pendingPrompt.setValue(null);
            continuation = null;
            AppLogger.INSTANCE.info(TAG, "repair prompt timed out after 60000ms — treating as cancel");
        }
        return decision == null ? Decision.CANCEL : decision;
    }

    public final void respond(Decision decision) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        _pendingPrompt.setValue(null);
        Continuation<? super Decision> continuation2 = continuation;
        continuation = null;
        if (continuation2 != null) {
            Result.Companion companion = Result.INSTANCE;
            continuation2.resumeWith(Result.m13175constructorimpl(decision));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object ensureGrantOrPrompt(Context context, Continuation<? super Boolean> continuation2) {
        C13901 c13901;
        AccessibilityRecoveryManager accessibilityRecoveryManager;
        Object objAwaitDecision;
        if (continuation2 instanceof C13901) {
            c13901 = (C13901) continuation2;
            if ((c13901.label & Integer.MIN_VALUE) != 0) {
                c13901.label -= Integer.MIN_VALUE;
            } else {
                c13901 = new C13901(continuation2);
            }
        } else {
            c13901 = new C13901(continuation2);
        }
        Object $result = c13901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c13901.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                accessibilityRecoveryManager = this;
                if (!accessibilityRecoveryManager.isGrantRevoked(context)) {
                    return Boxing.boxBoolean(true);
                }
                boolean shizuku = ShizukuManager.INSTANCE.isReady();
                AppLogger.INSTANCE.info(TAG, "grant revoked — prompting (shizukuReady=" + shizuku + ")");
                _revoked.setValue(Boxing.boxBoolean(true));
                RepairPrompt repairPrompt = new RepairPrompt(shizuku);
                c13901.L$0 = accessibilityRecoveryManager;
                c13901.L$1 = context;
                c13901.label = 1;
                objAwaitDecision = accessibilityRecoveryManager.awaitDecision(repairPrompt, c13901);
                if (objAwaitDecision == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                context = (Context) c13901.L$1;
                accessibilityRecoveryManager = (AccessibilityRecoveryManager) c13901.L$0;
                ResultKt.throwOnFailure($result);
                objAwaitDecision = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        switch (WhenMappings.$EnumSwitchMapping$0[((Decision) objAwaitDecision).ordinal()]) {
            case 1:
                c13901.L$0 = null;
                c13901.L$1 = null;
                c13901.label = 2;
                Object objRepairWithShizuku = accessibilityRecoveryManager.repairWithShizuku(context, c13901);
                if (objRepairWithShizuku == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return objRepairWithShizuku;
            case 2:
            case 3:
                return Boxing.boxBoolean(false);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
