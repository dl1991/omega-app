package com.openminis.app.ui.glass;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: ForkBugReport.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/ui/glass/ForkBugReport;", "", "<init>", "()V", "REPO", "", "deviceSummary", AbstractCircuitBreaker.PROPERTY_NAME, "", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ForkBugReport {
    public static final int $stable = 0;
    public static final ForkBugReport INSTANCE = new ForkBugReport();
    public static final String REPO = "dl1991/OpenMinis";

    private ForkBugReport() {
    }

    public final String deviceSummary() {
        StringBuilder $this$deviceSummary_u24lambda_u240 = new StringBuilder();
        $this$deviceSummary_u24lambda_u240.append("| Field | Value |").append('\n');
        $this$deviceSummary_u24lambda_u240.append("|---|---|").append('\n');
        $this$deviceSummary_u24lambda_u240.append("| App | 1.0.8 (11, debug) |").append('\n');
        $this$deviceSummary_u24lambda_u240.append("| Android | " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + ") |").append('\n');
        $this$deviceSummary_u24lambda_u240.append("| Device | " + Build.MANUFACTURER + StringUtils.SPACE + Build.MODEL + " |").append('\n');
        $this$deviceSummary_u24lambda_u240.append("| ROM | " + Build.DISPLAY + " |").append('\n');
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        $this$deviceSummary_u24lambda_u240.append("| ABI | " + ArraysKt.joinToString$default(SUPPORTED_ABIS, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) + " |");
        return $this$deviceSummary_u24lambda_u240.toString();
    }

    public final void open(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String title = context.getString(R.string.glass_bug_subject);
        Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
        String body = context.getString(R.string.glass_bug_body_hint) + "\n\n\n\n" + deviceSummary();
        String url = "https://github.com/dl1991/OpenMinis/issues/new?labels=bug&title=" + Uri.encode("[Bug] ") + "&body=" + Uri.encode(body);
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456));
        } catch (ActivityNotFoundException e) {
            Intent send = new Intent("android.intent.action.SEND");
            send.setType("text/plain");
            send.putExtra("android.intent.extra.SUBJECT", title);
            send.putExtra("android.intent.extra.TEXT", body);
            context.startActivity(Intent.createChooser(send, context.getString(R.string.glass_bug_chooser)).addFlags(268435456));
        }
    }
}
