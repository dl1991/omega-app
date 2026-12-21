package com.openminis.app.debug;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import androidx.core.content.FileProvider;
import com.openminis.app.MinisApp;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.CompactMarkerEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.session.SessionDeleter;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.scheduled.ScheduledAgentRunner;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledTargetMode;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.scheduled.ScheduledTriggerKind;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.chat.InputAttachment;
import com.openminis.app.ui.settings.backup.BackupHistoryDetailScreenKt;
import com.openminis.app.ui.settings.backup.BackupViewModel;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatMutationMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000bJ\u001e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u0018\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001dH\u0002¨\u0006!"}, d2 = {"Lcom/openminis/app/debug/ChatMutationMethods;", "", "<init>", "()V", "app", "Lcom/openminis/app/MinisApp;", "context", "Landroid/content/Context;", "uiPrompt", "Lorg/json/JSONObject;", "params", "(Landroid/content/Context;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prompt", "retry", "rerunFromToolBlock", "status", "cancel", "selectModel", "compactBefore", "compactMarkersList", "compactRevert", "delete", "runScheduledAgentChild", "parseAttachments", "", "Lcom/openminis/app/ui/chat/InputAttachment;", "parseThinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "guessMime", "", "name", "resolveDisplay", "modelId", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatMutationMethods {
    public static final int $stable = 0;
    public static final ChatMutationMethods INSTANCE = new ChatMutationMethods();

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$cancel$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0}, l = {217}, m = "cancel", n = {"sessionId"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.cancel(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$compactBefore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {269, 281, 282, 290}, m = "compactBefore", n = {"context", "params", "sessionId", "app", "context", "sessionId", "app", "messageId", "includesBoundary", "waitTimeoutSec", "sessionId", "app", "messageId", "includesBoundary", "beforeMarkerCount", "sessionId", "messageId", "result", "includesBoundary", "beforeMarkerCount"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0"})
    static final class C00281 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00281(Continuation<? super C00281> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.compactBefore(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$compactMarkersList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 1, 1}, l = {325, 328}, m = "compactMarkersList", n = {"params", "sessionId", "app", "sessionId", "includeFullSummary"}, s = {"L$0", "L$1", "L$2", "L$0", "Z$0"})
    static final class C00291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00291(Continuation<? super C00291> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.compactMarkersList(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$compactRevert$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, 5, 5, 5, 5, 5, 5}, l = {363, 365, 371, 374, 377, 378}, m = "compactRevert", n = {"context", "sessionId", "app", "context", "sessionId", "app", "sessionId", "app", "beforeMarkers", "removed", "sessionId", "app", "beforeMarkers", "removed", "afterMarkers", "sessionId", "app", "beforeMarkers", "removed", "afterMarkers", "deadline", "sessionId", "app", "beforeMarkers", "removed", "afterMarkers", "deadline"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"})
    static final class C00301 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00301(Continuation<? super C00301> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.compactRevert(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$delete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 1}, l = {399, 403}, m = "delete", n = {"context", "sessionId", "app", "sessionId"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class C00311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00311(Continuation<? super C00311> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.delete(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$prompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT, BackupViewModel.OPEN_STAGE_COUNT}, l = {74, 79, 89, BackupHistoryDetailScreenKt.LOG_COLLAPSED_COUNT, 102}, m = "prompt", n = {"this", "context", "params", "text", "app", "isNew", "this", "context", "params", "text", "app", "sessionId", "isNew", "context", "text", "app", "sessionId", "overrideName", "isNew", "context", "text", "app", "sessionId", "overrideName", "result", "isNew", "context", "text", "sessionId", "result", "userMsg", "isNew"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class C00321 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C00321(Continuation<? super C00321> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.prompt(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$rerunFromToolBlock$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 0, 0, 1}, l = {170, 174}, m = "rerunFromToolBlock", n = {"context", "params", "sessionId", "assistantMessageId", "blockId", "sessionId"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0"})
    static final class C00331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00331(Continuation<? super C00331> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.rerunFromToolBlock(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$retry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3}, l = {120, 130, 134, 142}, m = "retry", n = {"context", "params", "sessionId", "app", "context", "params", "sessionId", "app", "messageId", "context", "sessionId", "app", "overrideName", "context", "sessionId", "result"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    static final class C00341 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00341(Continuation<? super C00341> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.retry(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$runScheduledAgentChild$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 0, 1}, l = {421, 433}, m = "runScheduledAgentChild", n = {"sessionId", "prompt", "label", "app", "task"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C00351 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00351(Continuation<? super C00351> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.runScheduledAgentChild(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$selectModel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0}, l = {240}, m = "selectModel", n = {"sessionId", "entryId"}, s = {"L$0", "L$1"})
    static final class C00361 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00361(Continuation<? super C00361> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.selectModel(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$status$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0, 0, 0, 1, 1, 1}, l = {196, 198}, m = "status", n = {"context", "sessionId", "app", "context", "sessionId", "s"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C00371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00371(Continuation<? super C00371> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.status(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$uiPrompt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods", f = "ChatMutationMethods.kt", i = {0}, l = {46}, m = "uiPrompt", n = {"sessionId"}, s = {"L$0"})
    static final class C00381 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00381(Continuation<? super C00381> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChatMutationMethods.this.uiPrompt(null, null, (Continuation) this);
        }
    }

    private ChatMutationMethods() {
    }

    private final MinisApp app(Context context) throws RPCException {
        MinisApp applicationContext = context.getApplicationContext();
        MinisApp minisApp = applicationContext instanceof MinisApp ? applicationContext : null;
        if (minisApp != null) {
            return minisApp;
        }
        throw new RPCException(-32000, "MinisApp not initialized");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object uiPrompt(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00381 c00381;
        Object objWithContext;
        String sessionId;
        if (continuation instanceof C00381) {
            c00381 = (C00381) continuation;
            if ((c00381.label & Integer.MIN_VALUE) != 0) {
                c00381.label -= Integer.MIN_VALUE;
            } else {
                c00381 = new C00381(continuation);
            }
        } else {
            c00381 = new C00381(continuation);
        }
        Object $result = c00381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00381.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString("prompt", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'prompt' param");
                }
                String text = strOptString;
                MinisApp app = app(context);
                ChatViewModelStore store = ChatViewModelStore.INSTANCE;
                String strOptString2 = params.optString("sessionId", "");
                if (strOptString2.length() == 0) {
                    strOptString2 = null;
                }
                String activeSessionId = strOptString2;
                if (activeSessionId == null && (activeSessionId = store.getActiveSessionId()) == null) {
                    throw new RPCException(-32000, "No chat is on screen (activeSessionId is null) and no sessionId was given");
                }
                String sessionId2 = activeSessionId;
                CoroutineContext main = Dispatchers.getMain();
                ChatMutationMethods$uiPrompt$vm$1 chatMutationMethods$uiPrompt$vm$1 = new ChatMutationMethods$uiPrompt$vm$1(store, sessionId2, app, text, null);
                c00381.L$0 = sessionId2;
                c00381.label = 1;
                objWithContext = BuildersKt.withContext(main, chatMutationMethods$uiPrompt$vm$1, c00381);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionId = sessionId2;
                break;
                break;
            case 1:
                sessionId = (String) c00381.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ChatViewModel vm = (ChatViewModel) objWithContext;
        JSONObject $this$uiPrompt_u24lambda_u242 = new JSONObject();
        $this$uiPrompt_u24lambda_u242.put("ok", true);
        $this$uiPrompt_u24lambda_u242.put("sessionId", sessionId);
        $this$uiPrompt_u24lambda_u242.put("isStreaming", ((Boolean) vm.isStreaming().getValue()).booleanValue());
        return $this$uiPrompt_u24lambda_u242;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x033c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0357  */
    /* JADX WARN: Code duplicated, block: B:108:0x0360  */
    /* JADX WARN: Code duplicated, block: B:110:0x0366  */
    /* JADX WARN: Code duplicated, block: B:113:0x0373  */
    /* JADX WARN: Code duplicated, block: B:118:0x02e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x01af  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:69:0x0238  */
    /* JADX WARN: Code duplicated, block: B:70:0x023b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0289 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x028a  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:88:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:90:0x0309 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x030a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0310  */
    /* JADX WARN: Code duplicated, block: B:95:0x031f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0331  */
    /* JADX WARN: Code duplicated, block: B:99:0x0333  */
    public final Object prompt(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00321 c00321;
        Context context2;
        String existingId;
        ChatMutationMethods chatMutationMethods;
        String text;
        JSONObject params2;
        int i;
        MinisApp app;
        int i2;
        Object objEnsureSession$default;
        ChatMutationMethods chatMutationMethods2;
        JSONObject params3;
        MinisApp app2;
        String str;
        ChatMutationMethods chatMutationMethods3;
        String str2;
        Context context3;
        String sessionId;
        JSONObject params4;
        String text2;
        MinisApp app3;
        Object objApplyModelOverride;
        ChatMutationMethods chatMutationMethods4;
        JSONObject params5;
        MinisApp app4;
        Context context4;
        int i3;
        String text3;
        String overrideName;
        boolean wait;
        boolean z;
        boolean z2;
        Context context5;
        MinisApp app5;
        String text4;
        String str3;
        Object obj;
        String sessionId2;
        Context context6;
        String overrideName2;
        String text5;
        MinisApp app6;
        HeadlessChatRunner.PromptResult result;
        String overrideName3;
        String sessionId3;
        HeadlessChatRunner.PromptResult result2;
        ListIterator iterator$iv;
        Object element$iv;
        MessageEntity userMsg;
        String str4;
        int i4;
        String text6;
        Object obj2;
        JSONObject $this$prompt_u24lambda_u249;
        boolean z3;
        Object responseText;
        Object id;
        ChatSessionEntity it;
        if (continuation instanceof C00321) {
            c00321 = (C00321) continuation;
            if ((c00321.label & Integer.MIN_VALUE) != 0) {
                c00321.label -= Integer.MIN_VALUE;
            } else {
                c00321 = new C00321(continuation);
            }
        } else {
            c00321 = new C00321(continuation);
        }
        Object $result = c00321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str5 = "sessionId";
        switch (c00321.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                context2 = context;
                String strOptString = params.optString("prompt", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'prompt' param");
                }
                String text7 = strOptString;
                MinisApp app7 = app(context2);
                String strOptString2 = params.optString("sessionId", "");
                if (strOptString2.length() == 0) {
                    strOptString2 = null;
                }
                existingId = strOptString2;
                int i5 = existingId == null ? 1 : 0;
                if (existingId == null) {
                    HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                    c00321.L$0 = this;
                    c00321.L$1 = context2;
                    c00321.L$2 = params;
                    c00321.L$3 = text7;
                    c00321.L$4 = app7;
                    c00321.I$0 = i5;
                    c00321.label = 1;
                    i2 = i5;
                    objEnsureSession$default = HeadlessChatRunner.ensureSession$default(headlessChatRunner, context2, null, c00321, 2, null);
                    if (objEnsureSession$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    chatMutationMethods2 = this;
                    text = text7;
                    params3 = params;
                    app2 = app7;
                    context2 = context2;
                    existingId = (String) objEnsureSession$default;
                    i = i2;
                    ChatMutationMethods chatMutationMethods5 = chatMutationMethods2;
                    app = app2;
                    params2 = params3;
                    chatMutationMethods = chatMutationMethods5;
                } else {
                    int i6 = i5;
                    chatMutationMethods = this;
                    text = text7;
                    params2 = params;
                    i = i6;
                    app = app7;
                }
                if (params2.has("modelEntryId") || params2.isNull("modelEntryId")) {
                    str = null;
                } else {
                    String strOptString3 = params2.optString("modelEntryId");
                    if (strOptString3.length() == 0) {
                        strOptString3 = null;
                    }
                    str = strOptString3;
                }
                chatMutationMethods3 = chatMutationMethods;
                String modelEntryId = str;
                if (params2.has("modelGroupId") || params2.isNull("modelGroupId")) {
                    str2 = null;
                } else {
                    String strOptString4 = params2.optString("modelGroupId");
                    if (strOptString4.length() == 0) {
                        strOptString4 = null;
                    }
                    str2 = strOptString4;
                }
                context3 = context2;
                String modelGroupId = str2;
                HeadlessChatRunner headlessChatRunner2 = HeadlessChatRunner.INSTANCE;
                c00321.L$0 = chatMutationMethods3;
                c00321.L$1 = context3;
                c00321.L$2 = params2;
                c00321.L$3 = text;
                c00321.L$4 = app;
                c00321.L$5 = existingId;
                c00321.I$0 = i;
                c00321.label = 2;
                sessionId = existingId;
                params4 = params2;
                text2 = text;
                app3 = app;
                objApplyModelOverride = headlessChatRunner2.applyModelOverride(context3, sessionId, modelEntryId, modelGroupId, c00321);
                if (objApplyModelOverride == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatMutationMethods4 = chatMutationMethods3;
                params5 = params4;
                app4 = app3;
                context4 = context3;
                i3 = i;
                text3 = text2;
                overrideName = (String) objApplyModelOverride;
                List<InputAttachment> attachments = chatMutationMethods4.parseAttachments(context4, params5);
                wait = params5.optBoolean("wait", false);
                int timeoutSec = RangesKt.coerceIn(params5.optInt("waitTimeout", 600), 1, 1800);
                ThinkingLevel thinkingLevel = chatMutationMethods4.parseThinkingLevel(params5);
                HeadlessChatRunner headlessChatRunner3 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(text3);
                if (wait) {
                    z = true;
                } else {
                    z = false;
                }
                c00321.L$0 = context4;
                c00321.L$1 = text3;
                c00321.L$2 = app4;
                c00321.L$3 = sessionId;
                c00321.L$4 = overrideName;
                c00321.L$5 = null;
                c00321.I$0 = i3;
                c00321.label = 3;
                z2 = false;
                context5 = context4;
                boolean z4 = z;
                app5 = app4;
                text4 = text3;
                str3 = "prompt";
                $result = headlessChatRunner3.prompt(context4, sessionId, text3, (128 & 8) != 0 ? CollectionsKt.emptyList() : attachments, (128 & 16) != 0 ? null : thinkingLevel, z4, 1000 * ((long) timeoutSec), (128 & 128) != 0 ? CollectionsKt.emptyList() : null, c00321);
                obj = coroutine_suspended;
                if ($result == obj) {
                    return obj;
                }
                sessionId2 = sessionId;
                context6 = context5;
                overrideName2 = overrideName;
                text5 = text4;
                app6 = app5;
                result = (HeadlessChatRunner.PromptResult) $result;
                ChatDao dao$app_githubDebug = app6.getChatRepository().getDao$app_githubDebug();
                c00321.L$0 = context6;
                c00321.L$1 = text5;
                c00321.L$2 = app6;
                c00321.L$3 = sessionId2;
                c00321.L$4 = overrideName2;
                c00321.L$5 = result;
                c00321.I$0 = i3;
                c00321.label = 4;
                $result = dao$app_githubDebug.loadMessages(sessionId2, c00321);
                if ($result == obj) {
                    return obj;
                }
                overrideName3 = overrideName2;
                sessionId3 = sessionId2;
                result2 = result;
                List $this$lastOrNull$iv = (List) $result;
                iterator$iv = $this$lastOrNull$iv.listIterator($this$lastOrNull$iv.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                    } else {
                        element$iv = null;
                    }
                    userMsg = (MessageEntity) element$iv;
                    if (overrideName3 == null) {
                        ChatDao dao$app_githubDebug2 = app6.getChatRepository().getDao$app_githubDebug();
                        c00321.L$0 = context6;
                        c00321.L$1 = text5;
                        c00321.L$2 = sessionId3;
                        c00321.L$3 = result2;
                        c00321.L$4 = userMsg;
                        str4 = null;
                        c00321.L$5 = null;
                        c00321.I$0 = i3;
                        c00321.label = 5;
                        $result = dao$app_githubDebug2.getSession(sessionId3, c00321);
                        if ($result == obj) {
                            return obj;
                        }
                        i4 = i3;
                        text6 = text5;
                        it = (ChatSessionEntity) $result;
                        if (it != null) {
                            overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                            i3 = i4;
                            text5 = text6;
                        } else {
                            i3 = i4;
                            text5 = text6;
                            overrideName3 = str4;
                        }
                    }
                    obj2 = overrideName3;
                    $this$prompt_u24lambda_u249 = new JSONObject();
                    $this$prompt_u24lambda_u249.put(str5, sessionId3);
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    $this$prompt_u24lambda_u249.put("isNewSession", z3);
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("modelName", obj2);
                    $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                    $this$prompt_u24lambda_u249.put(str3, text5);
                    responseText = result2.getResponseText();
                    if (responseText == null) {
                        responseText = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("responseText", responseText);
                    if (userMsg != null || (id = userMsg.getId()) == null) {
                        id = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("userMessageId", id);
                    if (result2.getTimedOut()) {
                        $this$prompt_u24lambda_u249.put("timedOut", true);
                    }
                    return $this$prompt_u24lambda_u249;
                } while (!Intrinsics.areEqual(((MessageEntity) element$iv).getRole(), "user"));
                userMsg = (MessageEntity) element$iv;
                if (overrideName3 == null) {
                    ChatDao dao$app_githubDebug3 = app6.getChatRepository().getDao$app_githubDebug();
                    c00321.L$0 = context6;
                    c00321.L$1 = text5;
                    c00321.L$2 = sessionId3;
                    c00321.L$3 = result2;
                    c00321.L$4 = userMsg;
                    str4 = null;
                    c00321.L$5 = null;
                    c00321.I$0 = i3;
                    c00321.label = 5;
                    $result = dao$app_githubDebug3.getSession(sessionId3, c00321);
                    if ($result == obj) {
                        return obj;
                    }
                    i4 = i3;
                    text6 = text5;
                    it = (ChatSessionEntity) $result;
                    if (it != null) {
                        overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                        i3 = i4;
                        text5 = text6;
                    } else {
                        i3 = i4;
                        text5 = text6;
                        overrideName3 = str4;
                    }
                }
                obj2 = overrideName3;
                $this$prompt_u24lambda_u249 = new JSONObject();
                $this$prompt_u24lambda_u249.put(str5, sessionId3);
                if (i3 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                $this$prompt_u24lambda_u249.put("isNewSession", z3);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("modelName", obj2);
                $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                $this$prompt_u24lambda_u249.put(str3, text5);
                responseText = result2.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("responseText", responseText);
                if (userMsg != null) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("userMessageId", id);
                if (result2.getTimedOut()) {
                    $this$prompt_u24lambda_u249.put("timedOut", true);
                }
                return $this$prompt_u24lambda_u249;
            case 1:
                int i7 = c00321.I$0;
                app2 = (MinisApp) c00321.L$4;
                text = (String) c00321.L$3;
                params3 = (JSONObject) c00321.L$2;
                context2 = (Context) c00321.L$1;
                chatMutationMethods2 = (ChatMutationMethods) c00321.L$0;
                ResultKt.throwOnFailure($result);
                i2 = i7;
                objEnsureSession$default = $result;
                existingId = (String) objEnsureSession$default;
                i = i2;
                ChatMutationMethods chatMutationMethods6 = chatMutationMethods2;
                app = app2;
                params2 = params3;
                chatMutationMethods = chatMutationMethods6;
                if (params2.has("modelEntryId")) {
                    str = null;
                } else {
                    str = null;
                }
                chatMutationMethods3 = chatMutationMethods;
                String modelEntryId2 = str;
                if (params2.has("modelGroupId")) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                context3 = context2;
                String modelGroupId2 = str2;
                HeadlessChatRunner headlessChatRunner4 = HeadlessChatRunner.INSTANCE;
                c00321.L$0 = chatMutationMethods3;
                c00321.L$1 = context3;
                c00321.L$2 = params2;
                c00321.L$3 = text;
                c00321.L$4 = app;
                c00321.L$5 = existingId;
                c00321.I$0 = i;
                c00321.label = 2;
                sessionId = existingId;
                params4 = params2;
                text2 = text;
                app3 = app;
                objApplyModelOverride = headlessChatRunner4.applyModelOverride(context3, sessionId, modelEntryId2, modelGroupId2, c00321);
                if (objApplyModelOverride == coroutine_suspended) {
                    return coroutine_suspended;
                }
                chatMutationMethods4 = chatMutationMethods3;
                params5 = params4;
                app4 = app3;
                context4 = context3;
                i3 = i;
                text3 = text2;
                overrideName = (String) objApplyModelOverride;
                List<InputAttachment> attachments2 = chatMutationMethods4.parseAttachments(context4, params5);
                wait = params5.optBoolean("wait", false);
                int timeoutSec2 = RangesKt.coerceIn(params5.optInt("waitTimeout", 600), 1, 1800);
                ThinkingLevel thinkingLevel2 = chatMutationMethods4.parseThinkingLevel(params5);
                HeadlessChatRunner headlessChatRunner5 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(text3);
                if (wait) {
                    z = true;
                } else {
                    z = false;
                }
                c00321.L$0 = context4;
                c00321.L$1 = text3;
                c00321.L$2 = app4;
                c00321.L$3 = sessionId;
                c00321.L$4 = overrideName;
                c00321.L$5 = null;
                c00321.I$0 = i3;
                c00321.label = 3;
                z2 = false;
                context5 = context4;
                boolean z5 = z;
                app5 = app4;
                text4 = text3;
                str3 = "prompt";
                $result = headlessChatRunner5.prompt(context4, sessionId, text3, (128 & 8) != 0 ? CollectionsKt.emptyList() : attachments2, (128 & 16) != 0 ? null : thinkingLevel2, z5, 1000 * ((long) timeoutSec2), (128 & 128) != 0 ? CollectionsKt.emptyList() : null, c00321);
                obj = coroutine_suspended;
                if ($result == obj) {
                    return obj;
                }
                sessionId2 = sessionId;
                context6 = context5;
                overrideName2 = overrideName;
                text5 = text4;
                app6 = app5;
                result = (HeadlessChatRunner.PromptResult) $result;
                ChatDao dao$app_githubDebug4 = app6.getChatRepository().getDao$app_githubDebug();
                c00321.L$0 = context6;
                c00321.L$1 = text5;
                c00321.L$2 = app6;
                c00321.L$3 = sessionId2;
                c00321.L$4 = overrideName2;
                c00321.L$5 = result;
                c00321.I$0 = i3;
                c00321.label = 4;
                $result = dao$app_githubDebug4.loadMessages(sessionId2, c00321);
                if ($result == obj) {
                    return obj;
                }
                overrideName3 = overrideName2;
                sessionId3 = sessionId2;
                result2 = result;
                List $this$lastOrNull$iv2 = (List) $result;
                iterator$iv = $this$lastOrNull$iv2.listIterator($this$lastOrNull$iv2.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                    } else {
                        element$iv = null;
                    }
                    userMsg = (MessageEntity) element$iv;
                    if (overrideName3 == null) {
                        ChatDao dao$app_githubDebug5 = app6.getChatRepository().getDao$app_githubDebug();
                        c00321.L$0 = context6;
                        c00321.L$1 = text5;
                        c00321.L$2 = sessionId3;
                        c00321.L$3 = result2;
                        c00321.L$4 = userMsg;
                        str4 = null;
                        c00321.L$5 = null;
                        c00321.I$0 = i3;
                        c00321.label = 5;
                        $result = dao$app_githubDebug5.getSession(sessionId3, c00321);
                        if ($result == obj) {
                            return obj;
                        }
                        i4 = i3;
                        text6 = text5;
                        it = (ChatSessionEntity) $result;
                        if (it != null) {
                            overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                            i3 = i4;
                            text5 = text6;
                        } else {
                            i3 = i4;
                            text5 = text6;
                            overrideName3 = str4;
                        }
                    }
                    obj2 = overrideName3;
                    $this$prompt_u24lambda_u249 = new JSONObject();
                    $this$prompt_u24lambda_u249.put(str5, sessionId3);
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    $this$prompt_u24lambda_u249.put("isNewSession", z3);
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("modelName", obj2);
                    $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                    $this$prompt_u24lambda_u249.put(str3, text5);
                    responseText = result2.getResponseText();
                    if (responseText == null) {
                        responseText = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("responseText", responseText);
                    if (userMsg != null) {
                        id = JSONObject.NULL;
                    } else {
                        id = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("userMessageId", id);
                    if (result2.getTimedOut()) {
                        $this$prompt_u24lambda_u249.put("timedOut", true);
                    }
                    return $this$prompt_u24lambda_u249;
                } while (!Intrinsics.areEqual(((MessageEntity) element$iv).getRole(), "user"));
                userMsg = (MessageEntity) element$iv;
                if (overrideName3 == null) {
                    ChatDao dao$app_githubDebug6 = app6.getChatRepository().getDao$app_githubDebug();
                    c00321.L$0 = context6;
                    c00321.L$1 = text5;
                    c00321.L$2 = sessionId3;
                    c00321.L$3 = result2;
                    c00321.L$4 = userMsg;
                    str4 = null;
                    c00321.L$5 = null;
                    c00321.I$0 = i3;
                    c00321.label = 5;
                    $result = dao$app_githubDebug6.getSession(sessionId3, c00321);
                    if ($result == obj) {
                        return obj;
                    }
                    i4 = i3;
                    text6 = text5;
                    it = (ChatSessionEntity) $result;
                    if (it != null) {
                        overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                        i3 = i4;
                        text5 = text6;
                    } else {
                        i3 = i4;
                        text5 = text6;
                        overrideName3 = str4;
                    }
                }
                obj2 = overrideName3;
                $this$prompt_u24lambda_u249 = new JSONObject();
                $this$prompt_u24lambda_u249.put(str5, sessionId3);
                if (i3 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                $this$prompt_u24lambda_u249.put("isNewSession", z3);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("modelName", obj2);
                $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                $this$prompt_u24lambda_u249.put(str3, text5);
                responseText = result2.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("responseText", responseText);
                if (userMsg != null) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("userMessageId", id);
                if (result2.getTimedOut()) {
                    $this$prompt_u24lambda_u249.put("timedOut", true);
                }
                return $this$prompt_u24lambda_u249;
            case 2:
                int i8 = c00321.I$0;
                String sessionId4 = (String) c00321.L$5;
                MinisApp app8 = (MinisApp) c00321.L$4;
                String text8 = (String) c00321.L$3;
                params5 = (JSONObject) c00321.L$2;
                Context context7 = (Context) c00321.L$1;
                ChatMutationMethods chatMutationMethods7 = (ChatMutationMethods) c00321.L$0;
                ResultKt.throwOnFailure($result);
                i3 = i8;
                sessionId = sessionId4;
                app4 = app8;
                context4 = context7;
                chatMutationMethods4 = chatMutationMethods7;
                objApplyModelOverride = $result;
                text3 = text8;
                overrideName = (String) objApplyModelOverride;
                List<InputAttachment> attachments3 = chatMutationMethods4.parseAttachments(context4, params5);
                wait = params5.optBoolean("wait", false);
                int timeoutSec3 = RangesKt.coerceIn(params5.optInt("waitTimeout", 600), 1, 1800);
                ThinkingLevel thinkingLevel3 = chatMutationMethods4.parseThinkingLevel(params5);
                HeadlessChatRunner headlessChatRunner6 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(text3);
                if (wait) {
                    z = true;
                } else {
                    z = false;
                }
                c00321.L$0 = context4;
                c00321.L$1 = text3;
                c00321.L$2 = app4;
                c00321.L$3 = sessionId;
                c00321.L$4 = overrideName;
                c00321.L$5 = null;
                c00321.I$0 = i3;
                c00321.label = 3;
                z2 = false;
                context5 = context4;
                boolean z6 = z;
                app5 = app4;
                text4 = text3;
                str3 = "prompt";
                $result = headlessChatRunner6.prompt(context4, sessionId, text3, (128 & 8) != 0 ? CollectionsKt.emptyList() : attachments3, (128 & 16) != 0 ? null : thinkingLevel3, z6, 1000 * ((long) timeoutSec3), (128 & 128) != 0 ? CollectionsKt.emptyList() : null, c00321);
                obj = coroutine_suspended;
                if ($result == obj) {
                    return obj;
                }
                sessionId2 = sessionId;
                context6 = context5;
                overrideName2 = overrideName;
                text5 = text4;
                app6 = app5;
                result = (HeadlessChatRunner.PromptResult) $result;
                ChatDao dao$app_githubDebug7 = app6.getChatRepository().getDao$app_githubDebug();
                c00321.L$0 = context6;
                c00321.L$1 = text5;
                c00321.L$2 = app6;
                c00321.L$3 = sessionId2;
                c00321.L$4 = overrideName2;
                c00321.L$5 = result;
                c00321.I$0 = i3;
                c00321.label = 4;
                $result = dao$app_githubDebug7.loadMessages(sessionId2, c00321);
                if ($result == obj) {
                    return obj;
                }
                overrideName3 = overrideName2;
                sessionId3 = sessionId2;
                result2 = result;
                List $this$lastOrNull$iv3 = (List) $result;
                iterator$iv = $this$lastOrNull$iv3.listIterator($this$lastOrNull$iv3.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                    } else {
                        element$iv = null;
                    }
                    userMsg = (MessageEntity) element$iv;
                    if (overrideName3 == null) {
                        ChatDao dao$app_githubDebug8 = app6.getChatRepository().getDao$app_githubDebug();
                        c00321.L$0 = context6;
                        c00321.L$1 = text5;
                        c00321.L$2 = sessionId3;
                        c00321.L$3 = result2;
                        c00321.L$4 = userMsg;
                        str4 = null;
                        c00321.L$5 = null;
                        c00321.I$0 = i3;
                        c00321.label = 5;
                        $result = dao$app_githubDebug8.getSession(sessionId3, c00321);
                        if ($result == obj) {
                            return obj;
                        }
                        i4 = i3;
                        text6 = text5;
                        it = (ChatSessionEntity) $result;
                        if (it != null) {
                            overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                            i3 = i4;
                            text5 = text6;
                        } else {
                            i3 = i4;
                            text5 = text6;
                            overrideName3 = str4;
                        }
                    }
                    obj2 = overrideName3;
                    $this$prompt_u24lambda_u249 = new JSONObject();
                    $this$prompt_u24lambda_u249.put(str5, sessionId3);
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    $this$prompt_u24lambda_u249.put("isNewSession", z3);
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("modelName", obj2);
                    $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                    $this$prompt_u24lambda_u249.put(str3, text5);
                    responseText = result2.getResponseText();
                    if (responseText == null) {
                        responseText = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("responseText", responseText);
                    if (userMsg != null) {
                        id = JSONObject.NULL;
                    } else {
                        id = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("userMessageId", id);
                    if (result2.getTimedOut()) {
                        $this$prompt_u24lambda_u249.put("timedOut", true);
                    }
                    return $this$prompt_u24lambda_u249;
                } while (!Intrinsics.areEqual(((MessageEntity) element$iv).getRole(), "user"));
                userMsg = (MessageEntity) element$iv;
                if (overrideName3 == null) {
                    ChatDao dao$app_githubDebug9 = app6.getChatRepository().getDao$app_githubDebug();
                    c00321.L$0 = context6;
                    c00321.L$1 = text5;
                    c00321.L$2 = sessionId3;
                    c00321.L$3 = result2;
                    c00321.L$4 = userMsg;
                    str4 = null;
                    c00321.L$5 = null;
                    c00321.I$0 = i3;
                    c00321.label = 5;
                    $result = dao$app_githubDebug9.getSession(sessionId3, c00321);
                    if ($result == obj) {
                        return obj;
                    }
                    i4 = i3;
                    text6 = text5;
                    it = (ChatSessionEntity) $result;
                    if (it != null) {
                        overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                        i3 = i4;
                        text5 = text6;
                    } else {
                        i3 = i4;
                        text5 = text6;
                        overrideName3 = str4;
                    }
                }
                obj2 = overrideName3;
                $this$prompt_u24lambda_u249 = new JSONObject();
                $this$prompt_u24lambda_u249.put(str5, sessionId3);
                if (i3 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                $this$prompt_u24lambda_u249.put("isNewSession", z3);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("modelName", obj2);
                $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                $this$prompt_u24lambda_u249.put(str3, text5);
                responseText = result2.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("responseText", responseText);
                if (userMsg != null) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("userMessageId", id);
                if (result2.getTimedOut()) {
                    $this$prompt_u24lambda_u249.put("timedOut", true);
                }
                return $this$prompt_u24lambda_u249;
            case 3:
                int i9 = c00321.I$0;
                overrideName2 = (String) c00321.L$4;
                sessionId2 = (String) c00321.L$3;
                MinisApp app9 = (MinisApp) c00321.L$2;
                String text9 = (String) c00321.L$1;
                context6 = (Context) c00321.L$0;
                ResultKt.throwOnFailure($result);
                i3 = i9;
                text5 = text9;
                str3 = "prompt";
                obj = coroutine_suspended;
                z2 = false;
                app6 = app9;
                result = (HeadlessChatRunner.PromptResult) $result;
                ChatDao dao$app_githubDebug10 = app6.getChatRepository().getDao$app_githubDebug();
                c00321.L$0 = context6;
                c00321.L$1 = text5;
                c00321.L$2 = app6;
                c00321.L$3 = sessionId2;
                c00321.L$4 = overrideName2;
                c00321.L$5 = result;
                c00321.I$0 = i3;
                c00321.label = 4;
                $result = dao$app_githubDebug10.loadMessages(sessionId2, c00321);
                if ($result == obj) {
                    return obj;
                }
                overrideName3 = overrideName2;
                sessionId3 = sessionId2;
                result2 = result;
                List $this$lastOrNull$iv4 = (List) $result;
                iterator$iv = $this$lastOrNull$iv4.listIterator($this$lastOrNull$iv4.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                    } else {
                        element$iv = null;
                    }
                    userMsg = (MessageEntity) element$iv;
                    if (overrideName3 == null) {
                        ChatDao dao$app_githubDebug11 = app6.getChatRepository().getDao$app_githubDebug();
                        c00321.L$0 = context6;
                        c00321.L$1 = text5;
                        c00321.L$2 = sessionId3;
                        c00321.L$3 = result2;
                        c00321.L$4 = userMsg;
                        str4 = null;
                        c00321.L$5 = null;
                        c00321.I$0 = i3;
                        c00321.label = 5;
                        $result = dao$app_githubDebug11.getSession(sessionId3, c00321);
                        if ($result == obj) {
                            return obj;
                        }
                        i4 = i3;
                        text6 = text5;
                        it = (ChatSessionEntity) $result;
                        if (it != null) {
                            overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                            i3 = i4;
                            text5 = text6;
                        } else {
                            i3 = i4;
                            text5 = text6;
                            overrideName3 = str4;
                        }
                    }
                    obj2 = overrideName3;
                    $this$prompt_u24lambda_u249 = new JSONObject();
                    $this$prompt_u24lambda_u249.put(str5, sessionId3);
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    $this$prompt_u24lambda_u249.put("isNewSession", z3);
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("modelName", obj2);
                    $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                    $this$prompt_u24lambda_u249.put(str3, text5);
                    responseText = result2.getResponseText();
                    if (responseText == null) {
                        responseText = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("responseText", responseText);
                    if (userMsg != null) {
                        id = JSONObject.NULL;
                    } else {
                        id = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("userMessageId", id);
                    if (result2.getTimedOut()) {
                        $this$prompt_u24lambda_u249.put("timedOut", true);
                    }
                    return $this$prompt_u24lambda_u249;
                } while (!Intrinsics.areEqual(((MessageEntity) element$iv).getRole(), "user"));
                userMsg = (MessageEntity) element$iv;
                if (overrideName3 == null) {
                    ChatDao dao$app_githubDebug12 = app6.getChatRepository().getDao$app_githubDebug();
                    c00321.L$0 = context6;
                    c00321.L$1 = text5;
                    c00321.L$2 = sessionId3;
                    c00321.L$3 = result2;
                    c00321.L$4 = userMsg;
                    str4 = null;
                    c00321.L$5 = null;
                    c00321.I$0 = i3;
                    c00321.label = 5;
                    $result = dao$app_githubDebug12.getSession(sessionId3, c00321);
                    if ($result == obj) {
                        return obj;
                    }
                    i4 = i3;
                    text6 = text5;
                    it = (ChatSessionEntity) $result;
                    if (it != null) {
                        overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                        i3 = i4;
                        text5 = text6;
                    } else {
                        i3 = i4;
                        text5 = text6;
                        overrideName3 = str4;
                    }
                }
                obj2 = overrideName3;
                $this$prompt_u24lambda_u249 = new JSONObject();
                $this$prompt_u24lambda_u249.put(str5, sessionId3);
                if (i3 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                $this$prompt_u24lambda_u249.put("isNewSession", z3);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("modelName", obj2);
                $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                $this$prompt_u24lambda_u249.put(str3, text5);
                responseText = result2.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("responseText", responseText);
                if (userMsg != null) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("userMessageId", id);
                if (result2.getTimedOut()) {
                    $this$prompt_u24lambda_u249.put("timedOut", true);
                }
                return $this$prompt_u24lambda_u249;
            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                int i10 = c00321.I$0;
                HeadlessChatRunner.PromptResult result3 = (HeadlessChatRunner.PromptResult) c00321.L$5;
                String overrideName4 = (String) c00321.L$4;
                sessionId3 = (String) c00321.L$3;
                app6 = (MinisApp) c00321.L$2;
                String text10 = (String) c00321.L$1;
                Context context8 = (Context) c00321.L$0;
                ResultKt.throwOnFailure($result);
                i3 = i10;
                text5 = text10;
                context6 = context8;
                str3 = "prompt";
                str5 = "sessionId";
                obj = coroutine_suspended;
                z2 = false;
                overrideName3 = overrideName4;
                result2 = result3;
                List $this$lastOrNull$iv5 = (List) $result;
                iterator$iv = $this$lastOrNull$iv5.listIterator($this$lastOrNull$iv5.size());
                do {
                    if (iterator$iv.hasPrevious()) {
                        element$iv = iterator$iv.previous();
                    } else {
                        element$iv = null;
                    }
                    userMsg = (MessageEntity) element$iv;
                    if (overrideName3 == null) {
                        ChatDao dao$app_githubDebug13 = app6.getChatRepository().getDao$app_githubDebug();
                        c00321.L$0 = context6;
                        c00321.L$1 = text5;
                        c00321.L$2 = sessionId3;
                        c00321.L$3 = result2;
                        c00321.L$4 = userMsg;
                        str4 = null;
                        c00321.L$5 = null;
                        c00321.I$0 = i3;
                        c00321.label = 5;
                        $result = dao$app_githubDebug13.getSession(sessionId3, c00321);
                        if ($result == obj) {
                            return obj;
                        }
                        i4 = i3;
                        text6 = text5;
                        it = (ChatSessionEntity) $result;
                        if (it != null) {
                            overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                            i3 = i4;
                            text5 = text6;
                        } else {
                            i3 = i4;
                            text5 = text6;
                            overrideName3 = str4;
                        }
                    }
                    obj2 = overrideName3;
                    $this$prompt_u24lambda_u249 = new JSONObject();
                    $this$prompt_u24lambda_u249.put(str5, sessionId3);
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = z2;
                    }
                    $this$prompt_u24lambda_u249.put("isNewSession", z3);
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("modelName", obj2);
                    $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                    $this$prompt_u24lambda_u249.put(str3, text5);
                    responseText = result2.getResponseText();
                    if (responseText == null) {
                        responseText = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("responseText", responseText);
                    if (userMsg != null) {
                        id = JSONObject.NULL;
                    } else {
                        id = JSONObject.NULL;
                    }
                    $this$prompt_u24lambda_u249.put("userMessageId", id);
                    if (result2.getTimedOut()) {
                        $this$prompt_u24lambda_u249.put("timedOut", true);
                    }
                    return $this$prompt_u24lambda_u249;
                } while (!Intrinsics.areEqual(((MessageEntity) element$iv).getRole(), "user"));
                userMsg = (MessageEntity) element$iv;
                if (overrideName3 == null) {
                    ChatDao dao$app_githubDebug14 = app6.getChatRepository().getDao$app_githubDebug();
                    c00321.L$0 = context6;
                    c00321.L$1 = text5;
                    c00321.L$2 = sessionId3;
                    c00321.L$3 = result2;
                    c00321.L$4 = userMsg;
                    str4 = null;
                    c00321.L$5 = null;
                    c00321.I$0 = i3;
                    c00321.label = 5;
                    $result = dao$app_githubDebug14.getSession(sessionId3, c00321);
                    if ($result == obj) {
                        return obj;
                    }
                    i4 = i3;
                    text6 = text5;
                    it = (ChatSessionEntity) $result;
                    if (it != null) {
                        overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                        i3 = i4;
                        text5 = text6;
                    } else {
                        i3 = i4;
                        text5 = text6;
                        overrideName3 = str4;
                    }
                }
                obj2 = overrideName3;
                $this$prompt_u24lambda_u249 = new JSONObject();
                $this$prompt_u24lambda_u249.put(str5, sessionId3);
                if (i3 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                $this$prompt_u24lambda_u249.put("isNewSession", z3);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("modelName", obj2);
                $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                $this$prompt_u24lambda_u249.put(str3, text5);
                responseText = result2.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("responseText", responseText);
                if (userMsg != null) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("userMessageId", id);
                if (result2.getTimedOut()) {
                    $this$prompt_u24lambda_u249.put("timedOut", true);
                }
                return $this$prompt_u24lambda_u249;
            case 5:
                i4 = c00321.I$0;
                userMsg = (MessageEntity) c00321.L$4;
                result2 = (HeadlessChatRunner.PromptResult) c00321.L$3;
                sessionId3 = (String) c00321.L$2;
                text6 = (String) c00321.L$1;
                context6 = (Context) c00321.L$0;
                ResultKt.throwOnFailure($result);
                str3 = "prompt";
                str5 = "sessionId";
                str4 = null;
                z2 = false;
                it = (ChatSessionEntity) $result;
                if (it != null) {
                    overrideName3 = INSTANCE.resolveDisplay(context6, it.getModelId());
                    i3 = i4;
                    text5 = text6;
                } else {
                    i3 = i4;
                    text5 = text6;
                    overrideName3 = str4;
                }
                obj2 = overrideName3;
                $this$prompt_u24lambda_u249 = new JSONObject();
                $this$prompt_u24lambda_u249.put(str5, sessionId3);
                if (i3 != 0) {
                    z3 = true;
                } else {
                    z3 = z2;
                }
                $this$prompt_u24lambda_u249.put("isNewSession", z3);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("modelName", obj2);
                $this$prompt_u24lambda_u249.put("status", result2.getStatus());
                $this$prompt_u24lambda_u249.put(str3, text5);
                responseText = result2.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("responseText", responseText);
                if (userMsg != null) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$prompt_u24lambda_u249.put("userMessageId", id);
                if (result2.getTimedOut()) {
                    $this$prompt_u24lambda_u249.put("timedOut", true);
                }
                return $this$prompt_u24lambda_u249;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:38:0x0108  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX WARN: Code duplicated, block: B:65:0x0179 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x017a  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x0203  */
    /* JADX WARN: Code duplicated, block: B:83:0x0205  */
    /* JADX WARN: Code duplicated, block: B:86:0x0221  */
    /* JADX WARN: Code duplicated, block: B:89:0x0233  */
    /* JADX WARN: Code duplicated, block: B:92:0x0240  */
    /* JADX WARN: Code duplicated, block: B:95:0x024d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0255  */
    public final Object retry(Context context, JSONObject jSONObject, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00341 c00341;
        JSONObject params;
        MinisApp app;
        Context context2;
        Object obj;
        String sessionId;
        String messageId;
        String modelEntryId;
        String modelGroupId;
        Context context3;
        String messageId2;
        JSONObject params2;
        String sessionId2;
        Object objApplyModelOverride;
        Context context4;
        JSONObject params3;
        MinisApp app2;
        String sessionId3;
        MinisApp app3;
        String overrideName;
        Context context5;
        String sessionId4;
        Object objRetry;
        MinisApp app4;
        Context context6;
        HeadlessChatRunner.PromptResult result;
        String strResolveDisplay;
        String str;
        Object session;
        Object obj2;
        JSONObject $this$retry_u24lambda_u2415;
        Object retriedMessageId;
        Object responseText;
        ChatSessionEntity it;
        if (continuation instanceof C00341) {
            c00341 = (C00341) continuation;
            if ((c00341.label & Integer.MIN_VALUE) != 0) {
                c00341.label -= Integer.MIN_VALUE;
            } else {
                c00341 = new C00341(continuation);
            }
        } else {
            c00341 = new C00341(continuation);
        }
        Object $result = c00341.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00341.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                params = jSONObject;
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                String sessionId5 = strOptString;
                MinisApp app5 = app(context);
                ChatDao dao$app_githubDebug = app5.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId5);
                c00341.L$0 = context;
                c00341.L$1 = params;
                c00341.L$2 = sessionId5;
                c00341.L$3 = app5;
                c00341.label = 1;
                Object session2 = dao$app_githubDebug.getSession(sessionId5, c00341);
                if (session2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                app = app5;
                context2 = context;
                obj = session2;
                sessionId = sessionId5;
                if (((ChatSessionEntity) obj) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                if (params.has("messageId") || params.isNull("messageId")) {
                    messageId = null;
                } else {
                    String strOptString2 = params.optString("messageId");
                    if (strOptString2.length() == 0) {
                        strOptString2 = null;
                    }
                    messageId = strOptString2;
                }
                if (params.has("modelEntryId") || params.isNull("modelEntryId")) {
                    modelEntryId = null;
                } else {
                    String strOptString3 = params.optString("modelEntryId");
                    if (strOptString3.length() == 0) {
                        strOptString3 = null;
                    }
                    modelEntryId = strOptString3;
                }
                if (params.has("modelGroupId") || params.isNull("modelGroupId")) {
                    modelGroupId = null;
                } else {
                    String strOptString4 = params.optString("modelGroupId");
                    if (strOptString4.length() == 0) {
                        strOptString4 = null;
                    }
                    modelGroupId = strOptString4;
                }
                HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(sessionId);
                c00341.L$0 = context2;
                c00341.L$1 = params;
                c00341.L$2 = sessionId;
                c00341.L$3 = app;
                c00341.L$4 = messageId;
                c00341.label = 2;
                context3 = context2;
                messageId2 = messageId;
                params2 = params;
                sessionId2 = sessionId;
                objApplyModelOverride = headlessChatRunner.applyModelOverride(context3, sessionId, modelEntryId, modelGroupId, c00341);
                if (objApplyModelOverride == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context4 = context3;
                params3 = params2;
                app2 = app;
                sessionId3 = sessionId2;
                String overrideName2 = (String) objApplyModelOverride;
                boolean wait = params3.optBoolean("wait", false);
                int timeoutSec = RangesKt.coerceIn(params3.optInt("waitTimeout", 600), 1, 1800);
                HeadlessChatRunner headlessChatRunner2 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(sessionId3);
                boolean z = wait;
                app3 = app2;
                c00341.L$0 = context4;
                c00341.L$1 = sessionId3;
                c00341.L$2 = app3;
                c00341.L$3 = overrideName2;
                c00341.L$4 = null;
                c00341.label = 3;
                String str2 = messageId2;
                overrideName = overrideName2;
                context5 = context4;
                sessionId4 = sessionId3;
                objRetry = headlessChatRunner2.retry(context4, sessionId3, str2, z, ((long) timeoutSec) * 1000, c00341);
                if (objRetry == coroutine_suspended) {
                    return coroutine_suspended;
                }
                app4 = app3;
                context6 = context5;
                result = (HeadlessChatRunner.PromptResult) objRetry;
                if (overrideName == null) {
                    ChatDao dao$app_githubDebug2 = app4.getChatRepository().getDao$app_githubDebug();
                    Intrinsics.checkNotNull(sessionId4);
                    c00341.L$0 = context6;
                    c00341.L$1 = sessionId4;
                    c00341.L$2 = result;
                    str = null;
                    c00341.L$3 = null;
                    c00341.label = 4;
                    session = dao$app_githubDebug2.getSession(sessionId4, c00341);
                    if (session == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = (ChatSessionEntity) session;
                    if (it != null) {
                        strResolveDisplay = INSTANCE.resolveDisplay(context6, it.getModelId());
                    } else {
                        strResolveDisplay = str;
                    }
                } else {
                    strResolveDisplay = overrideName;
                }
                obj2 = strResolveDisplay;
                $this$retry_u24lambda_u2415 = new JSONObject();
                $this$retry_u24lambda_u2415.put("sessionId", sessionId4);
                $this$retry_u24lambda_u2415.put("status", result.getStatus());
                retriedMessageId = result.getRetriedMessageId();
                if (retriedMessageId == null) {
                    retriedMessageId = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("retriedMessageId", retriedMessageId);
                $this$retry_u24lambda_u2415.put("deletedMessageCount", result.getDeletedMessageCount());
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("modelName", obj2);
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("responseText", responseText);
                if (result.getTimedOut()) {
                    $this$retry_u24lambda_u2415.put("timedOut", true);
                }
                return $this$retry_u24lambda_u2415;
            case 1:
                MinisApp app6 = (MinisApp) c00341.L$3;
                String sessionId6 = (String) c00341.L$2;
                JSONObject params4 = (JSONObject) c00341.L$1;
                Context context7 = (Context) c00341.L$0;
                ResultKt.throwOnFailure($result);
                app = app6;
                sessionId = sessionId6;
                params = params4;
                context2 = context7;
                obj = $result;
                if (((ChatSessionEntity) obj) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                if (params.has("messageId")) {
                    messageId = null;
                } else {
                    messageId = null;
                }
                if (params.has("modelEntryId")) {
                    modelEntryId = null;
                } else {
                    modelEntryId = null;
                }
                if (params.has("modelGroupId")) {
                    modelGroupId = null;
                } else {
                    modelGroupId = null;
                }
                HeadlessChatRunner headlessChatRunner3 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(sessionId);
                c00341.L$0 = context2;
                c00341.L$1 = params;
                c00341.L$2 = sessionId;
                c00341.L$3 = app;
                c00341.L$4 = messageId;
                c00341.label = 2;
                context3 = context2;
                messageId2 = messageId;
                params2 = params;
                sessionId2 = sessionId;
                objApplyModelOverride = headlessChatRunner3.applyModelOverride(context3, sessionId, modelEntryId, modelGroupId, c00341);
                if (objApplyModelOverride == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context4 = context3;
                params3 = params2;
                app2 = app;
                sessionId3 = sessionId2;
                String overrideName3 = (String) objApplyModelOverride;
                boolean wait2 = params3.optBoolean("wait", false);
                int timeoutSec2 = RangesKt.coerceIn(params3.optInt("waitTimeout", 600), 1, 1800);
                HeadlessChatRunner headlessChatRunner4 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(sessionId3);
                if (wait2) {
                }
                app3 = app2;
                c00341.L$0 = context4;
                c00341.L$1 = sessionId3;
                c00341.L$2 = app3;
                c00341.L$3 = overrideName3;
                c00341.L$4 = null;
                c00341.label = 3;
                String str3 = messageId2;
                overrideName = overrideName3;
                context5 = context4;
                sessionId4 = sessionId3;
                objRetry = headlessChatRunner4.retry(context4, sessionId3, str3, z, ((long) timeoutSec2) * 1000, c00341);
                if (objRetry == coroutine_suspended) {
                    return coroutine_suspended;
                }
                app4 = app3;
                context6 = context5;
                result = (HeadlessChatRunner.PromptResult) objRetry;
                if (overrideName == null) {
                    ChatDao dao$app_githubDebug3 = app4.getChatRepository().getDao$app_githubDebug();
                    Intrinsics.checkNotNull(sessionId4);
                    c00341.L$0 = context6;
                    c00341.L$1 = sessionId4;
                    c00341.L$2 = result;
                    str = null;
                    c00341.L$3 = null;
                    c00341.label = 4;
                    session = dao$app_githubDebug3.getSession(sessionId4, c00341);
                    if (session == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = (ChatSessionEntity) session;
                    if (it != null) {
                        strResolveDisplay = INSTANCE.resolveDisplay(context6, it.getModelId());
                    } else {
                        strResolveDisplay = str;
                    }
                } else {
                    strResolveDisplay = overrideName;
                }
                obj2 = strResolveDisplay;
                $this$retry_u24lambda_u2415 = new JSONObject();
                $this$retry_u24lambda_u2415.put("sessionId", sessionId4);
                $this$retry_u24lambda_u2415.put("status", result.getStatus());
                retriedMessageId = result.getRetriedMessageId();
                if (retriedMessageId == null) {
                    retriedMessageId = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("retriedMessageId", retriedMessageId);
                $this$retry_u24lambda_u2415.put("deletedMessageCount", result.getDeletedMessageCount());
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("modelName", obj2);
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("responseText", responseText);
                if (result.getTimedOut()) {
                    $this$retry_u24lambda_u2415.put("timedOut", true);
                }
                return $this$retry_u24lambda_u2415;
            case 2:
                String messageId3 = (String) c00341.L$4;
                MinisApp app7 = (MinisApp) c00341.L$3;
                String sessionId7 = (String) c00341.L$2;
                params3 = (JSONObject) c00341.L$1;
                Context context8 = (Context) c00341.L$0;
                ResultKt.throwOnFailure($result);
                messageId2 = messageId3;
                app2 = app7;
                sessionId3 = sessionId7;
                context4 = context8;
                objApplyModelOverride = $result;
                String overrideName4 = (String) objApplyModelOverride;
                boolean wait3 = params3.optBoolean("wait", false);
                int timeoutSec3 = RangesKt.coerceIn(params3.optInt("waitTimeout", 600), 1, 1800);
                HeadlessChatRunner headlessChatRunner5 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(sessionId3);
                if (wait3) {
                }
                app3 = app2;
                c00341.L$0 = context4;
                c00341.L$1 = sessionId3;
                c00341.L$2 = app3;
                c00341.L$3 = overrideName4;
                c00341.L$4 = null;
                c00341.label = 3;
                String str4 = messageId2;
                overrideName = overrideName4;
                context5 = context4;
                sessionId4 = sessionId3;
                objRetry = headlessChatRunner5.retry(context4, sessionId3, str4, z, ((long) timeoutSec3) * 1000, c00341);
                if (objRetry == coroutine_suspended) {
                    return coroutine_suspended;
                }
                app4 = app3;
                context6 = context5;
                result = (HeadlessChatRunner.PromptResult) objRetry;
                if (overrideName == null) {
                    ChatDao dao$app_githubDebug4 = app4.getChatRepository().getDao$app_githubDebug();
                    Intrinsics.checkNotNull(sessionId4);
                    c00341.L$0 = context6;
                    c00341.L$1 = sessionId4;
                    c00341.L$2 = result;
                    str = null;
                    c00341.L$3 = null;
                    c00341.label = 4;
                    session = dao$app_githubDebug4.getSession(sessionId4, c00341);
                    if (session == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = (ChatSessionEntity) session;
                    if (it != null) {
                        strResolveDisplay = INSTANCE.resolveDisplay(context6, it.getModelId());
                    } else {
                        strResolveDisplay = str;
                    }
                } else {
                    strResolveDisplay = overrideName;
                }
                obj2 = strResolveDisplay;
                $this$retry_u24lambda_u2415 = new JSONObject();
                $this$retry_u24lambda_u2415.put("sessionId", sessionId4);
                $this$retry_u24lambda_u2415.put("status", result.getStatus());
                retriedMessageId = result.getRetriedMessageId();
                if (retriedMessageId == null) {
                    retriedMessageId = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("retriedMessageId", retriedMessageId);
                $this$retry_u24lambda_u2415.put("deletedMessageCount", result.getDeletedMessageCount());
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("modelName", obj2);
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("responseText", responseText);
                if (result.getTimedOut()) {
                    $this$retry_u24lambda_u2415.put("timedOut", true);
                }
                return $this$retry_u24lambda_u2415;
            case 3:
                String overrideName5 = (String) c00341.L$3;
                app4 = (MinisApp) c00341.L$2;
                String sessionId8 = (String) c00341.L$1;
                Context context9 = (Context) c00341.L$0;
                ResultKt.throwOnFailure($result);
                overrideName = overrideName5;
                sessionId4 = sessionId8;
                context6 = context9;
                objRetry = $result;
                result = (HeadlessChatRunner.PromptResult) objRetry;
                if (overrideName == null) {
                    ChatDao dao$app_githubDebug5 = app4.getChatRepository().getDao$app_githubDebug();
                    Intrinsics.checkNotNull(sessionId4);
                    c00341.L$0 = context6;
                    c00341.L$1 = sessionId4;
                    c00341.L$2 = result;
                    str = null;
                    c00341.L$3 = null;
                    c00341.label = 4;
                    session = dao$app_githubDebug5.getSession(sessionId4, c00341);
                    if (session == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    it = (ChatSessionEntity) session;
                    if (it != null) {
                        strResolveDisplay = INSTANCE.resolveDisplay(context6, it.getModelId());
                    } else {
                        strResolveDisplay = str;
                    }
                } else {
                    strResolveDisplay = overrideName;
                }
                obj2 = strResolveDisplay;
                $this$retry_u24lambda_u2415 = new JSONObject();
                $this$retry_u24lambda_u2415.put("sessionId", sessionId4);
                $this$retry_u24lambda_u2415.put("status", result.getStatus());
                retriedMessageId = result.getRetriedMessageId();
                if (retriedMessageId == null) {
                    retriedMessageId = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("retriedMessageId", retriedMessageId);
                $this$retry_u24lambda_u2415.put("deletedMessageCount", result.getDeletedMessageCount());
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("modelName", obj2);
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("responseText", responseText);
                if (result.getTimedOut()) {
                    $this$retry_u24lambda_u2415.put("timedOut", true);
                }
                return $this$retry_u24lambda_u2415;
            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                result = (HeadlessChatRunner.PromptResult) c00341.L$2;
                String sessionId9 = (String) c00341.L$1;
                context6 = (Context) c00341.L$0;
                ResultKt.throwOnFailure($result);
                sessionId4 = sessionId9;
                session = $result;
                str = null;
                it = (ChatSessionEntity) session;
                if (it != null) {
                    strResolveDisplay = INSTANCE.resolveDisplay(context6, it.getModelId());
                } else {
                    strResolveDisplay = str;
                }
                obj2 = strResolveDisplay;
                $this$retry_u24lambda_u2415 = new JSONObject();
                $this$retry_u24lambda_u2415.put("sessionId", sessionId4);
                $this$retry_u24lambda_u2415.put("status", result.getStatus());
                retriedMessageId = result.getRetriedMessageId();
                if (retriedMessageId == null) {
                    retriedMessageId = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("retriedMessageId", retriedMessageId);
                $this$retry_u24lambda_u2415.put("deletedMessageCount", result.getDeletedMessageCount());
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("modelName", obj2);
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$retry_u24lambda_u2415.put("responseText", responseText);
                if (result.getTimedOut()) {
                    $this$retry_u24lambda_u2415.put("timedOut", true);
                }
                return $this$retry_u24lambda_u2415;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:41:0x0117 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x013c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0149  */
    /* JADX WARN: Code duplicated, block: B:50:0x0150  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object rerunFromToolBlock(Context context, JSONObject jSONObject, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00331 c00331;
        JSONObject params;
        Context context2;
        String assistantMessageId;
        String sessionId;
        Object session;
        String sessionId2;
        boolean wait;
        boolean z;
        String sessionId3;
        Object objRerunFromToolBlock;
        HeadlessChatRunner.PromptResult result;
        JSONObject $this$rerunFromToolBlock_u24lambda_u2419;
        Object responseText;
        if (continuation instanceof C00331) {
            c00331 = (C00331) continuation;
            if ((c00331.label & Integer.MIN_VALUE) != 0) {
                c00331.label -= Integer.MIN_VALUE;
            } else {
                c00331 = new C00331(continuation);
            }
        } else {
            c00331 = new C00331(continuation);
        }
        Object $result = c00331.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00331.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                params = jSONObject;
                context2 = context;
                String strOptString = params.optString("sessionId", "");
                if (!(strOptString.length() == 0)) {
                    String sessionId4 = strOptString;
                    String strOptString2 = params.optString("assistantMessageId", "");
                    if (!(strOptString2.length() == 0)) {
                        assistantMessageId = strOptString2;
                        String strOptString3 = params.optString("blockId", "");
                        if (strOptString3.length() == 0) {
                            throw new RPCException(-32602, "Missing 'blockId' param");
                        }
                        sessionId = strOptString3;
                        MinisApp app = app(context2);
                        ChatDao dao$app_githubDebug = app.getChatRepository().getDao$app_githubDebug();
                        Intrinsics.checkNotNull(sessionId4);
                        c00331.L$0 = context2;
                        c00331.L$1 = params;
                        c00331.L$2 = sessionId4;
                        c00331.L$3 = assistantMessageId;
                        c00331.L$4 = sessionId;
                        c00331.label = 1;
                        session = dao$app_githubDebug.getSession(sessionId4, c00331);
                        if (session == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        sessionId2 = sessionId4;
                        if (((ChatSessionEntity) session) != null) {
                            throw new RPCException(-32602, "Session not found");
                        }
                        wait = params.optBoolean("wait", false);
                        int timeoutSec = RangesKt.coerceIn(params.optInt("waitTimeout", 600), 1, 1800);
                        HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                        Intrinsics.checkNotNull(sessionId2);
                        Intrinsics.checkNotNull(assistantMessageId);
                        Intrinsics.checkNotNull(sessionId);
                        if (wait) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c00331.L$0 = sessionId2;
                        c00331.L$1 = null;
                        c00331.L$2 = null;
                        c00331.L$3 = null;
                        c00331.L$4 = null;
                        c00331.label = 2;
                        sessionId3 = sessionId2;
                        objRerunFromToolBlock = headlessChatRunner.rerunFromToolBlock(context2, sessionId2, assistantMessageId, sessionId, z, 1000 * ((long) timeoutSec), c00331);
                        if (objRerunFromToolBlock == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        result = (HeadlessChatRunner.PromptResult) objRerunFromToolBlock;
                        $this$rerunFromToolBlock_u24lambda_u2419 = new JSONObject();
                        $this$rerunFromToolBlock_u24lambda_u2419.put("sessionId", sessionId3);
                        $this$rerunFromToolBlock_u24lambda_u2419.put("status", result.getStatus());
                        $this$rerunFromToolBlock_u24lambda_u2419.put("deletedMessageCount", result.getDeletedMessageCount());
                        responseText = result.getResponseText();
                        if (responseText == null) {
                            responseText = JSONObject.NULL;
                        }
                        $this$rerunFromToolBlock_u24lambda_u2419.put("responseText", responseText);
                        if (result.getTimedOut()) {
                            $this$rerunFromToolBlock_u24lambda_u2419.put("timedOut", true);
                        }
                        return $this$rerunFromToolBlock_u24lambda_u2419;
                    }
                    throw new RPCException(-32602, "Missing 'assistantMessageId' param");
                }
                throw new RPCException(-32602, "Missing 'sessionId' param");
            case 1:
                String blockId = (String) c00331.L$4;
                String assistantMessageId2 = (String) c00331.L$3;
                String sessionId5 = (String) c00331.L$2;
                params = (JSONObject) c00331.L$1;
                Context context3 = (Context) c00331.L$0;
                ResultKt.throwOnFailure($result);
                assistantMessageId = assistantMessageId2;
                sessionId2 = sessionId5;
                context2 = context3;
                sessionId = blockId;
                session = $result;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                wait = params.optBoolean("wait", false);
                int timeoutSec2 = RangesKt.coerceIn(params.optInt("waitTimeout", 600), 1, 1800);
                HeadlessChatRunner headlessChatRunner2 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(sessionId2);
                Intrinsics.checkNotNull(assistantMessageId);
                Intrinsics.checkNotNull(sessionId);
                if (wait) {
                    z = true;
                } else {
                    z = false;
                }
                c00331.L$0 = sessionId2;
                c00331.L$1 = null;
                c00331.L$2 = null;
                c00331.L$3 = null;
                c00331.L$4 = null;
                c00331.label = 2;
                sessionId3 = sessionId2;
                objRerunFromToolBlock = headlessChatRunner2.rerunFromToolBlock(context2, sessionId2, assistantMessageId, sessionId, z, 1000 * ((long) timeoutSec2), c00331);
                if (objRerunFromToolBlock == coroutine_suspended) {
                    return coroutine_suspended;
                }
                result = (HeadlessChatRunner.PromptResult) objRerunFromToolBlock;
                $this$rerunFromToolBlock_u24lambda_u2419 = new JSONObject();
                $this$rerunFromToolBlock_u24lambda_u2419.put("sessionId", sessionId3);
                $this$rerunFromToolBlock_u24lambda_u2419.put("status", result.getStatus());
                $this$rerunFromToolBlock_u24lambda_u2419.put("deletedMessageCount", result.getDeletedMessageCount());
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$rerunFromToolBlock_u24lambda_u2419.put("responseText", responseText);
                if (result.getTimedOut()) {
                    $this$rerunFromToolBlock_u24lambda_u2419.put("timedOut", true);
                }
                return $this$rerunFromToolBlock_u24lambda_u2419;
            case 2:
                String sessionId6 = (String) c00331.L$0;
                ResultKt.throwOnFailure($result);
                sessionId3 = sessionId6;
                objRerunFromToolBlock = $result;
                result = (HeadlessChatRunner.PromptResult) objRerunFromToolBlock;
                $this$rerunFromToolBlock_u24lambda_u2419 = new JSONObject();
                $this$rerunFromToolBlock_u24lambda_u2419.put("sessionId", sessionId3);
                $this$rerunFromToolBlock_u24lambda_u2419.put("status", result.getStatus());
                $this$rerunFromToolBlock_u24lambda_u2419.put("deletedMessageCount", result.getDeletedMessageCount());
                responseText = result.getResponseText();
                if (responseText == null) {
                    responseText = JSONObject.NULL;
                }
                $this$rerunFromToolBlock_u24lambda_u2419.put("responseText", responseText);
                if (result.getTimedOut()) {
                    $this$rerunFromToolBlock_u24lambda_u2419.put("timedOut", true);
                }
                return $this$rerunFromToolBlock_u24lambda_u2419;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:34:0x0103  */
    /* JADX WARN: Code duplicated, block: B:36:0x0109  */
    /* JADX WARN: Code duplicated, block: B:39:0x011b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object status(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00371 c00371;
        String sessionId;
        Object session;
        Context context2;
        MinisApp app;
        ChatSessionEntity chatSessionEntity;
        ChatSessionEntity s;
        Object objLoadMessages;
        Context context3;
        MessageEntity lastMsg;
        Object title;
        Object role;
        if (continuation instanceof C00371) {
            c00371 = (C00371) continuation;
            if ((c00371.label & Integer.MIN_VALUE) != 0) {
                c00371.label -= Integer.MIN_VALUE;
            } else {
                c00371 = new C00371(continuation);
            }
        } else {
            c00371 = new C00371(continuation);
        }
        Object $result = c00371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00371.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                sessionId = strOptString;
                MinisApp app2 = app(context);
                ChatDao dao$app_githubDebug = app2.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00371.L$0 = context;
                c00371.L$1 = sessionId;
                c00371.L$2 = app2;
                c00371.label = 1;
                session = dao$app_githubDebug.getSession(sessionId, c00371);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context2 = context;
                app = app2;
                chatSessionEntity = (ChatSessionEntity) session;
                if (chatSessionEntity != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                s = chatSessionEntity;
                ChatDao dao$app_githubDebug2 = app.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00371.L$0 = context2;
                c00371.L$1 = sessionId;
                c00371.L$2 = s;
                c00371.label = 2;
                objLoadMessages = dao$app_githubDebug2.loadMessages(sessionId, c00371);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context3 = context2;
                List msgs = (List) objLoadMessages;
                lastMsg = (MessageEntity) CollectionsKt.lastOrNull(msgs);
                JSONObject $this$status_u24lambda_u2421 = new JSONObject();
                $this$status_u24lambda_u2421.put("sessionId", sessionId);
                title = s.getTitle();
                if (title == null) {
                    title = JSONObject.NULL;
                }
                $this$status_u24lambda_u2421.put("title", title);
                $this$status_u24lambda_u2421.put("modelName", INSTANCE.resolveDisplay(context3, s.getModelId()));
                SessionActivityTracker sessionActivityTracker = SessionActivityTracker.INSTANCE;
                Intrinsics.checkNotNull(sessionId);
                $this$status_u24lambda_u2421.put("isRunning", sessionActivityTracker.isProcessing(sessionId));
                $this$status_u24lambda_u2421.put("isStreaming", SessionActivityTracker.INSTANCE.isActive(sessionId));
                $this$status_u24lambda_u2421.put("messageCount", msgs.size());
                if (lastMsg != null || (role = lastMsg.getRole()) == null) {
                    role = JSONObject.NULL;
                }
                $this$status_u24lambda_u2421.put("lastMessageRole", role);
                $this$status_u24lambda_u2421.put("updatedAt", s.getUpdatedAt());
                return $this$status_u24lambda_u2421;
            case 1:
                app = (MinisApp) c00371.L$2;
                sessionId = (String) c00371.L$1;
                context2 = (Context) c00371.L$0;
                ResultKt.throwOnFailure($result);
                session = $result;
                chatSessionEntity = (ChatSessionEntity) session;
                if (chatSessionEntity != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                s = chatSessionEntity;
                ChatDao dao$app_githubDebug3 = app.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00371.L$0 = context2;
                c00371.L$1 = sessionId;
                c00371.L$2 = s;
                c00371.label = 2;
                objLoadMessages = dao$app_githubDebug3.loadMessages(sessionId, c00371);
                if (objLoadMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context3 = context2;
                List msgs2 = (List) objLoadMessages;
                lastMsg = (MessageEntity) CollectionsKt.lastOrNull(msgs2);
                JSONObject $this$status_u24lambda_u2422 = new JSONObject();
                $this$status_u24lambda_u2422.put("sessionId", sessionId);
                title = s.getTitle();
                if (title == null) {
                    title = JSONObject.NULL;
                }
                $this$status_u24lambda_u2422.put("title", title);
                $this$status_u24lambda_u2422.put("modelName", INSTANCE.resolveDisplay(context3, s.getModelId()));
                SessionActivityTracker sessionActivityTracker2 = SessionActivityTracker.INSTANCE;
                Intrinsics.checkNotNull(sessionId);
                $this$status_u24lambda_u2422.put("isRunning", sessionActivityTracker2.isProcessing(sessionId));
                $this$status_u24lambda_u2422.put("isStreaming", SessionActivityTracker.INSTANCE.isActive(sessionId));
                $this$status_u24lambda_u2422.put("messageCount", msgs2.size());
                if (lastMsg != null) {
                    role = JSONObject.NULL;
                } else {
                    role = JSONObject.NULL;
                }
                $this$status_u24lambda_u2422.put("lastMessageRole", role);
                $this$status_u24lambda_u2422.put("updatedAt", s.getUpdatedAt());
                return $this$status_u24lambda_u2422;
            case 2:
                ChatSessionEntity s2 = (ChatSessionEntity) c00371.L$2;
                sessionId = (String) c00371.L$1;
                context3 = (Context) c00371.L$0;
                ResultKt.throwOnFailure($result);
                s = s2;
                objLoadMessages = $result;
                List msgs3 = (List) objLoadMessages;
                lastMsg = (MessageEntity) CollectionsKt.lastOrNull(msgs3);
                JSONObject $this$status_u24lambda_u2423 = new JSONObject();
                $this$status_u24lambda_u2423.put("sessionId", sessionId);
                title = s.getTitle();
                if (title == null) {
                    title = JSONObject.NULL;
                }
                $this$status_u24lambda_u2423.put("title", title);
                $this$status_u24lambda_u2423.put("modelName", INSTANCE.resolveDisplay(context3, s.getModelId()));
                SessionActivityTracker sessionActivityTracker3 = SessionActivityTracker.INSTANCE;
                Intrinsics.checkNotNull(sessionId);
                $this$status_u24lambda_u2423.put("isRunning", sessionActivityTracker3.isProcessing(sessionId));
                $this$status_u24lambda_u2423.put("isStreaming", SessionActivityTracker.INSTANCE.isActive(sessionId));
                $this$status_u24lambda_u2423.put("messageCount", msgs3.size());
                if (lastMsg != null) {
                    role = JSONObject.NULL;
                } else {
                    role = JSONObject.NULL;
                }
                $this$status_u24lambda_u2423.put("lastMessageRole", role);
                $this$status_u24lambda_u2423.put("updatedAt", s.getUpdatedAt());
                return $this$status_u24lambda_u2423;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object cancel(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        AnonymousClass1 anonymousClass1;
        String sessionId;
        Object objCancel;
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
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                sessionId = strOptString;
                HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(sessionId);
                anonymousClass1.L$0 = sessionId;
                anonymousClass1.label = 1;
                objCancel = headlessChatRunner.cancel(context, sessionId, anonymousClass1);
                if (objCancel == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                String sessionId2 = (String) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                sessionId = sessionId2;
                objCancel = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean wasRunning = ((Boolean) objCancel).booleanValue();
        JSONObject $this$cancel_u24lambda_u2423 = new JSONObject();
        $this$cancel_u24lambda_u2423.put("sessionId", sessionId);
        $this$cancel_u24lambda_u2423.put("wasRunning", wasRunning);
        $this$cancel_u24lambda_u2423.put("cancelled", wasRunning);
        return $this$cancel_u24lambda_u2423;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object selectModel(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00361 c00361;
        String sessionId;
        String sessionId2;
        Object objSelectModel;
        if (continuation instanceof C00361) {
            c00361 = (C00361) continuation;
            if ((c00361.label & Integer.MIN_VALUE) != 0) {
                c00361.label -= Integer.MIN_VALUE;
            } else {
                c00361 = new C00361(continuation);
            }
        } else {
            c00361 = new C00361(continuation);
        }
        Object $result = c00361.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00361.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                sessionId = strOptString;
                String strOptString2 = params.optString("modelEntryId", "");
                if (strOptString2.length() == 0) {
                    throw new RPCException(-32602, "Missing 'modelEntryId' param");
                }
                sessionId2 = strOptString2;
                HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(sessionId);
                Intrinsics.checkNotNull(sessionId2);
                c00361.L$0 = sessionId;
                c00361.L$1 = sessionId2;
                c00361.label = 1;
                objSelectModel = headlessChatRunner.selectModel(context, sessionId, sessionId2, c00361);
                if (objSelectModel == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                String entryId = (String) c00361.L$1;
                String sessionId3 = (String) c00361.L$0;
                ResultKt.throwOnFailure($result);
                sessionId = sessionId3;
                sessionId2 = entryId;
                objSelectModel = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Pair pair = (Pair) objSelectModel;
        String modelName = (String) pair.component1();
        String thinkingLevel = (String) pair.component2();
        JSONObject $this$selectModel_u24lambda_u2426 = new JSONObject();
        $this$selectModel_u24lambda_u2426.put("sessionId", sessionId);
        $this$selectModel_u24lambda_u2426.put("modelEntryId", sessionId2);
        $this$selectModel_u24lambda_u2426.put("modelName", modelName);
        $this$selectModel_u24lambda_u2426.put("thinkingLevel", thinkingLevel);
        return $this$selectModel_u24lambda_u2426;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0100  */
    /* JADX WARN: Code duplicated, block: B:38:0x012a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0130  */
    /* JADX WARN: Code duplicated, block: B:44:0x0135  */
    /* JADX WARN: Code duplicated, block: B:46:0x013d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0170 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0171  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:61:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:65:0x0208  */
    /* JADX WARN: Code duplicated, block: B:68:0x0224  */
    /* JADX WARN: Code duplicated, block: B:73:0x023e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0245  */
    /* JADX WARN: Code duplicated, block: B:77:0x0247  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0261  */
    /* JADX WARN: Code duplicated, block: B:81:0x0263  */
    /* JADX WARN: Code duplicated, block: B:84:0x0278  */
    /* JADX WARN: Code duplicated, block: B:87:0x0284  */
    /* JADX WARN: Code duplicated, block: B:89:0x028f  */
    /* JADX WARN: Code duplicated, block: B:91:0x02af  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e2 A[LOOP:0: B:66:0x0211->B:96:0x02e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x02ee  */
    public final Object compactBefore(Context context, JSONObject jSONObject, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00281 c00281;
        JSONObject jSONObject2;
        MinisApp minisAppApp;
        Object session;
        String str;
        Context context2;
        boolean zOptBoolean;
        String str2;
        String str3;
        String str4;
        int iCoerceIn;
        Object objListCompactMarkers;
        MinisApp minisApp;
        int i;
        Context context3;
        int size;
        Object obj;
        MinisApp minisApp2;
        String str5;
        Object obj2;
        boolean z;
        Object objCompact;
        int i2;
        String str6;
        MinisApp minisApp3;
        boolean z2;
        HeadlessChatRunner.CompactResult compactResult;
        Object objListCompactMarkers2;
        HeadlessChatRunner.CompactResult compactResult2;
        boolean z3;
        Object obj3;
        String str7;
        int i3;
        List list;
        Iterator it;
        Object next;
        long createdAt;
        Object next2;
        long createdAt2;
        CompactMarkerEntity compactMarkerEntity;
        JSONObject jSONObject3;
        boolean z4;
        boolean z5;
        Object obj4;
        Object lastCompactedMessageId;
        if (continuation instanceof C00281) {
            c00281 = (C00281) continuation;
            if ((c00281.label & Integer.MIN_VALUE) != 0) {
                c00281.label -= Integer.MIN_VALUE;
            } else {
                c00281 = new C00281(continuation);
            }
        } else {
            c00281 = new C00281(continuation);
        }
        Object obj5 = c00281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str8 = "includesBoundary";
        String str9 = "sessionId";
        String str10 = "messageId";
        switch (c00281.label) {
            case 0:
                ResultKt.throwOnFailure(obj5);
                jSONObject2 = jSONObject;
                String strOptString = jSONObject2.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                String str11 = strOptString;
                minisAppApp = app(context);
                ChatDao dao$app_githubDebug = minisAppApp.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(str11);
                c00281.L$0 = context;
                c00281.L$1 = jSONObject2;
                c00281.L$2 = str11;
                c00281.L$3 = minisAppApp;
                c00281.label = 1;
                session = dao$app_githubDebug.getSession(str11, c00281);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str11;
                context2 = context;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                zOptBoolean = jSONObject2.optBoolean("includesBoundary", false);
                if (jSONObject2.has("messageId") || jSONObject2.isNull("messageId")) {
                    str2 = null;
                } else {
                    String strOptString2 = jSONObject2.optString("messageId");
                    if (strOptString2.length() == 0) {
                        strOptString2 = null;
                    }
                    str2 = strOptString2;
                }
                str3 = str2;
                if (zOptBoolean) {
                    str4 = str3;
                } else {
                    str4 = str3;
                    if (str4 == null) {
                        throw new RPCException(-32602, "Missing 'messageId' param (required when includesBoundary=false)");
                    }
                }
                iCoerceIn = RangesKt.coerceIn(jSONObject2.optInt("waitTimeout", 120), 1, 1800);
                ChatDao dao$app_githubDebug2 = minisAppApp.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(str);
                c00281.L$0 = context2;
                c00281.L$1 = str;
                c00281.L$2 = minisAppApp;
                c00281.L$3 = str4;
                c00281.Z$0 = zOptBoolean;
                c00281.I$0 = iCoerceIn;
                c00281.label = 2;
                objListCompactMarkers = dao$app_githubDebug2.listCompactMarkers(str, c00281);
                if (objListCompactMarkers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                minisApp = minisAppApp;
                i = iCoerceIn;
                context3 = context2;
                size = ((List) objListCompactMarkers).size();
                HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(str);
                c00281.L$0 = str;
                c00281.L$1 = minisApp;
                c00281.L$2 = str4;
                c00281.L$3 = null;
                c00281.Z$0 = zOptBoolean;
                c00281.I$0 = size;
                c00281.label = 3;
                obj = null;
                minisApp2 = minisApp;
                str5 = str;
                obj2 = str4;
                z = zOptBoolean;
                objCompact = headlessChatRunner.compact(context3, str, true, ((long) i) * 1000, str4, zOptBoolean, c00281);
                if (objCompact == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = size;
                str6 = str5;
                minisApp3 = minisApp2;
                z2 = z;
                compactResult = (HeadlessChatRunner.CompactResult) objCompact;
                ChatDao dao$app_githubDebug3 = minisApp3.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(str6);
                c00281.L$0 = str6;
                c00281.L$1 = obj2;
                c00281.L$2 = compactResult;
                c00281.Z$0 = z2;
                c00281.I$0 = i2;
                c00281.label = 4;
                objListCompactMarkers2 = dao$app_githubDebug3.listCompactMarkers(str6, c00281);
                if (objListCompactMarkers2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                compactResult2 = compactResult;
                z3 = z2;
                obj3 = objListCompactMarkers2;
                str7 = str6;
                i3 = i2;
                list = (List) obj3;
                it = list.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        createdAt = ((CompactMarkerEntity) next).getCreatedAt();
                        while (true) {
                            next2 = it.next();
                            createdAt2 = ((CompactMarkerEntity) next2).getCreatedAt();
                            if (createdAt < createdAt2) {
                                next = next2;
                                createdAt = createdAt2;
                            }
                            if (it.hasNext()) {
                                str9 = str9;
                                str8 = str8;
                            }
                        }
                    }
                } else {
                    next = obj;
                }
                compactMarkerEntity = (CompactMarkerEntity) next;
                jSONObject3 = new JSONObject();
                jSONObject3.put(str9, str7);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                jSONObject3.put(str10, obj2);
                if (z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jSONObject3.put(str8, z4);
                jSONObject3.put("beforeMarkerCount", i3);
                jSONObject3.put("afterMarkerCount", list.size());
                if (list.size() > i3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                jSONObject3.put("wrote", z5);
                jSONObject3.put("status", compactResult2.getStatus());
                if (compactResult2.getTimedOut()) {
                    jSONObject3.put("timedOut", true);
                }
                if (compactResult2.getError() != null) {
                    jSONObject3.put("error", compactResult2.getError());
                }
                if (compactMarkerEntity != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("id", compactMarkerEntity.getId());
                    jSONObject4.put("version", compactMarkerEntity.getVersion());
                    lastCompactedMessageId = compactMarkerEntity.getLastCompactedMessageId();
                    if (lastCompactedMessageId == null) {
                        lastCompactedMessageId = JSONObject.NULL;
                    }
                    jSONObject4.put("anchorMessageId", lastCompactedMessageId);
                    jSONObject4.put("summaryLength", compactMarkerEntity.getSummary().length());
                    jSONObject4.put("compactedCount", compactMarkerEntity.getCompactedCount());
                    jSONObject4.put("createdAt", compactMarkerEntity.getCreatedAt());
                    obj4 = jSONObject4;
                } else {
                    obj4 = JSONObject.NULL;
                }
                jSONObject3.put("latestMarker", obj4);
                return jSONObject3;
            case 1:
                minisAppApp = (MinisApp) c00281.L$3;
                String str12 = (String) c00281.L$2;
                jSONObject2 = (JSONObject) c00281.L$1;
                Context context4 = (Context) c00281.L$0;
                ResultKt.throwOnFailure(obj5);
                session = obj5;
                str = str12;
                context2 = context4;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                zOptBoolean = jSONObject2.optBoolean("includesBoundary", false);
                if (jSONObject2.has("messageId")) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                str3 = str2;
                if (zOptBoolean) {
                    str4 = str3;
                    if (str4 == null) {
                        throw new RPCException(-32602, "Missing 'messageId' param (required when includesBoundary=false)");
                    }
                } else {
                    str4 = str3;
                }
                iCoerceIn = RangesKt.coerceIn(jSONObject2.optInt("waitTimeout", 120), 1, 1800);
                ChatDao dao$app_githubDebug4 = minisAppApp.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(str);
                c00281.L$0 = context2;
                c00281.L$1 = str;
                c00281.L$2 = minisAppApp;
                c00281.L$3 = str4;
                c00281.Z$0 = zOptBoolean;
                c00281.I$0 = iCoerceIn;
                c00281.label = 2;
                objListCompactMarkers = dao$app_githubDebug4.listCompactMarkers(str, c00281);
                if (objListCompactMarkers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                minisApp = minisAppApp;
                i = iCoerceIn;
                context3 = context2;
                size = ((List) objListCompactMarkers).size();
                HeadlessChatRunner headlessChatRunner2 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(str);
                c00281.L$0 = str;
                c00281.L$1 = minisApp;
                c00281.L$2 = str4;
                c00281.L$3 = null;
                c00281.Z$0 = zOptBoolean;
                c00281.I$0 = size;
                c00281.label = 3;
                obj = null;
                minisApp2 = minisApp;
                str5 = str;
                obj2 = str4;
                z = zOptBoolean;
                objCompact = headlessChatRunner2.compact(context3, str, true, ((long) i) * 1000, str4, zOptBoolean, c00281);
                if (objCompact == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = size;
                str6 = str5;
                minisApp3 = minisApp2;
                z2 = z;
                compactResult = (HeadlessChatRunner.CompactResult) objCompact;
                ChatDao dao$app_githubDebug5 = minisApp3.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(str6);
                c00281.L$0 = str6;
                c00281.L$1 = obj2;
                c00281.L$2 = compactResult;
                c00281.Z$0 = z2;
                c00281.I$0 = i2;
                c00281.label = 4;
                objListCompactMarkers2 = dao$app_githubDebug5.listCompactMarkers(str6, c00281);
                if (objListCompactMarkers2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                compactResult2 = compactResult;
                z3 = z2;
                obj3 = objListCompactMarkers2;
                str7 = str6;
                i3 = i2;
                list = (List) obj3;
                it = list.iterator();
                if (it.hasNext()) {
                    next = obj;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        createdAt = ((CompactMarkerEntity) next).getCreatedAt();
                        while (true) {
                            next2 = it.next();
                            createdAt2 = ((CompactMarkerEntity) next2).getCreatedAt();
                            if (createdAt < createdAt2) {
                                next = next2;
                                createdAt = createdAt2;
                            }
                            if (it.hasNext()) {
                                str9 = str9;
                                str8 = str8;
                            }
                        }
                    }
                }
                compactMarkerEntity = (CompactMarkerEntity) next;
                jSONObject3 = new JSONObject();
                jSONObject3.put(str9, str7);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                jSONObject3.put(str10, obj2);
                if (z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jSONObject3.put(str8, z4);
                jSONObject3.put("beforeMarkerCount", i3);
                jSONObject3.put("afterMarkerCount", list.size());
                if (list.size() > i3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                jSONObject3.put("wrote", z5);
                jSONObject3.put("status", compactResult2.getStatus());
                if (compactResult2.getTimedOut()) {
                    jSONObject3.put("timedOut", true);
                }
                if (compactResult2.getError() != null) {
                    jSONObject3.put("error", compactResult2.getError());
                }
                if (compactMarkerEntity != null) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("id", compactMarkerEntity.getId());
                    jSONObject5.put("version", compactMarkerEntity.getVersion());
                    lastCompactedMessageId = compactMarkerEntity.getLastCompactedMessageId();
                    if (lastCompactedMessageId == null) {
                        lastCompactedMessageId = JSONObject.NULL;
                    }
                    jSONObject5.put("anchorMessageId", lastCompactedMessageId);
                    jSONObject5.put("summaryLength", compactMarkerEntity.getSummary().length());
                    jSONObject5.put("compactedCount", compactMarkerEntity.getCompactedCount());
                    jSONObject5.put("createdAt", compactMarkerEntity.getCreatedAt());
                    obj4 = jSONObject5;
                } else {
                    obj4 = JSONObject.NULL;
                }
                jSONObject3.put("latestMarker", obj4);
                return jSONObject3;
            case 2:
                i = c00281.I$0;
                boolean z6 = c00281.Z$0;
                String str13 = (String) c00281.L$3;
                MinisApp minisApp4 = (MinisApp) c00281.L$2;
                str = (String) c00281.L$1;
                Context context5 = (Context) c00281.L$0;
                ResultKt.throwOnFailure(obj5);
                str4 = str13;
                minisApp = minisApp4;
                objListCompactMarkers = obj5;
                zOptBoolean = z6;
                context3 = context5;
                size = ((List) objListCompactMarkers).size();
                HeadlessChatRunner headlessChatRunner3 = HeadlessChatRunner.INSTANCE;
                Intrinsics.checkNotNull(str);
                c00281.L$0 = str;
                c00281.L$1 = minisApp;
                c00281.L$2 = str4;
                c00281.L$3 = null;
                c00281.Z$0 = zOptBoolean;
                c00281.I$0 = size;
                c00281.label = 3;
                obj = null;
                minisApp2 = minisApp;
                str5 = str;
                obj2 = str4;
                z = zOptBoolean;
                objCompact = headlessChatRunner3.compact(context3, str, true, ((long) i) * 1000, str4, zOptBoolean, c00281);
                if (objCompact == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i2 = size;
                str6 = str5;
                minisApp3 = minisApp2;
                z2 = z;
                compactResult = (HeadlessChatRunner.CompactResult) objCompact;
                ChatDao dao$app_githubDebug6 = minisApp3.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(str6);
                c00281.L$0 = str6;
                c00281.L$1 = obj2;
                c00281.L$2 = compactResult;
                c00281.Z$0 = z2;
                c00281.I$0 = i2;
                c00281.label = 4;
                objListCompactMarkers2 = dao$app_githubDebug6.listCompactMarkers(str6, c00281);
                if (objListCompactMarkers2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                compactResult2 = compactResult;
                z3 = z2;
                obj3 = objListCompactMarkers2;
                str7 = str6;
                i3 = i2;
                list = (List) obj3;
                it = list.iterator();
                if (it.hasNext()) {
                    next = obj;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        createdAt = ((CompactMarkerEntity) next).getCreatedAt();
                        while (true) {
                            next2 = it.next();
                            createdAt2 = ((CompactMarkerEntity) next2).getCreatedAt();
                            if (createdAt < createdAt2) {
                                next = next2;
                                createdAt = createdAt2;
                            }
                            if (it.hasNext()) {
                                str9 = str9;
                                str8 = str8;
                            }
                        }
                    }
                }
                compactMarkerEntity = (CompactMarkerEntity) next;
                jSONObject3 = new JSONObject();
                jSONObject3.put(str9, str7);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                jSONObject3.put(str10, obj2);
                if (z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jSONObject3.put(str8, z4);
                jSONObject3.put("beforeMarkerCount", i3);
                jSONObject3.put("afterMarkerCount", list.size());
                if (list.size() > i3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                jSONObject3.put("wrote", z5);
                jSONObject3.put("status", compactResult2.getStatus());
                if (compactResult2.getTimedOut()) {
                    jSONObject3.put("timedOut", true);
                }
                if (compactResult2.getError() != null) {
                    jSONObject3.put("error", compactResult2.getError());
                }
                if (compactMarkerEntity != null) {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("id", compactMarkerEntity.getId());
                    jSONObject6.put("version", compactMarkerEntity.getVersion());
                    lastCompactedMessageId = compactMarkerEntity.getLastCompactedMessageId();
                    if (lastCompactedMessageId == null) {
                        lastCompactedMessageId = JSONObject.NULL;
                    }
                    jSONObject6.put("anchorMessageId", lastCompactedMessageId);
                    jSONObject6.put("summaryLength", compactMarkerEntity.getSummary().length());
                    jSONObject6.put("compactedCount", compactMarkerEntity.getCompactedCount());
                    jSONObject6.put("createdAt", compactMarkerEntity.getCreatedAt());
                    obj4 = jSONObject6;
                } else {
                    obj4 = JSONObject.NULL;
                }
                jSONObject3.put("latestMarker", obj4);
                return jSONObject3;
            case 3:
                int i4 = c00281.I$0;
                boolean z7 = c00281.Z$0;
                String str14 = (String) c00281.L$2;
                minisApp3 = (MinisApp) c00281.L$1;
                str6 = (String) c00281.L$0;
                ResultKt.throwOnFailure(obj5);
                obj = null;
                obj2 = str14;
                z2 = z7;
                i2 = i4;
                objCompact = obj5;
                compactResult = (HeadlessChatRunner.CompactResult) objCompact;
                ChatDao dao$app_githubDebug7 = minisApp3.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(str6);
                c00281.L$0 = str6;
                c00281.L$1 = obj2;
                c00281.L$2 = compactResult;
                c00281.Z$0 = z2;
                c00281.I$0 = i2;
                c00281.label = 4;
                objListCompactMarkers2 = dao$app_githubDebug7.listCompactMarkers(str6, c00281);
                if (objListCompactMarkers2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                compactResult2 = compactResult;
                z3 = z2;
                obj3 = objListCompactMarkers2;
                str7 = str6;
                i3 = i2;
                list = (List) obj3;
                it = list.iterator();
                if (it.hasNext()) {
                    next = obj;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        createdAt = ((CompactMarkerEntity) next).getCreatedAt();
                        while (true) {
                            next2 = it.next();
                            createdAt2 = ((CompactMarkerEntity) next2).getCreatedAt();
                            if (createdAt < createdAt2) {
                                next = next2;
                                createdAt = createdAt2;
                            }
                            if (it.hasNext()) {
                                str9 = str9;
                                str8 = str8;
                            }
                        }
                    }
                }
                compactMarkerEntity = (CompactMarkerEntity) next;
                jSONObject3 = new JSONObject();
                jSONObject3.put(str9, str7);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                jSONObject3.put(str10, obj2);
                if (z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jSONObject3.put(str8, z4);
                jSONObject3.put("beforeMarkerCount", i3);
                jSONObject3.put("afterMarkerCount", list.size());
                if (list.size() > i3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                jSONObject3.put("wrote", z5);
                jSONObject3.put("status", compactResult2.getStatus());
                if (compactResult2.getTimedOut()) {
                    jSONObject3.put("timedOut", true);
                }
                if (compactResult2.getError() != null) {
                    jSONObject3.put("error", compactResult2.getError());
                }
                if (compactMarkerEntity != null) {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("id", compactMarkerEntity.getId());
                    jSONObject7.put("version", compactMarkerEntity.getVersion());
                    lastCompactedMessageId = compactMarkerEntity.getLastCompactedMessageId();
                    if (lastCompactedMessageId == null) {
                        lastCompactedMessageId = JSONObject.NULL;
                    }
                    jSONObject7.put("anchorMessageId", lastCompactedMessageId);
                    jSONObject7.put("summaryLength", compactMarkerEntity.getSummary().length());
                    jSONObject7.put("compactedCount", compactMarkerEntity.getCompactedCount());
                    jSONObject7.put("createdAt", compactMarkerEntity.getCreatedAt());
                    obj4 = jSONObject7;
                } else {
                    obj4 = JSONObject.NULL;
                }
                jSONObject3.put("latestMarker", obj4);
                return jSONObject3;
            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                int i5 = c00281.I$0;
                boolean z8 = c00281.Z$0;
                HeadlessChatRunner.CompactResult compactResult3 = (HeadlessChatRunner.CompactResult) c00281.L$2;
                String str15 = (String) c00281.L$1;
                String str16 = (String) c00281.L$0;
                ResultKt.throwOnFailure(obj5);
                z3 = z8;
                compactResult2 = compactResult3;
                str8 = "includesBoundary";
                str9 = "sessionId";
                obj = null;
                obj2 = str15;
                str10 = "messageId";
                i3 = i5;
                str7 = str16;
                obj3 = obj5;
                list = (List) obj3;
                it = list.iterator();
                if (it.hasNext()) {
                    next = obj;
                } else {
                    next = it.next();
                    if (it.hasNext()) {
                        createdAt = ((CompactMarkerEntity) next).getCreatedAt();
                        while (true) {
                            next2 = it.next();
                            createdAt2 = ((CompactMarkerEntity) next2).getCreatedAt();
                            if (createdAt < createdAt2) {
                                next = next2;
                                createdAt = createdAt2;
                            }
                            if (it.hasNext()) {
                                str9 = str9;
                                str8 = str8;
                            }
                        }
                    }
                }
                compactMarkerEntity = (CompactMarkerEntity) next;
                jSONObject3 = new JSONObject();
                jSONObject3.put(str9, str7);
                if (obj2 == null) {
                    obj2 = JSONObject.NULL;
                }
                jSONObject3.put(str10, obj2);
                if (z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                jSONObject3.put(str8, z4);
                jSONObject3.put("beforeMarkerCount", i3);
                jSONObject3.put("afterMarkerCount", list.size());
                if (list.size() > i3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                jSONObject3.put("wrote", z5);
                jSONObject3.put("status", compactResult2.getStatus());
                if (compactResult2.getTimedOut()) {
                    jSONObject3.put("timedOut", true);
                }
                if (compactResult2.getError() != null) {
                    jSONObject3.put("error", compactResult2.getError());
                }
                if (compactMarkerEntity != null) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("id", compactMarkerEntity.getId());
                    jSONObject8.put("version", compactMarkerEntity.getVersion());
                    lastCompactedMessageId = compactMarkerEntity.getLastCompactedMessageId();
                    if (lastCompactedMessageId == null) {
                        lastCompactedMessageId = JSONObject.NULL;
                    }
                    jSONObject8.put("anchorMessageId", lastCompactedMessageId);
                    jSONObject8.put("summaryLength", compactMarkerEntity.getSummary().length());
                    jSONObject8.put("compactedCount", compactMarkerEntity.getCompactedCount());
                    jSONObject8.put("createdAt", compactMarkerEntity.getCreatedAt());
                    obj4 = jSONObject8;
                } else {
                    obj4 = JSONObject.NULL;
                }
                jSONObject3.put("latestMarker", obj4);
                return jSONObject3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:37:0x0105  */
    /* JADX WARN: Code duplicated, block: B:40:0x013c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0165  */
    /* JADX WARN: Code duplicated, block: B:50:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object compactMarkersList(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00291 c00291;
        MinisApp app;
        Object obj;
        String sessionId;
        JSONObject params2;
        boolean includeFullSummary;
        Object objListCompactMarkers;
        boolean includeFullSummary2;
        JSONArray arr;
        JSONObject $this$compactMarkersList_u24lambda_u2434;
        Object lastCompactedMessageId;
        Object firstKeptMessageId;
        if (continuation instanceof C00291) {
            c00291 = (C00291) continuation;
            if ((c00291.label & Integer.MIN_VALUE) != 0) {
                c00291.label -= Integer.MIN_VALUE;
            } else {
                c00291 = new C00291(continuation);
            }
        } else {
            c00291 = new C00291(continuation);
        }
        Object $result = c00291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00291.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                String sessionId2 = strOptString;
                app = app(context);
                ChatDao dao$app_githubDebug = app.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId2);
                c00291.L$0 = params;
                c00291.L$1 = sessionId2;
                c00291.L$2 = app;
                c00291.label = 1;
                Object session = dao$app_githubDebug.getSession(sessionId2, c00291);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = session;
                sessionId = sessionId2;
                params2 = params;
                if (((ChatSessionEntity) obj) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                includeFullSummary = params2.optBoolean("includeFullSummary", false);
                ChatDao dao$app_githubDebug2 = app.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00291.L$0 = sessionId;
                c00291.L$1 = null;
                c00291.L$2 = null;
                c00291.Z$0 = includeFullSummary;
                c00291.label = 2;
                objListCompactMarkers = dao$app_githubDebug2.listCompactMarkers(sessionId, c00291);
                if (objListCompactMarkers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                includeFullSummary2 = includeFullSummary;
                List<CompactMarkerEntity> markers = (List) objListCompactMarkers;
                arr = new JSONArray();
                for (CompactMarkerEntity m : markers) {
                    $this$compactMarkersList_u24lambda_u2434 = new JSONObject();
                    $this$compactMarkersList_u24lambda_u2434.put("id", m.getId());
                    $this$compactMarkersList_u24lambda_u2434.put("version", m.getVersion());
                    lastCompactedMessageId = m.getLastCompactedMessageId();
                    if (lastCompactedMessageId == null) {
                        lastCompactedMessageId = JSONObject.NULL;
                    }
                    $this$compactMarkersList_u24lambda_u2434.put("anchorMessageId", lastCompactedMessageId);
                    firstKeptMessageId = m.getFirstKeptMessageId();
                    if (firstKeptMessageId == null) {
                        firstKeptMessageId = JSONObject.NULL;
                    }
                    $this$compactMarkersList_u24lambda_u2434.put("firstKeptMessageId", firstKeptMessageId);
                    $this$compactMarkersList_u24lambda_u2434.put("summaryLength", m.getSummary().length());
                    $this$compactMarkersList_u24lambda_u2434.put("summaryPreview", StringsKt.take(m.getSummary(), 120));
                    $this$compactMarkersList_u24lambda_u2434.put("compactedCount", m.getCompactedCount());
                    $this$compactMarkersList_u24lambda_u2434.put("createdAt", m.getCreatedAt());
                    if (includeFullSummary2) {
                        $this$compactMarkersList_u24lambda_u2434.put("summary", m.getSummary());
                    }
                    arr.put($this$compactMarkersList_u24lambda_u2434);
                }
                JSONObject $this$compactMarkersList_u24lambda_u2435 = new JSONObject();
                $this$compactMarkersList_u24lambda_u2435.put("sessionId", sessionId);
                $this$compactMarkersList_u24lambda_u2435.put("count", arr.length());
                $this$compactMarkersList_u24lambda_u2435.put("markers", arr);
                return $this$compactMarkersList_u24lambda_u2435;
            case 1:
                app = (MinisApp) c00291.L$2;
                sessionId = (String) c00291.L$1;
                JSONObject params3 = (JSONObject) c00291.L$0;
                ResultKt.throwOnFailure($result);
                params2 = params3;
                obj = $result;
                if (((ChatSessionEntity) obj) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                includeFullSummary = params2.optBoolean("includeFullSummary", false);
                ChatDao dao$app_githubDebug3 = app.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00291.L$0 = sessionId;
                c00291.L$1 = null;
                c00291.L$2 = null;
                c00291.Z$0 = includeFullSummary;
                c00291.label = 2;
                objListCompactMarkers = dao$app_githubDebug3.listCompactMarkers(sessionId, c00291);
                if (objListCompactMarkers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                includeFullSummary2 = includeFullSummary;
                List<CompactMarkerEntity> markers2 = (List) objListCompactMarkers;
                arr = new JSONArray();
                while (r7.hasNext()) {
                    $this$compactMarkersList_u24lambda_u2434 = new JSONObject();
                    $this$compactMarkersList_u24lambda_u2434.put("id", m.getId());
                    $this$compactMarkersList_u24lambda_u2434.put("version", m.getVersion());
                    lastCompactedMessageId = m.getLastCompactedMessageId();
                    if (lastCompactedMessageId == null) {
                        lastCompactedMessageId = JSONObject.NULL;
                    }
                    $this$compactMarkersList_u24lambda_u2434.put("anchorMessageId", lastCompactedMessageId);
                    firstKeptMessageId = m.getFirstKeptMessageId();
                    if (firstKeptMessageId == null) {
                        firstKeptMessageId = JSONObject.NULL;
                    }
                    $this$compactMarkersList_u24lambda_u2434.put("firstKeptMessageId", firstKeptMessageId);
                    $this$compactMarkersList_u24lambda_u2434.put("summaryLength", m.getSummary().length());
                    $this$compactMarkersList_u24lambda_u2434.put("summaryPreview", StringsKt.take(m.getSummary(), 120));
                    $this$compactMarkersList_u24lambda_u2434.put("compactedCount", m.getCompactedCount());
                    $this$compactMarkersList_u24lambda_u2434.put("createdAt", m.getCreatedAt());
                    if (includeFullSummary2) {
                        $this$compactMarkersList_u24lambda_u2434.put("summary", m.getSummary());
                    }
                    arr.put($this$compactMarkersList_u24lambda_u2434);
                }
                JSONObject $this$compactMarkersList_u24lambda_u2436 = new JSONObject();
                $this$compactMarkersList_u24lambda_u2436.put("sessionId", sessionId);
                $this$compactMarkersList_u24lambda_u2436.put("count", arr.length());
                $this$compactMarkersList_u24lambda_u2436.put("markers", arr);
                return $this$compactMarkersList_u24lambda_u2436;
            case 2:
                includeFullSummary2 = c00291.Z$0;
                String sessionId3 = (String) c00291.L$0;
                ResultKt.throwOnFailure($result);
                sessionId = sessionId3;
                objListCompactMarkers = $result;
                List<CompactMarkerEntity> markers3 = (List) objListCompactMarkers;
                arr = new JSONArray();
                while (r7.hasNext()) {
                    $this$compactMarkersList_u24lambda_u2434 = new JSONObject();
                    $this$compactMarkersList_u24lambda_u2434.put("id", m.getId());
                    $this$compactMarkersList_u24lambda_u2434.put("version", m.getVersion());
                    lastCompactedMessageId = m.getLastCompactedMessageId();
                    if (lastCompactedMessageId == null) {
                        lastCompactedMessageId = JSONObject.NULL;
                    }
                    $this$compactMarkersList_u24lambda_u2434.put("anchorMessageId", lastCompactedMessageId);
                    firstKeptMessageId = m.getFirstKeptMessageId();
                    if (firstKeptMessageId == null) {
                        firstKeptMessageId = JSONObject.NULL;
                    }
                    $this$compactMarkersList_u24lambda_u2434.put("firstKeptMessageId", firstKeptMessageId);
                    $this$compactMarkersList_u24lambda_u2434.put("summaryLength", m.getSummary().length());
                    $this$compactMarkersList_u24lambda_u2434.put("summaryPreview", StringsKt.take(m.getSummary(), 120));
                    $this$compactMarkersList_u24lambda_u2434.put("compactedCount", m.getCompactedCount());
                    $this$compactMarkersList_u24lambda_u2434.put("createdAt", m.getCreatedAt());
                    if (includeFullSummary2) {
                        $this$compactMarkersList_u24lambda_u2434.put("summary", m.getSummary());
                    }
                    arr.put($this$compactMarkersList_u24lambda_u2434);
                }
                JSONObject $this$compactMarkersList_u24lambda_u2437 = new JSONObject();
                $this$compactMarkersList_u24lambda_u2437.put("sessionId", sessionId);
                $this$compactMarkersList_u24lambda_u2437.put("count", arr.length());
                $this$compactMarkersList_u24lambda_u2437.put("markers", arr);
                return $this$compactMarkersList_u24lambda_u2437;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0120  */
    /* JADX WARN: Code duplicated, block: B:30:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x013b  */
    /* JADX WARN: Code duplicated, block: B:34:0x014f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0151  */
    /* JADX WARN: Code duplicated, block: B:38:0x015c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0178  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:55:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:63:0x0241 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0242  */
    /* JADX WARN: Code duplicated, block: B:69:0x0260  */
    /* JADX WARN: Code duplicated, block: B:72:0x026b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0285  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:86:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:88:0x02da  */
    /* JADX WARN: Code duplicated, block: B:91:0x02e3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0242 -> B:65:0x024a). Please report as a decompilation issue!!! */
    public final Object compactRevert(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00301 c00301;
        Context context2;
        String sessionId;
        MinisApp app;
        Object session;
        Object objListCompactMarkers;
        MinisApp app2;
        String sessionId2;
        Context context3;
        List beforeMarkers;
        Iterator iterator$iv;
        Object maxElem$iv;
        long maxValue$iv;
        Object e$iv;
        long v$iv;
        CompactMarkerEntity removed;
        CoroutineContext main;
        AnonymousClass2 anonymousClass2;
        CompactMarkerEntity removed2;
        List beforeMarkers2;
        Ref.ObjectRef afterMarkers;
        Object objListCompactMarkers2;
        String sessionId3;
        MinisApp app3;
        List beforeMarkers3;
        CompactMarkerEntity removed3;
        Ref.ObjectRef afterMarkers2;
        long deadline;
        Continuation<? super JSONObject> continuation2;
        Object $result;
        Ref.ObjectRef afterMarkers3;
        List beforeMarkers4;
        String sessionId4;
        C00301 c00302;
        CompactMarkerEntity removed4;
        Ref.ObjectRef afterMarkers4;
        String sessionId5;
        MinisApp app4;
        List beforeMarkers5;
        CompactMarkerEntity removed5;
        Object objListCompactMarkers3;
        Iterator iterator$iv2;
        CompactMarkerEntity newLatest;
        Object id;
        Object id2;
        long maxValue$iv2;
        Object e$iv2;
        long v$iv2;
        Continuation<? super JSONObject> continuation3 = continuation;
        if (continuation3 instanceof C00301) {
            c00301 = (C00301) continuation3;
            if ((c00301.label & Integer.MIN_VALUE) != 0) {
                c00301.label -= Integer.MIN_VALUE;
            } else {
                c00301 = new C00301(continuation3);
            }
        } else {
            c00301 = new C00301(continuation3);
        }
        Object $result2 = c00301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object maxElem$iv2 = null;
        switch (c00301.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                context2 = context;
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                sessionId = strOptString;
                app = app(context2);
                ChatDao dao$app_githubDebug = app.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00301.L$0 = context2;
                c00301.L$1 = sessionId;
                c00301.L$2 = app;
                c00301.label = 1;
                session = dao$app_githubDebug.getSession(sessionId, c00301);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                ChatDao dao$app_githubDebug2 = app.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00301.L$0 = context2;
                c00301.L$1 = sessionId;
                c00301.L$2 = app;
                c00301.label = 2;
                objListCompactMarkers = dao$app_githubDebug2.listCompactMarkers(sessionId, c00301);
                if (objListCompactMarkers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                app2 = app;
                sessionId2 = sessionId;
                context3 = context2;
                beforeMarkers = (List) objListCompactMarkers;
                List $this$maxByOrNull$iv = beforeMarkers;
                iterator$iv = $this$maxByOrNull$iv.iterator();
                if (iterator$iv.hasNext()) {
                    maxElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        CompactMarkerEntity it = (CompactMarkerEntity) maxElem$iv;
                        maxValue$iv = it.getCreatedAt();
                        do {
                            e$iv = iterator$iv.next();
                            CompactMarkerEntity it2 = (CompactMarkerEntity) e$iv;
                            v$iv = it2.getCreatedAt();
                            if (maxValue$iv < v$iv) {
                                maxElem$iv = e$iv;
                                maxValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                    }
                } else {
                    maxElem$iv = null;
                }
                removed = (CompactMarkerEntity) maxElem$iv;
                main = Dispatchers.getMain();
                anonymousClass2 = new AnonymousClass2(context3, sessionId2, null);
                c00301.L$0 = sessionId2;
                c00301.L$1 = app2;
                c00301.L$2 = beforeMarkers;
                c00301.L$3 = removed;
                c00301.label = 3;
                if (BuildersKt.withContext(main, anonymousClass2, c00301) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                removed2 = removed;
                beforeMarkers2 = beforeMarkers;
                afterMarkers = new Ref.ObjectRef();
                ChatDao dao$app_githubDebug3 = app2.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId2);
                c00301.L$0 = sessionId2;
                c00301.L$1 = app2;
                c00301.L$2 = beforeMarkers2;
                c00301.L$3 = removed2;
                c00301.L$4 = afterMarkers;
                c00301.L$5 = afterMarkers;
                c00301.label = 4;
                objListCompactMarkers2 = dao$app_githubDebug3.listCompactMarkers(sessionId2, c00301);
                if (objListCompactMarkers2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionId3 = sessionId2;
                app3 = app2;
                beforeMarkers3 = beforeMarkers2;
                removed3 = removed2;
                afterMarkers2 = afterMarkers;
                afterMarkers.element = objListCompactMarkers2;
                deadline = System.currentTimeMillis() + 5000;
                continuation2 = continuation3;
                $result = $result2;
                afterMarkers3 = afterMarkers2;
                beforeMarkers4 = beforeMarkers3;
                sessionId4 = sessionId3;
                CompactMarkerEntity compactMarkerEntity = removed3;
                c00302 = c00301;
                removed4 = compactMarkerEntity;
                if (((List) afterMarkers3.element).size() == beforeMarkers4.size() || System.currentTimeMillis() >= deadline) {
                    Iterable $this$maxByOrNull$iv2 = (Iterable) afterMarkers3.element;
                    iterator$iv2 = $this$maxByOrNull$iv2.iterator();
                    if (iterator$iv2.hasNext()) {
                        maxElem$iv2 = iterator$iv2.next();
                        if (iterator$iv2.hasNext()) {
                            CompactMarkerEntity it3 = (CompactMarkerEntity) maxElem$iv2;
                            maxValue$iv2 = it3.getCreatedAt();
                            do {
                                e$iv2 = iterator$iv2.next();
                                CompactMarkerEntity it4 = (CompactMarkerEntity) e$iv2;
                                v$iv2 = it4.getCreatedAt();
                                if (maxValue$iv2 < v$iv2) {
                                    maxElem$iv2 = e$iv2;
                                    maxValue$iv2 = v$iv2;
                                }
                            } while (iterator$iv2.hasNext());
                        }
                    }
                    newLatest = (CompactMarkerEntity) maxElem$iv2;
                    JSONObject $this$compactRevert_u24lambda_u2439 = new JSONObject();
                    $this$compactRevert_u24lambda_u2439.put("sessionId", sessionId4);
                    $this$compactRevert_u24lambda_u2439.put("beforeMarkerCount", beforeMarkers4.size());
                    $this$compactRevert_u24lambda_u2439.put("afterMarkerCount", ((List) afterMarkers3.element).size());
                    if (((List) afterMarkers3.element).size() < beforeMarkers4.size() || removed4 == null || (id = removed4.getId()) == null) {
                        id = JSONObject.NULL;
                    }
                    $this$compactRevert_u24lambda_u2439.put("removedMarkerId", id);
                    if (newLatest != null || (id2 = newLatest.getId()) == null) {
                        id2 = JSONObject.NULL;
                    }
                    $this$compactRevert_u24lambda_u2439.put("newLatestMarkerId", id2);
                    return $this$compactRevert_u24lambda_u2439;
                }
                c00302.L$0 = sessionId4;
                c00302.L$1 = app3;
                c00302.L$2 = beforeMarkers4;
                c00302.L$3 = removed4;
                c00302.L$4 = afterMarkers3;
                c00302.L$5 = null;
                c00302.J$0 = deadline;
                c00302.label = 5;
                if (DelayKt.delay(150L, c00302) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                removed5 = removed4;
                sessionId5 = sessionId4;
                c00301 = c00302;
                app4 = app3;
                afterMarkers4 = afterMarkers3;
                beforeMarkers5 = beforeMarkers4;
                continuation3 = continuation2;
                $result2 = $result;
                ChatDao dao$app_githubDebug4 = app4.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId5);
                c00301.L$0 = sessionId5;
                c00301.L$1 = app4;
                c00301.L$2 = beforeMarkers5;
                c00301.L$3 = removed5;
                c00301.L$4 = afterMarkers4;
                c00301.L$5 = afterMarkers4;
                c00301.J$0 = deadline;
                c00301.label = 6;
                objListCompactMarkers3 = dao$app_githubDebug4.listCompactMarkers(sessionId5, c00301);
                if (objListCompactMarkers3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                continuation2 = continuation3;
                $result = $result2;
                afterMarkers3 = afterMarkers4;
                $result2 = objListCompactMarkers3;
                c00302 = c00301;
                removed4 = removed5;
                afterMarkers4.element = $result2;
                beforeMarkers4 = beforeMarkers5;
                app3 = app4;
                sessionId4 = sessionId5;
                if (((List) afterMarkers3.element).size() == beforeMarkers4.size()) {
                }
                Iterable $this$maxByOrNull$iv3 = (Iterable) afterMarkers3.element;
                iterator$iv2 = $this$maxByOrNull$iv3.iterator();
                if (iterator$iv2.hasNext()) {
                    maxElem$iv2 = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        CompactMarkerEntity it5 = (CompactMarkerEntity) maxElem$iv2;
                        maxValue$iv2 = it5.getCreatedAt();
                        do {
                            e$iv2 = iterator$iv2.next();
                            CompactMarkerEntity it6 = (CompactMarkerEntity) e$iv2;
                            v$iv2 = it6.getCreatedAt();
                            if (maxValue$iv2 < v$iv2) {
                                maxElem$iv2 = e$iv2;
                                maxValue$iv2 = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                }
                newLatest = (CompactMarkerEntity) maxElem$iv2;
                JSONObject $this$compactRevert_u24lambda_u24310 = new JSONObject();
                $this$compactRevert_u24lambda_u24310.put("sessionId", sessionId4);
                $this$compactRevert_u24lambda_u24310.put("beforeMarkerCount", beforeMarkers4.size());
                $this$compactRevert_u24lambda_u24310.put("afterMarkerCount", ((List) afterMarkers3.element).size());
                if (((List) afterMarkers3.element).size() < beforeMarkers4.size()) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24310.put("removedMarkerId", id);
                if (newLatest != null) {
                    id2 = JSONObject.NULL;
                } else {
                    id2 = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24310.put("newLatestMarkerId", id2);
                return $this$compactRevert_u24lambda_u24310;
            case 1:
                app = (MinisApp) c00301.L$2;
                sessionId = (String) c00301.L$1;
                context2 = (Context) c00301.L$0;
                ResultKt.throwOnFailure($result2);
                session = $result2;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                ChatDao dao$app_githubDebug5 = app.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00301.L$0 = context2;
                c00301.L$1 = sessionId;
                c00301.L$2 = app;
                c00301.label = 2;
                objListCompactMarkers = dao$app_githubDebug5.listCompactMarkers(sessionId, c00301);
                if (objListCompactMarkers == coroutine_suspended) {
                    return coroutine_suspended;
                }
                app2 = app;
                sessionId2 = sessionId;
                context3 = context2;
                beforeMarkers = (List) objListCompactMarkers;
                List $this$maxByOrNull$iv4 = beforeMarkers;
                iterator$iv = $this$maxByOrNull$iv4.iterator();
                if (iterator$iv.hasNext()) {
                    maxElem$iv = null;
                } else {
                    maxElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        CompactMarkerEntity it7 = (CompactMarkerEntity) maxElem$iv;
                        maxValue$iv = it7.getCreatedAt();
                        do {
                            e$iv = iterator$iv.next();
                            CompactMarkerEntity it8 = (CompactMarkerEntity) e$iv;
                            v$iv = it8.getCreatedAt();
                            if (maxValue$iv < v$iv) {
                                maxElem$iv = e$iv;
                                maxValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                    }
                }
                removed = (CompactMarkerEntity) maxElem$iv;
                main = Dispatchers.getMain();
                anonymousClass2 = new AnonymousClass2(context3, sessionId2, null);
                c00301.L$0 = sessionId2;
                c00301.L$1 = app2;
                c00301.L$2 = beforeMarkers;
                c00301.L$3 = removed;
                c00301.label = 3;
                if (BuildersKt.withContext(main, anonymousClass2, c00301) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                removed2 = removed;
                beforeMarkers2 = beforeMarkers;
                afterMarkers = new Ref.ObjectRef();
                ChatDao dao$app_githubDebug6 = app2.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId2);
                c00301.L$0 = sessionId2;
                c00301.L$1 = app2;
                c00301.L$2 = beforeMarkers2;
                c00301.L$3 = removed2;
                c00301.L$4 = afterMarkers;
                c00301.L$5 = afterMarkers;
                c00301.label = 4;
                objListCompactMarkers2 = dao$app_githubDebug6.listCompactMarkers(sessionId2, c00301);
                if (objListCompactMarkers2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionId3 = sessionId2;
                app3 = app2;
                beforeMarkers3 = beforeMarkers2;
                removed3 = removed2;
                afterMarkers2 = afterMarkers;
                afterMarkers.element = objListCompactMarkers2;
                deadline = System.currentTimeMillis() + 5000;
                continuation2 = continuation3;
                $result = $result2;
                afterMarkers3 = afterMarkers2;
                beforeMarkers4 = beforeMarkers3;
                sessionId4 = sessionId3;
                CompactMarkerEntity compactMarkerEntity2 = removed3;
                c00302 = c00301;
                removed4 = compactMarkerEntity2;
                if (((List) afterMarkers3.element).size() == beforeMarkers4.size()) {
                    break;
                }
                Iterable $this$maxByOrNull$iv5 = (Iterable) afterMarkers3.element;
                iterator$iv2 = $this$maxByOrNull$iv5.iterator();
                if (iterator$iv2.hasNext()) {
                    maxElem$iv2 = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        CompactMarkerEntity it9 = (CompactMarkerEntity) maxElem$iv2;
                        maxValue$iv2 = it9.getCreatedAt();
                        do {
                            e$iv2 = iterator$iv2.next();
                            CompactMarkerEntity it10 = (CompactMarkerEntity) e$iv2;
                            v$iv2 = it10.getCreatedAt();
                            if (maxValue$iv2 < v$iv2) {
                                maxElem$iv2 = e$iv2;
                                maxValue$iv2 = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                }
                newLatest = (CompactMarkerEntity) maxElem$iv2;
                JSONObject $this$compactRevert_u24lambda_u24311 = new JSONObject();
                $this$compactRevert_u24lambda_u24311.put("sessionId", sessionId4);
                $this$compactRevert_u24lambda_u24311.put("beforeMarkerCount", beforeMarkers4.size());
                $this$compactRevert_u24lambda_u24311.put("afterMarkerCount", ((List) afterMarkers3.element).size());
                if (((List) afterMarkers3.element).size() < beforeMarkers4.size()) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24311.put("removedMarkerId", id);
                if (newLatest != null) {
                    id2 = JSONObject.NULL;
                } else {
                    id2 = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24311.put("newLatestMarkerId", id2);
                return $this$compactRevert_u24lambda_u24311;
            case 2:
                MinisApp app5 = (MinisApp) c00301.L$2;
                String sessionId6 = (String) c00301.L$1;
                Context context4 = (Context) c00301.L$0;
                ResultKt.throwOnFailure($result2);
                app2 = app5;
                sessionId2 = sessionId6;
                context3 = context4;
                objListCompactMarkers = $result2;
                beforeMarkers = (List) objListCompactMarkers;
                List $this$maxByOrNull$iv6 = beforeMarkers;
                iterator$iv = $this$maxByOrNull$iv6.iterator();
                if (iterator$iv.hasNext()) {
                    maxElem$iv = null;
                } else {
                    maxElem$iv = iterator$iv.next();
                    if (iterator$iv.hasNext()) {
                        CompactMarkerEntity it11 = (CompactMarkerEntity) maxElem$iv;
                        maxValue$iv = it11.getCreatedAt();
                        do {
                            e$iv = iterator$iv.next();
                            CompactMarkerEntity it12 = (CompactMarkerEntity) e$iv;
                            v$iv = it12.getCreatedAt();
                            if (maxValue$iv < v$iv) {
                                maxElem$iv = e$iv;
                                maxValue$iv = v$iv;
                            }
                        } while (iterator$iv.hasNext());
                    }
                }
                removed = (CompactMarkerEntity) maxElem$iv;
                main = Dispatchers.getMain();
                anonymousClass2 = new AnonymousClass2(context3, sessionId2, null);
                c00301.L$0 = sessionId2;
                c00301.L$1 = app2;
                c00301.L$2 = beforeMarkers;
                c00301.L$3 = removed;
                c00301.label = 3;
                if (BuildersKt.withContext(main, anonymousClass2, c00301) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                removed2 = removed;
                beforeMarkers2 = beforeMarkers;
                afterMarkers = new Ref.ObjectRef();
                ChatDao dao$app_githubDebug7 = app2.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId2);
                c00301.L$0 = sessionId2;
                c00301.L$1 = app2;
                c00301.L$2 = beforeMarkers2;
                c00301.L$3 = removed2;
                c00301.L$4 = afterMarkers;
                c00301.L$5 = afterMarkers;
                c00301.label = 4;
                objListCompactMarkers2 = dao$app_githubDebug7.listCompactMarkers(sessionId2, c00301);
                if (objListCompactMarkers2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionId3 = sessionId2;
                app3 = app2;
                beforeMarkers3 = beforeMarkers2;
                removed3 = removed2;
                afterMarkers2 = afterMarkers;
                afterMarkers.element = objListCompactMarkers2;
                deadline = System.currentTimeMillis() + 5000;
                continuation2 = continuation3;
                $result = $result2;
                afterMarkers3 = afterMarkers2;
                beforeMarkers4 = beforeMarkers3;
                sessionId4 = sessionId3;
                CompactMarkerEntity compactMarkerEntity3 = removed3;
                c00302 = c00301;
                removed4 = compactMarkerEntity3;
                if (((List) afterMarkers3.element).size() == beforeMarkers4.size()) {
                    break;
                }
                Iterable $this$maxByOrNull$iv7 = (Iterable) afterMarkers3.element;
                iterator$iv2 = $this$maxByOrNull$iv7.iterator();
                if (iterator$iv2.hasNext()) {
                    maxElem$iv2 = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        CompactMarkerEntity it13 = (CompactMarkerEntity) maxElem$iv2;
                        maxValue$iv2 = it13.getCreatedAt();
                        do {
                            e$iv2 = iterator$iv2.next();
                            CompactMarkerEntity it14 = (CompactMarkerEntity) e$iv2;
                            v$iv2 = it14.getCreatedAt();
                            if (maxValue$iv2 < v$iv2) {
                                maxElem$iv2 = e$iv2;
                                maxValue$iv2 = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                }
                newLatest = (CompactMarkerEntity) maxElem$iv2;
                JSONObject $this$compactRevert_u24lambda_u24312 = new JSONObject();
                $this$compactRevert_u24lambda_u24312.put("sessionId", sessionId4);
                $this$compactRevert_u24lambda_u24312.put("beforeMarkerCount", beforeMarkers4.size());
                $this$compactRevert_u24lambda_u24312.put("afterMarkerCount", ((List) afterMarkers3.element).size());
                if (((List) afterMarkers3.element).size() < beforeMarkers4.size()) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24312.put("removedMarkerId", id);
                if (newLatest != null) {
                    id2 = JSONObject.NULL;
                } else {
                    id2 = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24312.put("newLatestMarkerId", id2);
                return $this$compactRevert_u24lambda_u24312;
            case 3:
                CompactMarkerEntity removed6 = (CompactMarkerEntity) c00301.L$3;
                List beforeMarkers6 = (List) c00301.L$2;
                MinisApp app6 = (MinisApp) c00301.L$1;
                String sessionId7 = (String) c00301.L$0;
                ResultKt.throwOnFailure($result2);
                app2 = app6;
                sessionId2 = sessionId7;
                removed2 = removed6;
                beforeMarkers2 = beforeMarkers6;
                afterMarkers = new Ref.ObjectRef();
                ChatDao dao$app_githubDebug8 = app2.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId2);
                c00301.L$0 = sessionId2;
                c00301.L$1 = app2;
                c00301.L$2 = beforeMarkers2;
                c00301.L$3 = removed2;
                c00301.L$4 = afterMarkers;
                c00301.L$5 = afterMarkers;
                c00301.label = 4;
                objListCompactMarkers2 = dao$app_githubDebug8.listCompactMarkers(sessionId2, c00301);
                if (objListCompactMarkers2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sessionId3 = sessionId2;
                app3 = app2;
                beforeMarkers3 = beforeMarkers2;
                removed3 = removed2;
                afterMarkers2 = afterMarkers;
                afterMarkers.element = objListCompactMarkers2;
                deadline = System.currentTimeMillis() + 5000;
                continuation2 = continuation3;
                $result = $result2;
                afterMarkers3 = afterMarkers2;
                beforeMarkers4 = beforeMarkers3;
                sessionId4 = sessionId3;
                CompactMarkerEntity compactMarkerEntity4 = removed3;
                c00302 = c00301;
                removed4 = compactMarkerEntity4;
                if (((List) afterMarkers3.element).size() == beforeMarkers4.size()) {
                    break;
                }
                Iterable $this$maxByOrNull$iv8 = (Iterable) afterMarkers3.element;
                iterator$iv2 = $this$maxByOrNull$iv8.iterator();
                if (iterator$iv2.hasNext()) {
                    maxElem$iv2 = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        CompactMarkerEntity it15 = (CompactMarkerEntity) maxElem$iv2;
                        maxValue$iv2 = it15.getCreatedAt();
                        do {
                            e$iv2 = iterator$iv2.next();
                            CompactMarkerEntity it16 = (CompactMarkerEntity) e$iv2;
                            v$iv2 = it16.getCreatedAt();
                            if (maxValue$iv2 < v$iv2) {
                                maxElem$iv2 = e$iv2;
                                maxValue$iv2 = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                }
                newLatest = (CompactMarkerEntity) maxElem$iv2;
                JSONObject $this$compactRevert_u24lambda_u24313 = new JSONObject();
                $this$compactRevert_u24lambda_u24313.put("sessionId", sessionId4);
                $this$compactRevert_u24lambda_u24313.put("beforeMarkerCount", beforeMarkers4.size());
                $this$compactRevert_u24lambda_u24313.put("afterMarkerCount", ((List) afterMarkers3.element).size());
                if (((List) afterMarkers3.element).size() < beforeMarkers4.size()) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24313.put("removedMarkerId", id);
                if (newLatest != null) {
                    id2 = JSONObject.NULL;
                } else {
                    id2 = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24313.put("newLatestMarkerId", id2);
                return $this$compactRevert_u24lambda_u24313;
            case BackupViewModel.OPEN_STAGE_COUNT /* 4 */:
                afterMarkers = (Ref.ObjectRef) c00301.L$5;
                Ref.ObjectRef afterMarkers5 = (Ref.ObjectRef) c00301.L$4;
                CompactMarkerEntity removed7 = (CompactMarkerEntity) c00301.L$3;
                List beforeMarkers7 = (List) c00301.L$2;
                MinisApp app7 = (MinisApp) c00301.L$1;
                String sessionId8 = (String) c00301.L$0;
                ResultKt.throwOnFailure($result2);
                sessionId3 = sessionId8;
                app3 = app7;
                beforeMarkers3 = beforeMarkers7;
                removed3 = removed7;
                afterMarkers2 = afterMarkers5;
                objListCompactMarkers2 = $result2;
                afterMarkers.element = objListCompactMarkers2;
                deadline = System.currentTimeMillis() + 5000;
                continuation2 = continuation3;
                $result = $result2;
                afterMarkers3 = afterMarkers2;
                beforeMarkers4 = beforeMarkers3;
                sessionId4 = sessionId3;
                CompactMarkerEntity compactMarkerEntity5 = removed3;
                c00302 = c00301;
                removed4 = compactMarkerEntity5;
                if (((List) afterMarkers3.element).size() == beforeMarkers4.size()) {
                    break;
                }
                Iterable $this$maxByOrNull$iv9 = (Iterable) afterMarkers3.element;
                iterator$iv2 = $this$maxByOrNull$iv9.iterator();
                if (iterator$iv2.hasNext()) {
                    maxElem$iv2 = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        CompactMarkerEntity it17 = (CompactMarkerEntity) maxElem$iv2;
                        maxValue$iv2 = it17.getCreatedAt();
                        do {
                            e$iv2 = iterator$iv2.next();
                            CompactMarkerEntity it18 = (CompactMarkerEntity) e$iv2;
                            v$iv2 = it18.getCreatedAt();
                            if (maxValue$iv2 < v$iv2) {
                                maxElem$iv2 = e$iv2;
                                maxValue$iv2 = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                }
                newLatest = (CompactMarkerEntity) maxElem$iv2;
                JSONObject $this$compactRevert_u24lambda_u24314 = new JSONObject();
                $this$compactRevert_u24lambda_u24314.put("sessionId", sessionId4);
                $this$compactRevert_u24lambda_u24314.put("beforeMarkerCount", beforeMarkers4.size());
                $this$compactRevert_u24lambda_u24314.put("afterMarkerCount", ((List) afterMarkers3.element).size());
                if (((List) afterMarkers3.element).size() < beforeMarkers4.size()) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24314.put("removedMarkerId", id);
                if (newLatest != null) {
                    id2 = JSONObject.NULL;
                } else {
                    id2 = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24314.put("newLatestMarkerId", id2);
                return $this$compactRevert_u24lambda_u24314;
            case 5:
                deadline = c00301.J$0;
                afterMarkers4 = (Ref.ObjectRef) c00301.L$4;
                CompactMarkerEntity removed8 = (CompactMarkerEntity) c00301.L$3;
                List beforeMarkers8 = (List) c00301.L$2;
                MinisApp app8 = (MinisApp) c00301.L$1;
                String sessionId9 = (String) c00301.L$0;
                ResultKt.throwOnFailure($result2);
                sessionId5 = sessionId9;
                app4 = app8;
                beforeMarkers5 = beforeMarkers8;
                removed5 = removed8;
                ChatDao dao$app_githubDebug9 = app4.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId5);
                c00301.L$0 = sessionId5;
                c00301.L$1 = app4;
                c00301.L$2 = beforeMarkers5;
                c00301.L$3 = removed5;
                c00301.L$4 = afterMarkers4;
                c00301.L$5 = afterMarkers4;
                c00301.J$0 = deadline;
                c00301.label = 6;
                objListCompactMarkers3 = dao$app_githubDebug9.listCompactMarkers(sessionId5, c00301);
                if (objListCompactMarkers3 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                continuation2 = continuation3;
                $result = $result2;
                afterMarkers3 = afterMarkers4;
                $result2 = objListCompactMarkers3;
                c00302 = c00301;
                removed4 = removed5;
                afterMarkers4.element = $result2;
                beforeMarkers4 = beforeMarkers5;
                app3 = app4;
                sessionId4 = sessionId5;
                if (((List) afterMarkers3.element).size() == beforeMarkers4.size()) {
                    break;
                }
                Iterable $this$maxByOrNull$iv10 = (Iterable) afterMarkers3.element;
                iterator$iv2 = $this$maxByOrNull$iv10.iterator();
                if (iterator$iv2.hasNext()) {
                    maxElem$iv2 = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        CompactMarkerEntity it19 = (CompactMarkerEntity) maxElem$iv2;
                        maxValue$iv2 = it19.getCreatedAt();
                        do {
                            e$iv2 = iterator$iv2.next();
                            CompactMarkerEntity it110 = (CompactMarkerEntity) e$iv2;
                            v$iv2 = it110.getCreatedAt();
                            if (maxValue$iv2 < v$iv2) {
                                maxElem$iv2 = e$iv2;
                                maxValue$iv2 = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                }
                newLatest = (CompactMarkerEntity) maxElem$iv2;
                JSONObject $this$compactRevert_u24lambda_u24315 = new JSONObject();
                $this$compactRevert_u24lambda_u24315.put("sessionId", sessionId4);
                $this$compactRevert_u24lambda_u24315.put("beforeMarkerCount", beforeMarkers4.size());
                $this$compactRevert_u24lambda_u24315.put("afterMarkerCount", ((List) afterMarkers3.element).size());
                if (((List) afterMarkers3.element).size() < beforeMarkers4.size()) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24315.put("removedMarkerId", id);
                if (newLatest != null) {
                    id2 = JSONObject.NULL;
                } else {
                    id2 = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24315.put("newLatestMarkerId", id2);
                return $this$compactRevert_u24lambda_u24315;
            case 6:
                deadline = c00301.J$0;
                afterMarkers4 = (Ref.ObjectRef) c00301.L$5;
                Ref.ObjectRef afterMarkers6 = (Ref.ObjectRef) c00301.L$4;
                CompactMarkerEntity removed9 = (CompactMarkerEntity) c00301.L$3;
                beforeMarkers5 = (List) c00301.L$2;
                app4 = (MinisApp) c00301.L$1;
                sessionId5 = (String) c00301.L$0;
                ResultKt.throwOnFailure($result2);
                continuation2 = continuation3;
                $result = $result2;
                afterMarkers3 = afterMarkers6;
                c00302 = c00301;
                removed4 = removed9;
                afterMarkers4.element = $result2;
                beforeMarkers4 = beforeMarkers5;
                app3 = app4;
                sessionId4 = sessionId5;
                if (((List) afterMarkers3.element).size() == beforeMarkers4.size()) {
                    break;
                }
                Iterable $this$maxByOrNull$iv11 = (Iterable) afterMarkers3.element;
                iterator$iv2 = $this$maxByOrNull$iv11.iterator();
                if (iterator$iv2.hasNext()) {
                    maxElem$iv2 = iterator$iv2.next();
                    if (iterator$iv2.hasNext()) {
                        CompactMarkerEntity it111 = (CompactMarkerEntity) maxElem$iv2;
                        maxValue$iv2 = it111.getCreatedAt();
                        do {
                            e$iv2 = iterator$iv2.next();
                            CompactMarkerEntity it112 = (CompactMarkerEntity) e$iv2;
                            v$iv2 = it112.getCreatedAt();
                            if (maxValue$iv2 < v$iv2) {
                                maxElem$iv2 = e$iv2;
                                maxValue$iv2 = v$iv2;
                            }
                        } while (iterator$iv2.hasNext());
                    }
                }
                newLatest = (CompactMarkerEntity) maxElem$iv2;
                JSONObject $this$compactRevert_u24lambda_u24316 = new JSONObject();
                $this$compactRevert_u24lambda_u24316.put("sessionId", sessionId4);
                $this$compactRevert_u24lambda_u24316.put("beforeMarkerCount", beforeMarkers4.size());
                $this$compactRevert_u24lambda_u24316.put("afterMarkerCount", ((List) afterMarkers3.element).size());
                if (((List) afterMarkers3.element).size() < beforeMarkers4.size()) {
                    id = JSONObject.NULL;
                } else {
                    id = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24316.put("removedMarkerId", id);
                if (newLatest != null) {
                    id2 = JSONObject.NULL;
                } else {
                    id2 = JSONObject.NULL;
                }
                $this$compactRevert_u24lambda_u24316.put("newLatestMarkerId", id2);
                return $this$compactRevert_u24lambda_u24316;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.ChatMutationMethods$compactRevert$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChatMutationMethods.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.ChatMutationMethods$compactRevert$2", f = "ChatMutationMethods.kt", i = {}, l = {372}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $sessionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$sessionId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$sessionId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HeadlessChatRunner headlessChatRunner = HeadlessChatRunner.INSTANCE;
                    Context context = this.$context;
                    String str = this.$sessionId;
                    Intrinsics.checkNotNull(str);
                    this.label = 1;
                    if (headlessChatRunner.revertCompact(context, str, (Continuation) this) == coroutine_suspended) {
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

    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object delete(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00311 c00311;
        Object session;
        Context context2;
        MinisApp app;
        String sessionId;
        Object objDeleteTree;
        if (continuation instanceof C00311) {
            c00311 = (C00311) continuation;
            if ((c00311.label & Integer.MIN_VALUE) != 0) {
                c00311.label -= Integer.MIN_VALUE;
            } else {
                c00311 = new C00311(continuation);
            }
        } else {
            c00311 = new C00311(continuation);
        }
        Object $result = c00311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00311.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                String sessionId2 = strOptString;
                if (!params.optBoolean("confirm", false)) {
                    throw new RPCException(-32602, "Pass confirm=true to delete a session");
                }
                MinisApp app2 = app(context);
                ChatDao dao$app_githubDebug = app2.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId2);
                c00311.L$0 = context;
                c00311.L$1 = sessionId2;
                c00311.L$2 = app2;
                c00311.label = 1;
                session = dao$app_githubDebug.getSession(sessionId2, c00311);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                context2 = context;
                app = app2;
                sessionId = sessionId2;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                SessionDeleter sessionDeleter = SessionDeleter.INSTANCE;
                ChatRepository chatRepository = app.getChatRepository();
                Intrinsics.checkNotNull(sessionId);
                c00311.L$0 = sessionId;
                c00311.L$1 = null;
                c00311.L$2 = null;
                c00311.label = 2;
                objDeleteTree = sessionDeleter.deleteTree(context2, chatRepository, sessionId, "rpc", c00311);
                if (objDeleteTree == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SessionDeleter.Report report = (SessionDeleter.Report) objDeleteTree;
                JSONObject $this$delete_u24lambda_u2441 = new JSONObject();
                $this$delete_u24lambda_u2441.put("sessionId", sessionId);
                $this$delete_u24lambda_u2441.put("deleted", true);
                $this$delete_u24lambda_u2441.put("deletedSessionIds", new JSONArray((Collection) report.getDeletedIds()));
                $this$delete_u24lambda_u2441.put("bytesFreed", report.getBytesFreed());
                $this$delete_u24lambda_u2441.put("jobsCancelled", report.getJobsCancelled());
                return $this$delete_u24lambda_u2441;
            case 1:
                app = (MinisApp) c00311.L$2;
                sessionId = (String) c00311.L$1;
                Context context3 = (Context) c00311.L$0;
                ResultKt.throwOnFailure($result);
                context2 = context3;
                session = $result;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                SessionDeleter sessionDeleter2 = SessionDeleter.INSTANCE;
                ChatRepository chatRepository2 = app.getChatRepository();
                Intrinsics.checkNotNull(sessionId);
                c00311.L$0 = sessionId;
                c00311.L$1 = null;
                c00311.L$2 = null;
                c00311.label = 2;
                objDeleteTree = sessionDeleter2.deleteTree(context2, chatRepository2, sessionId, "rpc", c00311);
                if (objDeleteTree == coroutine_suspended) {
                    return coroutine_suspended;
                }
                SessionDeleter.Report report2 = (SessionDeleter.Report) objDeleteTree;
                JSONObject $this$delete_u24lambda_u2442 = new JSONObject();
                $this$delete_u24lambda_u2442.put("sessionId", sessionId);
                $this$delete_u24lambda_u2442.put("deleted", true);
                $this$delete_u24lambda_u2442.put("deletedSessionIds", new JSONArray((Collection) report2.getDeletedIds()));
                $this$delete_u24lambda_u2442.put("bytesFreed", report2.getBytesFreed());
                $this$delete_u24lambda_u2442.put("jobsCancelled", report2.getJobsCancelled());
                return $this$delete_u24lambda_u2442;
            case 2:
                String sessionId3 = (String) c00311.L$0;
                ResultKt.throwOnFailure($result);
                sessionId = sessionId3;
                objDeleteTree = $result;
                SessionDeleter.Report report3 = (SessionDeleter.Report) objDeleteTree;
                JSONObject $this$delete_u24lambda_u2443 = new JSONObject();
                $this$delete_u24lambda_u2443.put("sessionId", sessionId);
                $this$delete_u24lambda_u2443.put("deleted", true);
                $this$delete_u24lambda_u2443.put("deletedSessionIds", new JSONArray((Collection) report3.getDeletedIds()));
                $this$delete_u24lambda_u2443.put("bytesFreed", report3.getBytesFreed());
                $this$delete_u24lambda_u2443.put("jobsCancelled", report3.getJobsCancelled());
                return $this$delete_u24lambda_u2443;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:31:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x015e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0167  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object runScheduledAgentChild(Context context, JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C00351 c00351;
        String sessionId;
        Object session;
        MinisApp app;
        String label;
        String prompt;
        ScheduledTask task;
        Object objRun$default;
        Object obj;
        if (continuation instanceof C00351) {
            c00351 = (C00351) continuation;
            if ((c00351.label & Integer.MIN_VALUE) != 0) {
                c00351.label -= Integer.MIN_VALUE;
            } else {
                c00351 = new C00351(continuation);
            }
        } else {
            c00351 = new C00351(continuation);
        }
        Object $result = c00351.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00351.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString("sessionId", "");
                if (strOptString.length() == 0) {
                    throw new RPCException(-32602, "Missing 'sessionId' param");
                }
                sessionId = strOptString;
                String strOptString2 = params.optString("prompt", "");
                if (strOptString2.length() == 0) {
                    throw new RPCException(-32602, "Missing 'prompt' param");
                }
                String prompt2 = strOptString2;
                String label2 = params.optString("label", "Agent child probe");
                MinisApp app2 = app(context);
                ChatDao dao$app_githubDebug = app2.getChatRepository().getDao$app_githubDebug();
                Intrinsics.checkNotNull(sessionId);
                c00351.L$0 = sessionId;
                c00351.L$1 = prompt2;
                c00351.L$2 = label2;
                c00351.L$3 = app2;
                c00351.label = 1;
                session = dao$app_githubDebug.getSession(sessionId, c00351);
                if (session == coroutine_suspended) {
                    return coroutine_suspended;
                }
                app = app2;
                label = label2;
                prompt = prompt2;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                Calendar cal = Calendar.getInstance();
                Intrinsics.checkNotNull(label);
                int i = cal.get(11);
                int i2 = cal.get(12);
                ScheduledRepeatMode scheduledRepeatMode = ScheduledRepeatMode.ONCE;
                Intrinsics.checkNotNull(prompt);
                Intrinsics.checkNotNull(sessionId);
                task = new ScheduledTask((String) null, label, i, i2, scheduledRepeatMode, (Set) null, prompt, new ScheduledTargetMode.ChildOfCurrent(sessionId), (String) null, (String) null, (ThinkingLevel) null, (PrefilledToolCall) null, false, 0L, (Long) null, (Long) null, (Long) null, (String) null, (String) null, (List) null, (Integer) null, (ScheduledTriggerKind) null, (Long) null, (Long) null, (Integer) null, (String) null, (Long) null, (Integer) null, (String) null, (Long) null, 1073737505, (DefaultConstructorMarker) null);
                new ScheduledTaskManager((Context) app).create(task);
                c00351.L$0 = task;
                c00351.L$1 = null;
                c00351.L$2 = null;
                c00351.L$3 = null;
                c00351.label = 2;
                objRun$default = ScheduledAgentRunner.run$default(ScheduledAgentRunner.INSTANCE, (Context) app, task, false, false, c00351, 8, (Object) null);
                if (objRun$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = (String) objRun$default;
                JSONObject $this$runScheduledAgentChild_u24lambda_u2444 = new JSONObject();
                $this$runScheduledAgentChild_u24lambda_u2444.put("taskId", task.getId());
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                $this$runScheduledAgentChild_u24lambda_u2444.put("childSessionId", obj);
                return $this$runScheduledAgentChild_u24lambda_u2444;
            case 1:
                MinisApp app3 = (MinisApp) c00351.L$3;
                String label3 = (String) c00351.L$2;
                String prompt3 = (String) c00351.L$1;
                sessionId = (String) c00351.L$0;
                ResultKt.throwOnFailure($result);
                app = app3;
                label = label3;
                prompt = prompt3;
                session = $result;
                if (((ChatSessionEntity) session) != null) {
                    throw new RPCException(-32602, "Session not found");
                }
                Calendar cal2 = Calendar.getInstance();
                Intrinsics.checkNotNull(label);
                int i3 = cal2.get(11);
                int i4 = cal2.get(12);
                ScheduledRepeatMode scheduledRepeatMode2 = ScheduledRepeatMode.ONCE;
                Intrinsics.checkNotNull(prompt);
                Intrinsics.checkNotNull(sessionId);
                task = new ScheduledTask((String) null, label, i3, i4, scheduledRepeatMode2, (Set) null, prompt, new ScheduledTargetMode.ChildOfCurrent(sessionId), (String) null, (String) null, (ThinkingLevel) null, (PrefilledToolCall) null, false, 0L, (Long) null, (Long) null, (Long) null, (String) null, (String) null, (List) null, (Integer) null, (ScheduledTriggerKind) null, (Long) null, (Long) null, (Integer) null, (String) null, (Long) null, (Integer) null, (String) null, (Long) null, 1073737505, (DefaultConstructorMarker) null);
                new ScheduledTaskManager((Context) app).create(task);
                c00351.L$0 = task;
                c00351.L$1 = null;
                c00351.L$2 = null;
                c00351.L$3 = null;
                c00351.label = 2;
                objRun$default = ScheduledAgentRunner.run$default(ScheduledAgentRunner.INSTANCE, (Context) app, task, false, false, c00351, 8, (Object) null);
                if (objRun$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = (String) objRun$default;
                JSONObject $this$runScheduledAgentChild_u24lambda_u2445 = new JSONObject();
                $this$runScheduledAgentChild_u24lambda_u2445.put("taskId", task.getId());
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                $this$runScheduledAgentChild_u24lambda_u2445.put("childSessionId", obj);
                return $this$runScheduledAgentChild_u24lambda_u2445;
            case 2:
                ScheduledTask task2 = (ScheduledTask) c00351.L$0;
                ResultKt.throwOnFailure($result);
                task = task2;
                objRun$default = $result;
                obj = (String) objRun$default;
                JSONObject $this$runScheduledAgentChild_u24lambda_u2446 = new JSONObject();
                $this$runScheduledAgentChild_u24lambda_u2446.put("taskId", task.getId());
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                $this$runScheduledAgentChild_u24lambda_u2446.put("childSessionId", obj);
                return $this$runScheduledAgentChild_u24lambda_u2446;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final List<InputAttachment> parseAttachments(Context context, JSONObject params) {
        byte[] bArrDecode;
        Uri uriFromFile;
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("attachments");
        if (jSONArrayOptJSONArray == null) {
            return CollectionsKt.emptyList();
        }
        JSONArray arr = jSONArrayOptJSONArray;
        if (arr.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List out = new ArrayList();
        File it = new File(context.getCacheDir(), "rpc-attachments");
        it.mkdirs();
        int length = arr.length();
        int i = 0;
        while (i < length) {
            JSONObject obj = arr.optJSONObject(i);
            if (obj != null) {
                String strOptString = obj.optString("name", "");
                if (strOptString.length() == 0) {
                    strOptString = "attachment-" + i;
                }
                String name = strOptString;
                String data = obj.optString("data", "");
                Intrinsics.checkNotNull(data);
                if (!(data.length() == 0)) {
                    String strOptString2 = obj.optString("mime", "");
                    if (strOptString2.length() == 0) {
                        ChatMutationMethods chatMutationMethods = INSTANCE;
                        Intrinsics.checkNotNull(name);
                        strOptString2 = chatMutationMethods.guessMime(name);
                    }
                    String mime = strOptString2;
                    try {
                        bArrDecode = Base64.decode(data, 2);
                    } catch (Exception e) {
                        bArrDecode = null;
                    }
                    if (bArrDecode != null) {
                        byte[] bytes = bArrDecode;
                        File file = new File(it, System.currentTimeMillis() + "-" + name);
                        FileOutputStream it2 = new FileOutputStream(file);
                        try {
                            it2.write(bytes);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(it2, (Throwable) null);
                            String authority = context.getPackageName() + ".fileprovider";
                            try {
                                uriFromFile = FileProvider.getUriForFile(context, authority, file);
                            } catch (Exception e2) {
                                uriFromFile = Uri.fromFile(file);
                            }
                            Uri uri = uriFromFile;
                            Intrinsics.checkNotNull(mime);
                            InputAttachment.Kind kind = StringsKt.startsWith$default(mime, "image/", false, 2, (Object) null) ? InputAttachment.Kind.IMAGE : InputAttachment.Kind.DOCUMENT;
                            Intrinsics.checkNotNull(name);
                            Intrinsics.checkNotNull(uri);
                            out.add(new InputAttachment((String) null, name, uri, mime, kind, 1, (DefaultConstructorMarker) null));
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(it2, th);
                                throw th2;
                            }
                        }
                    }
                }
            }
            i++;
            arr = arr;
        }
        return out;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ThinkingLevel parseThinkingLevel(JSONObject params) throws RPCException {
        if (!params.has("thinkingLevel") || params.isNull("thinkingLevel")) {
            return null;
        }
        String strOptString = params.optString("thinkingLevel", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String raw = StringsKt.trim(strOptString).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(raw, "toLowerCase(...)");
        if (raw.length() == 0) {
            return null;
        }
        switch (raw.hashCode()) {
            case -1078030475:
                if (raw.equals("medium")) {
                    return ThinkingLevel.MEDIUM;
                }
                break;
            case 107348:
                if (raw.equals("low")) {
                    return ThinkingLevel.LOW;
                }
                break;
            case 107876:
                if (raw.equals("max")) {
                    return ThinkingLevel.MAX;
                }
                break;
            case 109935:
                if (raw.equals("off")) {
                    return ThinkingLevel.OFF;
                }
                break;
            case 3202466:
                if (raw.equals("high")) {
                    return ThinkingLevel.HIGH;
                }
                break;
            case 111384492:
                if (raw.equals("ultra")) {
                    return ThinkingLevel.ULTRA;
                }
                break;
            case 114024986:
                if (raw.equals("xhigh")) {
                    return ThinkingLevel.XHIGH;
                }
                break;
        }
        throw new RPCException(-32602, "Invalid thinkingLevel: " + raw + " (expected off/low/medium/high/xhigh/max/ultra)");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x007e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0096 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0099 A[ORIG_RETURN, RETURN] */
    private final String guessMime(String name) {
        String ext = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        switch (ext) {
            case "md":
                return "text/plain";
            case "gif":
                return "image/gif";
            case "jpg":
                return "image/jpeg";
            case "log":
                return "text/plain";
            case "pdf":
                return "application/pdf";
            case "png":
                return "image/png";
            case "txt":
                return "text/plain";
            case "heic":
                return "image/heic";
            case "jpeg":
                return "image/jpeg";
            case "json":
                return "application/json";
            case "webp":
                return "image/webp";
            default:
                return "application/octet-stream";
        }
    }

    private final String resolveDisplay(Context context, String modelId) {
        Object element$iv;
        ModelEntry it;
        ProviderConfig cfg = (ProviderConfig) app(context).getProviderRepository().getConfig().getValue();
        Iterable $this$firstOrNull$iv = cfg.getModelEntries();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getBaseModel().getId(), modelId));
        ModelEntry entry = (ModelEntry) element$iv;
        return entry == null ? modelId : entry.getModel().getDisplayName();
    }
}
