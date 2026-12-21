package com.openminis.app.mibot.vault;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectUi.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/vault/LoginTargets;", "", "<init>", "()V", "installedPackage", "", "ctx", "Landroid/content/Context;", "s", "Lcom/openminis/app/mibot/vault/VaultService;", "openStore", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LoginTargets {
    public static final int $stable = 0;
    public static final LoginTargets INSTANCE = new LoginTargets();

    private LoginTargets() {
    }

    public final String installedPackage(Context ctx, VaultService s) {
        Object element$iv;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        Iterable $this$firstOrNull$iv = s.getPackages();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            String pkg = (String) element$iv;
            LoginTargets loginTargets = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                ctx.getPackageManager().getPackageInfo(pkg, 0);
                objM13175constructorimpl = Result.m13175constructorimpl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            if (((Boolean) objM13175constructorimpl).booleanValue()) {
                return (String) element$iv;
            }
        }
        element$iv = null;
        return (String) element$iv;
    }

    public final void openStore(Context ctx, VaultService s) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(s, "s");
        String pkg = (String) CollectionsKt.firstOrNull((List) s.getPackages());
        if (pkg == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LoginTargets loginTargets = this;
            ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + pkg)).addFlags(268435456));
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            ConnectUiKt.openInBrowser(ctx, "https://play.google.com/store/apps/details?id=" + pkg);
        }
    }
}
