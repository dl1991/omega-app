package com.mibot.core.agent;

import androidx.autofill.HintConstants;
import com.mibot.core.model.ChatModel;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.UiStates;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ModelRouter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/agent/ModelRouter;", "", "main", "Lcom/mibot/core/model/ChatModel;", ModelCaller.ROLE_LIGHT, "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/model/ChatModel;)V", "forcedMain", "", UiStates.DISABLED, "", "active", "getActive", "()Z", "disable", "", "pick", "ctx", "Lcom/mibot/core/agent/StepContext;", "noteTrouble", "isLight", "m", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ModelRouter {
    public static final int TROUBLE_STEPS = 2;
    private boolean disabled;
    private int forcedMain;
    private final ChatModel light;
    private final ChatModel main;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<Verb> MAIN_ONLY_VERBS = SetsKt.plus(SetsKt.setOf((Object[]) new Verb[]{Verb.EndNotDone, Verb.RequestConfirmation, Verb.HandToUser, Verb.AskUser, Verb.HandleObstacle, Verb.PhoneRun, Verb.Collect, Verb.PhoneFind, Verb.PhoneDialog, Verb.PhoneGesture, Verb.PhoneCommand}), (Iterable) SetsKt.setOf((Object[]) new Verb[]{Verb.RunCommand, Verb.RunBundledScript, Verb.ReadFile, Verb.WriteFile, Verb.SearchFiles, Verb.ShareFile}));
    private static final Set<Verb> RECOVERY_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.HandToUser, Verb.AskUser, Verb.RequestConfirmation});
    private static final Set<Verb> APP_SWITCH_VERBS = SetsKt.setOf((Object[]) new Verb[]{Verb.LaunchApp, Verb.OpenLink, Verb.ShareText, Verb.ShowAlarms, Verb.AddCalendarEvent, Verb.Navigate, Verb.Tabs});

    public ModelRouter(ChatModel main, ChatModel light) {
        Intrinsics.checkNotNullParameter(main, "main");
        this.main = main;
        this.light = light;
    }

    public final boolean getActive() {
        return (this.disabled || this.light == null || !this.light.getCapabilities().getToolCalls()) ? false : true;
    }

    public final void disable() {
        this.disabled = true;
    }

    public final ChatModel pick(StepContext ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        boolean simple = false;
        if (!ctx.getLastOk() || ctx.getLastHadGuard() || Intrinsics.areEqual((Object) ctx.getLastChanged(), (Object) false)) {
            noteTrouble();
        }
        if (this.forcedMain > 0) {
            this.forcedMain--;
            return this.main;
        }
        ChatModel l = this.light;
        if (l != null) {
            if (!getActive()) {
                l = null;
            }
            if (l != null) {
                if (ctx.getStep() > 1 && !ctx.getLastWasRecovery() && ctx.getSameAppAsLast() && (!ctx.getHasImages() || l.getCapabilities().getVision())) {
                    simple = true;
                }
                return simple ? l : this.main;
            }
        }
        return this.main;
    }

    public final void noteTrouble() {
        this.forcedMain = 2;
    }

    public final boolean isLight(ChatModel m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return this.light != null && m == this.light;
    }

    /* JADX INFO: compiled from: ModelRouter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/agent/ModelRouter$Companion;", "", "<init>", "()V", "TROUBLE_STEPS", "", "MAIN_ONLY_VERBS", "", "Lcom/mibot/core/tool/Verb;", "mainOnly", "", HintConstants.AUTOFILL_HINT_NAME, "", "verb", "RECOVERY_VERBS", "getRECOVERY_VERBS$core", "()Ljava/util/Set;", "APP_SWITCH_VERBS", "getAPP_SWITCH_VERBS$core", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean mainOnly(String name, Verb verb) {
            Intrinsics.checkNotNullParameter(name, "name");
            return Intrinsics.areEqual(name, BatchRunnerKt.DO_STEPS_TOOL) || CollectionsKt.contains(ModelRouter.MAIN_ONLY_VERBS, verb);
        }

        public final Set<Verb> getRECOVERY_VERBS$core() {
            return ModelRouter.RECOVERY_VERBS;
        }

        public final Set<Verb> getAPP_SWITCH_VERBS$core() {
            return ModelRouter.APP_SWITCH_VERBS;
        }
    }
}
