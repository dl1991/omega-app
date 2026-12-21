package com.omegabot.core;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.remote.RemoteStatus;
import com.omegabot.ui.OmegaNotif;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunQueue;
import com.openminis.app.mibot.queue.TaskRunState;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.service.SessionUnreadStore;
import com.openminis.app.ui.chat.ChatToolFormattingKt;
import com.openminis.app.ui.navigation.Routes;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: OmegaEngine.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002+,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0011\u001a\u00020\u0012J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u0010J\u000e\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0019J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010 \u001a\u00020\u001bH\u0002J\u0010\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0019H\u0002J \u0010%\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0017H\u0002J\u000e\u0010(\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0019J\u000e\u0010)\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0019J\u0006\u0010*\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\"\u001a\u00020#X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/omegabot/core/OmegaEngine;", "", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/omegabot/core/OmegaEngine$Snapshot;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_demo", "Lkotlin/Pair;", "Lcom/omegabot/core/OmegaEngine$Status;", "", "refresh", "", "setDemo", NotificationCompat.CATEGORY_STATUS, "unread", "started", "", KnowledgeIndex.APP, "Landroid/content/Context;", "runningSince", "", "Ljava/lang/Long;", "init", "ctx", "modelAvailable", "startOfToday", "recompute", "CH", "", "NID", "updateNotification", "s", Routes.BACKGROUND, "stopAll", "togglePause", "markAllRead", "Status", "Snapshot", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaEngine {
    private static final String CH = "omega_engine_run";
    private static final int NID = 3691;
    private static volatile Context app;
    private static Long runningSince;
    private static volatile boolean started;
    public static final OmegaEngine INSTANCE = new OmegaEngine();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
    private static final MutableStateFlow<Snapshot> _state = StateFlowKt.MutableStateFlow(new Snapshot(null, 0, false, false, false, 0, 0, null, 0, null, null, 2047, null));
    private static final StateFlow<Snapshot> state = FlowKt.asStateFlow(_state);
    private static final MutableStateFlow<Pair<Status, Integer>> _demo = StateFlowKt.MutableStateFlow(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: OmegaEngine.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/omegabot/core/OmegaEngine$Status;", "", "label", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "IDLE", DebugCoroutineInfoImplKt.RUNNING, "FULL_AUTO", "UNAVAILABLE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Status {
        IDLE("待机"),
        RUNNING("运行"),
        FULL_AUTO("全自动"),
        UNAVAILABLE("模型不可用");

        private final String label;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Status(String label) {
            this.label = label;
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    private OmegaEngine() {
    }

    /* JADX INFO: compiled from: OmegaEngine.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0082\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u00101J\u0013\u00102\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0005HÖ\u0001J\t\u00105\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#¨\u00066"}, d2 = {"Lcom/omegabot/core/OmegaEngine$Snapshot;", "", NotificationCompat.CATEGORY_STATUS, "Lcom/omegabot/core/OmegaEngine$Status;", "autonomy", "", "running", "", RemoteStatus.PAUSED, "modelOk", "todayActions", "pending", "runningSince", "", "unread", "doing", "", MainScreenWatch.KEY_TASK, "<init>", "(Lcom/omegabot/core/OmegaEngine$Status;IZZZIILjava/lang/Long;ILjava/lang/String;Ljava/lang/String;)V", "getStatus", "()Lcom/omegabot/core/OmegaEngine$Status;", "getAutonomy", "()I", "getRunning", "()Z", "getPaused", "getModelOk", "getTodayActions", "getPending", "getRunningSince", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getUnread", "getDoing", "()Ljava/lang/String;", "getTask", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Lcom/omegabot/core/OmegaEngine$Status;IZZZIILjava/lang/Long;ILjava/lang/String;Ljava/lang/String;)Lcom/omegabot/core/OmegaEngine$Snapshot;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Snapshot {
        public static final int $stable = 0;
        private final int autonomy;
        private final String doing;
        private final boolean modelOk;
        private final boolean paused;
        private final int pending;
        private final boolean running;
        private final Long runningSince;
        private final Status status;
        private final String task;
        private final int todayActions;
        private final int unread;

        public Snapshot() {
            this(null, 0, false, false, false, 0, 0, null, 0, null, null, 2047, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getDoing() {
            return this.doing;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getTask() {
            return this.task;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getAutonomy() {
            return this.autonomy;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getRunning() {
            return this.running;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getPaused() {
            return this.paused;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getModelOk() {
            return this.modelOk;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getTodayActions() {
            return this.todayActions;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getPending() {
            return this.pending;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Long getRunningSince() {
            return this.runningSince;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getUnread() {
            return this.unread;
        }

        public final Snapshot copy(Status status, int autonomy, boolean running, boolean paused, boolean modelOk, int todayActions, int pending, Long runningSince, int unread, String doing, String task) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new Snapshot(status, autonomy, running, paused, modelOk, todayActions, pending, runningSince, unread, doing, task);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Snapshot)) {
                return false;
            }
            Snapshot snapshot = (Snapshot) other;
            return this.status == snapshot.status && this.autonomy == snapshot.autonomy && this.running == snapshot.running && this.paused == snapshot.paused && this.modelOk == snapshot.modelOk && this.todayActions == snapshot.todayActions && this.pending == snapshot.pending && Intrinsics.areEqual(this.runningSince, snapshot.runningSince) && this.unread == snapshot.unread && Intrinsics.areEqual(this.doing, snapshot.doing) && Intrinsics.areEqual(this.task, snapshot.task);
        }

        public int hashCode() {
            return (((((((((((((((((((this.status.hashCode() * 31) + Integer.hashCode(this.autonomy)) * 31) + Boolean.hashCode(this.running)) * 31) + Boolean.hashCode(this.paused)) * 31) + Boolean.hashCode(this.modelOk)) * 31) + Integer.hashCode(this.todayActions)) * 31) + Integer.hashCode(this.pending)) * 31) + (this.runningSince == null ? 0 : this.runningSince.hashCode())) * 31) + Integer.hashCode(this.unread)) * 31) + (this.doing == null ? 0 : this.doing.hashCode())) * 31) + (this.task != null ? this.task.hashCode() : 0);
        }

        public String toString() {
            return "Snapshot(status=" + this.status + ", autonomy=" + this.autonomy + ", running=" + this.running + ", paused=" + this.paused + ", modelOk=" + this.modelOk + ", todayActions=" + this.todayActions + ", pending=" + this.pending + ", runningSince=" + this.runningSince + ", unread=" + this.unread + ", doing=" + this.doing + ", task=" + this.task + ")";
        }

        public Snapshot(Status status, int autonomy, boolean running, boolean paused, boolean modelOk, int todayActions, int pending, Long runningSince, int unread, String doing, String task) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.autonomy = autonomy;
            this.running = running;
            this.paused = paused;
            this.modelOk = modelOk;
            this.todayActions = todayActions;
            this.pending = pending;
            this.runningSince = runningSince;
            this.unread = unread;
            this.doing = doing;
            this.task = task;
        }

        public /* synthetic */ Snapshot(Status status, int i, boolean z, boolean z2, boolean z3, int i2, int i3, Long l, int i4, String str, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? Status.IDLE : status, (i5 & 2) != 0 ? 2 : i, (i5 & 4) != 0 ? false : z, (i5 & 8) != 0 ? false : z2, (i5 & 16) != 0 ? true : z3, (i5 & 32) != 0 ? 0 : i2, (i5 & 64) != 0 ? 0 : i3, (i5 & 128) != 0 ? null : l, (i5 & 256) == 0 ? i4 : 0, (i5 & 512) != 0 ? null : str, (i5 & 1024) == 0 ? str2 : null);
        }

        public final Status getStatus() {
            return this.status;
        }

        public final int getAutonomy() {
            return this.autonomy;
        }

        public final boolean getRunning() {
            return this.running;
        }

        public final boolean getPaused() {
            return this.paused;
        }

        public final boolean getModelOk() {
            return this.modelOk;
        }

        public final int getTodayActions() {
            return this.todayActions;
        }

        public final int getPending() {
            return this.pending;
        }

        public final Long getRunningSince() {
            return this.runningSince;
        }

        public final int getUnread() {
            return this.unread;
        }

        public final String getDoing() {
            return this.doing;
        }

        public final String getTask() {
            return this.task;
        }
    }

    public final StateFlow<Snapshot> getState() {
        return state;
    }

    public final void refresh() {
        Context it = app;
        if (it != null) {
            INSTANCE.recompute(it);
        }
    }

    public static /* synthetic */ void setDemo$default(OmegaEngine omegaEngine, Status status, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        omegaEngine.setDemo(status, i);
    }

    public final void setDemo(Status status, int unread) {
        _demo.setValue(status != null ? TuplesKt.to(status, Integer.valueOf(unread)) : null);
        Context it = app;
        if (it != null) {
            INSTANCE.recompute(it);
        }
    }

    public final void init(Context ctx) {
        ProviderRepository it;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Context a = ctx.getApplicationContext();
        app = a;
        if (started) {
            return;
        }
        started = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaEngine omegaEngine = this;
            OmegaControl omegaControl = OmegaControl.INSTANCE;
            Intrinsics.checkNotNull(a);
            omegaControl.init(a);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OmegaEngine omegaEngine2 = this;
            OmegaPlanner omegaPlanner = OmegaPlanner.INSTANCE;
            Intrinsics.checkNotNull(a);
            omegaPlanner.init(a);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            OmegaEngine omegaEngine3 = this;
            ProactiveEngine proactiveEngine = ProactiveEngine.INSTANCE;
            Intrinsics.checkNotNull(a);
            proactiveEngine.init(a);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        OmegaActivityFeed.INSTANCE.start();
        List $this$init_u24lambda_u2421 = CollectionsKt.createListBuilder();
        final Flow $this$map$iv = ProactiveEngine.INSTANCE.getSuggestions();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$1

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$1$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv2 = ProactiveEngine.INSTANCE.getStatus();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$2

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$2$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv2.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv3 = OmegaPlanner.INSTANCE.getPlans();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$3

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$3$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv3.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv4 = OmegaControl.INSTANCE.getAutonomyFlow();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$4

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$4$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            ((Number) value).intValue();
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv4.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv5 = OmegaControl.INSTANCE.getStopped();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$5

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$5$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$5$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            ((Boolean) value).booleanValue();
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv5.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv6 = SessionActivityTracker.INSTANCE.getProcessingSessions();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$6

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$6$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$6$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv6.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv7 = SessionActivityTracker.INSTANCE.isToolRunning();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$7

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$7$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$7$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            ((Boolean) value).booleanValue();
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv7.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv8 = SessionActivityTracker.INSTANCE.isThinking();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$8

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$8$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$8$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$8$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            ((Boolean) value).booleanValue();
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv8.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv9 = SessionUnreadStore.INSTANCE.getIds();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$9

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$9$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$9$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$9$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv9.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv10 = OmegaActivityFeed.INSTANCE.getSteps();
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$10

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$10$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$10$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$10$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv10.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        final Flow $this$map$iv11 = _demo;
        $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$11

            /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$11$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$11$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$$inlined$map$11$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Unit unit = Unit.INSTANCE;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                Object objCollect = $this$map$iv11.collect(new AnonymousClass2(flowCollector), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
        try {
            Result.Companion companion7 = Result.INSTANCE;
            TaskRunQueue.Companion companion8 = TaskRunQueue.INSTANCE;
            Intrinsics.checkNotNull(a);
            final Flow $this$map$iv12 = companion8.get(a).getRuns();
            Result.m13175constructorimpl(Boolean.valueOf($this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$lambda$18$$inlined$map$1

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$lambda$18$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$lambda$18$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$lambda$18$$inlined$map$1$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object value, Continuation $completion) {
                        AnonymousClass1 anonymousClass1;
                        if ($completion instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) $completion;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1($completion);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                        Object $result = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (anonymousClass1.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Unit unit = Unit.INSTANCE;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                    Object objCollect = $this$map$iv12.collect(new AnonymousClass2(flowCollector), $completion);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            })));
        } catch (Throwable th4) {
            Result.Companion companion9 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
        MinisApp minisApp = a instanceof MinisApp ? (MinisApp) a : null;
        if (minisApp != null && (it = minisApp.getProviderRepositoryOrNull()) != null) {
            final Flow $this$map$iv13 = it.getConfig();
            $this$init_u24lambda_u2421.add(new Flow<Unit>() { // from class: com.omegabot.core.OmegaEngine$init$lambda$21$lambda$20$$inlined$map$1

                /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$lambda$20$$inlined$map$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements FlowCollector {
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$lambda$21$lambda$20$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$lambda$21$lambda$20$$inlined$map$1$2", f = "OmegaEngine.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector) {
                        this.$this_unsafeFlow = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object value, Continuation $completion) {
                        AnonymousClass1 anonymousClass1;
                        if ($completion instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) $completion;
                            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label -= Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1($completion);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                        Object $result = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (anonymousClass1.label) {
                            case 0:
                                ResultKt.throwOnFailure($result);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                Unit unit = Unit.INSTANCE;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(unit, anonymousClass1) == coroutine_suspended) {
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

                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Unit> flowCollector, Continuation $completion) {
                    Object objCollect = $this$map$iv13.collect(new AnonymousClass2(flowCollector), $completion);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            });
        }
        List triggers = CollectionsKt.build($this$init_u24lambda_u2421);
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass4(triggers, a, null), 3, null);
        Intrinsics.checkNotNull(a);
        recompute(a);
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaEngine$init$4, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaEngine.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaEngine$init$4", f = "OmegaEngine.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $a;
        final /* synthetic */ List<Flow<Unit>> $triggers;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(List<? extends Flow<Unit>> list, Context context, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$triggers = list;
            this.$a = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$triggers, this.$a, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Collection $this$toTypedArray$iv = this.$triggers;
                    Flow[] flowArr = (Flow[]) $this$toTypedArray$iv.toArray(new Flow[0]);
                    Flow flowDebounce = FlowKt.debounce(FlowKt.merge((Flow[]) Arrays.copyOf(flowArr, flowArr.length)), 150L);
                    final Context context = this.$a;
                    this.label = 1;
                    if (flowDebounce.collect(new FlowCollector() { // from class: com.omegabot.core.OmegaEngine.init.4.1
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit((Unit) value, (Continuation<? super Unit>) $completion);
                        }

                        public final Object emit(Unit it, Continuation<? super Unit> continuation) {
                            OmegaEngine omegaEngine = OmegaEngine.INSTANCE;
                            Context context2 = context;
                            Intrinsics.checkNotNull(context2);
                            omegaEngine.recompute(context2);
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

    private final boolean modelAvailable(Context ctx) {
        ProviderRepository repo;
        Object objM13175constructorimpl;
        Context applicationContext = ctx.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
        if (minisApp == null || (repo = minisApp.getProviderRepositoryOrNull()) == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaEngine omegaEngine = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(!repo.allVisibleEntries().isEmpty()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    private final long startOfToday() {
        Calendar $this$startOfToday_u24lambda_u2423 = Calendar.getInstance();
        $this$startOfToday_u24lambda_u2423.set(11, 0);
        $this$startOfToday_u24lambda_u2423.set(12, 0);
        $this$startOfToday_u24lambda_u2423.set(13, 0);
        $this$startOfToday_u24lambda_u2423.set(14, 0);
        return $this$startOfToday_u24lambda_u2423.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x01ec A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01f7 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0209 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0219  */
    /* JADX WARN: Code duplicated, block: B:112:0x021b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0226 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0246 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0270 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x027b A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0291  */
    /* JADX WARN: Code duplicated, block: B:135:0x0293  */
    /* JADX WARN: Code duplicated, block: B:139:0x029a A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x02c7 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x02d2 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:155:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:159:0x02f1 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0333 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x033e A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x035c A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0371 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0374 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0376 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0379  */
    /* JADX WARN: Code duplicated, block: B:190:0x0389 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0398 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x03b0 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:203:0x03d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x03db  */
    /* JADX WARN: Code duplicated, block: B:205:0x03e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x03e7 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:207:0x03f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:208:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:209:0x03fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:210:0x03ff A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x040e A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0424  */
    /* JADX WARN: Code duplicated, block: B:216:0x0426  */
    /* JADX WARN: Code duplicated, block: B:219:0x042a A[LOOP:4: B:211:0x0408->B:219:0x042a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:223:0x0439 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x0440  */
    /* JADX WARN: Code duplicated, block: B:225:0x0443  */
    /* JADX WARN: Code duplicated, block: B:228:0x0451 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0458  */
    /* JADX WARN: Code duplicated, block: B:236:0x04a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:237:0x04a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:240:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:265:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x042f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0429 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0364 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0358 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x02f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:285:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x01a8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x017c A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0180  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a3 A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01ae A[Catch: all -> 0x04b1, TryCatch #0 {, blocks: (B:4:0x0005, B:10:0x0038, B:13:0x0043, B:14:0x004d, B:16:0x0053, B:23:0x006a, B:25:0x006f, B:27:0x0075, B:28:0x007c, B:30:0x0082, B:37:0x0099, B:39:0x009d, B:43:0x00d3, B:45:0x00db, B:58:0x010a, B:67:0x012a, B:69:0x0140, B:76:0x016c, B:78:0x0170, B:80:0x017c, B:82:0x0181, B:84:0x0198, B:99:0x01d0, B:101:0x01e1, B:121:0x0237, B:122:0x0240, B:124:0x0246, B:126:0x0263, B:143:0x02ab, B:129:0x0270, B:130:0x0275, B:132:0x027b, B:137:0x0296, B:139:0x029a, B:144:0x02b2, B:146:0x02bc, B:163:0x0302, B:165:0x0326, B:179:0x036d, B:181:0x0371, B:191:0x038b, B:193:0x0398, B:196:0x03b0, B:198:0x03be, B:226:0x0449, B:228:0x0451, B:230:0x045a, B:232:0x0488, B:234:0x0496, B:241:0x04ac, B:206:0x03e7, B:210:0x03ff, B:211:0x0408, B:213:0x040e, B:221:0x0435, B:223:0x0439, B:183:0x0376, B:187:0x037e, B:189:0x0386, B:190:0x0389, B:168:0x0333, B:169:0x0338, B:171:0x033e, B:173:0x0358, B:175:0x035c, B:149:0x02c7, B:150:0x02cc, B:152:0x02d2, B:157:0x02ed, B:159:0x02f1, B:104:0x01ec, B:105:0x01f1, B:107:0x01f7, B:109:0x0209, B:115:0x0222, B:117:0x0226, B:87:0x01a3, B:88:0x01a8, B:90:0x01ae, B:95:0x01c7, B:97:0x01cb, B:48:0x00e6, B:49:0x00ea, B:51:0x00f0, B:9:0x002e, B:6:0x0012), top: B:247:0x0005, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:93:0x01c3  */
    public final synchronized void recompute(Context ctx) {
        Object objM13175constructorimpl;
        Object element$iv;
        PlanStep planStep;
        boolean queueRunning;
        Plan runningPlan;
        boolean queueRunning2;
        boolean paused;
        long today;
        Iterable $this$count$iv;
        int count$iv;
        OmegaActivityFeed.Step it;
        boolean z;
        Iterable $this$count$iv2;
        int $i$f$count;
        int count$iv2;
        ProactiveLogEntry it2;
        boolean z2;
        Iterator it3;
        int i;
        List $this$count$iv3;
        int $i$f$count2;
        int count$iv3;
        TaskRun it4;
        boolean z3;
        int pending;
        Iterable $this$count$iv4;
        int count$iv4;
        int pending2;
        Suggestion it5;
        int unread;
        Status status;
        Status status2;
        int unreadOut;
        Pair<Status, Integer> value;
        String doing;
        Iterator it6;
        Object element$iv2;
        TaskRun taskRun;
        TaskRun it7;
        List runs;
        int unread2;
        boolean z4;
        Snapshot snap;
        String goal;
        Snapshot prev;
        boolean z5;
        String it8;
        String strFriendlyToolTitleFor;
        Plan p;
        Iterable $this$count$iv5;
        int count$iv5;
        PlanStep it9;
        boolean z6;
        Iterable steps;
        Object element$iv3;
        PlanStep it10;
        Plan it11;
        List plans = OmegaPlanner.INSTANCE.getPlans().getValue();
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaEngine omegaEngine = this;
            objM13175constructorimpl = Result.m13175constructorimpl(TaskRunQueue.INSTANCE.get(ctx).getRuns().getValue());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        List runs2 = (List) objM13175constructorimpl;
        List $this$firstOrNull$iv = plans;
        Iterator it12 = $this$firstOrNull$iv.iterator();
        do {
            if (!it12.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it12.next();
                it11 = (Plan) element$iv;
            }
        } while (!(it11.getState() == PlanState.RUNNING));
        Plan runningPlan2 = (Plan) element$iv;
        if (runningPlan2 == null || (steps = runningPlan2.getSteps()) == null) {
            planStep = null;
        } else {
            Iterable $this$firstOrNull$iv2 = steps;
            Iterator it13 = $this$firstOrNull$iv2.iterator();
            do {
                if (!it13.hasNext()) {
                    element$iv3 = null;
                    break;
                } else {
                    element$iv3 = it13.next();
                    it10 = (PlanStep) element$iv3;
                }
            } while (!(it10.getStatus() == StepStatus.RUNNING));
            planStep = (PlanStep) element$iv3;
        }
        PlanStep runningStep = planStep;
        boolean toolRunning = SessionActivityTracker.INSTANCE.isToolRunning().getValue().booleanValue();
        boolean thinking = SessionActivityTracker.INSTANCE.isThinking().getValue().booleanValue();
        boolean processing = !SessionActivityTracker.INSTANCE.getProcessingSessions().getValue().isEmpty();
        List $this$any$iv = runs2;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it14 = $this$any$iv.iterator();
            while (true) {
                if (!it14.hasNext()) {
                    queueRunning = false;
                    break;
                }
                Object element$iv4 = it14.next();
                TaskRun it15 = (TaskRun) element$iv4;
                if (it15.getState() == TaskRunState.RUNNING) {
                    queueRunning = true;
                    break;
                }
            }
        } else {
            queueRunning = false;
        }
        boolean stopped = OmegaControl.INSTANCE.getStopped().getValue().booleanValue();
        boolean running = !stopped && (runningPlan2 != null || queueRunning || toolRunning || thinking || processing);
        boolean modelOk = modelAvailable(ctx);
        int autonomy = OmegaControl.INSTANCE.getAutonomyFlow().getValue().intValue();
        if (stopped) {
            runningPlan = runningPlan2;
            queueRunning2 = queueRunning;
        } else {
            runningPlan = runningPlan2;
            queueRunning2 = queueRunning;
            if (!StringsKt.startsWith$default(ProactiveEngine.INSTANCE.getStatus().getValue(), "已暂停", false, 2, (Object) null)) {
                paused = false;
            }
            if (running && runningSince == null) {
                runningSince = Long.valueOf(System.currentTimeMillis());
            }
            if (!running) {
                runningSince = null;
            }
            today = startOfToday();
            $this$count$iv = OmegaActivityFeed.INSTANCE.getSteps().getValue();
            if (($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
                count$iv = 0;
                for (Object element$iv5 : $this$count$iv) {
                    it = (OmegaActivityFeed.Step) element$iv5;
                    if (it.getStartedAt() >= today) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            } else {
                count$iv = 0;
            }
            $this$count$iv2 = ProactiveEngine.INSTANCE.getLog().getValue();
            $i$f$count = 0;
            if (($this$count$iv2 instanceof Collection) || !((Collection) $this$count$iv2).isEmpty()) {
                count$iv2 = 0;
                for (Object element$iv6 : $this$count$iv2) {
                    it2 = (ProactiveLogEntry) element$iv6;
                    if (it2.getAt() >= today) {
                        $this$count$iv2 = $this$count$iv2;
                        $i$f$count = $i$f$count;
                        z2 = Intrinsics.areEqual(it2.getKind(), "暂停") ? false : true;
                        if (!z2) {
                            count$iv2++;
                            if (count$iv2 < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    } else {
                        $this$count$iv2 = $this$count$iv2;
                        $i$f$count = $i$f$count;
                    }
                    if (!z2) {
                        count$iv2++;
                        if (count$iv2 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                count$iv2 = 0;
            }
            int actions = count$iv + count$iv2;
            it3 = plans.iterator();
            i = 0;
            while (it3.hasNext()) {
                p = (Plan) it3.next();
                List plans2 = plans;
                $this$count$iv5 = p.getSteps();
                Iterator it16 = it3;
                if (($this$count$iv5 instanceof Collection) || !((Collection) $this$count$iv5).isEmpty()) {
                    count$iv5 = 0;
                    for (Object element$iv7 : $this$count$iv5) {
                        it9 = (PlanStep) element$iv7;
                        $this$count$iv5 = $this$count$iv5;
                        p = p;
                        if (it9.getStatus() == StepStatus.WAITING) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            count$iv5++;
                            if (count$iv5 < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                } else {
                    count$iv5 = 0;
                }
                i += count$iv5;
                it3 = it16;
                plans = plans2;
            }
            $this$count$iv3 = runs2;
            $i$f$count2 = 0;
            if (($this$count$iv3 instanceof Collection) || !$this$count$iv3.isEmpty()) {
                count$iv3 = 0;
                for (Object element$iv8 : $this$count$iv3) {
                    it4 = (TaskRun) element$iv8;
                    $this$count$iv3 = $this$count$iv3;
                    $i$f$count2 = $i$f$count2;
                    if (it4.getState() == TaskRunState.HELD) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        count$iv3++;
                        if (count$iv3 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                count$iv3 = 0;
            }
            pending = i + count$iv3;
            int size = SessionUnreadStore.INSTANCE.getIds().getValue().size();
            $this$count$iv4 = ProactiveEngine.INSTANCE.getSuggestions().getValue();
            if (($this$count$iv4 instanceof Collection) || !((Collection) $this$count$iv4).isEmpty()) {
                count$iv4 = 0;
                for (Object element$iv9 : $this$count$iv4) {
                    it5 = (Suggestion) element$iv9;
                    $this$count$iv4 = $this$count$iv4;
                    pending = pending;
                    if (Intrinsics.areEqual(it5.getStatus(), "new")) {
                        count$iv4++;
                        if (count$iv4 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                pending2 = pending;
            } else {
                pending2 = pending;
                count$iv4 = 0;
            }
            unread = size + count$iv4;
            if (!modelOk) {
                status = Status.UNAVAILABLE;
            } else if (running) {
                status = Status.RUNNING;
            } else if (autonomy == 2 || paused || !ProactiveEngine.INSTANCE.enabled(ctx)) {
                status = Status.IDLE;
            } else {
                status = Status.FULL_AUTO;
            }
            status2 = status;
            unreadOut = unread;
            value = _demo.getValue();
            if (value != null) {
                Status st = value.component1();
                int n = value.component2().intValue();
                status2 = st;
                unreadOut = n;
            }
            if (toolRunning) {
                it8 = SessionActivityTracker.INSTANCE.getCurrentToolName().getValue();
                if (it8 != null || (strFriendlyToolTitleFor = ChatToolFormattingKt.friendlyToolTitleFor(it8)) == null) {
                    doing = "执行工具";
                } else {
                    doing = strFriendlyToolTitleFor;
                }
            } else if (thinking) {
                doing = "思考中";
            } else if (runningStep != null) {
                doing = runningStep.getTitle();
            } else if (processing) {
                doing = "回复中";
            } else if (queueRunning2) {
                List $this$firstOrNull$iv3 = runs2;
                it6 = $this$firstOrNull$iv3.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        element$iv2 = null;
                        break;
                    }
                    element$iv2 = it6.next();
                    it7 = (TaskRun) element$iv2;
                    runs = runs2;
                    unread2 = unread;
                    if (it7.getState() == TaskRunState.RUNNING) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        break;
                    }
                    runs2 = runs;
                    unread = unread2;
                }
                taskRun = (TaskRun) element$iv2;
                if (taskRun != null) {
                    doing = taskRun.getGoal();
                } else {
                    doing = null;
                }
            } else {
                doing = null;
            }
            Long l = runningSince;
            if (runningPlan != null) {
                goal = runningPlan.getGoal();
            } else {
                goal = null;
            }
            snap = new Snapshot(status2, autonomy, running, paused, modelOk, actions, pending2, l, unreadOut, doing, goal);
            prev = _state.getValue();
            _state.setValue(snap);
            if (prev.getRunning() == snap.getRunning() || !Intrinsics.areEqual(prev.getDoing(), snap.getDoing()) || !Intrinsics.areEqual(prev.getTask(), snap.getTask())) {
                if (runningPlan == null || queueRunning2) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                updateNotification(ctx, snap, z5);
            }
        }
        paused = true;
        if (running) {
            runningSince = Long.valueOf(System.currentTimeMillis());
        }
        if (!running) {
            runningSince = null;
        }
        today = startOfToday();
        $this$count$iv = OmegaActivityFeed.INSTANCE.getSteps().getValue();
        if ($this$count$iv instanceof Collection) {
            count$iv = 0;
            while (r19.hasNext()) {
                it = (OmegaActivityFeed.Step) element$iv5;
                if (it.getStartedAt() >= today) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                }
            }
        } else {
            count$iv = 0;
            while (r19.hasNext()) {
                it = (OmegaActivityFeed.Step) element$iv5;
                if (it.getStartedAt() >= today) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                }
            }
        }
        $this$count$iv2 = ProactiveEngine.INSTANCE.getLog().getValue();
        $i$f$count = 0;
        if ($this$count$iv2 instanceof Collection) {
            count$iv2 = 0;
            while (r20.hasNext()) {
                it2 = (ProactiveLogEntry) element$iv6;
                if (it2.getAt() >= today) {
                    $this$count$iv2 = $this$count$iv2;
                    $i$f$count = $i$f$count;
                    if (Intrinsics.areEqual(it2.getKind(), "暂停")) {
                    }
                    if (!z2) {
                        count$iv2++;
                        if (count$iv2 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                } else {
                    $this$count$iv2 = $this$count$iv2;
                    $i$f$count = $i$f$count;
                }
                if (!z2) {
                    count$iv2++;
                    if (count$iv2 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            count$iv2 = 0;
            while (r20.hasNext()) {
                it2 = (ProactiveLogEntry) element$iv6;
                if (it2.getAt() >= today) {
                    $this$count$iv2 = $this$count$iv2;
                    $i$f$count = $i$f$count;
                    if (Intrinsics.areEqual(it2.getKind(), "暂停")) {
                    }
                    if (!z2) {
                        count$iv2++;
                        if (count$iv2 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                } else {
                    $this$count$iv2 = $this$count$iv2;
                    $i$f$count = $i$f$count;
                }
                if (!z2) {
                    count$iv2++;
                    if (count$iv2 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        int actions2 = count$iv + count$iv2;
        it3 = plans.iterator();
        i = 0;
        while (it3.hasNext()) {
            p = (Plan) it3.next();
            List plans3 = plans;
            $this$count$iv5 = p.getSteps();
            Iterator it17 = it3;
            if ($this$count$iv5 instanceof Collection) {
                count$iv5 = 0;
                while (r23.hasNext()) {
                    it9 = (PlanStep) element$iv7;
                    $this$count$iv5 = $this$count$iv5;
                    p = p;
                    if (it9.getStatus() == StepStatus.WAITING) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        count$iv5++;
                        if (count$iv5 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                count$iv5 = 0;
                while (r23.hasNext()) {
                    it9 = (PlanStep) element$iv7;
                    $this$count$iv5 = $this$count$iv5;
                    p = p;
                    if (it9.getStatus() == StepStatus.WAITING) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        count$iv5++;
                        if (count$iv5 < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            }
            i += count$iv5;
            it3 = it17;
            plans = plans3;
        }
        $this$count$iv3 = runs2;
        $i$f$count2 = 0;
        if ($this$count$iv3 instanceof Collection) {
            count$iv3 = 0;
            while (r20.hasNext()) {
                it4 = (TaskRun) element$iv8;
                $this$count$iv3 = $this$count$iv3;
                $i$f$count2 = $i$f$count2;
                if (it4.getState() == TaskRunState.HELD) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    count$iv3++;
                    if (count$iv3 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            count$iv3 = 0;
            while (r20.hasNext()) {
                it4 = (TaskRun) element$iv8;
                $this$count$iv3 = $this$count$iv3;
                $i$f$count2 = $i$f$count2;
                if (it4.getState() == TaskRunState.HELD) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    count$iv3++;
                    if (count$iv3 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        pending = i + count$iv3;
        int size2 = SessionUnreadStore.INSTANCE.getIds().getValue().size();
        $this$count$iv4 = ProactiveEngine.INSTANCE.getSuggestions().getValue();
        if ($this$count$iv4 instanceof Collection) {
            count$iv4 = 0;
            while (r21.hasNext()) {
                it5 = (Suggestion) element$iv9;
                $this$count$iv4 = $this$count$iv4;
                pending = pending;
                if (Intrinsics.areEqual(it5.getStatus(), "new")) {
                    count$iv4++;
                    if (count$iv4 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            pending2 = pending;
        } else {
            count$iv4 = 0;
            while (r21.hasNext()) {
                it5 = (Suggestion) element$iv9;
                $this$count$iv4 = $this$count$iv4;
                pending = pending;
                if (Intrinsics.areEqual(it5.getStatus(), "new")) {
                    count$iv4++;
                    if (count$iv4 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            pending2 = pending;
        }
        unread = size2 + count$iv4;
        if (!modelOk) {
            status = Status.UNAVAILABLE;
        } else if (running) {
            status = Status.RUNNING;
        } else if (autonomy == 2) {
            status = Status.IDLE;
        } else {
            status = Status.IDLE;
        }
        status2 = status;
        unreadOut = unread;
        value = _demo.getValue();
        if (value != null) {
            Status st2 = value.component1();
            int n2 = value.component2().intValue();
            status2 = st2;
            unreadOut = n2;
        }
        if (toolRunning) {
            it8 = SessionActivityTracker.INSTANCE.getCurrentToolName().getValue();
            if (it8 != null) {
                doing = "执行工具";
            } else {
                doing = "执行工具";
            }
        } else if (thinking) {
            doing = "思考中";
        } else if (runningStep != null) {
            doing = runningStep.getTitle();
        } else if (processing) {
            doing = "回复中";
        } else if (queueRunning2) {
            List $this$firstOrNull$iv4 = runs2;
            it6 = $this$firstOrNull$iv4.iterator();
            while (true) {
                if (it6.hasNext()) {
                    element$iv2 = null;
                    break;
                }
                element$iv2 = it6.next();
                it7 = (TaskRun) element$iv2;
                runs = runs2;
                unread2 = unread;
                if (it7.getState() == TaskRunState.RUNNING) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    break;
                    break;
                } else {
                    runs2 = runs;
                    unread = unread2;
                }
            }
            taskRun = (TaskRun) element$iv2;
            if (taskRun != null) {
                doing = taskRun.getGoal();
            } else {
                doing = null;
            }
        } else {
            doing = null;
        }
        Long l2 = runningSince;
        if (runningPlan != null) {
            goal = runningPlan.getGoal();
        } else {
            goal = null;
        }
        snap = new Snapshot(status2, autonomy, running, paused, modelOk, actions2, pending2, l2, unreadOut, doing, goal);
        prev = _state.getValue();
        _state.setValue(snap);
        if (prev.getRunning() == snap.getRunning()) {
            if (runningPlan == null) {
                z5 = true;
            } else {
                z5 = true;
            }
            updateNotification(ctx, snap, z5);
        } else {
            if (runningPlan == null) {
                z5 = true;
            } else {
                z5 = true;
            }
            updateNotification(ctx, snap, z5);
        }
    }

    private final void updateNotification(Context ctx, Snapshot s, boolean background) {
        Object objM13175constructorimpl;
        String str = "Omega 正在执行";
        NotificationManager nm = (NotificationManager) ctx.getSystemService(NotificationManager.class);
        if (nm == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaEngine omegaEngine = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(ProcessLifecycleOwner.INSTANCE.get().getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = true;
        }
        boolean foreground = ((Boolean) objM13175constructorimpl).booleanValue();
        if (!s.getRunning() || (!background && foreground)) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                OmegaEngine omegaEngine2 = this;
                nm.cancel(NID);
                Result.m13175constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
                return;
            }
        }
        if (Build.VERSION.SDK_INT < 33 || ctx.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                OmegaEngine omegaEngine3 = this;
                nm.createNotificationChannel(new NotificationChannel(CH, "Omega 正在执行", 2));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            Intent it = ctx.getPackageManager().getLaunchIntentForPackage(ctx.getPackageName());
            PendingIntent open = it != null ? PendingIntent.getActivity(ctx, 3, it, 67108864) : null;
            Notification.Builder smallIcon = new Notification.Builder(ctx, CH).setColor(OmegaNotif.ACCENT).setSmallIcon(R.drawable.ic_notification_omega);
            String it2 = s.getTask();
            if (it2 != null) {
                String it3 = "Omega 正在执行：" + StringsKt.take(it2, 24);
                if (it3 != null) {
                    str = it3;
                }
            }
            Notification.Builder contentTitle = smallIcon.setContentTitle(str);
            String doing = s.getDoing();
            if (doing == null) {
                doing = "后台任务进行中";
            }
            Notification.Builder usesChronometer = contentTitle.setContentText(doing).setOngoing(true).setOnlyAlertOnce(true).setUsesChronometer(s.getRunningSince() != null);
            Long runningSince2 = s.getRunningSince();
            Notification n = usesChronometer.setWhen(runningSince2 != null ? runningSince2.longValue() : System.currentTimeMillis()).setContentIntent(open).addAction(new Notification.Action.Builder((Icon) null, "停止", ProactiveReceiver.INSTANCE.pi(ctx, "engine", "stop", 0)).build()).build();
            Intrinsics.checkNotNullExpressionValue(n, "build(...)");
            try {
                Result.Companion companion7 = Result.INSTANCE;
                OmegaEngine omegaEngine4 = this;
                nm.notify(NID, n);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th4));
            }
        }
    }

    public final void stopAll(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaEngine omegaEngine = this;
            SessionActivityTracker.INSTANCE.stopAllByUser();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        OmegaPlanner.INSTANCE.cancelAll();
        Unit unit = null;
        OmegaActivityFeed.closeAll$default(OmegaActivityFeed.INSTANCE, null, 1, null);
        try {
            Result.Companion companion3 = Result.INSTANCE;
            OmegaEngine omegaEngine2 = this;
            TaskRunQueue q = TaskRunQueue.INSTANCE.get(ctx);
            Iterable $this$forEach$iv = q.queue();
            for (Object element$iv : $this$forEach$iv) {
                q.cancel(((TaskRun) element$iv).getId());
            }
            TaskRun it = q.current();
            Result.m13175constructorimpl(it != null ? q.cancel(it.getId()) : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            OmegaEngine omegaEngine3 = this;
            NotificationManager notificationManager = (NotificationManager) ctx.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancel(NID);
                unit = Unit.INSTANCE;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
    }

    public final void togglePause(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Snapshot s = _state.getValue();
        if (s.getPaused()) {
            OmegaControl.INSTANCE.resume(ctx);
        } else {
            ProactiveEngine.INSTANCE.pause(ctx, "手动暂停");
        }
        Context applicationContext = ctx.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        recompute(applicationContext);
    }

    public final void markAllRead() {
        Iterable $this$forEach$iv = CollectionsKt.toList(SessionUnreadStore.INSTANCE.getIds().getValue());
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            SessionUnreadStore.INSTANCE.markRead(it);
        }
    }
}
