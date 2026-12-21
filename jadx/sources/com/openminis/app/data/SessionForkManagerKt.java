package com.openminis.app.data;

import android.content.Context;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.SkillRepository;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionForkManager.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"SessionForkManager", "Lcom/openminis/app/data/SessionForkManager;", "context", "Landroid/content/Context;", "chatRepository", "Lcom/openminis/app/data/repository/ChatRepository;", "skillRepository", "Lcom/openminis/app/data/repository/SkillRepository;", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SessionForkManagerKt {
    public static /* synthetic */ SessionForkManager SessionForkManager$default(Context context, ChatRepository chatRepository, SkillRepository skillRepository, int i, Object obj) {
        if ((i & 4) != 0) {
            skillRepository = null;
        }
        return SessionForkManager(context, chatRepository, skillRepository);
    }

    public static final SessionForkManager SessionForkManager(Context context, ChatRepository chatRepository, SkillRepository skillRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatRepository, "chatRepository");
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        return new SessionForkManager(chatRepository, skillRepository, filesDir);
    }
}
