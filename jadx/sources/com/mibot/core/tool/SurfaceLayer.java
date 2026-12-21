package com.mibot.core.tool;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: SurfaceLayer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0003H&J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH&J\u0014\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\"\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&J\b\u0010\u0015\u001a\u00020\u0007H&JY\u0010\u0016\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u000b21\u0010\u0018\u001a-\b\u0001\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019H¦@¢\u0006\u0002\u0010\u001eJ\u001a\u0010$\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0016\u0010%\u001a\u00020\u00072\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030'H&J\u0016\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020*H¦@¢\u0006\u0002\u0010+J\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030-H¦@¢\u0006\u0002\u0010.J2\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\f\u00103\u001a\b\u0012\u0004\u0012\u00020*042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b04H¦@¢\u0006\u0002\u00106J\u001c\u00107\u001a\u0010\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:\u0018\u000108H¦@¢\u0006\u0002\u0010.J\u0010\u0010;\u001a\u0004\u0018\u00010<H¦@¢\u0006\u0002\u0010.J\u0010\u0010=\u001a\u0004\u0018\u00010\u0003H¦@¢\u0006\u0002\u0010.R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u001f\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006>"}, d2 = {"Lcom/mibot/core/tool/SurfaceLayer;", "", "current", "", "getCurrent", "()Ljava/lang/String;", "enter", "", "id", "leave", "succeeded", "", "surfaceOf", "tool", "Lcom/mibot/core/tool/AgentTool;", "misaimed", "Lcom/mibot/core/tool/ToolExecution;", "args", "Lkotlinx/serialization/json/JsonObject;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "skip", "around", "inlineScreen", ChatSearchUnits.BODY, "Lkotlin/Function2;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "reportsEffect", "Lkotlin/coroutines/Continuation;", "(Lcom/mibot/core/tool/AgentTool;Lkotlinx/serialization/json/JsonObject;ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureTargets", "getCaptureTargets", "()Z", "setCaptureTargets", "(Z)V", "portRecord", "setVisible", "ids", "", "settle", "timeoutMs", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "visibleText", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitUntil", "Lcom/mibot/core/tool/UntilOutcome;", "until", "Lcom/mibot/core/tool/Until;", "clock", "Lkotlin/Function0;", BackupHistory.INTERRUPTED_MARKER, "(Lcom/mibot/core/tool/Until;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "imageNow", "Lkotlin/Pair;", "", "", "viewNow", "Lcom/mibot/core/tool/ToolDispatcher$Glance;", "mode", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SurfaceLayer {
    Object around(AgentTool agentTool, JsonObject jsonObject, boolean z, Function2<? super Boolean, ? super Continuation<? super ToolExecution>, ? extends Object> function2, Continuation<? super ToolExecution> continuation);

    void enter(String id);

    boolean getCaptureTargets();

    String getCurrent();

    Object imageNow(Continuation<? super Pair<byte[], Integer>> continuation);

    void leave(boolean succeeded);

    ToolExecution misaimed(AgentTool tool, JsonObject args, ToolIndex tools);

    Object mode(Continuation<? super String> continuation);

    JsonObject portRecord(AgentTool tool, JsonObject args);

    void setCaptureTargets(boolean z);

    void setVisible(Set<String> ids);

    Object settle(long j, Continuation<? super Unit> continuation);

    void skip();

    String surfaceOf(AgentTool tool);

    Object viewNow(Continuation<? super ToolDispatcher.Glance> continuation);

    Object visibleText(Continuation<? super List<String>> continuation);

    Object waitUntil(Until until, Function0<Long> function0, Function0<Boolean> function1, Continuation<? super UntilOutcome> continuation);
}
