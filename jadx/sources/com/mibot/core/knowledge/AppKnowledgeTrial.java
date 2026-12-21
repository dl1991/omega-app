package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppKnowledgeLearning.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/knowledge/AppKnowledgeTrial;", "", "<init>", "()V", "LESSON_BAD_STREAK", "", HelperHandoff.KEY_NEXT, "Lcom/mibot/core/knowledge/AppKnowledgeDraft;", "d", "good", "", "inUse", "rows", "", "appName", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppKnowledgeTrial {
    public static final AppKnowledgeTrial INSTANCE = new AppKnowledgeTrial();
    public static final int LESSON_BAD_STREAK = 2;

    private AppKnowledgeTrial() {
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    public final AppKnowledgeDraft next(AppKnowledgeDraft d, boolean good) {
        AppKnowledgeStage stage;
        Intrinsics.checkNotNullParameter(d, "d");
        List outcomes = CollectionsKt.plus((Collection<? extends Boolean>) d.getTrialOutcomes(), Boolean.valueOf(good));
        if (good) {
            stage = AppKnowledgeStage.Verified;
        } else if (!d.getLesson()) {
            stage = AppKnowledgeStage.Archived;
        } else if (outcomes.size() < 2) {
            stage = AppKnowledgeStage.Trial;
        } else {
            Iterable $this$none$iv = CollectionsKt.takeLast(outcomes, 2);
            boolean z = true;
            if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
                for (Object element$iv : $this$none$iv) {
                    boolean it = ((Boolean) element$iv).booleanValue();
                    if (it) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                stage = AppKnowledgeStage.Archived;
            } else {
                stage = AppKnowledgeStage.Trial;
            }
        }
        return d.copy((1887 & 1) != 0 ? d.id : null, (1887 & 2) != 0 ? d.appName : null, (1887 & 4) != 0 ? d.packageName : null, (1887 & 8) != 0 ? d.markdown : null, (1887 & 16) != 0 ? d.sourceRun : null, (1887 & 32) != 0 ? d.stage : stage, (1887 & 64) != 0 ? d.createdAt : 0L, (1887 & 128) != 0 ? d.trialOutcomes : outcomes, (1887 & 256) != 0 ? d.lesson : false, (1887 & 512) != 0 ? d.revises : null, (1887 & 1024) != 0 ? d.display : null);
    }

    public final AppKnowledgeDraft inUse(List<AppKnowledgeDraft> rows, String appName) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Intrinsics.checkNotNullParameter(appName, "appName");
        List<AppKnowledgeDraft> $this$filter$iv = rows;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (Intrinsics.areEqual(((AppKnowledgeDraft) element$iv$iv).getAppName(), appName)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable app = (List) destination$iv$iv;
        Iterable $this$filter$iv2 = app;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv2 : $this$filter$iv2) {
            if (((AppKnowledgeDraft) element$iv$iv2).getStage() == AppKnowledgeStage.Trial) {
                destination$iv$iv2.add(element$iv$iv2);
            }
        }
        Iterable $this$mapNotNull$iv = (List) destination$iv$iv2;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String revises = ((AppKnowledgeDraft) element$iv$iv$iv).getRevises();
            if (revises != null) {
                destination$iv$iv3.add(revises);
            }
        }
        Set shadowed = CollectionsKt.toSet((List) destination$iv$iv3);
        Iterable $this$firstOrNull$iv = app;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            AppKnowledgeDraft it2 = (AppKnowledgeDraft) element$iv;
            if ((it2.getStage() == AppKnowledgeStage.Trial || it2.getStage() == AppKnowledgeStage.Verified) && !shadowed.contains(it2.getId())) {
                return (AppKnowledgeDraft) element$iv;
            }
        }
        element$iv = null;
        return (AppKnowledgeDraft) element$iv;
    }
}
