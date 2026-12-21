package com.openminis.app.crash;

import android.content.Context;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.acra.ReportField;
import org.acra.data.CrashReportData;
import org.acra.sender.ReportSender;

/* JADX INFO: compiled from: CrashFileReporter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/crash/CrashFileSender;", "Lorg/acra/sender/ReportSender;", "<init>", "()V", "send", "", "context", "Landroid/content/Context;", "errorContent", "Lorg/acra/data/CrashReportData;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CrashFileSender implements ReportSender {
    public static final int $stable = 0;
    private static final SimpleDateFormat STAMP_FMT = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.US);

    @Override // org.acra.sender.ReportSender
    public void send(Context context, CrashReportData errorContent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorContent, "errorContent");
        File it = new File(context.getFilesDir(), Routes.LOGS);
        it.mkdirs();
        String stamp = STAMP_FMT.format(new Date());
        File out = new File(it, "crash-" + stamp + ".log");
        StringBuilder $this$send_u24lambda_u241 = new StringBuilder();
        $this$send_u24lambda_u241.append("=== Omega Java/Kotlin Crash ===").append('\n');
        $this$send_u24lambda_u241.append("Time: " + stamp).append('\n');
        $this$send_u24lambda_u241.append("Version: " + errorContent.getString(ReportField.APP_VERSION_NAME) + " (" + errorContent.getString(ReportField.APP_VERSION_CODE) + ")").append('\n');
        $this$send_u24lambda_u241.append("Android: " + errorContent.getString(ReportField.ANDROID_VERSION) + " (SDK " + errorContent.getString(ReportField.BUILD) + ")").append('\n');
        $this$send_u24lambda_u241.append("Device: " + errorContent.getString(ReportField.PHONE_MODEL) + " (" + errorContent.getString(ReportField.BRAND) + ")").append('\n');
        $this$send_u24lambda_u241.append('\n');
        $this$send_u24lambda_u241.append("--- Stack Trace ---").append('\n');
        $this$send_u24lambda_u241.append(errorContent.getString(ReportField.STACK_TRACE)).append('\n');
        String logcat = errorContent.getString(ReportField.LOGCAT);
        String str = logcat;
        if (!(str == null || StringsKt.isBlank(str))) {
            $this$send_u24lambda_u241.append('\n');
            $this$send_u24lambda_u241.append("--- Logcat (last 200 lines) ---").append('\n');
            $this$send_u24lambda_u241.append(logcat).append('\n');
        }
        String body = $this$send_u24lambda_u241.toString();
        FilesKt.writeText$default(out, body, null, 2, null);
    }
}
