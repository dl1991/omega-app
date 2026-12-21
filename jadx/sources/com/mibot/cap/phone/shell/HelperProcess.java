package com.mibot.cap.phone.shell;

import android.app.ActivityManager;
import android.content.AttributionSource;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.shell.HelperRestorePolicy;
import com.mibot.core.shell.HelperRestoreReport;
import com.mibot.core.shell.PermissionCommands;
import com.mibot.core.shell.RestoreCommands;
import com.mibot.core.shell.RestoreWish;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.SystemProperties;

/* JADX INFO: compiled from: HelperProcess.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u0007¢\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mibot/cap/phone/shell/HelperProcess;", "", "<init>", "()V", "TAG", "", "main", "", "args", "", "([Ljava/lang/String;)V", "Helper", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HelperProcess {
    public static final int $stable = 0;
    public static final HelperProcess INSTANCE = new HelperProcess();
    private static final String TAG = "MikaHelper";

    private HelperProcess() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void main(String[] args) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(args, "args");
        int i = 2;
        if (args.length < 3) {
            Log.e(TAG, "usage: HelperMain <package> <uid> <cert-sha256> (nonce on stdin)");
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        boolean z = false;
        String str = args[0];
        Integer intOrNull = StringsKt.toIntOrNull(args[1]);
        if (intOrNull == null) {
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        int iIntValue = intOrNull.intValue();
        String str2 = args[2];
        HelperProcess helperProcess = INSTANCE;
        File file = null;
        Object[] objArr = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream in = System.in;
            Intrinsics.checkNotNullExpressionValue(in, "in");
            InputStreamReader inputStreamReader = new InputStreamReader(in, Charsets.UTF_8);
            String line = (inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192)).readLine();
            objM13175constructorimpl = Result.m13175constructorimpl(line != null ? StringsKt.trim((CharSequence) line).toString() : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String str3 = (String) objM13175constructorimpl;
        HelperProcess helperProcess2 = INSTANCE;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            System.in.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        String str4 = str3;
        if (str4 == null || str4.length() == 0) {
            z = true;
        }
        if (z) {
            Log.e(TAG, "no nonce on stdin");
            System.exit(2);
            throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        }
        Looper.prepareMainLooper();
        ShellService shellService = new ShellService(iIntValue, file, i, objArr == true ? 1 : 0);
        shellService.recoverMuted();
        new Helper(shellService, str, iIntValue, str2).start(str3);
        Looper.loop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HelperProcess.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0002\u0018\u0000 02\u00020\u0001:\u0002/0B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0005J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u0003J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0013H\u0002J\b\u0010#\u001a\u00020!H\u0002J\b\u0010$\u001a\u00020\u0015H\u0002J\b\u0010%\u001a\u00020!H\u0002J\b\u0010&\u001a\u00020\u0015H\u0003J\b\u0010'\u001a\u00020!H\u0003J\u0018\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u0007H\u0002J\u0010\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020\u0007H\u0002J\b\u0010-\u001a\u00020\u0015H\u0003J\b\u0010.\u001a\u00020!H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/mibot/cap/phone/shell/HelperProcess$Helper;", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/mibot/cap/phone/shell/ShellService;", "packageName", "", "appUid", "", "certPin", "<init>", "(Lcom/mibot/cap/phone/shell/ShellService;Ljava/lang/String;ILjava/lang/String;)V", "context", "Landroid/content/Context;", "authority", "userId", "worker", "Landroid/os/Handler;", HelperHandoff.KEY_NONCE, "appToken", "Landroid/os/IBinder;", "retrying", "", "wish", "Lcom/mibot/core/shell/RestoreWish;", "restorePolicy", "Lcom/mibot/core/shell/HelperRestorePolicy;", "deaths", RootControl.KEY_START, "launchNonce", "deliver", "Lcom/mibot/cap/phone/shell/HelperProcess$Helper$Outcome;", "n", "onAppDied", "", HelperHandoff.KEY_TOKEN, "maybeRestore", "forceStopped", "restoreAccessibility", "installed", "watchUid", "onUidImportance", HelperHandoff.KEY_UID, "importance", "redeliver", "attempt", "signedAsPinned", "killOtherInstances", "Outcome", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Helper {
        private static final int PER_USER_RANGE = 100000;
        private IBinder appToken;
        private final int appUid;
        private final String authority;
        private final String certPin;
        private final Context context;
        private int deaths;
        private String nonce;
        private final String packageName;
        private final HelperRestorePolicy restorePolicy;
        private boolean retrying;
        private final ShellService service;
        private final int userId;
        private RestoreWish wish;
        private final Handler worker;
        private static final long[] RETRY_DELAYS_MS = {0, 1000, 3000, 10000};

        /* JADX INFO: compiled from: HelperProcess.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1;

            static {
                int[] iArr = new int[Outcome.values().length];
                try {
                    iArr[Outcome.Accepted.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[Outcome.Rejected.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[Outcome.Failed.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[HelperRestorePolicy.Decision.values().length];
                try {
                    iArr2[HelperRestorePolicy.Decision.Restore.ordinal()] = 1;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr2[HelperRestorePolicy.Decision.AppBack.ordinal()] = 2;
                } catch (NoSuchFieldError e5) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }

        public Helper(ShellService service, String packageName, int appUid, String certPin) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            Intrinsics.checkNotNullParameter(certPin, "certPin");
            this.service = service;
            this.packageName = packageName;
            this.appUid = appUid;
            this.certPin = certPin;
            this.context = ShellContext.INSTANCE.create();
            this.authority = HelperHandoff.INSTANCE.authority(this.packageName);
            this.userId = this.appUid / 100000;
            HandlerThread $this$worker_u24lambda_u240 = new HandlerThread("helper-handoff");
            $this$worker_u24lambda_u240.start();
            this.worker = new Handler($this$worker_u24lambda_u240.getLooper());
            this.wish = RestoreWish.INSTANCE.getNONE();
            this.restorePolicy = new HelperRestorePolicy(0, 0L, 3, null);
            this.service.setOnRestoreWish(new Function1() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HelperProcess.Helper._init_$lambda$2(this.f$0, ((Integer) obj).intValue());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$2(final Helper this$0, final int flags) {
            this$0.worker.post(new Runnable() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    HelperProcess.Helper.lambda$2$lambda$1(flags, this$0);
                }
            });
            return Unit.INSTANCE;
        }

        static final void lambda$2$lambda$1(int $flags, Helper this$0) {
            RestoreWish next = RestoreWish.INSTANCE.fromFlags($flags);
            if (!Intrinsics.areEqual(next, this$0.wish)) {
                Log.i(HelperProcess.TAG, "restore wish: " + next);
            }
            this$0.wish = next;
        }

        public final boolean start(final String launchNonce) {
            Intrinsics.checkNotNullParameter(launchNonce, "launchNonce");
            return this.worker.post(new Runnable() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws IllegalAccessException, InvocationTargetException {
                    HelperProcess.Helper.start$lambda$3(this.f$0, launchNonce);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void start$lambda$3(Helper this$0, String $launchNonce) throws IllegalAccessException, InvocationTargetException {
            switch (WhenMappings.$EnumSwitchMapping$0[this$0.deliver($launchNonce).ordinal()]) {
                case 1:
                    this$0.killOtherInstances();
                    this$0.watchUid();
                    return;
                case 2:
                    System.exit(0);
                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                case 3:
                    System.exit(1);
                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: compiled from: HelperProcess.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mibot/cap/phone/shell/HelperProcess$Helper$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "Accepted", "Rejected", "Failed", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private enum Outcome {
            Accepted,
            Rejected,
            Failed;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

            public static EnumEntries<Outcome> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v1 */
        /* JADX WARN: Type inference failed for: r14v13, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r14v2 */
        /* JADX WARN: Type inference failed for: r14v4 */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
        private final Outcome deliver(String n) throws IllegalAccessException, InvocationTargetException {
            ProviderInfo providerInfo;
            Object am;
            String str = n;
            if (str == 0) {
                return Outcome.Rejected;
            }
            if (!signedAsPinned()) {
                Log.e(HelperProcess.TAG, this.packageName + " is missing or not signed with the pinned certificate; exiting");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Helper $this$deliver_u24lambda_u244 = this;
                    $this$deliver_u24lambda_u244.service.releaseAll();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            Object am2 = Class.forName("android.app.ActivityManager").getMethod("getService", new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkNotNull(am2);
            Binder token = new Binder();
            try {
                Object obj = 3;
                Object holder = am2.getClass().getMethod("getContentProviderExternal", String.class, Integer.TYPE, IBinder.class, String.class).invoke(am2, this.authority, Integer.valueOf(this.userId), token, HelperProcess.TAG);
                if (holder == null) {
                    return Outcome.Failed;
                }
                try {
                    Object obj2 = holder.getClass().getField("info").get(holder);
                    if (obj2 instanceof ProviderInfo) {
                        try {
                            providerInfo = (ProviderInfo) obj2;
                        } catch (Throwable th2) {
                            th = th2;
                            str = am2;
                            obj = token;
                        }
                    } else {
                        providerInfo = null;
                    }
                    ProviderInfo info = providerInfo;
                    try {
                        if (info != null && Intrinsics.areEqual(info.packageName, this.packageName)) {
                            ApplicationInfo applicationInfo = info.applicationInfo;
                            if (applicationInfo != null && applicationInfo.uid == this.appUid) {
                                Object provider = holder.getClass().getField("provider").get(holder);
                                Intrinsics.checkNotNull(provider);
                                Bundle bundle = new Bundle();
                                bundle.putString(HelperHandoff.KEY_NONCE, str);
                                bundle.putBinder(HelperHandoff.KEY_BINDER, this.service);
                                bundle.putInt(HelperHandoff.KEY_UID, Process.myUid());
                                bundle.putInt(HelperHandoff.KEY_PID, Process.myPid());
                                bundle.putString("apk", System.getProperty(SystemProperties.JAVA_CLASS_PATH));
                                obj = token;
                                try {
                                    HelperRestoreReport r = this.restorePolicy.report(System.currentTimeMillis());
                                    if (r.getEmpty()) {
                                        r = null;
                                    }
                                    if (r != null) {
                                        am = am2;
                                        try {
                                            bundle.putLong(HelperHandoff.KEY_RESTORED_AT, r.getLastRestoredAtMs());
                                            bundle.putInt(HelperHandoff.KEY_RESTORES, r.getRecent());
                                            bundle.putLong(HelperHandoff.KEY_GAVE_UP_AT, r.getGaveUpAtMs());
                                        } catch (Throwable th3) {
                                            th = th3;
                                            str = am;
                                        }
                                    } else {
                                        am = am2;
                                    }
                                    try {
                                        Object[] methods = provider.getClass().getMethods();
                                        Intrinsics.checkNotNullExpressionValue(methods, "getMethods(...)");
                                        Object[] $this$first$iv = methods;
                                        int length = $this$first$iv.length;
                                        int i = 0;
                                        while (i < length) {
                                            Object element$iv = $this$first$iv[i];
                                            Method it = (Method) element$iv;
                                            Object[] $this$first$iv2 = $this$first$iv;
                                            if (Intrinsics.areEqual(it.getName(), NotificationCompat.CATEGORY_CALL) && it.getParameterTypes().length == 5 && Intrinsics.areEqual(it.getParameterTypes()[0], AttributionSource.class)) {
                                                try {
                                                    Method call = (Method) element$iv;
                                                    AttributionSource caller = new AttributionSource.Builder(Process.myUid()).setPackageName(ShellContext.SHELL_PACKAGE).build();
                                                    Intrinsics.checkNotNullExpressionValue(caller, "build(...)");
                                                    Bundle result = (Bundle) call.invoke(provider, caller, this.authority, HelperHandoff.METHOD_ATTACH, null, bundle);
                                                    if (!(result != null && result.getBoolean(HelperHandoff.KEY_ACCEPTED))) {
                                                        Log.w(HelperProcess.TAG, "handoff rejected: " + (result != null ? result.getString(HelperHandoff.KEY_REASON) : null));
                                                        Outcome outcome = Outcome.Rejected;
                                                        try {
                                                            Result.Companion companion3 = Result.INSTANCE;
                                                            Helper $this$deliver_u24lambda_u2412 = this;
                                                            try {
                                                                Result.m13175constructorimpl(am.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(am, $this$deliver_u24lambda_u2412.authority, obj, Integer.valueOf($this$deliver_u24lambda_u2412.userId)));
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                Result.Companion companion4 = Result.INSTANCE;
                                                                Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                        }
                                                        return outcome;
                                                    }
                                                    Object am3 = am;
                                                    try {
                                                        final IBinder binder = result.getBinder(HelperHandoff.KEY_TOKEN);
                                                        if (binder == null) {
                                                            Outcome outcome2 = Outcome.Rejected;
                                                            try {
                                                                Result.Companion companion5 = Result.INSTANCE;
                                                                Helper $this$deliver_u24lambda_u2413 = this;
                                                                Result.m13175constructorimpl(am3.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(am3, $this$deliver_u24lambda_u2413.authority, obj, Integer.valueOf($this$deliver_u24lambda_u2413.userId)));
                                                            } catch (Throwable th6) {
                                                                Result.Companion companion6 = Result.INSTANCE;
                                                                Result.m13175constructorimpl(ResultKt.createFailure(th6));
                                                            }
                                                            return outcome2;
                                                        }
                                                        this.nonce = result.getString(HelperHandoff.KEY_NEXT);
                                                        this.appToken = binder;
                                                        try {
                                                            binder.linkToDeath(new IBinder.DeathRecipient() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda8
                                                                @Override // android.os.IBinder.DeathRecipient
                                                                public final void binderDied() {
                                                                    HelperProcess.Helper.deliver$lambda$10(this.f$0, binder);
                                                                }
                                                            }, 0);
                                                        } catch (Throwable th7) {
                                                            this.worker.post(new Runnable() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda9
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    this.f$0.onAppDied(binder);
                                                                }
                                                            });
                                                        }
                                                        Log.i(HelperProcess.TAG, "handed off to " + this.packageName);
                                                        Outcome outcome3 = Outcome.Accepted;
                                                        try {
                                                            Result.Companion companion7 = Result.INSTANCE;
                                                            Helper $this$deliver_u24lambda_u2414 = this;
                                                            Result.m13175constructorimpl(am3.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(am3, $this$deliver_u24lambda_u2414.authority, obj, Integer.valueOf($this$deliver_u24lambda_u2414.userId)));
                                                        } catch (Throwable th8) {
                                                            Result.Companion companion8 = Result.INSTANCE;
                                                            Result.m13175constructorimpl(ResultKt.createFailure(th8));
                                                        }
                                                        return outcome3;
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        str = am3;
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    str = am;
                                                }
                                            } else {
                                                i++;
                                                $this$first$iv = $this$first$iv2;
                                            }
                                        }
                                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                                    } catch (Throwable th11) {
                                        th = th11;
                                        str = am;
                                    }
                                } catch (Throwable th12) {
                                    th = th12;
                                    str = am2;
                                }
                            }
                            Throwable t = th;
                            try {
                                Log.w(HelperProcess.TAG, "handoff failed", t);
                                Outcome outcome4 = Outcome.Failed;
                                try {
                                    Result.Companion companion9 = Result.INSTANCE;
                                    Method method = str.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE);
                                } catch (Throwable th13) {
                                }
                                return outcome4;
                            } finally {
                                try {
                                    Result.Companion companion10 = Result.INSTANCE;
                                    Result.m13175constructorimpl(str.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(str, this.authority, obj, Integer.valueOf(this.userId)));
                                } catch (Throwable th14) {
                                    Result.Companion companion11 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th14));
                                }
                            }
                        }
                        Log.e(HelperProcess.TAG, "provider " + this.authority + " does not belong to " + this.packageName + "/" + this.appUid);
                        Outcome outcome5 = Outcome.Rejected;
                        try {
                            Result.Companion companion12 = Result.INSTANCE;
                            Helper $this$deliver_u24lambda_u2415 = this;
                            Result.m13175constructorimpl(r6.getClass().getMethod("removeContentProviderExternalAsUser", String.class, IBinder.class, Integer.TYPE).invoke(am2, $this$deliver_u24lambda_u2415.authority, token, Integer.valueOf($this$deliver_u24lambda_u2415.userId)));
                        } catch (Throwable th15) {
                            Result.Companion companion13 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th15));
                        }
                        return outcome5;
                    } catch (Throwable th16) {
                        th = th16;
                    }
                } catch (Throwable th17) {
                    th = th17;
                    str = am2;
                    obj = token;
                }
            } catch (Throwable t2) {
                Log.w(HelperProcess.TAG, "getContentProviderExternal failed", t2);
                return Outcome.Failed;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void deliver$lambda$10(final Helper this$0, final IBinder $appBinder) {
            this$0.worker.post(new Runnable() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onAppDied($appBinder);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onAppDied(IBinder token) {
            Object objM13175constructorimpl;
            if (this.appToken != token) {
                return;
            }
            this.appToken = null;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper $this$onAppDied_u24lambda_u2413 = this;
                $this$onAppDied_u24lambda_u2413.service.releaseAll();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(HelperProcess.TAG, "cleanup failed", it);
            }
            if (!installed()) {
                Log.i(HelperProcess.TAG, this.packageName + " is gone; exiting");
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            Log.i(HelperProcess.TAG, this.packageName + " died; waiting for it to come back");
            this.deaths++;
            final int death = this.deaths;
            this.worker.postDelayed(new Runnable() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    HelperProcess.Helper.onAppDied$lambda$15(death, this);
                }
            }, 8000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onAppDied$lambda$15(int $death, Helper this$0) {
            if ($death == this$0.deaths) {
                this$0.maybeRestore();
            }
        }

        private final void maybeRestore() {
            long now = System.currentTimeMillis();
            HelperRestorePolicy.Decision d = this.restorePolicy.decide(this.wish, this.appToken != null || this.retrying, now, forceStopped());
            switch (WhenMappings.$EnumSwitchMapping$1[d.ordinal()]) {
                case 1:
                    Log.i(HelperProcess.TAG, "restoring " + this.packageName + " (" + this.restorePolicy.report(now).getRecent() + " in the last window)");
                    if (this.wish.getAccessibility()) {
                        restoreAccessibility();
                    }
                    this.retrying = true;
                    redeliver(0);
                    break;
                case 2:
                    break;
                default:
                    Log.i(HelperProcess.TAG, "not restoring " + this.packageName + ": " + d);
                    break;
            }
        }

        private final boolean forceStopped() {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper $this$forceStopped_u24lambda_u2416 = this;
                ApplicationInfo info = $this$forceStopped_u24lambda_u2416.context.getPackageManager().getApplicationInfo($this$forceStopped_u24lambda_u2416.packageName, 0);
                Intrinsics.checkNotNullExpressionValue(info, "getApplicationInfo(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf((info.flags & 2097152) != 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable t = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (t != null) {
                Log.w(HelperProcess.TAG, "cannot read stopped state of " + this.packageName, t);
                objM13175constructorimpl = false;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }

        private final void restoreAccessibility() {
            String me = PermissionCommands.INSTANCE.accessibilityService(this.packageName);
            String current = this.service.runCommand(PermissionCommands.READ_ACCESSIBILITY).getString("output");
            for (String cmd : RestoreCommands.INSTANCE.accessibility(current, me)) {
                Bundle r = this.service.runCommand(cmd);
                if (r.getInt("exitCode", -1) != 0) {
                    String string = r.getString("output");
                    Log.w(HelperProcess.TAG, "restore accessibility: '" + cmd + "' failed: " + (string != null ? StringsKt.trim((CharSequence) string).toString() : null));
                    return;
                }
            }
            Log.i(HelperProcess.TAG, "accessibility service of " + this.packageName + " written back");
        }

        private final boolean installed() {
            Object objM13175constructorimpl;
            Throwable cause;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper $this$installed_u24lambda_u2418 = this;
                $this$installed_u24lambda_u2418.context.getPackageManager().getClass().getMethod("getPackageUidAsUser", String.class, Integer.TYPE, Integer.TYPE).invoke($this$installed_u24lambda_u2418.context.getPackageManager(), $this$installed_u24lambda_u2418.packageName, 0, Integer.valueOf($this$installed_u24lambda_u2418.userId));
                objM13175constructorimpl = Result.m13175constructorimpl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable t = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (t != null) {
                InvocationTargetException invocationTargetException = t instanceof InvocationTargetException ? (InvocationTargetException) t : null;
                if (invocationTargetException == null || (cause = invocationTargetException.getTargetException()) == null) {
                    cause = t;
                }
                objM13175constructorimpl = Boolean.valueOf(true ^ (cause instanceof PackageManager.NameNotFoundException));
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }

        private final void watchUid() {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                final Helper $this$watchUid_u24lambda_u2422 = this;
                Constructor $this$watchUid_u24lambda_u2422_u24lambda_u2420 = ActivityManager.class.getDeclaredConstructor(Context.class, Handler.class);
                $this$watchUid_u24lambda_u2422_u24lambda_u2420.setAccessible(true);
                ActivityManager manager = (ActivityManager) $this$watchUid_u24lambda_u2422_u24lambda_u2420.newInstance($this$watchUid_u24lambda_u2422.context, $this$watchUid_u24lambda_u2422.worker);
                Class<?> cls = Class.forName("android.app.ActivityManager$OnUidImportanceListener");
                Object listener = Proxy.newProxyInstance(HelperProcess.class.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda2
                    @Override // java.lang.reflect.InvocationHandler
                    public final Object invoke(Object obj, Method method, Object[] objArr) {
                        return HelperProcess.Helper.watchUid$lambda$22$lambda$21(this.f$0, obj, method, objArr);
                    }
                });
                objM13175constructorimpl = Result.m13175constructorimpl(ActivityManager.class.getMethod("addOnUidImportanceListener", cls, Integer.TYPE).invoke(manager, listener, 400));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                Log.w(HelperProcess.TAG, "cannot watch " + this.packageName + "; relying on the app to restart the helper", it);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final Object watchUid$lambda$22$lambda$21(Helper $this_runCatching, Object proxy, Method method, Object[] a) {
            String name = method.getName();
            if (name == null) {
                return null;
            }
            switch (name.hashCode()) {
                case -1776922004:
                    if (name.equals("toString")) {
                        return "MikaHelperUidListener";
                    }
                    return null;
                case -1295482945:
                    if (name.equals("equals")) {
                        return Boolean.valueOf(proxy == (a != null ? ArraysKt.getOrNull(a, 0) : null));
                    }
                    return null;
                case 147696667:
                    if (name.equals("hashCode")) {
                        return Integer.valueOf(System.identityHashCode(proxy));
                    }
                    return null;
                case 2074622789:
                    if (!name.equals("onUidImportance")) {
                        return null;
                    }
                    Object obj = a[0];
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = a[1];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                    $this_runCatching.onUidImportance(iIntValue, ((Integer) obj2).intValue());
                    return null;
                default:
                    return null;
            }
        }

        private final void onUidImportance(int uid, int importance) {
            if (uid != this.appUid || importance == 1000) {
                return;
            }
            this.worker.post(new Runnable() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    HelperProcess.Helper.onUidImportance$lambda$24(this.f$0);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onUidImportance$lambda$24(Helper this$0) {
            if (this$0.appToken != null || this$0.retrying) {
                return;
            }
            this$0.redeliver(0);
        }

        private final void redeliver(final int attempt) {
            if (this.appToken != null) {
                return;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[deliver(this.nonce).ordinal()]) {
                case 1:
                    this.retrying = false;
                    return;
                case 2:
                    System.exit(0);
                    throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
                case 3:
                    this.retrying = attempt + 1 < RETRY_DELAYS_MS.length;
                    if (this.retrying) {
                        this.worker.postDelayed(new Runnable() { // from class: com.mibot.cap.phone.shell.HelperProcess$Helper$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                HelperProcess.Helper.redeliver$lambda$25(this.f$0, attempt);
                            }
                        }, RETRY_DELAYS_MS[attempt + 1]);
                        return;
                    }
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void redeliver$lambda$25(Helper this$0, int $attempt) {
            this$0.redeliver($attempt + 1);
        }

        private final boolean signedAsPinned() {
            Object objM13175constructorimpl;
            PackageInfo info;
            List signers;
            Signature[] apkContentsSigners;
            try {
                Result.Companion companion = Result.INSTANCE;
                Helper $this$signedAsPinned_u24lambda_u2427 = this;
                PackageManager pm = $this$signedAsPinned_u24lambda_u2427.context.getPackageManager();
                if ($this$signedAsPinned_u24lambda_u2427.userId == 0) {
                    info = pm.getPackageInfo($this$signedAsPinned_u24lambda_u2427.packageName, 134217728);
                } else {
                    Object objInvoke = pm.getClass().getMethod("getPackageInfoAsUser", String.class, Integer.TYPE, Integer.TYPE).invoke(pm, $this$signedAsPinned_u24lambda_u2427.packageName, 134217728, Integer.valueOf($this$signedAsPinned_u24lambda_u2427.userId));
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.content.pm.PackageInfo");
                    info = (PackageInfo) objInvoke;
                }
                SigningInfo signingInfo = info.signingInfo;
                if (signingInfo == null || (apkContentsSigners = signingInfo.getApkContentsSigners()) == null) {
                    signers = null;
                } else {
                    Collection destination$iv$iv = new ArrayList(apkContentsSigners.length);
                    for (Signature signature : apkContentsSigners) {
                        destination$iv$iv.add(signature.toByteArray());
                    }
                    signers = (List) destination$iv$iv;
                }
                ApplicationInfo applicationInfo = info.applicationInfo;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf((applicationInfo != null && applicationInfo.uid == $this$signedAsPinned_u24lambda_u2427.appUid) && Intrinsics.areEqual(HelperHandoff.INSTANCE.certPin(signers), $this$signedAsPinned_u24lambda_u2427.certPin)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable t = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (t != null) {
                Log.w(HelperProcess.TAG, "cannot read signing info of " + this.packageName, t);
                objM13175constructorimpl = false;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }

        private final void killOtherInstances() {
            int pid;
            Object objM13175constructorimpl;
            Helper helper = this;
            int me = Process.myPid();
            String name = HelperHandoff.INSTANCE.processName(helper.packageName);
            File[] fileArrListFiles = new File("/proc").listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                File file = fileArrListFiles[i];
                String name2 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                Integer intOrNull = StringsKt.toIntOrNull(name2);
                if (intOrNull != null && (pid = intOrNull.intValue()) != me) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(FilesKt.readBytes(new File(file, "cmdline")));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    byte[] cmdline = (byte[]) objM13175constructorimpl;
                    if (cmdline != null) {
                        ArrayList list$iv = new ArrayList();
                        int length2 = cmdline.length;
                        for (int i2 = 0; i2 < length2; i2++) {
                            byte item$iv = cmdline[i2];
                            if (!(item$iv != 0)) {
                                break;
                            }
                            list$iv.add(Byte.valueOf(item$iv));
                        }
                        String argv0 = new String(CollectionsKt.toByteArray(list$iv), Charsets.UTF_8);
                        if (Intrinsics.areEqual(argv0, name)) {
                            Log.i(HelperProcess.TAG, "stopping older helper " + pid);
                            Process.killProcess(pid);
                        }
                    }
                }
                i++;
                helper = this;
            }
        }
    }
}
