package com.mibot.cap.phone.setup;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.mibot.cap.phone.shell.HelperHub;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: UsbStartScript.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/cap/phone/setup/UsbStartScript;", "", "context", "Landroid/content/Context;", "hub", "Lcom/mibot/cap/phone/shell/HelperHub;", "<init>", "(Landroid/content/Context;Lcom/mibot/cap/phone/shell/HelperHub;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "started", "", "file", "Ljava/io/File;", DshToolRegistry.COMMAND_TOOL, "", RootControl.KEY_START, "", "refresh", "write", "connected", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UsbStartScript {

    @Deprecated
    public static final String TAG = "MikaUsbStart";
    private final Context app;
    private final HelperHub hub;
    private final CoroutineScope scope;
    private boolean started;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public UsbStartScript(Context context, HelperHub hub) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.hub = hub;
        this.app = context.getApplicationContext();
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    }

    private final File file() {
        File it = this.app.getExternalFilesDir(null);
        if (it != null) {
            return new File(it, HelperHandoff.USB_SCRIPT);
        }
        return null;
    }

    public final String command() {
        String absolutePath;
        HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
        File file = file();
        if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
            absolutePath = "/storage/emulated/0/Android/data/" + this.app.getPackageName() + "/files/usb-start.sh";
        }
        return helperHandoff.usbCommand(absolutePath);
    }

    public final synchronized void start() {
        if (this.started) {
            return;
        }
        this.started = true;
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C09401(null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.UsbStartScript$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UsbStartScript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.UsbStartScript$start$1", f = "UsbStartScript.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    static final class C09401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C09401(Continuation<? super C09401> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UsbStartScript.this.new C09401(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C09401) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Flow<Boolean> flowUsbScriptWrites = HelperHandoff.INSTANCE.usbScriptWrites(UsbStartScript.this.hub.getShell(), UsbStartScript.this.hub.getNonceResets());
                    final UsbStartScript usbStartScript = UsbStartScript.this;
                    this.label = 1;
                    if (flowUsbScriptWrites.collect(new FlowCollector() { // from class: com.mibot.cap.phone.setup.UsbStartScript.start.1.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit(((Boolean) value).booleanValue(), (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(boolean it, Continuation<? super Unit> continuation) {
                            usbStartScript.write(it);
                            return Unit.INSTANCE;
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.phone.setup.UsbStartScript$refresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: UsbStartScript.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.phone.setup.UsbStartScript$refresh$1", f = "UsbStartScript.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UsbStartScript.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    UsbStartScript.this.write(UsbStartScript.this.hub.getShell().getValue() != null);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void refresh() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void write(boolean connected) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        File f = file();
        if (f == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            final UsbStartScript $this$write_u24lambda_u242 = this;
            HelperHandoff helperHandoff = HelperHandoff.INSTANCE;
            String sourceDir = $this$write_u24lambda_u242.app.getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            String packageName = $this$write_u24lambda_u242.app.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            int iMyUid = Process.myUid();
            Function0<String> function0 = new Function0() { // from class: com.mibot.cap.phone.setup.UsbStartScript$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UsbStartScript.write$lambda$2$lambda$1(this.f$0);
                }
            };
            UsbStartScript$write$text$1$2 usbStartScript$write$text$1$2 = new UsbStartScript$write$text$1$2($this$write_u24lambda_u242.hub);
            String absolutePath = f.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            objM13175constructorimpl = Result.m13175constructorimpl(helperHandoff.usbFile(connected, sourceDir, packageName, iMyUid, function0, usbStartScript$write$text$1$2, absolutePath));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "cannot build " + f.getName(), it);
            return;
        }
        String text = (String) objM13175constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            UsbStartScript usbStartScript = this;
            File tmp = new File(f.getParentFile(), f.getName() + ".tmp");
            FilesKt.writeText$default(tmp, text, null, 2, null);
            if (!tmp.renameTo(f)) {
                f.delete();
                if (!tmp.renameTo(f)) {
                    throw new IllegalStateException("rename failed".toString());
                }
            }
            objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
        if (it2 != null) {
            Log.w(TAG, "cannot write " + f.getName(), it2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String write$lambda$2$lambda$1(UsbStartScript $this_runCatching) {
        Context app = $this_runCatching.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        return UsbStartScriptKt.ownCertPin(app);
    }

    /* JADX INFO: compiled from: UsbStartScript.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/mibot/cap/phone/setup/UsbStartScript$Companion;", "", "<init>", "()V", "TAG", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
