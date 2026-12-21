package com.openminis.app.config;

import androidx.core.app.NotificationCompat;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.config.readable.ReadableCore;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigError.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00060\u0001j\u0002`\u0002:\b\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/config/ConfigError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "TypeMismatch", "InvalidValue", "OutOfRange", "RegexMismatch", "PermissionDenied", "UnknownPath", "AlreadyExists", "IoError", "Lcom/openminis/app/config/ConfigError$AlreadyExists;", "Lcom/openminis/app/config/ConfigError$InvalidValue;", "Lcom/openminis/app/config/ConfigError$IoError;", "Lcom/openminis/app/config/ConfigError$OutOfRange;", "Lcom/openminis/app/config/ConfigError$PermissionDenied;", "Lcom/openminis/app/config/ConfigError$RegexMismatch;", "Lcom/openminis/app/config/ConfigError$TypeMismatch;", "Lcom/openminis/app/config/ConfigError$UnknownPath;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ConfigError extends Exception {
    public static final int $stable = 0;

    public /* synthetic */ ConfigError(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private ConfigError(String message) {
        super(message);
    }

    /* JADX INFO: compiled from: ConfigError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/config/ConfigError$TypeMismatch;", "Lcom/openminis/app/config/ConfigError;", "expected", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class TypeMismatch extends ConfigError {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TypeMismatch(String expected) {
            super("type_mismatch: expected " + expected, null);
            Intrinsics.checkNotNullParameter(expected, "expected");
        }
    }

    /* JADX INFO: compiled from: ConfigError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/config/ConfigError$InvalidValue;", "Lcom/openminis/app/config/ConfigError;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class InvalidValue extends ConfigError {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InvalidValue(String msg) {
            super("invalid_value: " + msg, null);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    /* JADX INFO: compiled from: ConfigError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/config/ConfigError$OutOfRange;", "Lcom/openminis/app/config/ConfigError;", "min", "", "max", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OutOfRange extends ConfigError {
        public static final int $stable = 0;

        /* JADX WARN: Illegal instructions before constructor call */
        public OutOfRange(Double min, Double max) {
            String str;
            String str2;
            String[] strArr = new String[2];
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (min != null) {
                double it = min.doubleValue();
                str = "min=" + it;
            } else {
                str = null;
            }
            strArr[0] = str;
            if (max != null) {
                double it2 = max.doubleValue();
                str2 = "max=" + it2;
            } else {
                str2 = null;
            }
            strArr[1] = str2;
            super("out_of_range: " + CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null), defaultConstructorMarker);
        }
    }

    /* JADX INFO: compiled from: ConfigError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/config/ConfigError$RegexMismatch;", "Lcom/openminis/app/config/ConfigError;", "pattern", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class RegexMismatch extends ConfigError {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RegexMismatch(String pattern) {
            super("regex_mismatch: must match /" + pattern + "/", null);
            Intrinsics.checkNotNullParameter(pattern, "pattern");
        }
    }

    /* JADX INFO: compiled from: ConfigError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/config/ConfigError$PermissionDenied;", "Lcom/openminis/app/config/ConfigError;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PermissionDenied extends ConfigError {
        public static final int $stable = 0;

        /* JADX WARN: Multi-variable type inference failed */
        public PermissionDenied() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ PermissionDenied(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "Hidden from omega-config" : str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PermissionDenied(String reason) {
            super("permission_denied: " + reason, null);
            Intrinsics.checkNotNullParameter(reason, "reason");
        }
    }

    /* JADX INFO: compiled from: ConfigError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/config/ConfigError$UnknownPath;", "Lcom/openminis/app/config/ConfigError;", "path", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UnknownPath extends ConfigError {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownPath(String path) {
            super("unknown_path: " + path, null);
            Intrinsics.checkNotNullParameter(path, "path");
        }
    }

    /* JADX INFO: compiled from: ConfigError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/config/ConfigError$AlreadyExists;", "Lcom/openminis/app/config/ConfigError;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AlreadyExists extends ConfigError {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AlreadyExists(String reason) {
            super("already_exists: " + reason, null);
            Intrinsics.checkNotNullParameter(reason, "reason");
        }
    }

    /* JADX INFO: compiled from: ConfigError.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/config/ConfigError$IoError;", "Lcom/openminis/app/config/ConfigError;", NotificationCompat.CATEGORY_MESSAGE, "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class IoError extends ConfigError {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IoError(String msg) {
            super("io_error: " + msg, null);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }
}
