package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppKnowledgeLearning.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H&J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH&J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\nH\u0016¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/knowledge/AppKnowledgeDraftStore;", "", "all", "", "Lcom/mibot/core/knowledge/AppKnowledgeDraft;", "putPending", "", "draft", "approve", "id", "", "reject", "recordTrial", "appName", "good", "notes", "", "Lcom/mibot/core/knowledge/LearnedNote;", "inUse", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AppKnowledgeDraftStore {
    List<AppKnowledgeDraft> all();

    boolean approve(String id);

    AppKnowledgeDraft inUse(String appName);

    Map<String, LearnedNote> notes();

    boolean putPending(AppKnowledgeDraft draft);

    AppKnowledgeDraft recordTrial(String appName, boolean good);

    boolean reject(String id);

    /* JADX INFO: compiled from: AppKnowledgeLearning.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static AppKnowledgeDraft inUse(AppKnowledgeDraftStore $this, String appName) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            return AppKnowledgeTrial.INSTANCE.inUse($this.all(), appName);
        }
    }
}
