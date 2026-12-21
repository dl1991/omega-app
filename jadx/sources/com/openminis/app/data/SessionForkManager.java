package com.openminis.app.data;

import androidx.core.app.NotificationCompat;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: SessionForkManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/data/SessionForkManager;", "", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "skillRepository", "Lcom/openminis/app/data/repository/SkillRepository;", "filesDir", "Ljava/io/File;", "<init>", "(Lcom/openminis/app/data/repository/ChatRepository;Lcom/openminis/app/data/repository/SkillRepository;Ljava/io/File;)V", "duplicateSession", "", "sessionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copySkill", "", "content", "source", "Lcom/openminis/app/data/repository/SkillRepository$ImportSource;", "copyMemory", "fileName", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionForkManager {
    private static final String TAG = "SessionForkManager";
    private final ChatRepository chatRepository;
    private final File filesDir;
    private final SkillRepository skillRepository;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.data.SessionForkManager$duplicateSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: SessionForkManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.SessionForkManager", f = "SessionForkManager.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 9}, l = {57, LockFreeTaskQueueCore.CLOSED_SHIFT, 63, 70, 76, 82, 88, 98, 116, TarConstants.PREFIXLEN}, m = "duplicateSession", n = {"this", "sessionId", "this", "sessionId", "source", "this", "sessionId", "source", "messages", "dupTitle", "this", "sessionId", "source", "messages", "new", "this", "sessionId", "source", "messages", "new", "this", "sessionId", "source", "messages", "new", "this", "sessionId", "source", "messages", "new", "this", "sessionId", "source", "messages", "new", "oldToNewId", "oldToNewSort", NotificationCompat.CATEGORY_MESSAGE, "this", "sessionId", "source", "messages", "new", "oldToNewId", "oldToNewSort", "this", "sessionId", "source", "messages", "new", "oldToNewId", "oldToNewSort", "markers", "copied"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionForkManager.this.duplicateSession(null, this);
        }
    }

    public SessionForkManager(ChatRepository chatRepository, SkillRepository skillRepository, File filesDir) {
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        this.chatRepository = chatRepository;
        this.skillRepository = skillRepository;
        this.filesDir = filesDir;
    }

    public /* synthetic */ SessionForkManager(ChatRepository chatRepository, SkillRepository skillRepository, File file, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(chatRepository, (i & 2) != 0 ? null : skillRepository, file);
    }

    /* JADX WARN: Code duplicated, block: B:74:0x032e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0395 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0396  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x051b -> B:106:0x0520). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0396 -> B:78:0x03a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object duplicateSession(java.lang.String r35, kotlin.coroutines.Continuation<? super java.lang.String> r36) {
        /*
            Method dump skipped, instruction units count: 1514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.SessionForkManager.duplicateSession(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final String duplicateSession$remapId(HashMap<String, String> map, String id) {
        if (id != null) {
            return map.get(id);
        }
        return null;
    }

    private static final int duplicateSession$remapSort(HashMap<String, Integer> map, String messageId, int original) {
        Integer num;
        return (messageId == null || (num = map.get(messageId)) == null) ? original : num.intValue();
    }

    public static /* synthetic */ boolean copySkill$default(SessionForkManager sessionForkManager, String str, SkillRepository.ImportSource importSource, int i, Object obj) {
        if ((i & 2) != 0) {
            importSource = SkillRepository.ImportSource.FILE;
        }
        return sessionForkManager.copySkill(str, importSource);
    }

    public final boolean copySkill(String content, SkillRepository.ImportSource source) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(source, "source");
        SkillRepository repo = this.skillRepository;
        if (repo != null) {
            return SkillRepository.importFromContent$default(repo, content, source, null, 4, null) != null;
        }
        AppLogger.INSTANCE.warning(TAG, "copySkill: SkillRepository not injected");
        return false;
    }

    public final boolean copyMemory(String fileName, String content) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(content, "content");
        if (StringsKt.contains$default((CharSequence) fileName, (CharSequence) "/", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) fileName, (CharSequence) "..", false, 2, (Object) null)) {
            AppLogger.INSTANCE.warning(TAG, "copyMemory: rejecting unsafe fileName '" + fileName + "'");
            return false;
        }
        File $this$copyMemory_u24lambda_u246 = new File(this.filesDir, "minis-global/memory");
        $this$copyMemory_u24lambda_u246.mkdirs();
        try {
            FilesKt.writeText$default(new File($this$copyMemory_u24lambda_u246, fileName), content, null, 2, null);
            return true;
        } catch (Exception e) {
            AppLogger.INSTANCE.warning(TAG, "copyMemory: write failed: " + e.getMessage());
            return false;
        }
    }
}
