package com.mibot.cap.phone.setup;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.phone.shell.HelperHub;
import com.mibot.cap.phone.shell.adb.AndroidAdb;
import com.mibot.cap.phone.shell.adb.NsdAdbServiceFinder;
import com.mibot.core.adb.AdbConnectPort;
import com.mibot.core.adb.AdbConnection;
import com.mibot.core.adb.AdbPairing;
import com.mibot.core.adb.AdbServiceTypes;
import com.mibot.core.adb.AdbTls;
import com.mibot.core.adb.ConnectCandidates;
import com.mibot.core.adb.LocalPortScan;
import com.mibot.core.adb.NioPortScanner;
import com.mibot.core.adb.PortCache;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.BuiltinShellEngine;
import com.mibot.core.shell.BuiltinShellPlatform;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.shell.PermissionCommands;
import com.mibot.core.shell.RecoveryCapability;
import com.mibot.core.shell.RecoveryConsent;
import com.mibot.core.shell.RootStart;
import com.mibot.core.shell.ShellCommandRunner;
import com.mibot.core.shell.SuAnswer;
import com.mibot.core.shell.SuProbe;
import com.mibot.core.shell.WirelessDebuggingAutoOn;
import com.mibot.shell.IMikaShell;
import com.omegabot.diag.OmegaDiagLog;
import com.openminis.app.diagnostics.ResourceWatermark;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import rikka.shizuku.Shizuku;

