package com.mibot.cap.phone.a11y;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemPickers.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/mibot/cap/phone/a11y/SystemPickers;", "", "<init>", "()V", "SYSTEM_PACKAGE", "", "ACTION_REQUEST_PERMISSIONS", "intents", "", "Landroid/content/Intent;", "settingsPackage", "pm", "Landroid/content/pm/PackageManager;", "resolve", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemPickers {
    public static final int $stable = 0;
    private static final String ACTION_REQUEST_PERMISSIONS = "android.content.pm.action.REQUEST_PERMISSIONS";
    public static final SystemPickers INSTANCE = new SystemPickers();
    public static final String SYSTEM_PACKAGE = "android";

    private SystemPickers() {
    }

    public final List<Intent> intents() {
        List $this$intents_u24lambda_u240 = CollectionsKt.createListBuilder();
        $this$intents_u24lambda_u240.add(new Intent(ACTION_REQUEST_PERMISSIONS));
        Intent intentCreateChooser = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain"), null);
        Intrinsics.checkNotNullExpressionValue(intentCreateChooser, "createChooser(...)");
        $this$intents_u24lambda_u240.add(intentCreateChooser);
        Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").setType("*/*");
        Intrinsics.checkNotNullExpressionValue(type, "setType(...)");
        $this$intents_u24lambda_u240.add(type);
        if (Build.VERSION.SDK_INT >= 33) {
            $this$intents_u24lambda_u240.add(new Intent("android.provider.action.PICK_IMAGES"));
        }
        return CollectionsKt.build($this$intents_u24lambda_u240);
    }

    public final String settingsPackage(PackageManager pm) {
        Object objM13175constructorimpl;
        ActivityInfo activityInfo;
        Intrinsics.checkNotNullParameter(pm, "pm");
        try {
            Result.Companion companion = Result.INSTANCE;
            SystemPickers systemPickers = this;
            ResolveInfo resolveInfoResolveActivity = pm.resolveActivity(new Intent("android.settings.SETTINGS"), 0);
            objM13175constructorimpl = Result.m13175constructorimpl((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final Set<String> resolve(PackageManager pm) {
        Object objM13175constructorimpl;
        ActivityInfo activityInfo;
        Intrinsics.checkNotNullParameter(pm, "pm");
        Iterable $this$mapNotNull$iv = intents();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Intent it = (Intent) element$iv$iv$iv;
            SystemPickers systemPickers = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                ResolveInfo resolveInfoResolveActivity = pm.resolveActivity(it, 0);
                objM13175constructorimpl = Result.m13175constructorimpl((resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            String str = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
            if (str != null) {
                destination$iv$iv.add(str);
            }
        }
        return SetsKt.plus((Set<? extends String>) CollectionsKt.toSet((List) destination$iv$iv), SYSTEM_PACKAGE);
    }
}
