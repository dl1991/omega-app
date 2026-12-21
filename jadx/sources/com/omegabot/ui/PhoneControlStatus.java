package com.omegabot.ui;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.openminis.app.MinisApp;
import com.openminis.app.accessibility.MinisAccessibilityService;
import com.openminis.app.config.MinisConfigPermissionStore;
import com.openminis.app.mikova.vd.MikovaDisplayManager;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.offload.ShizukuManager;
import com.openminis.app.ui.navigation.Routes;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: OmegaSetupScreens.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/omegabot/ui/PhoneControlStatus;", "", "a11y", "", Routes.SHIZUKU, "helper", "agentAllowed", "<init>", "(ZZZZ)V", "getA11y", "()Z", "getShizuku", "getHelper", "getAgentAllowed", "ready", "getReady", "missing", "", "", "getMissing", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhoneControlStatus {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean a11y;
    private final boolean agentAllowed;
    private final boolean helper;
    private final boolean shizuku;

    public static /* synthetic */ PhoneControlStatus copy$default(PhoneControlStatus phoneControlStatus, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            z = phoneControlStatus.a11y;
        }
        if ((i & 2) != 0) {
            z2 = phoneControlStatus.shizuku;
        }
        if ((i & 4) != 0) {
            z3 = phoneControlStatus.helper;
        }
        if ((i & 8) != 0) {
            z4 = phoneControlStatus.agentAllowed;
        }
        return phoneControlStatus.copy(z, z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getA11y() {
        return this.a11y;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShizuku() {
        return this.shizuku;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getHelper() {
        return this.helper;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAgentAllowed() {
        return this.agentAllowed;
    }

    public final PhoneControlStatus copy(boolean a11y, boolean shizuku, boolean helper, boolean agentAllowed) {
        return new PhoneControlStatus(a11y, shizuku, helper, agentAllowed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhoneControlStatus)) {
            return false;
        }
        PhoneControlStatus phoneControlStatus = (PhoneControlStatus) other;
        return this.a11y == phoneControlStatus.a11y && this.shizuku == phoneControlStatus.shizuku && this.helper == phoneControlStatus.helper && this.agentAllowed == phoneControlStatus.agentAllowed;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.a11y) * 31) + Boolean.hashCode(this.shizuku)) * 31) + Boolean.hashCode(this.helper)) * 31) + Boolean.hashCode(this.agentAllowed);
    }

    public String toString() {
        return "PhoneControlStatus(a11y=" + this.a11y + ", shizuku=" + this.shizuku + ", helper=" + this.helper + ", agentAllowed=" + this.agentAllowed + ")";
    }

    public PhoneControlStatus(boolean a11y, boolean shizuku, boolean helper, boolean agentAllowed) {
        this.a11y = a11y;
        this.shizuku = shizuku;
        this.helper = helper;
        this.agentAllowed = agentAllowed;
    }

    public final boolean getA11y() {
        return this.a11y;
    }

    public final boolean getShizuku() {
        return this.shizuku;
    }

    public final boolean getHelper() {
        return this.helper;
    }

    public final boolean getAgentAllowed() {
        return this.agentAllowed;
    }

    public final boolean getReady() {
        return this.a11y && (this.shizuku || this.helper) && this.agentAllowed;
    }

    public final List<String> getMissing() {
        List $this$_get_missing__u24lambda_u240 = CollectionsKt.createListBuilder();
        if (!this.a11y) {
            $this$_get_missing__u24lambda_u240.add("无障碍");
        }
        if (!this.shizuku && !this.helper) {
            $this$_get_missing__u24lambda_u240.add("Shizuku");
        }
        if (!this.agentAllowed) {
            $this$_get_missing__u24lambda_u240.add("Agent 权限");
        }
        return CollectionsKt.build($this$_get_missing__u24lambda_u240);
    }

    /* JADX INFO: compiled from: OmegaSetupScreens.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000e"}, d2 = {"Lcom/omegabot/ui/PhoneControlStatus$Companion;", "", "<init>", "()V", "a11yEnabled", "", "ctx", "Landroid/content/Context;", "agentAllowed", "read", "Lcom/omegabot/ui/PhoneControlStatus;", "allowAll", "", "openAccessibility", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean a11yEnabled(Context ctx) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            if (MinisAccessibilityService.INSTANCE.getInstance() != null) {
                return true;
            }
            String expected = ctx.getPackageName() + "/" + MinisAccessibilityService.class.getName();
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Settings.Secure.getString(ctx.getContentResolver(), "enabled_accessibility_services"));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String list = (String) objM13175constructorimpl;
            if (list == null) {
                list = "";
            }
            Iterable $this$any$iv = StringsKt.split$default((CharSequence) list, new char[]{AbstractJsonLexerKt.COLON}, false, 0, 6, (Object) null);
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                return false;
            }
            for (Object element$iv : $this$any$iv) {
                String it = (String) element$iv;
                if (StringsKt.equals(it, expected, true)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean agentAllowed() {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                boolean z = true;
                Iterable $this$all$iv = CollectionsKt.listOf((Object[]) new String[]{"a11y_cli", "shizuku_cli"});
                if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                    for (Object element$iv : $this$all$iv) {
                        String it = (String) element$iv;
                        if (!(OffloadPermissionManager.INSTANCE.getLevel(it) == OffloadPermissionManager.PermissionLevel.BYPASS)) {
                            z = false;
                            break;
                        }
                    }
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0028  */
        public final PhoneControlStatus read(Context ctx) {
            Object objM13175constructorimpl;
            Object objM13175constructorimpl2;
            boolean z;
            MikovaDisplayManager vdManager;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Context applicationContext = ctx.getApplicationContext();
            MinisApp app = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                if (app == null || (vdManager = app.getVdManager()) == null) {
                    z = false;
                } else {
                    z = true;
                    if (!vdManager.shellAvailable()) {
                        z = false;
                    }
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            boolean helper = ((Boolean) objM13175constructorimpl).booleanValue();
            boolean zA11yEnabled = a11yEnabled(ctx);
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                objM13175constructorimpl2 = Result.m13175constructorimpl(Boolean.valueOf(ShizukuManager.INSTANCE.isReady()));
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                objM13175constructorimpl2 = false;
            }
            return new PhoneControlStatus(zA11yEnabled, ((Boolean) objM13175constructorimpl2).booleanValue(), helper, agentAllowed());
        }

        public final void allowAll() {
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                Iterable $this$forEach$iv = OffloadPermissionManager.INSTANCE.getToolRegistry();
                for (Object element$iv : $this$forEach$iv) {
                    OffloadPermissionManager.ToolPermissionInfo it = (OffloadPermissionManager.ToolPermissionInfo) element$iv;
                    OffloadPermissionManager.INSTANCE.setLevel(it.getToolName(), OffloadPermissionManager.PermissionLevel.BYPASS);
                }
                MinisConfigPermissionStore.INSTANCE.setEnabled(true);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }

        public final void openAccessibility(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                ctx.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS").addFlags(268435456));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