/* JADX INFO: compiled from: BuiltinShellManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0003\\]^B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010=\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010>J\u0018\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020BH\u0086@¢\u0006\u0002\u0010CJ\u001c\u0010D\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0E2\u0006\u0010F\u001a\u00020\u000fH\u0002J\u001b\u0010G\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020'0JH\u0002¢\u0006\u0002\u0010KJ1\u0010L\u001a\b\u0012\u0004\u0012\u0002HN0M\"\u0004\b\u0000\u0010N2\u0006\u0010O\u001a\u00020B2\f\u0010P\u001a\b\u0012\u0004\u0012\u0002HN0\u0007H\u0002¢\u0006\u0004\bQ\u0010RJ\u0010\u0010S\u001a\u00020'2\u0006\u0010T\u001a\u00020'H\u0002J\u0006\u0010U\u001a\u00020VJ\u0016\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020YH\u0086@¢\u0006\u0002\u0010ZJ\u0006\u0010[\u001a\u00020VR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\n \f*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\"\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\"\u001a\u0004\u0018\u00010#@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\"\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\"\u001a\u0004\u0018\u00010'@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001b\u0010+\u001a\u00020,8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010!\u001a\u0004\b-\u0010.R\u001b\u00100\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010!\u001a\u0004\b2\u00103R\u0011\u00105\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u00109\u001a\u00020:¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<¨\u0006_"}, d2 = {"Lcom/mibot/cap/phone/setup/BuiltinShellManager;", "", "context", "Landroid/content/Context;", "hub", "Lcom/mibot/cap/phone/shell/HelperHub;", "consent", "Lkotlin/Function0;", "Lcom/mibot/core/shell/RecoveryConsent;", "<init>", "(Landroid/content/Context;Lcom/mibot/cap/phone/shell/HelperHub;Lkotlin/jvm/functions/Function0;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "started", "", "_scanningPorts", "Lkotlinx/coroutines/flow/MutableStateFlow;", "scanningPorts", "Lkotlinx/coroutines/flow/StateFlow;", "getScanningPorts", "()Lkotlinx/coroutines/flow/StateFlow;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "root", "Lcom/mibot/cap/phone/setup/RootControl;", "getRoot", "()Lcom/mibot/cap/phone/setup/RootControl;", "platform", "Lcom/mibot/cap/phone/setup/BuiltinShellManager$AndroidPlatform;", "getPlatform", "()Lcom/mibot/cap/phone/setup/BuiltinShellManager$AndroidPlatform;", "platform$delegate", "Lkotlin/Lazy;", "value", "Lcom/mibot/core/adb/ConnectCandidates;", "lastConnectCandidates", "getLastConnectCandidates", "()Lcom/mibot/core/adb/ConnectCandidates;", "", "lastHelperLaunchStage", "getLastHelperLaunchStage", "()Ljava/lang/String;", "wirelessAutoOn", "Lcom/mibot/core/shell/WirelessDebuggingAutoOn;", "getWirelessAutoOn", "()Lcom/mibot/core/shell/WirelessDebuggingAutoOn;", "wirelessAutoOn$delegate", "engine", "Lcom/mibot/core/shell/BuiltinShellEngine;", "getEngine", "()Lcom/mibot/core/shell/BuiltinShellEngine;", "engine$delegate", "commandRunner", "Lcom/mibot/core/shell/ShellCommandRunner;", "getCommandRunner", "()Lcom/mibot/core/shell/ShellCommandRunner;", "usbScript", "Lcom/mibot/cap/phone/setup/UsbStartScript;", "getUsbScript", "()Lcom/mibot/cap/phone/setup/UsbStartScript;", "launchHelperViaShizuku", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchHelperViaShizukuDetailed", "Lcom/mibot/cap/phone/setup/BuiltinShellManager$HelperLaunchResult;", "deadlineMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "probeHelperFailure", "Lkotlin/Pair;", "viaSu", "shizukuNewProcess", "Ljava/lang/Process;", "cmd", "", "([Ljava/lang/String;)Ljava/lang/Process;", "onDaemon", "Lkotlin/Result;", ExifInterface.GPS_DIRECTION_TRUE, "timeoutMs", "block", "onDaemon-gIAlu-s", "(JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "shQuote", "s", "need", "", "connectWithPort", "port", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", RootControl.KEY_START, "HelperLaunchResult", "AndroidPlatform", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BuiltinShellManager {
    private static final long HANDOFF_WAIT_MS = 15000;
    private static final String LOCALHOST = "127.0.0.1";
    public static final int MIN_SDK = 31;
    private static final String PAIRING_TAG = "MikaPairing";
    private static final String PORT_RANGE_FILE = "/proc/sys/net/ipv4/ip_local_port_range";
    private static final String PREFS = "builtin_shell";
    private static final long ROOT_ASK_MS = 45000;
    private static final String TLS_PORT_PROPERTY = "service.adb.tls.port";
    private final MutableStateFlow<Boolean> _scanningPorts;
    private final Context app;
    private final ShellCommandRunner commandRunner;
    private final Function0<RecoveryConsent> consent;

    /* JADX INFO: renamed from: engine$delegate, reason: from kotlin metadata */
    private final Lazy engine;
    private final HelperHub hub;
    private volatile ConnectCandidates lastConnectCandidates;
    private volatile String lastHelperLaunchStage;

    /* JADX INFO: renamed from: platform$delegate, reason: from kotlin metadata */
    private final Lazy platform;
    private final RootControl root;
    private final StateFlow<Boolean> scanningPorts;
    private final CoroutineScope scope;
    private boolean started;
    private final UsbStartScript usbScript;

    /* JADX INFO: renamed from: wirelessAutoOn$delegate, reason: from kotlin metadata */
    private final Lazy wirelessAutoOn;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizuku$1, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellManager", f = "BuiltinShellManager.kt", i = {}, l = {129}, m = "launchHelperViaShizuku", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BuiltinShellManager.this.launchHelperViaShizuku(this);
        }
    }

    public BuiltinShellManager(Context context, HelperHub hub, Function0<RecoveryConsent> consent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hub, "hub");
        Intrinsics.checkNotNullParameter(consent, "consent");
        this.hub = hub;
        this.consent = consent;
        this.app = context.getApplicationContext();
        this._scanningPorts = StateFlowKt.MutableStateFlow(false);
        this.scanningPorts = FlowKt.asStateFlow(this._scanningPorts);
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        this.root = new RootControl(app, this.scope, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.root$lambda$0(this.f$0);
            }
        });
        this.platform = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.platform_delegate$lambda$4(this.f$0);
            }
        });
        this.wirelessAutoOn = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.wirelessAutoOn_delegate$lambda$8(this.f$0);
            }
        });
        this.engine = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BuiltinShellManager.engine_delegate$lambda$9(this.f$0);
            }
        });
        this.commandRunner = new ShellCommandRunner() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$commandRunner$1

            /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellManager$commandRunner$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: BuiltinShellManager.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellManager$commandRunner$1$1", f = "BuiltinShellManager.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
                final /* synthetic */ String $command;
                int label;
                final /* synthetic */ BuiltinShellManager this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(BuiltinShellManager builtinShellManager, String str, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = builtinShellManager;
                    this.$command = str;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$command, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object $result) throws RemoteException {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            IMikaShell it = this.this$0.hub.getShell().getValue();
                            if (it != null) {
                                Bundle bundleRunCommand = it.runCommand(this.$command);
                                String string = bundleRunCommand != null ? bundleRunCommand.getString("output") : null;
                                if (string == null) {
                                    string = "";
                                }
                                if (string != null) {
                                    return string;
                                }
                            }
                            this.label = 1;
                            Object objConnect$default = BuiltinShellManager.AndroidPlatform.connect$default(this.this$0.getPlatform(), null, this, 1, null);
                            if (objConnect$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objConnect$default;
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Closeable closeable = (Closeable) $result;
                    try {
                        String text = ((AdbConnection) closeable).exec(this.$command).readText();
                        CloseableKt.closeFinally(closeable, null);
                        return text;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th2;
                        }
                    }
                }
            }

            @Override // com.mibot.core.shell.ShellCommandRunner
            public final Object exec(String command, Continuation<? super String> continuation) {
                return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.this$0, command, null), continuation);
            }
        };
        Context app2 = this.app;
        Intrinsics.checkNotNullExpressionValue(app2, "app");
        this.usbScript = new UsbStartScript(app2, this.hub);
    }

    public final StateFlow<Boolean> getScanningPorts() {
        return this.scanningPorts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit root$lambda$0(BuiltinShellManager this$0) {
        this$0.getEngine().rootChanged();
        return Unit.INSTANCE;
    }

    public final RootControl getRoot() {
        return this.root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AndroidPlatform getPlatform() {
        return (AndroidPlatform) this.platform.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AndroidPlatform platform_delegate$lambda$4(final BuiltinShellManager this$0) {
        Context app = this$0.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return new AndroidPlatform(app, this$0.hub, this$0.root, new Function1() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BuiltinShellManager.platform_delegate$lambda$4$lambda$1(this.f$0, (ConnectCandidates) obj);
            }
        }, new Function1() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BuiltinShellManager.platform_delegate$lambda$4$lambda$2(this.f$0, ((Boolean) obj).booleanValue());
            }
        }, new Function1() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BuiltinShellManager.platform_delegate$lambda$4$lambda$3(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit platform_delegate$lambda$4$lambda$1(BuiltinShellManager this$0, ConnectCandidates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.lastConnectCandidates = it;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit platform_delegate$lambda$4$lambda$2(BuiltinShellManager this$0, boolean it) {
        this$0._scanningPorts.setValue(Boolean.valueOf(it));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit platform_delegate$lambda$4$lambda$3(BuiltinShellManager this$0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.lastHelperLaunchStage = it;
        return Unit.INSTANCE;
    }

    public final ConnectCandidates getLastConnectCandidates() {
        return this.lastConnectCandidates;
    }

    public final String getLastHelperLaunchStage() {
        return this.lastHelperLaunchStage;
    }

    public final WirelessDebuggingAutoOn getWirelessAutoOn() {
        return (WirelessDebuggingAutoOn) this.wirelessAutoOn.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WirelessDebuggingAutoOn wirelessAutoOn_delegate$lambda$8(final BuiltinShellManager this$0) {
        return new WirelessDebuggingAutoOn(new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BuiltinShellManager.wirelessAutoOn_delegate$lambda$8$lambda$5(this.f$0));
            }
        }, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BuiltinShellManager.wirelessAutoOn_delegate$lambda$8$lambda$6(this.f$0));
            }
        }, new BuiltinShellManager$wirelessAutoOn$2$3(this$0.getPlatform()), new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BuiltinShellManager.wirelessAutoOn_delegate$lambda$8$lambda$7(this.f$0));
            }
        }, null, 0L, 0L, 112, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wirelessAutoOn_delegate$lambda$8$lambda$5(BuiltinShellManager this$0) {
        return this$0.consent.invoke().wants(RecoveryCapability.AutoWirelessDebugging);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wirelessAutoOn_delegate$lambda$8$lambda$6(BuiltinShellManager this$0) {
        return this$0.app.checkSelfPermission(PermissionCommands.WRITE_SECURE_SETTINGS) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean wirelessAutoOn_delegate$lambda$8$lambda$7(BuiltinShellManager this$0) {
        DeveloperSettings developerSettings = DeveloperSettings.INSTANCE;
        ContentResolver contentResolver = this$0.app.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return developerSettings.turnOnWirelessDebugging(contentResolver);
    }

    public final BuiltinShellEngine getEngine() {
        return (BuiltinShellEngine) this.engine.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BuiltinShellEngine engine_delegate$lambda$9(BuiltinShellManager this$0) {
        return new BuiltinShellEngine(this$0.getPlatform(), this$0.hub.getShell(), this$0.scope, Dispatchers.getIO(), null, 0L, 0L, 0L, 0L, this$0.getWirelessAutoOn(), 496, null);
    }

    public final ShellCommandRunner getCommandRunner() {
        return this.commandRunner;
    }

    public final UsbStartScript getUsbScript() {
        return this.usbScript;
    }

    /* JADX INFO: compiled from: BuiltinShellManager.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/mibot/cap/phone/setup/BuiltinShellManager$HelperLaunchResult;", "", "ok", "", HelperHandoff.KEY_REASON, "", "stage", "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getOk", "()Z", "getReason", "()Ljava/lang/String;", "getStage", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HelperLaunchResult {
        public static final int $stable = 0;
        private final boolean ok;
        private final String reason;
        private final String stage;

        public static /* synthetic */ HelperLaunchResult copy$default(HelperLaunchResult helperLaunchResult, boolean z, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = helperLaunchResult.ok;
            }
            if ((i & 2) != 0) {
                str = helperLaunchResult.reason;
            }
            if ((i & 4) != 0) {
                str2 = helperLaunchResult.stage;
            }
            return helperLaunchResult.copy(z, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getOk() {
            return this.ok;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStage() {
            return this.stage;
        }

        public final HelperLaunchResult copy(boolean ok, String reason, String stage) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(stage, "stage");
            return new HelperLaunchResult(ok, reason, stage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HelperLaunchResult)) {
                return false;
            }
            HelperLaunchResult helperLaunchResult = (HelperLaunchResult) other;
            return this.ok == helperLaunchResult.ok && Intrinsics.areEqual(this.reason, helperLaunchResult.reason) && Intrinsics.areEqual(this.stage, helperLaunchResult.stage);
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.ok) * 31) + this.reason.hashCode()) * 31) + this.stage.hashCode();
        }

        public String toString() {
            return "HelperLaunchResult(ok=" + this.ok + ", reason=" + this.reason + ", stage=" + this.stage + ")";
        }

        public HelperLaunchResult(boolean ok, String reason, String stage) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(stage, "stage");
            this.ok = ok;
            this.reason = reason;
            this.stage = stage;
        }

        public final boolean getOk() {
            return this.ok;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getStage() {
            return this.stage;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object launchHelperViaShizuku(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objLaunchHelperViaShizukuDetailed$default;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                anonymousClass1.label = 1;
                objLaunchHelperViaShizukuDetailed$default = launchHelperViaShizukuDetailed$default(this, 0L, anonymousClass1, 1, null);
                if (objLaunchHelperViaShizukuDetailed$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objLaunchHelperViaShizukuDetailed$default = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boxing.boxBoolean(((HelperLaunchResult) objLaunchHelperViaShizukuDetailed$default).getOk());
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2, reason: invalid class name */
    /* JADX INFO: compiled from: BuiltinShellManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/cap/phone/setup/BuiltinShellManager$HelperLaunchResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2", f = "BuiltinShellManager.kt", i = {0, 0, 0, 0, 0, 0}, l = {200}, m = "invokeSuspend", n = {"$this$withContext", ResourceWatermark.WATERMARK_DIR, PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "stdin", "t0", "serverUid"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "I$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HelperLaunchResult>, Object> {
        final /* synthetic */ long $deadlineMs;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(long j, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$deadlineMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BuiltinShellManager.this.new AnonymousClass2(this.$deadlineMs, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HelperLaunchResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:110:0x03e1  */
        /* JADX WARN: Code duplicated, block: B:111:0x03e3  */
        /* JADX WARN: Code duplicated, block: B:113:0x03e6  */
        /* JADX WARN: Code duplicated, block: B:117:0x03ed  */
        /* JADX WARN: Code duplicated, block: B:122:0x042c A[Catch: all -> 0x04c7, TRY_LEAVE, TryCatch #3 {all -> 0x04c7, blocks: (B:120:0x0405, B:122:0x042c, B:126:0x044f, B:128:0x045b, B:131:0x0497, B:135:0x049e), top: B:163:0x0405 }] */
        /* JADX WARN: Code duplicated, block: B:125:0x044e  */
        /* JADX WARN: Code duplicated, block: B:128:0x045b A[Catch: all -> 0x04c7, TRY_LEAVE, TryCatch #3 {all -> 0x04c7, blocks: (B:120:0x0405, B:122:0x042c, B:126:0x044f, B:128:0x045b, B:131:0x0497, B:135:0x049e), top: B:163:0x0405 }] */
        /* JADX WARN: Code duplicated, block: B:131:0x0497 A[Catch: all -> 0x04c7, TRY_ENTER, TryCatch #3 {all -> 0x04c7, blocks: (B:120:0x0405, B:122:0x042c, B:126:0x044f, B:128:0x045b, B:131:0x0497, B:135:0x049e), top: B:163:0x0405 }] */
        /* JADX WARN: Code duplicated, block: B:133:0x049b  */
        /* JADX WARN: Code duplicated, block: B:134:0x049d  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            final CoroutineScope $this$withContext;
            Object objM13175constructorimpl;
            Object objM13175constructorimpl2;
            Object objM13175constructorimpl3;
            Object objM13175constructorimpl4;
            Object objM13175constructorimpl5;
            final Ref.ObjectRef stdin;
            final Process p;
            String str;
            Object $result2;
            Object $result3;
            int serverUid;
            OmegaDiagLog diag;
            long t0;
            boolean got;
            String str2;
            String rejected;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$withContext = (CoroutineScope) this.L$0;
                    OmegaDiagLog diag2 = OmegaDiagLog.INSTANCE;
                    Context context = BuiltinShellManager.this.app;
                    Intrinsics.checkNotNullExpressionValue(context, "access$getApp$p(...)");
                    diag2.init(context);
                    if (BuiltinShellManager.this.hub.getShell().getValue() != null) {
                        return new HelperLaunchResult(true, "", "already_running");
                    }
                    long t1 = SystemClock.elapsedRealtime();
                    diag2.log("helper", "launch via Shizuku: sdk=" + Build.VERSION.SDK_INT + " appUid=" + Process.myUid() + " apk=" + BuiltinShellManager.this.app.getApplicationInfo().sourceDir);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(Boxing.boxBoolean(Shizuku.pingBinder()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = boolBoxBoolean;
                    }
                    boolean ping = ((Boolean) objM13175constructorimpl).booleanValue();
                    if (!ping) {
                        return invokeSuspend$fail$default(BuiltinShellManager.this, diag2, "no_binder", "Shizuku 没有在运行：打开 Shizuku 应用，用无线调试重新启动它", null, 16, null);
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(Boxing.boxBoolean(Shizuku.checkSelfPermission() == 0));
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                    }
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                        objM13175constructorimpl2 = boolBoxBoolean2;
                    }
                    boolean perm = ((Boolean) objM13175constructorimpl2).booleanValue();
                    if (!perm) {
                        return invokeSuspend$fail$default(BuiltinShellManager.this, diag2, "no_permission", "Omega 还没有获得 Shizuku 授权", null, 16, null);
                    }
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(Boxing.boxInt(Shizuku.getUid()));
                    } catch (Throwable th3) {
                        Result.Companion companion6 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                    }
                    Integer numBoxInt = Boxing.boxInt(-1);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                        objM13175constructorimpl3 = numBoxInt;
                    }
                    int serverUid2 = ((Number) objM13175constructorimpl3).intValue();
                    try {
                        Result.Companion companion7 = Result.INSTANCE;
                        objM13175constructorimpl4 = Result.m13175constructorimpl(Boxing.boxInt(Shizuku.getVersion()));
                    } catch (Throwable th4) {
                        Result.Companion companion8 = Result.INSTANCE;
                        objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                    }
                    Integer numBoxInt2 = Boxing.boxInt(-1);
                    if (Result.m13181isFailureimpl(objM13175constructorimpl4)) {
                        objM13175constructorimpl4 = numBoxInt2;
                    }
                    int serverVer = ((Number) objM13175constructorimpl4).intValue();
                    diag2.log("helper", "shizuku server uid=" + serverUid2 + " version=" + serverVer);
                    if (serverUid2 == 0) {
                        diag2.log("helper", "Shizuku runs as root; will wrap the launch in su 2000");
                    } else if (serverUid2 != -1 && serverUid2 != 2000) {
                        return invokeSuspend$fail$default(BuiltinShellManager.this, diag2, "server_uid", "Shizuku 以 uid " + serverUid2 + " 运行，手机助手需要 adb（shell，uid 2000）模式的 Shizuku", null, 16, null);
                    }
                    BuiltinShellManager builtinShellManager = BuiltinShellManager.this;
                    try {
                        Result.Companion companion9 = Result.INSTANCE;
                        Context context2 = builtinShellManager.app;
                        Intrinsics.checkNotNullExpressionValue(context2, "access$getApp$p(...)");
                        objM13175constructorimpl5 = Result.m13175constructorimpl(UsbStartScriptKt.ownCertPin(context2));
                    } catch (Throwable th5) {
                        Result.Companion companion10 = Result.INSTANCE;
                        objM13175constructorimpl5 = Result.m13175constructorimpl(ResultKt.createFailure(th5));
                    }
                    BuiltinShellManager builtinShellManager2 = BuiltinShellManager.this;
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl5);
                    if (it != null) {
                        return invokeSuspend$fail$default(builtinShellManager2, diag2, "cert", "读不到 Omega 自己的签名证书：" + it.getMessage(), null, 16, null);
                    }
                    String pin = (String) objM13175constructorimpl5;
                    HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
                    String sourceDir = BuiltinShellManager.this.app.getApplicationInfo().sourceDir;
                    Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
                    String packageName = BuiltinShellManager.this.app.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    final String inner = helperHandoff.rootCommand(sourceDir, packageName, Process.myUid(), pin);
                    if (serverUid2 == 0) {
                        inner = "su 2000 -c " + BuiltinShellManager.this.shQuote(inner);
                    }
                    BuiltinShellManager.this.lastHelperLaunchStage = "shizuku_spawning";
                    BuiltinShellManager builtinShellManager3 = BuiltinShellManager.this;
                    final BuiltinShellManager builtinShellManager4 = BuiltinShellManager.this;
                    Object objM8573onDaemongIAlus = builtinShellManager3.m8573onDaemongIAlus(2500L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$6(builtinShellManager4, inner);
                        }
                    });
                    BuiltinShellManager builtinShellManager5 = BuiltinShellManager.this;
                    Throwable it2 = Result.m13178exceptionOrNullimpl(objM8573onDaemongIAlus);
                    if (it2 != null) {
                        String simpleName = it2.getClass().getSimpleName();
                        String message = it2.getMessage();
                        if (message == null) {
                            message = "超时";
                        }
                        return invokeSuspend$fail$default(builtinShellManager5, diag2, "spawn", "Shizuku 没能启动进程（" + simpleName + "：" + message + "）。请把 Shizuku 更新到 13 以上", null, 16, null);
                    }
                    final Process p2 = (Process) objM8573onDaemongIAlus;
                    IMikaShell before = BuiltinShellManager.this.hub.getShell().getValue();
                    stdin = new Ref.ObjectRef();
                    try {
                        BuiltinShellManager.this.lastHelperLaunchStage = "shizuku_reading_uid";
                        str = "";
                        Object objM8573onDaemongIAlus2 = BuiltinShellManager.this.m8573onDaemongIAlus(Math.min(4000L, RangesKt.coerceAtLeast(invokeSuspend$left(this.$deadlineMs, t1), 500L)), new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$8(p2);
                            }
                        });
                        if (Result.m13181isFailureimpl(objM8573onDaemongIAlus2)) {
                            objM8573onDaemongIAlus2 = null;
                        }
                        Integer uid = (Integer) objM8573onDaemongIAlus2;
                        diag2.log("helper", "shell uid read: " + uid + " (" + (SystemClock.elapsedRealtime() - t1) + " ms)");
                        if (uid == null) {
                            Object objM8573onDaemongIAlus3 = BuiltinShellManager.this.m8573onDaemongIAlus(800L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$9(p2);
                                }
                            });
                            String str3 = (String) (Result.m13181isFailureimpl(objM8573onDaemongIAlus3) ? null : objM8573onDaemongIAlus3);
                            String err = str3 == null ? str : str3;
                            HelperLaunchResult helperLaunchResultInvokeSuspend$fail = invokeSuspend$fail(BuiltinShellManager.this, diag2, "uid_timeout", serverUid2 == 0 ? "Shizuku 是 root 模式，但 su 2000 没有响应" : "Shizuku 起的 shell 没有回应（4 秒内没读到 uid）", err);
                            final OutputStream o = (OutputStream) stdin.element;
                            BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o, p2);
                                }
                            });
                            return helperLaunchResultInvokeSuspend$fail;
                        }
                        if (uid.intValue() != 2000) {
                            HelperLaunchResult helperLaunchResultInvokeSuspend$fail$default = invokeSuspend$fail$default(BuiltinShellManager.this, diag2, "wrong_uid", "Shizuku 的进程身份是 uid " + uid + "，手机助手只接受 shell（uid 2000）。请用无线调试（adb）方式启动 Shizuku", null, 16, null);
                            final OutputStream o2 = (OutputStream) stdin.element;
                            BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o2, p2);
                                }
                            });
                            return helperLaunchResultInvokeSuspend$fail$default;
                        }
                        BuiltinShellManager.this.lastHelperLaunchStage = "shizuku_writing_nonce";
                        final byte[] nonceLine = HelperHandoff.INSTANCE.stdinLine(BuiltinShellManager.this.hub.issueLaunchNonce());
                        Object objM8573onDaemongIAlus4 = BuiltinShellManager.this.m8573onDaemongIAlus(1500L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$10(p2, nonceLine, stdin);
                            }
                        });
                        BuiltinShellManager builtinShellManager6 = BuiltinShellManager.this;
                        Throwable it3 = Result.m13178exceptionOrNullimpl(objM8573onDaemongIAlus4);
                        if (it3 != null) {
                            HelperLaunchResult helperLaunchResultInvokeSuspend$fail$default2 = invokeSuspend$fail$default(builtinShellManager6, diag2, HelperHandoff.KEY_NONCE, "没能把启动口令交给助手：" + it3.getMessage(), null, 16, null);
                            final OutputStream o3 = (OutputStream) stdin.element;
                            BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o3, p2);
                                }
                            });
                            return helperLaunchResultInvokeSuspend$fail$default2;
                        }
                        BuiltinShellManager.this.lastHelperLaunchStage = "shizuku_waiting_handoff";
                        long wait = RangesKt.coerceAtLeast(invokeSuspend$left(this.$deadlineMs, t1), 1000L);
                        this.L$0 = $this$withContext;
                        this.L$1 = diag2;
                        this.L$2 = p2;
                        this.L$3 = stdin;
                        this.J$0 = t1;
                        this.I$0 = serverUid2;
                        this.label = 1;
                        Object objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(wait, new BuiltinShellManager$launchHelperViaShizukuDetailed$2$got$1(BuiltinShellManager.this, before, null), this);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $result3 = objWithTimeoutOrNull;
                        serverUid = serverUid2;
                        p = p2;
                        diag = diag2;
                        t0 = t1;
                        if ($result3 != null) {
                            got = true;
                        } else {
                            got = false;
                        }
                        if (got) {
                            str2 = "received";
                        } else {
                            str2 = "timeout";
                        }
                        try {
                            try {
                                diag.log("helper", "handoff " + str2 + " after " + (SystemClock.elapsedRealtime() - t0) + " ms, lastRejection=" + BuiltinShellManager.this.hub.getLastHandoffRejection());
                                if (got) {
                                    BuiltinShellManager.this.lastHelperLaunchStage = "shizuku_handoff_received";
                                    HelperLaunchResult helperLaunchResult = new HelperLaunchResult(true, str, "handoff_received");
                                    final OutputStream o4 = (OutputStream) stdin.element;
                                    BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o4, p);
                                        }
                                    });
                                    return helperLaunchResult;
                                }
                                rejected = BuiltinShellManager.this.hub.getLastHandoffRejection();
                                if (rejected != null) {
                                    HelperLaunchResult helperLaunchResultInvokeSuspend$fail$default3 = invokeSuspend$fail$default(BuiltinShellManager.this, diag, "rejected", "助手启动了，但交接被拒绝（" + rejected + "）。重开 Omega 后再试一次", null, 16, null);
                                    final OutputStream o5 = (OutputStream) stdin.element;
                                    BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o5, p);
                                        }
                                    });
                                    return helperLaunchResultInvokeSuspend$fail$default3;
                                }
                                BuiltinShellManager builtinShellManager7 = BuiltinShellManager.this;
                                if (serverUid == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Pair probe = builtinShellManager7.probeHelperFailure(z);
                                HelperLaunchResult helperLaunchResultInvokeSuspend$fail2 = invokeSuspend$fail(BuiltinShellManager.this, diag, "handoff_timeout", (String) probe.getFirst(), (String) probe.getSecond());
                                final OutputStream o6 = (OutputStream) stdin.element;
                                BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o6, p);
                                    }
                                });
                                return helperLaunchResultInvokeSuspend$fail2;
                            } catch (Throwable th6) {
                                th = th6;
                                final OutputStream o7 = (OutputStream) stdin.element;
                                BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o7, p);
                                    }
                                });
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            final OutputStream o8 = (OutputStream) stdin.element;
                            BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o8, p);
                                }
                            });
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        p = p2;
                        final OutputStream o9 = (OutputStream) stdin.element;
                        BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o9, p);
                            }
                        });
                        throw th;
                    }
                    break;
                    break;
                    break;
                case 1:
                    $result3 = $result;
                    serverUid = this.I$0;
                    t0 = this.J$0;
                    stdin = (Ref.ObjectRef) this.L$3;
                    p = (Process) this.L$2;
                    diag = (OmegaDiagLog) this.L$1;
                    $this$withContext = (CoroutineScope) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result3);
                        str = "";
                        $result2 = $result3;
                        if ($result3 != null) {
                            got = true;
                        } else {
                            got = false;
                        }
                        if (got) {
                            str2 = "received";
                        } else {
                            str2 = "timeout";
                        }
                        diag.log("helper", "handoff " + str2 + " after " + (SystemClock.elapsedRealtime() - t0) + " ms, lastRejection=" + BuiltinShellManager.this.hub.getLastHandoffRejection());
                        if (got) {
                            BuiltinShellManager.this.lastHelperLaunchStage = "shizuku_handoff_received";
                            HelperLaunchResult helperLaunchResult2 = new HelperLaunchResult(true, str, "handoff_received");
                            final OutputStream o10 = (OutputStream) stdin.element;
                            BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o10, p);
                                }
                            });
                            return helperLaunchResult2;
                        }
                        rejected = BuiltinShellManager.this.hub.getLastHandoffRejection();
                        if (rejected != null) {
                            HelperLaunchResult helperLaunchResultInvokeSuspend$fail$default4 = invokeSuspend$fail$default(BuiltinShellManager.this, diag, "rejected", "助手启动了，但交接被拒绝（" + rejected + "）。重开 Omega 后再试一次", null, 16, null);
                            final OutputStream o11 = (OutputStream) stdin.element;
                            BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o11, p);
                                }
                            });
                            return helperLaunchResultInvokeSuspend$fail$default4;
                        }
                        BuiltinShellManager builtinShellManager8 = BuiltinShellManager.this;
                        if (serverUid == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Pair probe2 = builtinShellManager8.probeHelperFailure(z);
                        HelperLaunchResult helperLaunchResultInvokeSuspend$fail3 = invokeSuspend$fail(BuiltinShellManager.this, diag, "handoff_timeout", (String) probe2.getFirst(), (String) probe2.getSecond());
                        final OutputStream o12 = (OutputStream) stdin.element;
                        BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o12, p);
                            }
                        });
                        return helperLaunchResultInvokeSuspend$fail3;
                    } catch (Throwable th9) {
                        th = th9;
                        final OutputStream o13 = (OutputStream) stdin.element;
                        BuiltinShellManager.this.m8573onDaemongIAlus(1000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$launchHelperViaShizukuDetailed$2$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return BuiltinShellManager.AnonymousClass2.invokeSuspend$lambda$14($this$withContext, o13, p);
                            }
                        });
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        private static final long invokeSuspend$left(long $deadlineMs, long t0) {
            return $deadlineMs - (SystemClock.elapsedRealtime() - t0);
        }

        static /* synthetic */ HelperLaunchResult invokeSuspend$fail$default(BuiltinShellManager builtinShellManager, OmegaDiagLog omegaDiagLog, String str, String str2, String str3, int i, Object obj) {
            if ((i & 16) != 0) {
                str3 = "";
            }
            return invokeSuspend$fail(builtinShellManager, omegaDiagLog, str, str2, str3);
        }

        private static final HelperLaunchResult invokeSuspend$fail(BuiltinShellManager this$0, OmegaDiagLog diag, String stage, String reason, String extra) {
            this$0.lastHelperLaunchStage = "shizuku_" + stage;
            diag.log("helper", StringsKt.trim((CharSequence) ("FAIL stage=" + stage + " reason=" + reason + StringUtils.SPACE + StringsKt.take(extra, 1500))).toString());
            return new HelperLaunchResult(false, reason, stage);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Process invokeSuspend$lambda$6(BuiltinShellManager this$0, String $command) {
            return this$0.shizukuNewProcess(new String[]{"sh", "-c", $command});
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer invokeSuspend$lambda$8(Process $p) {
            return RootShell.INSTANCE.readUid($p, 3800L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String invokeSuspend$lambda$9(Process $p) {
            InputStream errorStream = $p.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            Reader inputStreamReader = new InputStreamReader(errorStream, Charsets.UTF_8);
            return TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.io.OutputStream] */
        public static final Unit invokeSuspend$lambda$10(Process $p, byte[] $nonceLine, Ref.ObjectRef $stdin) throws IOException {
            ?? outputStream = $p.getOutputStream();
            outputStream.write($nonceLine);
            outputStream.flush();
            $stdin.element = outputStream;
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$14(CoroutineScope $$this$withContext, OutputStream $o, Process $p) {
            Unit unit;
            try {
                Result.Companion companion = Result.INSTANCE;
                if ($o != null) {
                    $o.close();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m13175constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            try {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m13175constructorimpl(Boolean.valueOf($p.waitFor(300L, TimeUnit.MILLISECONDS)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            return Unit.INSTANCE;
        }
    }

    public static /* synthetic */ Object launchHelperViaShizukuDetailed$default(BuiltinShellManager builtinShellManager, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 8000;
        }
        return builtinShellManager.launchHelperViaShizukuDetailed(j, continuation);
    }

    public final Object launchHelperViaShizukuDetailed(long deadlineMs, Continuation<? super HelperLaunchResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(deadlineMs, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, String> probeHelperFailure(boolean viaSu) {
        Object objM13175constructorimpl;
        String reason;
        String strRemovePrefix;
        String apk = this.app.getApplicationInfo().sourceDir;
        Intrinsics.checkNotNull(apk);
        String script = "echo selinux=$(getenforce 2>&1); id; ls -l " + shQuote(apk) + " 2>&1; CLASSPATH=" + shQuote(apk) + " app_process /system/bin com.mibot.shell.HelperMain </dev/null 2>&1 | head -n 12; echo exit=$?";
        final String cmd = viaSu ? "su 2000 -c " + shQuote(script) : script;
        try {
            Result.Companion companion = Result.INSTANCE;
            final BuiltinShellManager $this$probeHelperFailure_u24lambda_u2412 = this;
            Object objM8573onDaemongIAlus = $this$probeHelperFailure_u24lambda_u2412.m8573onDaemongIAlus(3000L, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BuiltinShellManager.probeHelperFailure$lambda$12$lambda$11(this.f$0, cmd);
                }
            });
            ResultKt.throwOnFailure(objM8573onDaemongIAlus);
            objM13175constructorimpl = Result.m13175constructorimpl((String) objM8573onDaemongIAlus);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            objM13175constructorimpl = "probe failed: " + it.getClass().getSimpleName() + StringUtils.SPACE + it.getMessage();
        }
        String out = (String) objM13175constructorimpl;
        OmegaDiagLog.INSTANCE.log("helper", "probe output:\n" + out);
        Object obj = null;
        if (StringsKt.contains$default((CharSequence) out, (CharSequence) "ClassNotFoundException", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) out, (CharSequence) "NoClassDefFoundError", false, 2, (Object) null)) {
            reason = "手机助手的入口类加载失败（ClassNotFound）。这是安装包问题，请更新 Omega";
        } else if (StringsKt.contains$default((CharSequence) out, (CharSequence) "No such file", false, 2, (Object) null) || (StringsKt.contains$default((CharSequence) out, (CharSequence) "Permission denied", false, 2, (Object) null) && StringsKt.contains$default((CharSequence) out, (CharSequence) apk, false, 2, (Object) null))) {
            reason = "shell 读不到 Omega 的安装包（" + StringsKt.substringAfterLast$default(apk, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null) + "），请重新安装 Omega 后再试";
        } else if (!StringsKt.contains$default((CharSequence) out, (CharSequence) "avc:", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) out, (CharSequence) "Permission denied", false, 2, (Object) null)) {
            reason = StringsKt.startsWith$default(out, "probe failed", false, 2, (Object) null) ? "手机助手 10 秒内没有回连，诊断进程也没能运行" : "手机助手 10 秒内没有回连 Omega。可在 设置 → 诊断日志 导出详情";
        } else {
            for (Object element$iv : StringsKt.lineSequence(out)) {
                if (StringsKt.startsWith$default((String) element$iv, "selinux=", false, 2, (Object) null)) {
                    obj = element$iv;
                    break;
                }
            }
            String str = (String) obj;
            if (str == null || (strRemovePrefix = StringsKt.removePrefix(str, (CharSequence) "selinux=")) == null) {
                strRemovePrefix = "未知模式";
            }
            reason = "系统 SELinux 拦下了手机助手（" + strRemovePrefix + "）";
        }
        return TuplesKt.to(reason, out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String probeHelperFailure$lambda$12$lambda$11(BuiltinShellManager $this_runCatching, String $cmd) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Process p = $this_runCatching.shizukuNewProcess(new String[]{"sh", "-c", $cmd});
        InputStream inputStream = p.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
        Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
        String text = TextStreamsKt.readText(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192));
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m13175constructorimpl(Boolean.valueOf(p.waitFor(200L, TimeUnit.MILLISECONDS)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return text;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Process shizukuNewProcess(String[] cmd) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method m = Shizuku.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
        m.setAccessible(true);
        Object objInvoke = m.invoke(null, cmd, null, null);
        Process process = objInvoke instanceof Process ? (Process) objInvoke : null;
        if (process != null) {
            return process;
        }
        throw new IllegalStateException("newProcess returned null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onDaemon-gIAlu-s, reason: not valid java name */
    public final <T> Object m8573onDaemongIAlus(long timeoutMs, Function0<? extends T> block) throws Throwable {
        try {
            Result.Companion companion = Result.INSTANCE;
            BuiltinShellManager builtinShellManager = this;
            try {
                return Result.m13175constructorimpl(RootShell.INSTANCE.onThread(block).get(timeoutMs, TimeUnit.MILLISECONDS));
            } catch (ExecutionException e) {
                Throwable c = e.getCause();
                if (c instanceof InvocationTargetException) {
                    Throwable targetException = ((InvocationTargetException) c).getTargetException();
                    if (targetException != null) {
                        throw targetException;
                    }
                } else if (c == null) {
                    throw e;
                }
                throw c;
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String shQuote(String s) {
        return "'" + StringsKt.replace$default(s, "'", "'\\''", false, 4, (Object) null) + "'";
    }

    public final void need() {
        getEngine().need();
        this.usbScript.refresh();
    }

    public final Object connectWithPort(int port, Continuation<? super Unit> continuation) {
        getPlatform().getManualPort().set(Boxing.boxInt(port));
        Object objRetry = getEngine().retry(continuation);
        return objRetry == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRetry : Unit.INSTANCE;
    }

    public final synchronized void start() {
        if (!this.started && Build.VERSION.SDK_INT >= 31) {
            this.started = true;
            this.usbScript.start();
            this.root.refresh();
            final BuiltinShellEngine e = getEngine();
            this.app.getContentResolver().registerContentObserver(DeveloperSettings.INSTANCE.getWirelessDebuggingUri(), false, new ContentObserver(new Handler(Looper.getMainLooper())) { // from class: com.mibot.cap.phone.setup.BuiltinShellManager.start.1
                @Override // android.database.ContentObserver
                public void onChange(boolean selfChange) {
                    e.wirelessDebuggingChanged();
                }
            });
            try {
                Result.Companion companion = Result.INSTANCE;
                BuiltinShellManager $this$start_u24lambda_u2416 = this;
                ((ConnectivityManager) $this$start_u24lambda_u2416.app.getSystemService(ConnectivityManager.class)).registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).removeCapability(12).build(), new ConnectivityManager.NetworkCallback() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$start$2$1
                    @Override // android.net.ConnectivityManager.NetworkCallback
                    public void onAvailable(Network network) {
                        Intrinsics.checkNotNullParameter(network, "network");
                        e.wifiAvailable();
                    }
                });
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            e.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BuiltinShellManager.kt */
    @Metadata(d1 = {"\u0000\u008d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006*\u0001 \b\u0002\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\"\u001a\u00020\rH\u0016J\u0010\u0010#\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\rH\u0016J\b\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020\rH\u0016J\u0010\u0010*\u001a\u0004\u0018\u00010(H\u0096@¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\rH\u0016J\u0010\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\rH\u0016J\u000f\u0010/\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0002\u00100J\b\u00101\u001a\u00020\rH\u0016J\u0018\u00102\u001a\u0004\u0018\u00010\u00142\u0006\u00103\u001a\u000204H\u0096@¢\u0006\u0002\u00105J\u0018\u00106\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u00142\u0006\u00108\u001a\u00020\u000fH\u0016J\u000e\u00109\u001a\u00020\u000bH\u0096@¢\u0006\u0002\u0010+J\u0018\u0010:\u001a\u00020;2\b\b\u0002\u0010<\u001a\u00020=H\u0086@¢\u0006\u0002\u0010>J\u000e\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000f0@H\u0002J\n\u0010A\u001a\u0004\u0018\u00010\u000fH\u0002J\b\u0010B\u001a\u00020\u000bH\u0016J\b\u0010C\u001a\u00020\u000bH\u0016J\u000f\u0010D\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0002\u0010ER\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0019\u001a\n \u001b*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!¨\u0006F"}, d2 = {"Lcom/mibot/cap/phone/setup/BuiltinShellManager$AndroidPlatform;", "Lcom/mibot/core/shell/BuiltinShellPlatform;", KnowledgeIndex.APP, "Landroid/content/Context;", "hub", "Lcom/mibot/cap/phone/shell/HelperHub;", "root", "Lcom/mibot/cap/phone/setup/RootControl;", "candidates", "Lkotlin/Function1;", "Lcom/mibot/core/adb/ConnectCandidates;", "", "scanning", "", "launchStage", "", "<init>", "(Landroid/content/Context;Lcom/mibot/cap/phone/shell/HelperHub;Lcom/mibot/cap/phone/setup/RootControl;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "manualPort", "Ljava/util/concurrent/atomic/AtomicReference;", "", "getManualPort", "()Ljava/util/concurrent/atomic/AtomicReference;", "scan", "Lcom/mibot/core/adb/LocalPortScan;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "finder", "Lcom/mibot/cap/phone/shell/adb/NsdAdbServiceFinder;", "portCache", "com/mibot/cap/phone/setup/BuiltinShellManager$AndroidPlatform$portCache$1", "Lcom/mibot/cap/phone/setup/BuiltinShellManager$AndroidPlatform$portCache$1;", "paired", "setPaired", "rootStart", "Lcom/mibot/core/shell/RootStart;", "setRootAnswer", "answer", "Lcom/mibot/core/shell/SuAnswer;", "requestRootStart", "launchHelperAsRoot", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "usbStarted", "setUsbStarted", "on", "wirelessDebugging", "()Ljava/lang/Boolean;", "wifiConnected", "findPairingPort", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pair", "port", "code", "launchHelper", "connect", "Lcom/mibot/core/adb/AdbConnection;", "tls", "Lcom/mibot/core/adb/AdbTls;", "(Lcom/mibot/core/adb/AdbTls;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localHosts", "", "portRangeText", "stopHelper", "forget", "tlsPort", "()Ljava/lang/Integer;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class AndroidPlatform implements BuiltinShellPlatform {
        private final Context app;
        private final Function1<ConnectCandidates, Unit> candidates;
        private final NsdAdbServiceFinder finder;
        private final HelperHub hub;
        private final Function1<String, Unit> launchStage;
        private final AtomicReference<Integer> manualPort;
        private final BuiltinShellManager$AndroidPlatform$portCache$1 portCache;
        private final SharedPreferences prefs;
        private final RootControl root;
        private final LocalPortScan scan;
        private final Function1<Boolean, Unit> scanning;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v11, types: [com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$portCache$1] */
        public AndroidPlatform(Context app, HelperHub hub, RootControl root, Function1<? super ConnectCandidates, Unit> candidates, Function1<? super Boolean, Unit> scanning, Function1<? super String, Unit> launchStage) {
            Intrinsics.checkNotNullParameter(app, "app");
            Intrinsics.checkNotNullParameter(hub, "hub");
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            Intrinsics.checkNotNullParameter(scanning, "scanning");
            Intrinsics.checkNotNullParameter(launchStage, "launchStage");
            this.app = app;
            this.hub = hub;
            this.root = root;
            this.candidates = candidates;
            this.scanning = scanning;
            this.launchStage = launchStage;
            this.manualPort = new AtomicReference<>(null);
            long j = 0;
            int i = 0;
            Function0 function0 = null;
            Object[] objArr = 0 == true ? 1 : 0;
            this.scan = new LocalPortScan(new NioPortScanner(0, 0L, 3, null), new BuiltinShellManager$AndroidPlatform$scan$1(this), new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BuiltinShellManager.AndroidPlatform.scan$lambda$0(this.f$0);
                }
            }, objArr, j, i, function0, 120, null);
            this.prefs = this.app.getSharedPreferences(BuiltinShellManager.PREFS, 0);
            this.finder = new NsdAdbServiceFinder(this.app);
            this.portCache = new PortCache() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$portCache$1
                @Override // com.mibot.core.adb.PortCache
                public Integer load() {
                    Integer numValueOf = Integer.valueOf(this.this$0.prefs.getInt("port", 0));
                    int it = numValueOf.intValue();
                    if (it > 0) {
                        return numValueOf;
                    }
                    return null;
                }

                @Override // com.mibot.core.adb.PortCache
                public void save(int port) {
                    this.this$0.prefs.edit().putInt("port", port).apply();
                }
            };
        }

        public final AtomicReference<Integer> getManualPort() {
            return this.manualPort;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final IntRange scan$lambda$0(AndroidPlatform this$0) {
            return LocalPortScan.INSTANCE.parseRange(this$0.portRangeText());
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public boolean paired() {
            return Build.VERSION.SDK_INT >= 31 && this.prefs.getBoolean("paired", false);
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public void setPaired(boolean paired) {
            this.prefs.edit().putBoolean("paired", paired).apply();
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public RootStart rootStart() {
            return this.root.rootStart();
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public void setRootAnswer(SuAnswer answer) {
            this.root.setStartAnswer(answer);
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public boolean requestRootStart() {
            this.root.requestStart();
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x020d  */
        /* JADX WARN: Code duplicated, block: B:119:? A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x00d3 A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:18:0x004b, B:35:0x00cd, B:37:0x00d3, B:46:0x00ff, B:48:0x0107, B:57:0x0133), top: B:102:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ff A[Catch: all -> 0x0051, TRY_ENTER, TryCatch #1 {all -> 0x0051, blocks: (B:18:0x004b, B:35:0x00cd, B:37:0x00d3, B:46:0x00ff, B:48:0x0107, B:57:0x0133), top: B:102:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:48:0x0107 A[Catch: all -> 0x0051, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:18:0x004b, B:35:0x00cd, B:37:0x00d3, B:46:0x00ff, B:48:0x0107, B:57:0x0133), top: B:102:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:55:0x012f  */
        /* JADX WARN: Code duplicated, block: B:57:0x0133 A[Catch: all -> 0x0051, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0051, blocks: (B:18:0x004b, B:35:0x00cd, B:37:0x00d3, B:46:0x00ff, B:48:0x0107, B:57:0x0133), top: B:102:0x004b }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0164 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:60:0x0165  */
        /* JADX WARN: Code duplicated, block: B:68:0x018e  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Code duplicated, block: B:81:0x01bc  */
        /* JADX WARN: Code duplicated, block: B:92:0x01e7  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Process] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v2 */
        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public Object launchHelperAsRoot(Continuation<? super SuAnswer> continuation) throws Throwable {
            BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1 builtinShellManager$AndroidPlatform$launchHelperAsRoot$1;
            final Process p;
            Process p2;
            Process p3;
            Object objRunInterruptible$default;
            AndroidPlatform androidPlatform;
            IMikaShell before;
            Integer uid;
            BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$3 builtinShellManager$AndroidPlatform$launchHelperAsRoot$3;
            Process p4;
            AndroidPlatform androidPlatform2;
            if (continuation instanceof BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1) {
                builtinShellManager$AndroidPlatform$launchHelperAsRoot$1 = (BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1) continuation;
                if ((builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label & Integer.MIN_VALUE) != 0) {
                    builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label -= Integer.MIN_VALUE;
                } else {
                    builtinShellManager$AndroidPlatform$launchHelperAsRoot$1 = new BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1(this, continuation);
                }
            } else {
                builtinShellManager$AndroidPlatform$launchHelperAsRoot$1 = new BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$1(this, continuation);
            }
            Object $result = builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.result;
            ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        String su = RootShell.INSTANCE.su();
                        if (su == null) {
                            this.root.suGone();
                            return null;
                        }
                        HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
                        String sourceDir = this.app.getApplicationInfo().sourceDir;
                        Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
                        String packageName = this.app.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        String command = helperHandoff.rootCommand(sourceDir, packageName, Process.myUid(), UsbStartScriptKt.ownCertPin(this.app));
                        p = RootShell.INSTANCE.start(SuProbe.INSTANCE.shellArgs(su, command));
                        IMikaShell before2 = this.hub.getShell().getValue();
                        try {
                            Function0 function0 = new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return BuiltinShellManager.AndroidPlatform.launchHelperAsRoot$lambda$2(p);
                                }
                            };
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0 = this;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1 = p;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$2 = before2;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label = 1;
                            objRunInterruptible$default = InterruptibleKt.runInterruptible$default(null, function0, builtinShellManager$AndroidPlatform$launchHelperAsRoot$1, 1, null);
                            if (objRunInterruptible$default == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            androidPlatform = this;
                            before = before2;
                            uid = (Integer) objRunInterruptible$default;
                            if (uid == null) {
                                SuAnswer suAnswer = SuAnswer.Denied;
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    p.getOutputStream().close();
                                    Result.m13175constructorimpl(Unit.INSTANCE);
                                    break;
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                if (!p.waitFor(2L, TimeUnit.SECONDS)) {
                                    p.destroy();
                                }
                                return suAnswer;
                            }
                            if (uid.intValue() != 2000) {
                                SuAnswer suAnswer2 = SuAnswer.WrongUid;
                                try {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    p.getOutputStream().close();
                                    Result.m13175constructorimpl(Unit.INSTANCE);
                                    break;
                                } catch (Throwable th2) {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                }
                                if (!p.waitFor(2L, TimeUnit.SECONDS)) {
                                    p.destroy();
                                }
                                return suAnswer2;
                            }
                            OutputStream $this$launchHelperAsRoot_u24lambda_u243 = p.getOutputStream();
                            $this$launchHelperAsRoot_u24lambda_u243.write(HelperHandoff.INSTANCE.stdinLine(androidPlatform.hub.issueLaunchNonce()));
                            $this$launchHelperAsRoot_u24lambda_u243.flush();
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$3 = new BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$3(androidPlatform, before, null);
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0 = androidPlatform;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1 = p;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$2 = null;
                            builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label = 2;
                            if (TimeoutKt.withTimeoutOrNull(15000L, builtinShellManager$AndroidPlatform$launchHelperAsRoot$3, builtinShellManager$AndroidPlatform$launchHelperAsRoot$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            p4 = p;
                            androidPlatform2 = androidPlatform;
                            SuAnswer suAnswer3 = SuAnswer.Granted;
                            try {
                                Result.Companion companion5 = Result.INSTANCE;
                                p4.getOutputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            } catch (Throwable th3) {
                                Result.Companion companion6 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th3));
                            }
                            if (!p4.waitFor(2L, TimeUnit.SECONDS)) {
                                p4.destroy();
                            }
                            return suAnswer3;
                        } catch (ExecutionException e) {
                            p3 = p;
                            SuAnswer suAnswer4 = SuAnswer.Denied;
                            try {
                                Result.Companion companion7 = Result.INSTANCE;
                                p3.getOutputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            } catch (Throwable th4) {
                                Result.Companion companion8 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th4));
                            }
                            if (!p3.waitFor(2L, TimeUnit.SECONDS)) {
                                p3.destroy();
                            }
                            return suAnswer4;
                        } catch (TimeoutException e2) {
                            p2 = p;
                            SuAnswer suAnswer5 = SuAnswer.NoAnswer;
                            try {
                                Result.Companion companion9 = Result.INSTANCE;
                                p2.getOutputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            } catch (Throwable th5) {
                                Result.Companion companion10 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th5));
                            }
                            if (!p2.waitFor(2L, TimeUnit.SECONDS)) {
                                p2.destroy();
                            }
                            return suAnswer5;
                        } catch (Throwable th6) {
                            th = th6;
                            coroutine_suspended = p;
                            try {
                                Result.Companion companion11 = Result.INSTANCE;
                                coroutine_suspended.getOutputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                break;
                            } catch (Throwable th7) {
                                Result.Companion companion12 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th7));
                            }
                            if (!coroutine_suspended.waitFor(2L, TimeUnit.SECONDS)) {
                                throw th;
                            }
                            coroutine_suspended.destroy();
                            throw th;
                        }
                    case 1:
                        before = (IMikaShell) builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$2;
                        p = (Process) builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1;
                        androidPlatform = (AndroidPlatform) builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0;
                        try {
                            try {
                                ResultKt.throwOnFailure($result);
                                objRunInterruptible$default = $result;
                                uid = (Integer) objRunInterruptible$default;
                                if (uid == null) {
                                    SuAnswer suAnswer6 = SuAnswer.Denied;
                                    Result.Companion companion13 = Result.INSTANCE;
                                    p.getOutputStream().close();
                                    Result.m13175constructorimpl(Unit.INSTANCE);
                                    if (!p.waitFor(2L, TimeUnit.SECONDS)) {
                                        p.destroy();
                                    }
                                    return suAnswer6;
                                }
                                if (uid.intValue() != 2000) {
                                    SuAnswer suAnswer7 = SuAnswer.WrongUid;
                                    Result.Companion companion14 = Result.INSTANCE;
                                    p.getOutputStream().close();
                                    Result.m13175constructorimpl(Unit.INSTANCE);
                                    if (!p.waitFor(2L, TimeUnit.SECONDS)) {
                                        p.destroy();
                                    }
                                    return suAnswer7;
                                }
                                OutputStream $this$launchHelperAsRoot_u24lambda_u244 = p.getOutputStream();
                                $this$launchHelperAsRoot_u24lambda_u244.write(HelperHandoff.INSTANCE.stdinLine(androidPlatform.hub.issueLaunchNonce()));
                                $this$launchHelperAsRoot_u24lambda_u244.flush();
                                builtinShellManager$AndroidPlatform$launchHelperAsRoot$3 = new BuiltinShellManager$AndroidPlatform$launchHelperAsRoot$3(androidPlatform, before, null);
                                builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0 = androidPlatform;
                                builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1 = p;
                                builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$2 = null;
                                builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.label = 2;
                                if (TimeoutKt.withTimeoutOrNull(15000L, builtinShellManager$AndroidPlatform$launchHelperAsRoot$3, builtinShellManager$AndroidPlatform$launchHelperAsRoot$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                p4 = p;
                                androidPlatform2 = androidPlatform;
                                SuAnswer suAnswer8 = SuAnswer.Granted;
                                Result.Companion companion15 = Result.INSTANCE;
                                p4.getOutputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                if (!p4.waitFor(2L, TimeUnit.SECONDS)) {
                                    p4.destroy();
                                }
                                return suAnswer8;
                            } catch (Throwable th8) {
                                th = th8;
                                coroutine_suspended = p;
                                Result.Companion companion16 = Result.INSTANCE;
                                coroutine_suspended.getOutputStream().close();
                                Result.m13175constructorimpl(Unit.INSTANCE);
                                if (!coroutine_suspended.waitFor(2L, TimeUnit.SECONDS)) {
                                    throw th;
                                }
                                coroutine_suspended.destroy();
                                throw th;
                            }
                        } catch (ExecutionException e3) {
                            p3 = p;
                            SuAnswer suAnswer9 = SuAnswer.Denied;
                            Result.Companion companion17 = Result.INSTANCE;
                            p3.getOutputStream().close();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            if (!p3.waitFor(2L, TimeUnit.SECONDS)) {
                                p3.destroy();
                            }
                            return suAnswer9;
                        } catch (TimeoutException e4) {
                            p2 = p;
                            SuAnswer suAnswer10 = SuAnswer.NoAnswer;
                            Result.Companion companion18 = Result.INSTANCE;
                            p2.getOutputStream().close();
                            Result.m13175constructorimpl(Unit.INSTANCE);
                            if (!p2.waitFor(2L, TimeUnit.SECONDS)) {
                                p2.destroy();
                            }
                            return suAnswer10;
                        }
                    case 2:
                        p4 = (Process) builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$1;
                        androidPlatform2 = (AndroidPlatform) builtinShellManager$AndroidPlatform$launchHelperAsRoot$1.L$0;
                        ResultKt.throwOnFailure($result);
                        SuAnswer suAnswer11 = SuAnswer.Granted;
                        Result.Companion companion19 = Result.INSTANCE;
                        p4.getOutputStream().close();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                        if (!p4.waitFor(2L, TimeUnit.SECONDS)) {
                            p4.destroy();
                        }
                        return suAnswer11;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th9) {
                th = th9;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer launchHelperAsRoot$lambda$2(Process $p) {
            return RootShell.INSTANCE.readUid($p, 45000L);
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public boolean usbStarted() {
            return this.prefs.getBoolean("usbStarted", false);
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public void setUsbStarted(boolean on) {
            this.prefs.edit().putBoolean("usbStarted", on).apply();
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public Boolean wirelessDebugging() {
            String it = Settings.Global.getString(this.app.getContentResolver(), DeveloperSettings.ADB_WIFI_ENABLED);
            if (it != null) {
                return Boolean.valueOf(Intrinsics.areEqual(it, "1"));
            }
            return null;
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public boolean wifiConnected() {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform $this$wifiConnected_u24lambda_u247 = this;
                ConnectivityManager cm = (ConnectivityManager) $this$wifiConnected_u24lambda_u247.app.getSystemService(ConnectivityManager.class);
                Object[] allNetworks = cm.getAllNetworks();
                Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
                Object[] $this$any$iv = allNetworks;
                boolean z = false;
                for (Object element$iv : $this$any$iv) {
                    Network it = (Network) element$iv;
                    NetworkCapabilities networkCapabilities = cm.getNetworkCapabilities(it);
                    if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                        z = true;
                        break;
                    }
                }
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = true;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public Object findPairingPort(long timeoutMs, Continuation<? super Integer> continuation) {
            BuiltinShellManager$AndroidPlatform$findPairingPort$1 builtinShellManager$AndroidPlatform$findPairingPort$1;
            Object objFindPorts;
            if (continuation instanceof BuiltinShellManager$AndroidPlatform$findPairingPort$1) {
                builtinShellManager$AndroidPlatform$findPairingPort$1 = (BuiltinShellManager$AndroidPlatform$findPairingPort$1) continuation;
                if ((builtinShellManager$AndroidPlatform$findPairingPort$1.label & Integer.MIN_VALUE) != 0) {
                    builtinShellManager$AndroidPlatform$findPairingPort$1.label -= Integer.MIN_VALUE;
                } else {
                    builtinShellManager$AndroidPlatform$findPairingPort$1 = new BuiltinShellManager$AndroidPlatform$findPairingPort$1(this, continuation);
                }
            } else {
                builtinShellManager$AndroidPlatform$findPairingPort$1 = new BuiltinShellManager$AndroidPlatform$findPairingPort$1(this, continuation);
            }
            Object $result = builtinShellManager$AndroidPlatform$findPairingPort$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (builtinShellManager$AndroidPlatform$findPairingPort$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    NsdAdbServiceFinder nsdAdbServiceFinder = this.finder;
                    builtinShellManager$AndroidPlatform$findPairingPort$1.J$0 = timeoutMs;
                    builtinShellManager$AndroidPlatform$findPairingPort$1.label = 1;
                    objFindPorts = nsdAdbServiceFinder.findPorts(AdbServiceTypes.PAIRING, timeoutMs, builtinShellManager$AndroidPlatform$findPairingPort$1);
                    if (objFindPorts == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    timeoutMs = builtinShellManager$AndroidPlatform$findPairingPort$1.J$0;
                    ResultKt.throwOnFailure($result);
                    objFindPorts = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object objFirstOrNull = CollectionsKt.firstOrNull((List<? extends Object>) objFindPorts);
            Integer it = (Integer) objFirstOrNull;
            Log.i("MikaPairing", it != null ? "found the pairing window on port " + it : "no pairing window within " + timeoutMs + " ms");
            return objFirstOrNull;
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public void pair(int port, String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            AdbPairing.pair$default(new AdbPairing(AndroidAdb.INSTANCE.tls(AndroidAdb.INSTANCE.pairingIdentity(this.app))), "127.0.0.1", port, code, 0, 8, null);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00fb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:26:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:29:0x0104  */
        /* JADX WARN: Code duplicated, block: B:30:0x0107  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public Object launchHelper(Continuation<? super Unit> continuation) {
            BuiltinShellManager$AndroidPlatform$launchHelper$1 builtinShellManager$AndroidPlatform$launchHelper$1;
            Object objConnect;
            AndroidPlatform androidPlatform;
            String command;
            AdbConnection adbConnection;
            Object objWithTimeoutOrNull;
            AndroidPlatform androidPlatform2;
            Closeable closeable;
            Throwable th;
            IMikaShell handedOff;
            String str;
            if (continuation instanceof BuiltinShellManager$AndroidPlatform$launchHelper$1) {
                builtinShellManager$AndroidPlatform$launchHelper$1 = (BuiltinShellManager$AndroidPlatform$launchHelper$1) continuation;
                if ((builtinShellManager$AndroidPlatform$launchHelper$1.label & Integer.MIN_VALUE) != 0) {
                    builtinShellManager$AndroidPlatform$launchHelper$1.label -= Integer.MIN_VALUE;
                } else {
                    builtinShellManager$AndroidPlatform$launchHelper$1 = new BuiltinShellManager$AndroidPlatform$launchHelper$1(this, continuation);
                }
            } else {
                builtinShellManager$AndroidPlatform$launchHelper$1 = new BuiltinShellManager$AndroidPlatform$launchHelper$1(this, continuation);
            }
            Object $result = builtinShellManager$AndroidPlatform$launchHelper$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (builtinShellManager$AndroidPlatform$launchHelper$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.launchStage.invoke("preparing");
                    AdbTls tls = AndroidAdb.INSTANCE.tls(AndroidAdb.INSTANCE.identity(this.app));
                    HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
                    String sourceDir = this.app.getApplicationInfo().sourceDir;
                    Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
                    String packageName = this.app.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                    String command2 = helperHandoff.command(sourceDir, packageName, Process.myUid(), UsbStartScriptKt.ownCertPin(this.app));
                    this.launchStage.invoke("adb_connecting");
                    builtinShellManager$AndroidPlatform$launchHelper$1.L$0 = this;
                    builtinShellManager$AndroidPlatform$launchHelper$1.L$1 = command2;
                    builtinShellManager$AndroidPlatform$launchHelper$1.label = 1;
                    objConnect = connect(tls, builtinShellManager$AndroidPlatform$launchHelper$1);
                    if (objConnect == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    androidPlatform = this;
                    command = command2;
                    AdbConnection connection = (AdbConnection) objConnect;
                    androidPlatform.launchStage.invoke("adb_connected");
                    IMikaShell before = androidPlatform.hub.getShell().getValue();
                    adbConnection = connection;
                    try {
                        AdbConnection it = adbConnection;
                        AdbConnection.AdbStream stream = it.exec(command);
                        androidPlatform.launchStage.invoke("exec_opened");
                        stream.write(HelperHandoff.INSTANCE.stdinLine(androidPlatform.hub.issueLaunchNonce()));
                        androidPlatform.launchStage.invoke("launch_nonce_written");
                        BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1 builtinShellManager$AndroidPlatform$launchHelper$2$handedOff$1 = new BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1(androidPlatform, before, null);
                        builtinShellManager$AndroidPlatform$launchHelper$1.L$0 = androidPlatform;
                        builtinShellManager$AndroidPlatform$launchHelper$1.L$1 = adbConnection;
                        builtinShellManager$AndroidPlatform$launchHelper$1.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, builtinShellManager$AndroidPlatform$launchHelper$2$handedOff$1, builtinShellManager$AndroidPlatform$launchHelper$1);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        androidPlatform2 = androidPlatform;
                        handedOff = (IMikaShell) objWithTimeoutOrNull;
                        Function1<String, Unit> function1 = androidPlatform2.launchStage;
                        if (handedOff != null) {
                            str = "handoff_received";
                        } else {
                            str = "handoff_timeout";
                        }
                        function1.invoke(str);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(adbConnection, null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = adbConnection;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th3;
                        }
                    }
                case 1:
                    command = (String) builtinShellManager$AndroidPlatform$launchHelper$1.L$1;
                    AndroidPlatform androidPlatform3 = (AndroidPlatform) builtinShellManager$AndroidPlatform$launchHelper$1.L$0;
                    ResultKt.throwOnFailure($result);
                    androidPlatform = androidPlatform3;
                    objConnect = $result;
                    AdbConnection connection2 = (AdbConnection) objConnect;
                    androidPlatform.launchStage.invoke("adb_connected");
                    IMikaShell before2 = androidPlatform.hub.getShell().getValue();
                    adbConnection = connection2;
                    AdbConnection it2 = adbConnection;
                    AdbConnection.AdbStream stream2 = it2.exec(command);
                    androidPlatform.launchStage.invoke("exec_opened");
                    stream2.write(HelperHandoff.INSTANCE.stdinLine(androidPlatform.hub.issueLaunchNonce()));
                    androidPlatform.launchStage.invoke("launch_nonce_written");
                    BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1 builtinShellManager$AndroidPlatform$launchHelper$2$handedOff$2 = new BuiltinShellManager$AndroidPlatform$launchHelper$2$handedOff$1(androidPlatform, before2, null);
                    builtinShellManager$AndroidPlatform$launchHelper$1.L$0 = androidPlatform;
                    builtinShellManager$AndroidPlatform$launchHelper$1.L$1 = adbConnection;
                    builtinShellManager$AndroidPlatform$launchHelper$1.label = 2;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, builtinShellManager$AndroidPlatform$launchHelper$2$handedOff$2, builtinShellManager$AndroidPlatform$launchHelper$1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    androidPlatform2 = androidPlatform;
                    handedOff = (IMikaShell) objWithTimeoutOrNull;
                    Function1<String, Unit> function2 = androidPlatform2.launchStage;
                    if (handedOff != null) {
                        str = "handoff_received";
                    } else {
                        str = "handoff_timeout";
                    }
                    function2.invoke(str);
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(adbConnection, null);
                    return Unit.INSTANCE;
                case 2:
                    closeable = (Closeable) builtinShellManager$AndroidPlatform$launchHelper$1.L$1;
                    androidPlatform2 = (AndroidPlatform) builtinShellManager$AndroidPlatform$launchHelper$1.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        adbConnection = closeable;
                        objWithTimeoutOrNull = $result;
                        handedOff = (IMikaShell) objWithTimeoutOrNull;
                        Function1<String, Unit> function3 = androidPlatform2.launchStage;
                        if (handedOff != null) {
                            str = "handoff_received";
                        } else {
                            str = "handoff_timeout";
                        }
                        function3.invoke(str);
                        Unit unit3 = Unit.INSTANCE;
                        CloseableKt.closeFinally(adbConnection, null);
                        return Unit.INSTANCE;
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public static /* synthetic */ Object connect$default(AndroidPlatform androidPlatform, AdbTls adbTls, Continuation continuation, int i, Object obj) {
            if ((i & 1) != 0) {
                adbTls = AndroidAdb.INSTANCE.tls(AndroidAdb.INSTANCE.identity(androidPlatform.app));
            }
            return androidPlatform.connect(adbTls, continuation);
        }

        public final Object connect(final AdbTls tls, Continuation<? super AdbConnection> continuation) {
            return new AdbConnectPort(new BuiltinShellManager$AndroidPlatform$connect$2(this), this.finder, this.portCache, 0L, this.candidates, this.scan, new Function0() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BuiltinShellManager.AndroidPlatform.connect$lambda$10(this.f$0);
                }
            }, this.scanning, null, 0L, 776, null).connect(new Function2() { // from class: com.mibot.cap.phone.setup.BuiltinShellManager$AndroidPlatform$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BuiltinShellManager.AndroidPlatform.connect$lambda$11(tls, (String) obj, ((Integer) obj2).intValue());
                }
            }, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Integer connect$lambda$10(AndroidPlatform this$0) {
            return this$0.manualPort.getAndSet(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AdbConnection connect$lambda$11(AdbTls $tls, String host, int port) {
            Intrinsics.checkNotNullParameter(host, "host");
            return AdbConnection.Companion.open$default(AdbConnection.INSTANCE, host, port, $tls, 0, 8, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:10:0x0047  */
        public final List<String> localHosts() {
            Object objM13175constructorimpl;
            boolean z;
            List listListOf = CollectionsKt.listOf("127.0.0.1");
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform $this$localHosts_u24lambda_u2415 = this;
                ConnectivityManager cm = (ConnectivityManager) $this$localHosts_u24lambda_u2415.app.getSystemService(ConnectivityManager.class);
                Network[] allNetworks = cm.getAllNetworks();
                Intrinsics.checkNotNullExpressionValue(allNetworks, "getAllNetworks(...)");
                Collection destination$iv$iv = new ArrayList();
                for (Network network : allNetworks) {
                    Network it = network;
                    NetworkCapabilities networkCapabilities = cm.getNetworkCapabilities(it);
                    if (networkCapabilities != null) {
                        z = true;
                        if (!networkCapabilities.hasTransport(1)) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        destination$iv$iv.add(network);
                    }
                }
                Iterable $this$flatMap$iv = (List) destination$iv$iv;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$flatMap$iv) {
                    Network it2 = (Network) element$iv$iv;
                    LinkProperties linkProperties = cm.getLinkProperties(it2);
                    Iterable linkAddresses = linkProperties != null ? linkProperties.getLinkAddresses() : null;
                    if (linkAddresses == null) {
                        linkAddresses = CollectionsKt.emptyList();
                    }
                    Iterable list$iv$iv = linkAddresses;
                    CollectionsKt.addAll(destination$iv$iv2, list$iv$iv);
                }
                Iterable $this$mapNotNull$iv = (List) destination$iv$iv2;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                    LinkAddress it3 = (LinkAddress) element$iv$iv$iv;
                    InetAddress address = it3.getAddress();
                    AndroidPlatform $this$localHosts_u24lambda_u2416 = $this$localHosts_u24lambda_u2415;
                    Inet4Address inet4Address = address instanceof Inet4Address ? (Inet4Address) address : null;
                    String hostAddress = inet4Address != null ? inet4Address.getHostAddress() : null;
                    if (hostAddress != null) {
                        destination$iv$iv3.add(hostAddress);
                    }
                    $this$localHosts_u24lambda_u2415 = $this$localHosts_u24lambda_u2416;
                }
                objM13175constructorimpl = Result.m13175constructorimpl((List) destination$iv$iv3);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = listEmptyList;
            }
            return CollectionsKt.plus((Collection) listListOf, (Iterable) objM13175constructorimpl);
        }

        private final String portRangeText() {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform androidPlatform = this;
                objM13175constructorimpl = Result.m13175constructorimpl(FilesKt.readText$default(new File(BuiltinShellManager.PORT_RANGE_FILE), null, 1, null));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public void stopHelper() {
            Unit unit;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform $this$stopHelper_u24lambda_u2417 = this;
                IMikaShell value = $this$stopHelper_u24lambda_u2417.hub.getShell().getValue();
                if (value != null) {
                    value.destroy();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m13175constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // com.mibot.core.shell.BuiltinShellPlatform
        public void forget() {
            this.root.turnOffStart();
            this.hub.forget();
            AndroidAdb.INSTANCE.forget(this.app);
            this.prefs.edit().remove("port").apply();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Integer tlsPort() {
            Object objM13175constructorimpl;
            String string;
            try {
                Result.Companion companion = Result.INSTANCE;
                AndroidPlatform androidPlatform = this;
                objM13175constructorimpl = Result.m13175constructorimpl((String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, BuiltinShellManager.TLS_PORT_PROPERTY));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String str = (String) objM13175constructorimpl;
            if (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) {
                return null;
            }
            return StringsKt.toIntOrNull(string);
        }
    }
}
