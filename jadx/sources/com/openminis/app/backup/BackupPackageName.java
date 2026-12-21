package com.openminis.app.backup;

import java.text.BreakIterator;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: BackupPackageName.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rJ\u0016\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0005R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/backup/BackupPackageName;", "", "<init>", "()V", "packageFileName", "", "backupId", "atMillis", "", "deviceName", "encrypted", "", "zone", "Ljava/util/TimeZone;", "ALPHABET", "sortableId", "encode", "value", "width", "", "filenameDeviceToken", "raw", "fallback", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupPackageName {
    public static final int $stable = 0;
    private static final String ALPHABET = "0123456789abcdefghjkmnpqrstvwxyz";
    public static final BackupPackageName INSTANCE = new BackupPackageName();

    private BackupPackageName() {
    }

    public static /* synthetic */ String packageFileName$default(BackupPackageName backupPackageName, String str, long j, String str2, boolean z, TimeZone timeZone, int i, Object obj) {
        boolean z2;
        TimeZone timeZone2;
        if ((i & 8) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        if ((i & 16) == 0) {
            timeZone2 = timeZone;
        } else {
            timeZone2 = TimeZone.getDefault();
        }
        return backupPackageName.packageFileName(str, j, str2, z2, timeZone2);
    }

    public final String packageFileName(String backupId, long atMillis, String deviceName, boolean encrypted, TimeZone zone) {
        Intrinsics.checkNotNullParameter(backupId, "backupId");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(zone, "zone");
        String device = filenameDeviceToken$default(this, deviceName, null, 2, null);
        SimpleDateFormat $this$packageFileName_u24lambda_u240 = new SimpleDateFormat("yyyyMMdd", Locale.US);
        $this$packageFileName_u24lambda_u240.setTimeZone(zone);
        String stamp = $this$packageFileName_u24lambda_u240.format(Long.valueOf(atMillis));
        String suffix = encrypted ? "-encrypted" : "";
        return device + "-" + stamp + "-" + sortableId(backupId, atMillis) + suffix + ".minisbak";
    }

    public final String sortableId(String backupId, long atMillis) {
        Intrinsics.checkNotNullParameter(backupId, "backupId");
        long ms = RangesKt.coerceAtLeast(atMillis, 0L) & 1099511627775L;
        long h = -3750763034362895579L;
        byte[] bytes = backupId.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        for (byte b : bytes) {
            h = ((((long) b) & 255) ^ h) * 1099511628211L;
        }
        return encode(ms, 8) + encode(h, 3);
    }

    private final String encode(long value, int width) {
        char[] out = new char[width];
        long v = value;
        for (int i = width - 1; -1 < i; i--) {
            out[i] = ALPHABET.charAt((int) (31 & v));
            v >>>= 5;
        }
        return new String(out);
    }

    public static /* synthetic */ String filenameDeviceToken$default(BackupPackageName backupPackageName, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "device";
        }
        return backupPackageName.filenameDeviceToken(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    public final String filenameDeviceToken(String raw, String fallback) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        StringBuilder out = new StringBuilder();
        boolean lastWasSeparator = false;
        BreakIterator it = BreakIterator.getCharacterInstance(Locale.ROOT);
        it.setText(raw);
        int start = it.first();
        int end = it.next();
        while (true) {
            if (end == -1) {
                break;
            }
            String g = raw.substring(start, end);
            Intrinsics.checkNotNullExpressionValue(g, "substring(...)");
            char c = g.charAt(0);
            if (g.length() == 1) {
                if (!('a' <= c && c < '{')) {
                    if (!('A' <= c && c < '[')) {
                        if (!('0' <= c && c < ':')) {
                            if (Intrinsics.areEqual(g, "'")) {
                            }
                        }
                    }
                }
                out.append(c);
                lastWasSeparator = false;
            } else if (Intrinsics.areEqual(g, "'") && !Intrinsics.areEqual(g, "’")) {
                if ((out.length() > 0) && !lastWasSeparator) {
                    out.append(Soundex.SILENT_MARKER);
                    lastWasSeparator = true;
                }
            }
            start = end;
            end = it.next();
        }
        String string = out.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String token = StringsKt.trimEnd(string, Soundex.SILENT_MARKER);
        if (token.length() > 24) {
            token = StringsKt.trimEnd(StringsKt.take(token, 24), Soundex.SILENT_MARKER);
        }
        String str = token;
        if (str.length() == 0) {
            str = fallback;
        }
        return str;
    }
}
