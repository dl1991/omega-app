package com.openminis.app;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppBuildInfo.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\t\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/AppBuildInfo;", "", "<init>", "()V", "ASSET", "", "cached", "", "Ljava/lang/Long;", "buildTimeMillis", "context", "Landroid/content/Context;", "(Landroid/content/Context;)Ljava/lang/Long;", "commit", "buildDate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppBuildInfo {
    private static final String ASSET = "build_info/build_time.txt";
    private static volatile Long cached;
    public static final AppBuildInfo INSTANCE = new AppBuildInfo();
    public static final int $stable = 8;

    private AppBuildInfo() {
    }

    public final Long buildTimeMillis(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long l = cached;
        if (l != null) {
            long it = l.longValue();
            return Long.valueOf(it);
        }
        Long value = null;
        try {
            InputStream inputStreamOpen = context.getAssets().open(ASSET);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it2 = bufferedReader;
                String text = TextStreamsKt.readText(it2);
                CloseableKt.closeFinally(bufferedReader, null);
                value = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) text).toString());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
        }
        if (value != null) {
            cached = value;
        }
        return value;
    }

    public final String commit(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            InputStream inputStreamOpen = context.getAssets().open("build_info/commit.txt");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                String string = StringsKt.trim((CharSequence) text).toString();
                if (string.length() == 0) {
                    string = "unknown";
                }
                return string;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return "unknown";
        }
    }

    public final String buildDate(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Long lBuildTimeMillis = buildTimeMillis(context);
        if (lBuildTimeMillis == null) {
            return "unknown";
        }
        long millis = lBuildTimeMillis.longValue();
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(millis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
