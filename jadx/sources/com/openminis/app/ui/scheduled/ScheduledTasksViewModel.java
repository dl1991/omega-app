package com.openminis.app.ui.scheduled;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.MinisApp;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.SessionMeta;
import com.openminis.app.scheduled.ScheduledAgentRunner;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.markdown.InlineHtmlTags;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 B2\u00020\u0001:\u0006=>?@ABB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\rJ\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00142\b\b\u0002\u0010\u001f\u001a\u00020 H\u0086@¢\u0006\u0002\u0010!J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00142\u0006\u0010$\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010%J\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0014J\u0010\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020%H\u0002J\u0016\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u00020%2\u0006\u00104\u001a\u00020\rJ\u000e\u00105\u001a\u00020\u001b2\u0006\u00103\u001a\u00020%J\u0018\u00106\u001a\u0004\u0018\u00010\u00152\u0006\u00103\u001a\u00020%H\u0086@¢\u0006\u0002\u0010&J\u001e\u00107\u001a\u00020\u00152\u0006\u00108\u001a\u00020\u00152\u0006\u00109\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010:J\u000e\u0010;\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u0015J\u0006\u0010<\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u0013¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0017¨\u0006C"}, d2 = {"Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel;", "Landroidx/lifecycle/ViewModel;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "manager", "Lcom/openminis/app/scheduled/ScheduledTaskManager;", KnowledgeIndex.APP, "Lcom/openminis/app/MinisApp;", "getApp", "()Lcom/openminis/app/MinisApp;", "ready", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "getProviderRepository", "()Lcom/openminis/app/data/repository/ProviderRepository;", "tasks", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/openminis/app/scheduled/ScheduledTask;", "getTasks", "()Lkotlinx/coroutines/flow/StateFlow;", "showHomeBadge", "getShowHomeBadge", "setShowHomeBadge", "", "show", "listSessions", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$SessionOption;", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listUserMessages", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$MessageOption;", "sessionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "describeBinding", "json", "listModels", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$ModelOption;", "extractPreview", "partsJson", "_runNowState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$RunNowState;", "runNowState", "getRunNowState", "setEnabled", "taskId", "enabled", "delete", "get", "upsert", MainScreenWatch.KEY_TASK, "isNew", "(Lcom/openminis/app/scheduled/ScheduledTask;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runNow", "clearRunNowState", "SessionOption", "MessageOption", "ModelOption", "RunStatus", "RunNowState", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTasksViewModel extends ViewModel {
    private final MutableStateFlow<RunNowState> _runNowState;
    private final Context appContext;
    private final ScheduledTaskManager manager;
    private final StateFlow<RunNowState> runNowState;
    private final StateFlow<Boolean> showHomeBadge;
    private final StateFlow<List<ScheduledTask>> tasks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ScheduledTasksViewModel(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.manager = new ScheduledTaskManager(this.appContext);
        this.tasks = FlowKt.stateIn(this.manager.getStore().observe(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), CollectionsKt.emptyList());
        this.showHomeBadge = FlowKt.stateIn(this.manager.getStore().observeShowHomeBadge(), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), Boolean.valueOf(this.manager.getStore().showHomeBadge()));
        this._runNowState = StateFlowKt.MutableStateFlow(null);
        this.runNowState = FlowKt.asStateFlow(this._runNowState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MinisApp getApp() {
        Context context = this.appContext;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.openminis.app.MinisApp");
        return (MinisApp) context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean ready() {
        Context context = this.appContext;
        MinisApp minisApp = context instanceof MinisApp ? (MinisApp) context : null;
        return minisApp != null && minisApp.subsystemsReady();
    }

    public final ProviderRepository getProviderRepository() {
        if (ready()) {
            return getApp().getProviderRepository();
        }
        return null;
    }

    public final StateFlow<List<ScheduledTask>> getTasks() {
        return this.tasks;
    }

    public final StateFlow<Boolean> getShowHomeBadge() {
        return this.showHomeBadge;
    }

    public final void setShowHomeBadge(boolean show) {
        this.manager.getStore().setShowHomeBadge(show);
    }

    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$SessionOption;", "", "id", "", ChatSearchUnits.TITLE, "updatedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getTitle", "getUpdatedAt", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SessionOption {
        public static final int $stable = 0;
        private final String id;
        private final String title;
        private final long updatedAt;

        public static /* synthetic */ SessionOption copy$default(SessionOption sessionOption, String str, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sessionOption.id;
            }
            if ((i & 2) != 0) {
                str2 = sessionOption.title;
            }
            if ((i & 4) != 0) {
                j = sessionOption.updatedAt;
            }
            return sessionOption.copy(str, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        public final SessionOption copy(String id, String title, long updatedAt) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            return new SessionOption(id, title, updatedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionOption)) {
                return false;
            }
            SessionOption sessionOption = (SessionOption) other;
            return Intrinsics.areEqual(this.id, sessionOption.id) && Intrinsics.areEqual(this.title, sessionOption.title) && this.updatedAt == sessionOption.updatedAt;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.updatedAt);
        }

        public String toString() {
            return "SessionOption(id=" + this.id + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ")";
        }

        public SessionOption(String id, String title, long updatedAt) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.title = title;
            this.updatedAt = updatedAt;
        }

        public final String getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final long getUpdatedAt() {
            return this.updatedAt;
        }
    }

    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$MessageOption;", "", "id", "", "preview", "createdAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getPreview", "getCreatedAt", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MessageOption {
        public static final int $stable = 0;
        private final long createdAt;
        private final String id;
        private final String preview;

        public static /* synthetic */ MessageOption copy$default(MessageOption messageOption, String str, String str2, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = messageOption.id;
            }
            if ((i & 2) != 0) {
                str2 = messageOption.preview;
            }
            if ((i & 4) != 0) {
                j = messageOption.createdAt;
            }
            return messageOption.copy(str, str2, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPreview() {
            return this.preview;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final MessageOption copy(String id, String preview, long createdAt) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(preview, "preview");
            return new MessageOption(id, preview, createdAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageOption)) {
                return false;
            }
            MessageOption messageOption = (MessageOption) other;
            return Intrinsics.areEqual(this.id, messageOption.id) && Intrinsics.areEqual(this.preview, messageOption.preview) && this.createdAt == messageOption.createdAt;
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.preview.hashCode()) * 31) + Long.hashCode(this.createdAt);
        }

        public String toString() {
            return "MessageOption(id=" + this.id + ", preview=" + this.preview + ", createdAt=" + this.createdAt + ")";
        }

        public MessageOption(String id, String preview, long createdAt) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(preview, "preview");
            this.id = id;
            this.preview = preview;
            this.createdAt = createdAt;
        }

        public final long getCreatedAt() {
            return this.createdAt;
        }

        public final String getId() {
            return this.id;
        }

        public final String getPreview() {
            return this.preview;
        }
    }

    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$ModelOption;", "", "entryId", "", "modelId", "displayName", "providerLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEntryId", "()Ljava/lang/String;", "getModelId", "getDisplayName", "getProviderLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ModelOption {
        public static final int $stable = 0;
        private final String displayName;
        private final String entryId;
        private final String modelId;
        private final String providerLabel;

        public static /* synthetic */ ModelOption copy$default(ModelOption modelOption, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = modelOption.entryId;
            }
            if ((i & 2) != 0) {
                str2 = modelOption.modelId;
            }
            if ((i & 4) != 0) {
                str3 = modelOption.displayName;
            }
            if ((i & 8) != 0) {
                str4 = modelOption.providerLabel;
            }
            return modelOption.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntryId() {
            return this.entryId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModelId() {
            return this.modelId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProviderLabel() {
            return this.providerLabel;
        }

        public final ModelOption copy(String entryId, String modelId, String displayName, String providerLabel) {
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(providerLabel, "providerLabel");
            return new ModelOption(entryId, modelId, displayName, providerLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModelOption)) {
                return false;
            }
            ModelOption modelOption = (ModelOption) other;
            return Intrinsics.areEqual(this.entryId, modelOption.entryId) && Intrinsics.areEqual(this.modelId, modelOption.modelId) && Intrinsics.areEqual(this.displayName, modelOption.displayName) && Intrinsics.areEqual(this.providerLabel, modelOption.providerLabel);
        }

        public int hashCode() {
            return (((((this.entryId.hashCode() * 31) + this.modelId.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.providerLabel.hashCode();
        }

        public String toString() {
            return "ModelOption(entryId=" + this.entryId + ", modelId=" + this.modelId + ", displayName=" + this.displayName + ", providerLabel=" + this.providerLabel + ")";
        }

        public ModelOption(String entryId, String modelId, String displayName, String providerLabel) {
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(providerLabel, "providerLabel");
            this.entryId = entryId;
            this.modelId = modelId;
            this.displayName = displayName;
            this.providerLabel = providerLabel;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getEntryId() {
            return this.entryId;
        }

        public final String getModelId() {
            return this.modelId;
        }

        public final String getProviderLabel() {
            return this.providerLabel;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksViewModel$listSessions$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$SessionOption;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTasksViewModel$listSessions$2", f = "ScheduledTasksViewModel.kt", i = {1}, l = {81, 82}, m = "invokeSuspend", n = {"childIds"}, s = {"L$0"})
    static final class C19182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends SessionOption>>, Object> {
        final /* synthetic */ int $limit;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19182(int i, Continuation<? super C19182> continuation) {
            super(2, continuation);
            this.$limit = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScheduledTasksViewModel.this.new C19182(this.$limit, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends SessionOption>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<SessionOption>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<SessionOption>> continuation) {
            return ((C19182) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x006b  */
        /* JADX WARN: Code duplicated, block: B:24:0x009b A[LOOP:3: B:22:0x0095->B:24:0x009b, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:27:0x00d9 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:28:0x00da  */
        /* JADX WARN: Code duplicated, block: B:32:0x00f0  */
        /* JADX WARN: Code duplicated, block: B:34:0x0102  */
        /* JADX WARN: Code duplicated, block: B:35:0x0104  */
        /* JADX WARN: Code duplicated, block: B:41:0x012a  */
        /* JADX WARN: Code duplicated, block: B:43:0x013c  */
        /* JADX WARN: Code duplicated, block: B:45:0x0144  */
        /* JADX WARN: Code duplicated, block: B:48:0x014b  */
        /* JADX WARN: Code duplicated, block: B:52:0x0107 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:55:0x00ea A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:59:0x014d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:0x0079 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x0065 A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objListSessions;
            Collection destination$iv$iv;
            Collection destination$iv$iv2;
            Set childIds;
            Object objQuerySessionsMeta$default;
            Object $result2;
            ChatSessionEntity it;
            Collection destination$iv$iv3;
            Collection destination$iv$iv4;
            String title;
            String str;
            String str2;
            SessionMeta it2;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!ScheduledTasksViewModel.this.ready()) {
                        return CollectionsKt.emptyList();
                    }
                    this.label = 1;
                    objListSessions = ScheduledTasksViewModel.this.getApp().getChatRepository().getDao().listSessions(this);
                    if (objListSessions == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterable $this$filterTo$iv$iv = (Iterable) objListSessions;
                    destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (ChatSessionEntity) element$iv$iv;
                        if (it.isChild()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterable $this$map$iv = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ChatSessionEntity it3 = (ChatSessionEntity) item$iv$iv;
                        destination$iv$iv2.add(it3.getId());
                    }
                    childIds = CollectionsKt.toSet((List) destination$iv$iv2);
                    this.L$0 = childIds;
                    this.label = 2;
                    objQuerySessionsMeta$default = ChatRepository.querySessionsMeta$default(ScheduledTasksViewModel.this.getApp().getChatRepository(), null, null, this.$limit, null, null, null, this, 32, null);
                    if (objQuerySessionsMeta$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = objQuerySessionsMeta$default;
                    Iterable $this$filterTo$iv$iv2 = (Iterable) $result2;
                    destination$iv$iv3 = new ArrayList();
                    for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                        it2 = (SessionMeta) element$iv$iv2;
                        if (childIds.contains(it2.getId())) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                    }
                    Iterable $this$map$iv2 = (List) destination$iv$iv3;
                    destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                    for (Object item$iv$iv2 : $this$map$iv2) {
                        SessionMeta it4 = (SessionMeta) item$iv$iv2;
                        String id = it4.getId();
                        title = it4.getTitle();
                        if (title != null) {
                            str2 = title;
                            if (StringsKt.isBlank(str2)) {
                                str2 = null;
                            }
                            str = str2;
                            if (str == null) {
                                str = "Untitled";
                            }
                        } else {
                            str = "Untitled";
                        }
                        destination$iv$iv4.add(new SessionOption(id, str, it4.getLastActive()));
                    }
                    return (List) destination$iv$iv4;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objListSessions = $result;
                    Iterable $this$filterTo$iv$iv3 = (Iterable) objListSessions;
                    destination$iv$iv = new ArrayList();
                    while (r9.hasNext()) {
                        it = (ChatSessionEntity) element$iv$iv;
                        if (it.isChild()) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterable $this$map$iv3 = (List) destination$iv$iv;
                    destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                    while (r9.hasNext()) {
                        ChatSessionEntity it5 = (ChatSessionEntity) item$iv$iv;
                        destination$iv$iv2.add(it5.getId());
                    }
                    childIds = CollectionsKt.toSet((List) destination$iv$iv2);
                    this.L$0 = childIds;
                    this.label = 2;
                    objQuerySessionsMeta$default = ChatRepository.querySessionsMeta$default(ScheduledTasksViewModel.this.getApp().getChatRepository(), null, null, this.$limit, null, null, null, this, 32, null);
                    if (objQuerySessionsMeta$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result2 = objQuerySessionsMeta$default;
                    Iterable $this$filterTo$iv$iv4 = (Iterable) $result2;
                    destination$iv$iv3 = new ArrayList();
                    while (r9.hasNext()) {
                        it2 = (SessionMeta) element$iv$iv2;
                        if (childIds.contains(it2.getId())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                    }
                    Iterable $this$map$iv4 = (List) destination$iv$iv3;
                    destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    while (r6.hasNext()) {
                        SessionMeta it6 = (SessionMeta) item$iv$iv2;
                        String id2 = it6.getId();
                        title = it6.getTitle();
                        if (title != null) {
                            str2 = title;
                            if (StringsKt.isBlank(str2)) {
                                str2 = null;
                            }
                            str = str2;
                            if (str == null) {
                                str = "Untitled";
                            }
                        } else {
                            str = "Untitled";
                        }
                        destination$iv$iv4.add(new SessionOption(id2, str, it6.getLastActive()));
                    }
                    return (List) destination$iv$iv4;
                case 2:
                    $result2 = $result;
                    Set childIds2 = (Set) this.L$0;
                    ResultKt.throwOnFailure($result2);
                    childIds = childIds2;
                    Iterable $this$filterTo$iv$iv5 = (Iterable) $result2;
                    destination$iv$iv3 = new ArrayList();
                    while (r9.hasNext()) {
                        it2 = (SessionMeta) element$iv$iv2;
                        if (childIds.contains(it2.getId())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv3.add(element$iv$iv2);
                        }
                    }
                    Iterable $this$map$iv5 = (List) destination$iv$iv3;
                    destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                    while (r6.hasNext()) {
                        SessionMeta it7 = (SessionMeta) item$iv$iv2;
                        String id3 = it7.getId();
                        title = it7.getTitle();
                        if (title != null) {
                            str2 = title;
                            if (StringsKt.isBlank(str2)) {
                                str2 = null;
                            }
                            str = str2;
                            if (str == null) {
                                str = "Untitled";
                            }
                        } else {
                            str = "Untitled";
                        }
                        destination$iv$iv4.add(new SessionOption(id3, str, it7.getLastActive()));
                    }
                    return (List) destination$iv$iv4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ Object listSessions$default(ScheduledTasksViewModel scheduledTasksViewModel, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 100;
        }
        return scheduledTasksViewModel.listSessions(i, continuation);
    }

    public final Object listSessions(int limit, Continuation<? super List<SessionOption>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C19182(limit, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksViewModel$listUserMessages$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$MessageOption;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTasksViewModel$listUserMessages$2", f = "ScheduledTasksViewModel.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    static final class C19192 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends MessageOption>>, Object> {
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19192(String str, Continuation<? super C19192> continuation) {
            super(2, continuation);
            this.$sessionId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScheduledTasksViewModel.this.new C19192(this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends MessageOption>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<MessageOption>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<MessageOption>> continuation) {
            return ((C19192) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!ScheduledTasksViewModel.this.ready()) {
                        return CollectionsKt.emptyList();
                    }
                    this.label = 1;
                    Object objLoadMessages = ScheduledTasksViewModel.this.getApp().getChatRepository().loadMessages(this.$sessionId, this);
                    if (objLoadMessages == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objLoadMessages;
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Iterable $this$filterTo$iv$iv = (Iterable) $result;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                if (Intrinsics.areEqual(((MessageEntity) element$iv$iv).getRole(), "user")) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            ScheduledTasksViewModel scheduledTasksViewModel = ScheduledTasksViewModel.this;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                MessageEntity it = (MessageEntity) item$iv$iv;
                destination$iv$iv2.add(new MessageOption(it.getId(), scheduledTasksViewModel.extractPreview(it.getPartsJson()), it.getCreatedAt()));
            }
            return (List) destination$iv$iv2;
        }
    }

    public final Object listUserMessages(String sessionId, Continuation<? super List<MessageOption>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C19192(sessionId, null), continuation);
    }

    public final String describeBinding(String json) {
        Object objM13175constructorimpl;
        String displayName;
        Object element$iv;
        LLMModel model;
        String str = json;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ScheduledTasksViewModel $this$describeBinding_u24lambda_u243 = this;
            JSONObject o = new JSONObject(json);
            String strOptString = o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY);
            if (Intrinsics.areEqual(strOptString, "group")) {
                String it = o.optString("groupId");
                Intrinsics.checkNotNull(it);
                if (!(it.length() > 0)) {
                    it = null;
                }
                if (it == null) {
                    displayName = null;
                } else {
                    String gid = it;
                    ModelGroup modelGroupGroup = $this$describeBinding_u24lambda_u243.getApp().getProviderRepository().group(gid);
                    displayName = modelGroupGroup != null ? modelGroupGroup.getName() : null;
                }
            } else if (Intrinsics.areEqual(strOptString, "entry")) {
                String it2 = o.optString("entryId");
                Intrinsics.checkNotNull(it2);
                if (!(it2.length() > 0)) {
                    it2 = null;
                }
                if (it2 == null) {
                    displayName = null;
                } else {
                    String eid = it2;
                    Iterable $this$firstOrNull$iv = $this$describeBinding_u24lambda_u243.getApp().getProviderRepository().getConfig().getValue().getModelEntries();
                    Iterator it3 = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it3.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it3.next();
                    } while (!Intrinsics.areEqual(((ModelEntry) element$iv).getId(), eid));
                    ModelEntry modelEntry = (ModelEntry) element$iv;
                    displayName = (modelEntry == null || (model = modelEntry.getModel()) == null) ? null : model.getDisplayName();
                }
            } else {
                displayName = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(displayName);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final List<ModelOption> listModels() {
        ModelOption modelOption;
        if (!ready()) {
            return CollectionsKt.emptyList();
        }
        Iterable $this$mapNotNull$iv = getApp().getProviderRepository().allVisibleEntries();
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv = new ArrayList();
        Iterable $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
        for (Object element$iv$iv$iv : $this$mapNotNullTo$iv$iv) {
            ModelEntry entry = (ModelEntry) element$iv$iv$iv;
            ProviderInstance instance = getApp().getProviderRepository().instance(entry.getProviderInstanceId());
            if (instance == null) {
                modelOption = null;
            } else {
                String id = entry.getId();
                String id2 = entry.getBaseModel().getId();
                String displayName = entry.getModel().getDisplayName();
                String label = instance.getLabel();
                if (label.length() == 0) {
                    label = entry.getModel().getProvider();
                }
                modelOption = new ModelOption(id, id2, displayName, label);
            }
            if (modelOption != null) {
                destination$iv$iv.add(modelOption);
            }
            $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
            $i$f$mapNotNull = $i$f$mapNotNull;
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String extractPreview(String partsJson) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ScheduledTasksViewModel scheduledTasksViewModel = this;
            JSONArray arr = new JSONArray(partsJson);
            StringBuilder sb = new StringBuilder();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o != null && Intrinsics.areEqual(o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "text")) {
                    sb.append(o.optString("value", ""));
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(sb.toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String str = (String) objM13175constructorimpl;
        String text = str != null ? str : "";
        String strTake = StringsKt.take(StringsKt.replace$default(StringsKt.trim((CharSequence) InlineHtmlTags.INSTANCE.stripForPreview(text)).toString(), '\n', ' ', false, 4, (Object) null), 80);
        if (StringsKt.isBlank(strTake)) {
            strTake = "(empty)";
        }
        return strTake;
    }

    public final StateFlow<RunNowState> getRunNowState() {
        return this.runNowState;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksViewModel$setEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTasksViewModel$setEnabled$1", f = "ScheduledTasksViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C19211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19211(String str, boolean z, Continuation<? super C19211> continuation) {
            super(2, continuation);
            this.$taskId = str;
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScheduledTasksViewModel.this.new C19211(this.$taskId, this.$enabled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ScheduledTasksViewModel.this.manager.setEnabled(this.$taskId, this.$enabled);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void setEnabled(String taskId, boolean enabled) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C19211(taskId, enabled, null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksViewModel$delete$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTasksViewModel$delete$1", f = "ScheduledTasksViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScheduledTasksViewModel.this.new AnonymousClass1(this.$taskId, continuation);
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
                    ScheduledTasksViewModel.this.manager.delete(this.$taskId);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void delete(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(taskId, null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksViewModel$get$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/scheduled/ScheduledTask;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTasksViewModel$get$2", f = "ScheduledTasksViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScheduledTask>, Object> {
        final /* synthetic */ String $taskId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$taskId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ScheduledTasksViewModel.this.new AnonymousClass2(this.$taskId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScheduledTask> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return ScheduledTasksViewModel.this.manager.get(this.$taskId);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object get(String taskId, Continuation<? super ScheduledTask> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(taskId, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksViewModel$upsert$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/scheduled/ScheduledTask;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTasksViewModel$upsert$2", f = "ScheduledTasksViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C19222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ScheduledTask>, Object> {
        final /* synthetic */ boolean $isNew;
        final /* synthetic */ ScheduledTask $task;
        int label;
        final /* synthetic */ ScheduledTasksViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19222(boolean z, ScheduledTasksViewModel scheduledTasksViewModel, ScheduledTask scheduledTask, Continuation<? super C19222> continuation) {
            super(2, continuation);
            this.$isNew = z;
            this.this$0 = scheduledTasksViewModel;
            this.$task = scheduledTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19222(this.$isNew, this.this$0, this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ScheduledTask> continuation) {
            return ((C19222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return this.$isNew ? this.this$0.manager.create(this.$task) : this.this$0.manager.update(this.$task);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object upsert(ScheduledTask task, boolean isNew, Continuation<? super ScheduledTask> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C19222(isNew, this, task, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksViewModel$runNow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.scheduled.ScheduledTasksViewModel$runNow$1", f = "ScheduledTasksViewModel.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
    static final class C19201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ScheduledTask $task;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19201(ScheduledTask scheduledTask, Continuation<? super C19201> continuation) {
            super(2, continuation);
            this.$task = scheduledTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C19201 c19201 = ScheduledTasksViewModel.this.new C19201(this.$task, continuation);
            c19201.L$0 = obj;
            return c19201;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ScheduledTasksViewModel.this._runNowState.setValue(new RunNowState(this.$task.getId(), RunStatus.RUNNING, null, 4, null));
                        ScheduledTasksViewModel scheduledTasksViewModel = ScheduledTasksViewModel.this;
                        ScheduledTask scheduledTask = this.$task;
                        Result.Companion companion = Result.INSTANCE;
                        ScheduledAgentRunner scheduledAgentRunner = ScheduledAgentRunner.INSTANCE;
                        Context context = scheduledTasksViewModel.appContext;
                        this.label = 1;
                        Object objRun$default = ScheduledAgentRunner.run$default(scheduledAgentRunner, context, scheduledTask, false, false, this, 8, null);
                        if (objRun$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objRun$default;
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    $result = Result.m13175constructorimpl((String) $result);
                } catch (Throwable th) {
                    th = th;
                    $result = $result;
                    Result.Companion companion2 = Result.INSTANCE;
                    $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.m13181isFailureimpl($result)) {
                $result = null;
            }
            String sid = (String) $result;
            ScheduledTasksViewModel.this._runNowState.setValue(new RunNowState(this.$task.getId(), sid != null ? RunStatus.STARTED : RunStatus.FAILED, sid));
            return Unit.INSTANCE;
        }
    }

    public final void runNow(ScheduledTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C19201(task, null), 2, null);
    }

    public final void clearRunNowState() {
        this._runNowState.setValue(null);
    }

    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$RunStatus;", "", "<init>", "(Ljava/lang/String;I)V", DebugCoroutineInfoImplKt.RUNNING, "STARTED", "FAILED", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum RunStatus {
        RUNNING,
        STARTED,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<RunStatus> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$RunNowState;", "", "taskId", "", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$RunStatus;", "sessionId", "<init>", "(Ljava/lang/String;Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$RunStatus;Ljava/lang/String;)V", "getTaskId", "()Ljava/lang/String;", "getStatus", "()Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$RunStatus;", "getSessionId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RunNowState {
        public static final int $stable = 0;
        private final String sessionId;
        private final RunStatus status;
        private final String taskId;

        public static /* synthetic */ RunNowState copy$default(RunNowState runNowState, String str, RunStatus runStatus, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = runNowState.taskId;
            }
            if ((i & 2) != 0) {
                runStatus = runNowState.status;
            }
            if ((i & 4) != 0) {
                str2 = runNowState.sessionId;
            }
            return runNowState.copy(str, runStatus, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RunStatus getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final RunNowState copy(String taskId, RunStatus status, String sessionId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(status, "status");
            return new RunNowState(taskId, status, sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RunNowState)) {
                return false;
            }
            RunNowState runNowState = (RunNowState) other;
            return Intrinsics.areEqual(this.taskId, runNowState.taskId) && this.status == runNowState.status && Intrinsics.areEqual(this.sessionId, runNowState.sessionId);
        }

        public int hashCode() {
            return (((this.taskId.hashCode() * 31) + this.status.hashCode()) * 31) + (this.sessionId == null ? 0 : this.sessionId.hashCode());
        }

        public String toString() {
            return "RunNowState(taskId=" + this.taskId + ", status=" + this.status + ", sessionId=" + this.sessionId + ")";
        }

        public RunNowState(String taskId, RunStatus status, String sessionId) {
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            Intrinsics.checkNotNullParameter(status, "status");
            this.taskId = taskId;
            this.status = status;
            this.sessionId = sessionId;
        }

        public /* synthetic */ RunNowState(String str, RunStatus runStatus, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, runStatus, (i & 4) != 0 ? null : str2);
        }

        public final String getTaskId() {
            return this.taskId;
        }

        public final RunStatus getStatus() {
            return this.status;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: compiled from: ScheduledTasksViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$Companion;", "", "<init>", "()V", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewModelProvider.Factory factory(final Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new ViewModelProvider.Factory() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksViewModel$Companion$factory$1
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    return new ScheduledTasksViewModel(applicationContext);
                }
            };
        }
    }
}
