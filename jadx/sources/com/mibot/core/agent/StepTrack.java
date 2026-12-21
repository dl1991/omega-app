package com.mibot.core.agent;

import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Verb;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelRouter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0014JA\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/agent/StepTrack;", "", "<init>", "()V", "ok", "", "guard", "changed", "Ljava/lang/Boolean;", "recovery", KnowledgeIndex.APP, "", "appBefore", "switched", "context", "Lcom/mibot/core/agent/StepContext;", "step", "", "hasImages", "markRecovery", "", "after", "verb", "Lcom/mibot/core/tool/Verb;", "(Lcom/mibot/core/tool/Verb;ZZLjava/lang/Boolean;ZLjava/lang/String;)V", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StepTrack {
    private String app;
    private String appBefore;
    private Boolean changed;
    private boolean guard;
    private boolean ok = true;
    private boolean recovery;
    private boolean switched;

    public final StepContext context(int step, boolean hasImages) {
        return new StepContext(step, this.ok, this.guard, this.changed, this.recovery, (this.switched || this.app == null || !Intrinsics.areEqual(this.app, this.appBefore)) ? false : true, hasImages);
    }

    public final void markRecovery() {
        this.recovery = true;
    }

    public final void after(Verb verb, boolean ok, boolean guard, Boolean changed, boolean recovery, String app) {
        this.ok = ok;
        this.guard = guard;
        this.changed = changed;
        this.recovery = recovery || CollectionsKt.contains(ModelRouter.INSTANCE.getRECOVERY_VERBS$core(), verb);
        this.appBefore = this.app;
        if (app != null) {
            this.app = app;
        }
        this.switched = CollectionsKt.contains(ModelRouter.INSTANCE.getAPP_SWITCH_VERBS$core(), verb);
    }
}
