package com.mibot.core.capability;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.guard.OffScreenGuard;
import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.Look;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.ToolContext;
import com.mibot.core.tool.Verb;
import com.mibot.core.uistate.ScreenFamily;
import com.mibot.core.uistate.Surface;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: Capability.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0003H\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010$\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u0003H\u0016J \u0010&\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\tH\u0016J(\u0010(\u001a\u00020)2\u0006\u0010!\u001a\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010-J\"\u0010.\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010/\u001a\u000200H\u0016J\n\u00101\u001a\u0004\u0018\u000102H\u0016J \u00103\u001a\u0004\u0018\u0001042\u0006\u0010!\u001a\u00020\"2\u0006\u00105\u001a\u00020\tH\u0096@¢\u0006\u0002\u00106R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u00067"}, d2 = {"Lcom/mibot/core/capability/Capability;", "Lcom/mibot/core/capability/PromptSections;", "id", "", "getId", "()Ljava/lang/String;", NotificationCompat.CATEGORY_STATUS, "Lcom/mibot/core/capability/CapabilityStatus;", "folds", "", "getFolds", "()Z", "preload", MainScreenWatch.KEY_TASK, "userWords", "text", "tools", "", "Lcom/mibot/core/tool/AgentTool;", "family", "Lcom/mibot/core/uistate/ScreenFamily;", "getFamily", "()Lcom/mibot/core/uistate/ScreenFamily;", "surface", "Lcom/mibot/core/uistate/Surface;", "getSurface", "()Lcom/mibot/core/uistate/Surface;", "scripts", "Lcom/mibot/core/knowledge/BundledScripts;", "getScripts", "()Lcom/mibot/core/knowledge/BundledScripts;", "onTaskStart", "", "ctx", "Lcom/mibot/core/tool/ToolContext;", "onUserAnswered", "onOutwardStart", KnowledgeIndex.SITE, "onOutwardEnd", "done", "beforeWrite", "Lcom/mibot/core/capability/Paced;", "verb", "Lcom/mibot/core/tool/Verb;", "outward", "(Lcom/mibot/core/tool/ToolContext;Lcom/mibot/core/tool/Verb;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "afterWrite", "result", "Lkotlinx/serialization/json/JsonObject;", "guard", "Lcom/mibot/core/guard/OffScreenGuard;", "freshLook", "Lcom/mibot/core/observation/Look;", "withImage", "(Lcom/mibot/core/tool/ToolContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Capability extends PromptSections {
    void afterWrite(ToolContext ctx, Verb verb, JsonObject result);

    Object beforeWrite(ToolContext toolContext, Verb verb, boolean z, Continuation<? super Paced> continuation);

    Object freshLook(ToolContext toolContext, boolean z, Continuation<? super Look> continuation);

    ScreenFamily getFamily();

    boolean getFolds();

    String getId();

    BundledScripts getScripts();

    Surface getSurface();

    OffScreenGuard guard();

    void onOutwardEnd(ToolContext ctx, String site, boolean done);

    void onOutwardStart(ToolContext ctx, String site);

    void onTaskStart(ToolContext ctx);

    void onUserAnswered(ToolContext ctx);

    boolean preload(String task);

    CapabilityStatus status();

    List<AgentTool> tools();

    String userWords(String text);

    /* JADX INFO: compiled from: Capability.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static boolean getFolds(Capability $this) {
            return false;
        }

        public static boolean preload(Capability $this, String task) {
            Intrinsics.checkNotNullParameter(task, "task");
            return false;
        }

        public static String userWords(Capability $this, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            return text;
        }

        public static ScreenFamily getFamily(Capability $this) {
            return null;
        }

        public static Surface getSurface(Capability $this) {
            return null;
        }

        public static BundledScripts getScripts(Capability $this) {
            return null;
        }

        public static void onTaskStart(Capability $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
        }

        public static void onUserAnswered(Capability $this, ToolContext ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
        }

        public static void onOutwardStart(Capability $this, ToolContext ctx, String site) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(site, "site");
        }

        public static void onOutwardEnd(Capability $this, ToolContext ctx, String site, boolean done) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(site, "site");
        }

        public static Object beforeWrite(Capability $this, ToolContext ctx, Verb verb, boolean outward, Continuation<? super Paced> continuation) {
            return Paced.INSTANCE.getNONE();
        }

        public static void afterWrite(Capability $this, ToolContext ctx, Verb verb, JsonObject result) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(result, "result");
        }

        public static OffScreenGuard guard(Capability $this) {
            return null;
        }

        public static Object freshLook(Capability $this, ToolContext ctx, boolean withImage, Continuation<? super Look> continuation) {
            return null;
        }
    }
}
