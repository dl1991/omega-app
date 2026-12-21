package com.openminis.app.mikova.vd;

import android.content.Context;
import android.graphics.Bitmap;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import com.mibot.cap.phone.PhoneServices;
import com.mibot.cap.phone.display.AgentDisplay;
import com.mibot.cap.phone.shell.ShellBinding;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.tool.ToolGroups;
import com.mibot.shell.IMikaShell;
import com.mibot.task.ParallelCapability;
import com.openminis.app.network.ShellTransparentNet;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: MikovaDisplayManager.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 02\u00020\u0001:\u0002/0B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0018J\u0006\u0010\"\u001a\u00020\u001fJ\u0006\u0010#\u001a\u00020\u001aJ\b\u0010$\u001a\u0004\u0018\u00010%J\n\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u0018H\u0002J\n\u0010*\u001a\u0004\u0018\u00010\u0016H\u0002J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/openminis/app/mikova/vd/MikovaDisplayManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", KnowledgeIndex.APP, "kotlin.jvm.PlatformType", "Landroid/content/Context;", "displayManager", "Landroid/hardware/display/DisplayManager;", "_screens", "Landroidx/compose/runtime/MutableState;", "", "Lcom/openminis/app/mikova/vd/VdScreen;", ToolGroups.SCREENS, "Landroidx/compose/runtime/State;", "getScreens", "()Landroidx/compose/runtime/State;", "counter", "Ljava/util/concurrent/atomic/AtomicInteger;", "shellBinding", "Lcom/mibot/cap/phone/shell/ShellBinding;", "maxScreens", "", "canCreate", "", "create", "taskName", "", "rename", "", "displayId", AppAfterTask.CLOSE, "closeAll", "shellAvailable", ShellTransparentNet.SHELL_TAG, "Lcom/mibot/shell/IMikaShell;", "tryShellDisplay", "Lcom/openminis/app/mikova/vd/MikovaDisplayManager$DisplayHandle;", "tryLocalDisplay", "index", "acquireShell", "scaleTo", "Landroid/graphics/Bitmap;", "src", "shortSide", "DisplayHandle", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MikovaDisplayManager {
    public static final int MAX_SCREENS = 8;
    public static final int PREVIEW_SHORT = 360;
    public static final int SCREEN_DPI = 160;
    public static final int SCREEN_HEIGHT = 1280;
    public static final int SCREEN_WIDTH = 720;
    private static final String TAG = "MikovaVd";
    private final MutableState<List<VdScreen>> _screens;
    private final Context app;
    private final Context context;
    private final AtomicInteger counter;
    private final DisplayManager displayManager;
    private final State<List<VdScreen>> screens;
    private ShellBinding shellBinding;
    public static final int $stable = 8;

    public MikovaDisplayManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.app = this.context.getApplicationContext();
        Object systemService = this.app.getSystemService("display");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.display.DisplayManager");
        this.displayManager = (DisplayManager) systemService;
        this._screens = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.screens = this._screens;
        this.counter = new AtomicInteger(0);
    }

    public final State<List<VdScreen>> getScreens() {
        return this.screens;
    }

    public final int maxScreens() {
        ParallelCapability parallelCapability = ParallelCapability.INSTANCE;
        Context app = this.app;
        Intrinsics.checkNotNullExpressionValue(app, "app");
        boolean lowRam = parallelCapability.isLowRamDevice(app);
        return RangesKt.coerceIn(ParallelCapability.INSTANCE.detect(Build.VERSION.SDK_INT, lowRam, 8, false).getMax(), 1, 8);
    }

    public final boolean canCreate() {
        return this._screens.getValue().size() < maxScreens();
    }

    public final synchronized VdScreen create(String taskName) {
        VdScreen screen;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        if (!canCreate()) {
            int limit = maxScreens();
            throw new IllegalStateException("已达虚拟屏上限(" + limit + " 块" + (limit == 1 ? ",低内存设备" : "") + ")");
        }
        int index = this.counter.incrementAndGet();
        DisplayHandle displayHandleTryShellDisplay = tryShellDisplay();
        if (displayHandleTryShellDisplay == null && (displayHandleTryShellDisplay = tryLocalDisplay(index)) == null) {
            throw new IllegalStateException("建屏失败:shell 未连且本进程建虚拟屏被拒");
        }
        DisplayHandle display = displayHandleTryShellDisplay;
        screen = new VdScreen(display.getDisplayId(), taskName, display.getBackend(), display.getWidth(), display.getHeight(), display.getFrames(), display.getPng(), display.getRelease(), index);
        this._screens.setValue(CollectionsKt.plus((Collection<? extends VdScreen>) this._screens.getValue(), screen));
        return screen;
    }

    public final synchronized void rename(int displayId, String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        MutableState<List<VdScreen>> mutableState = this._screens;
        Iterable $this$map$iv = this._screens.getValue();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            VdScreen it = (VdScreen) item$iv$iv;
            destination$iv$iv.add(it.getDisplayId() == displayId ? it.copy((509 & 1) != 0 ? it.displayId : 0, (509 & 2) != 0 ? it.taskName : taskName, (509 & 4) != 0 ? it.backend : null, (509 & 8) != 0 ? it.width : 0, (509 & 16) != 0 ? it.height : 0, (509 & 32) != 0 ? it.frames : null, (509 & 64) != 0 ? it.png : null, (509 & 128) != 0 ? it.release : null, (509 & 256) != 0 ? it.ordinal : 0) : it);
            destination$iv$iv = destination$iv$iv;
        }
        mutableState.setValue((List) destination$iv$iv);
    }

    public final synchronized void close(int displayId) {
        Object element$iv;
        VdScreen it;
        Iterable $this$firstOrNull$iv = this._screens.getValue();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (VdScreen) element$iv;
            }
        } while (!(it.getDisplayId() == displayId));
        VdScreen target = (VdScreen) element$iv;
        if (target == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MikovaDisplayManager mikovaDisplayManager = this;
            target.getRelease().invoke();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        MutableState<List<VdScreen>> mutableState = this._screens;
        Iterable $this$filterNot$iv = this._screens.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            VdScreen it3 = (VdScreen) element$iv$iv;
            if (!(it3.getDisplayId() == displayId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        mutableState.setValue((List) destination$iv$iv);
    }

    public final synchronized void closeAll() {
        Object objM13175constructorimpl;
        Iterable $this$forEach$iv = this._screens.getValue();
        for (Object element$iv : $this$forEach$iv) {
            VdScreen it = (VdScreen) element$iv;
            try {
                Result.Companion companion = Result.INSTANCE;
                MikovaDisplayManager mikovaDisplayManager = this;
                it.getRelease().invoke();
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
        this._screens.setValue(CollectionsKt.emptyList());
        ShellBinding it2 = this.shellBinding;
        if (it2 != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                MikovaDisplayManager mikovaDisplayManager2 = this;
                it2.unbind();
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m13174boximpl(objM13175constructorimpl);
        }
        this.shellBinding = null;
    }

    public final boolean shellAvailable() {
        StateFlow<IMikaShell> shell;
        ShellBinding shellBindingAcquireShell = acquireShell();
        return ((shellBindingAcquireShell == null || (shell = shellBindingAcquireShell.getShell()) == null) ? null : shell.getValue()) != null;
    }

    public final IMikaShell shell() {
        StateFlow<IMikaShell> shell;
        ShellBinding shellBindingAcquireShell = acquireShell();
        if (shellBindingAcquireShell == null || (shell = shellBindingAcquireShell.getShell()) == null) {
            return null;
        }
        return shell.getValue();
    }

    /* JADX INFO: compiled from: MikovaDisplayManager.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003Je\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006+"}, d2 = {"Lcom/openminis/app/mikova/vd/MikovaDisplayManager$DisplayHandle;", "", "displayId", "", "backend", "Lcom/openminis/app/mikova/vd/VdBackend;", "width", "height", "frames", "Lkotlinx/coroutines/flow/StateFlow;", "Landroid/graphics/Bitmap;", "png", "Lkotlin/Function0;", "", "release", "", "<init>", "(ILcom/openminis/app/mikova/vd/VdBackend;IILkotlinx/coroutines/flow/StateFlow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getDisplayId", "()I", "getBackend", "()Lcom/openminis/app/mikova/vd/VdBackend;", "getWidth", "getHeight", "getFrames", "()Lkotlinx/coroutines/flow/StateFlow;", "getPng", "()Lkotlin/jvm/functions/Function0;", "getRelease", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class DisplayHandle {
        private final VdBackend backend;
        private final int displayId;
        private final StateFlow<Bitmap> frames;
        private final int height;
        private final Function0<byte[]> png;
        private final Function0<Unit> release;
        private final int width;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayHandle copy$default(DisplayHandle displayHandle, int i, VdBackend vdBackend, int i2, int i3, StateFlow stateFlow, Function0 function0, Function0 function1, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = displayHandle.displayId;
            }
            if ((i4 & 2) != 0) {
                vdBackend = displayHandle.backend;
            }
            VdBackend vdBackend2 = vdBackend;
            if ((i4 & 4) != 0) {
                i2 = displayHandle.width;
            }
            int i5 = i2;
            if ((i4 & 8) != 0) {
                i3 = displayHandle.height;
            }
            int i6 = i3;
            if ((i4 & 16) != 0) {
                stateFlow = displayHandle.frames;
            }
            StateFlow stateFlow2 = stateFlow;
            if ((i4 & 32) != 0) {
                function0 = displayHandle.png;
            }
            Function0 function2 = function0;
            if ((i4 & 64) != 0) {
                function1 = displayHandle.release;
            }
            return displayHandle.copy(i, vdBackend2, i5, i6, stateFlow2, function2, function1);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getDisplayId() {
            return this.displayId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final VdBackend getBackend() {
            return this.backend;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public final StateFlow<Bitmap> component5() {
            return this.frames;
        }

        public final Function0<byte[]> component6() {
            return this.png;
        }

        public final Function0<Unit> component7() {
            return this.release;
        }

        public final DisplayHandle copy(int displayId, VdBackend backend, int width, int height, StateFlow<Bitmap> frames, Function0<byte[]> png, Function0<Unit> release) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(frames, "frames");
            Intrinsics.checkNotNullParameter(png, "png");
            Intrinsics.checkNotNullParameter(release, "release");
            return new DisplayHandle(displayId, backend, width, height, frames, png, release);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayHandle)) {
                return false;
            }
            DisplayHandle displayHandle = (DisplayHandle) other;
            return this.displayId == displayHandle.displayId && this.backend == displayHandle.backend && this.width == displayHandle.width && this.height == displayHandle.height && Intrinsics.areEqual(this.frames, displayHandle.frames) && Intrinsics.areEqual(this.png, displayHandle.png) && Intrinsics.areEqual(this.release, displayHandle.release);
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.displayId) * 31) + this.backend.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + this.frames.hashCode()) * 31) + this.png.hashCode()) * 31) + this.release.hashCode();
        }

        public String toString() {
            return "DisplayHandle(displayId=" + this.displayId + ", backend=" + this.backend + ", width=" + this.width + ", height=" + this.height + ", frames=" + this.frames + ", png=" + this.png + ", release=" + this.release + ")";
        }

        public DisplayHandle(int displayId, VdBackend backend, int width, int height, StateFlow<Bitmap> frames, Function0<byte[]> png, Function0<Unit> release) {
            Intrinsics.checkNotNullParameter(backend, "backend");
            Intrinsics.checkNotNullParameter(frames, "frames");
            Intrinsics.checkNotNullParameter(png, "png");
            Intrinsics.checkNotNullParameter(release, "release");
            this.displayId = displayId;
            this.backend = backend;
            this.width = width;
            this.height = height;
            this.frames = frames;
            this.png = png;
            this.release = release;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final VdBackend getBackend() {
            return this.backend;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int getHeight() {
            return this.height;
        }

        public final StateFlow<Bitmap> getFrames() {
            return this.frames;
        }

        public final Function0<byte[]> getPng() {
            return this.png;
        }

        public final Function0<Unit> getRelease() {
            return this.release;
        }
    }

    private final DisplayHandle tryShellDisplay() {
        StateFlow<IMikaShell> shell;
        IMikaShell shell2;
        Object objM13175constructorimpl;
        ShellBinding shellBindingAcquireShell = acquireShell();
        if (shellBindingAcquireShell == null || (shell = shellBindingAcquireShell.getShell()) == null || (shell2 = shell.getValue()) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MikovaDisplayManager $this$tryShellDisplay_u24lambda_u2410 = this;
            final AgentDisplay ad = new AgentDisplay(shell2, SCREEN_WIDTH, 1280, 160, $this$tryShellDisplay_u24lambda_u2410.displayManager);
            objM13175constructorimpl = Result.m13175constructorimpl(new DisplayHandle(ad.getDisplayId(), VdBackend.SHELL, ad.getWidth(), ad.getHeight(), ad.getFrames(), new Function0() { // from class: com.openminis.app.mikova.vd.MikovaDisplayManager$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ad.latestFramePng();
                }
            }, new Function0() { // from class: com.openminis.app.mikova.vd.MikovaDisplayManager$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MikovaDisplayManager.tryShellDisplay$lambda$10$lambda$9(ad);
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "shell display create failed: " + it.getMessage());
        }
        return (DisplayHandle) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tryShellDisplay$lambda$10$lambda$9(AgentDisplay $ad) {
        $ad.release();
        return Unit.INSTANCE;
    }

    private final DisplayHandle tryLocalDisplay(int index) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            final MikovaDisplayManager $this$tryLocalDisplay_u24lambda_u2426 = this;
            final HandlerThread thread = new HandlerThread("mikova-vd-" + index);
            thread.start();
            final Handler handler = new Handler(thread.getLooper());
            final ImageReader reader = ImageReader.newInstance(SCREEN_WIDTH, 1280, 1, 2);
            Intrinsics.checkNotNullExpressionValue(reader, "newInstance(...)");
            final VirtualDisplay vd = $this$tryLocalDisplay_u24lambda_u2426.displayManager.createVirtualDisplay("mikova-vd-" + index, SCREEN_WIDTH, 1280, 160, reader.getSurface(), 72);
            if (vd == null) {
                return null;
            }
            final MutableStateFlow state = StateFlowKt.MutableStateFlow(null);
            final Object lock = new Object();
            final Ref.ObjectRef latest = new Ref.ObjectRef();
            final Ref.BooleanRef released = new Ref.BooleanRef();
            reader.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.openminis.app.mikova.vd.MikovaDisplayManager$$ExternalSyntheticLambda0
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    MikovaDisplayManager.tryLocalDisplay$lambda$26$lambda$15(this.f$0, lock, latest, state, imageReader);
                }
            }, handler);
            objM13175constructorimpl = Result.m13175constructorimpl(new DisplayHandle(vd.getDisplay().getDisplayId(), VdBackend.LOCAL, SCREEN_WIDTH, 1280, state, new Function0() { // from class: com.openminis.app.mikova.vd.MikovaDisplayManager$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MikovaDisplayManager.tryLocalDisplay$lambda$26$lambda$20(lock, latest, $this$tryLocalDisplay_u24lambda_u2426);
                }
            }, new Function0() { // from class: com.openminis.app.mikova.vd.MikovaDisplayManager$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MikovaDisplayManager.tryLocalDisplay$lambda$26$lambda$25(released, $this$tryLocalDisplay_u24lambda_u2426, handler, thread, vd, lock, state, reader, latest);
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "local display create failed: " + it.getMessage());
        }
        return (DisplayHandle) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, android.graphics.Bitmap, java.lang.Object] */
    public static final void tryLocalDisplay$lambda$26$lambda$15(MikovaDisplayManager mikovaDisplayManager, Object $lock, Ref.ObjectRef $latest, MutableStateFlow $state, ImageReader r) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(r.acquireLatestImage());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Image image = (Image) objM13175constructorimpl;
        if (image == null) {
            return;
        }
        try {
            Image.Plane plane = image.getPlanes()[0];
            int strideW = plane.getRowStride() / plane.getPixelStride();
            ?? CreateBitmap = Bitmap.createBitmap(strideW, 1280, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(CreateBitmap, "createBitmap(...)");
            CreateBitmap.copyPixelsFromBuffer(plane.getBuffer().rewind());
            Bitmap preview = mikovaDisplayManager.scaleTo(CreateBitmap, 360);
            synchronized ($lock) {
                Bitmap bitmap = (Bitmap) $latest.element;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                $latest.element = CreateBitmap;
                $state.setValue(preview);
                Unit unit = Unit.INSTANCE;
            }
            image.close();
        } catch (Throwable th2) {
            image.close();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final byte[] tryLocalDisplay$lambda$26$lambda$20(Object $lock, Ref.ObjectRef $latest, MikovaDisplayManager $this_runCatching) {
        Bitmap bitmapScaleTo;
        synchronized ($lock) {
            Bitmap it = (Bitmap) $latest.element;
            bitmapScaleTo = it != null ? $this_runCatching.scaleTo(it, 360) : null;
        }
        if (bitmapScaleTo == null) {
            return null;
        }
        Bitmap scaled = bitmapScaleTo;
        ByteArrayOutputStream it2 = new ByteArrayOutputStream();
        scaled.compress(Bitmap.CompressFormat.PNG, 90, it2);
        return it2.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tryLocalDisplay$lambda$26$lambda$25(Ref.BooleanRef $released, final MikovaDisplayManager $this_runCatching, Handler $handler, HandlerThread $thread, VirtualDisplay $vd, final Object $lock, final MutableStateFlow $state, final ImageReader $reader, final Ref.ObjectRef $latest) {
        $released.element = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            $vd.release();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        $handler.post(new Runnable() { // from class: com.openminis.app.mikova.vd.MikovaDisplayManager$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                MikovaDisplayManager.tryLocalDisplay$lambda$26$lambda$25$lambda$24(this.f$0, $lock, $state, $reader, $latest);
            }
        });
        $thread.quitSafely();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void tryLocalDisplay$lambda$26$lambda$25$lambda$24(MikovaDisplayManager $this_runCatching, Object $lock, MutableStateFlow $state, ImageReader $reader, Ref.ObjectRef $latest) {
        try {
            Result.Companion companion = Result.INSTANCE;
            $reader.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        synchronized ($lock) {
            Bitmap bitmap = (Bitmap) $latest.element;
            if (bitmap != null) {
                bitmap.recycle();
            }
            $latest.element = null;
            Unit unit = Unit.INSTANCE;
        }
        $state.setValue(null);
    }

    private final ShellBinding acquireShell() {
        Object objM13175constructorimpl;
        if (this.shellBinding != null) {
            return this.shellBinding;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MikovaDisplayManager $this$acquireShell_u24lambda_u2428 = this;
            PhoneServices.Companion companion2 = PhoneServices.INSTANCE;
            Context app = $this$acquireShell_u24lambda_u2428.app;
            Intrinsics.checkNotNullExpressionValue(app, "app");
            PhoneServices phone = companion2.of(app);
            objM13175constructorimpl = Result.m13175constructorimpl(phone.getSharedShell().acquire());
        } catch (Throwable th) {
            Result.Companion companion3 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "PhoneServices unavailable (Owner not wired): " + it.getMessage());
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        ShellBinding binding = (ShellBinding) objM13175constructorimpl;
        this.shellBinding = binding;
        return binding;
    }

    private final Bitmap scaleTo(Bitmap src, int shortSide) {
        int w = src.getWidth();
        int h = src.getHeight();
        if (w == 0 || h == 0) {
            return src;
        }
        float scale = shortSide / Math.min(w, h);
        if (scale >= 1.0f) {
            return src;
        }
        int tw = RangesKt.coerceAtLeast((int) (w * scale), 1);
        int th = RangesKt.coerceAtLeast((int) (h * scale), 1);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(src, tw, th, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }
}
