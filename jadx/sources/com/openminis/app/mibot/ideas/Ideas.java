package com.openminis.app.mibot.ideas;

import android.content.Context;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdeasPage.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/ideas/Ideas;", "", "<init>", "()V", "store", "Lcom/openminis/app/mibot/ideas/IdeaStore;", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Ideas {
    private static volatile IdeaStore store;
    public static final Ideas INSTANCE = new Ideas();
    public static final int $stable = 8;

    private Ideas() {
    }

    public final IdeaStore store(Context context) {
        IdeaStore it;
        Intrinsics.checkNotNullParameter(context, "context");
        IdeaStore ideaStore = store;
        if (ideaStore == null) {
            synchronized (this) {
                it = store;
                if (it == null) {
                    it = new IdeaStore(new File(context.getApplicationContext().getFilesDir(), "ideas"));
                    store = it;
                }
            }
            return it;
        }
        return ideaStore;
    }
}
