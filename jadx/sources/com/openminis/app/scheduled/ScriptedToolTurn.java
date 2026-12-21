package com.openminis.app.scheduled;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.data.model.LLMStreamChunk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: PrefilledToolCall.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/scheduled/ScriptedToolTurn;", "", "calls", "", "Lcom/openminis/app/scheduled/ScriptedToolTurn$Call;", "<init>", "(Ljava/util/List;)V", "getCalls", "()Ljava/util/List;", "asStreamChunks", "Lcom/openminis/app/data/model/LLMStreamChunk;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Call", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScriptedToolTurn {
    public static final String STOP_REASON = "tool_use";
    private final List<Call> calls;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScriptedToolTurn copy$default(ScriptedToolTurn scriptedToolTurn, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = scriptedToolTurn.calls;
        }
        return scriptedToolTurn.copy(list);
    }

    public final List<Call> component1() {
        return this.calls;
    }

    public final ScriptedToolTurn copy(List<Call> calls) {
        Intrinsics.checkNotNullParameter(calls, "calls");
        return new ScriptedToolTurn(calls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ScriptedToolTurn) && Intrinsics.areEqual(this.calls, ((ScriptedToolTurn) other).calls);
    }

    public int hashCode() {
        return this.calls.hashCode();
    }

    public String toString() {
        return "ScriptedToolTurn(calls=" + this.calls + ")";
    }

    /* JADX INFO: compiled from: PrefilledToolCall.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/scheduled/ScriptedToolTurn$Call;", "", "id", "", "toolName", "argsJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getToolName", "getArgsJson", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Call {
        public static final int $stable = 0;
        private final String argsJson;
        private final String id;
        private final String toolName;

        public static /* synthetic */ Call copy$default(Call call, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = call.id;
            }
            if ((i & 2) != 0) {
                str2 = call.toolName;
            }
            if ((i & 4) != 0) {
                str3 = call.argsJson;
            }
            return call.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getToolName() {
            return this.toolName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getArgsJson() {
            return this.argsJson;
        }

        public final Call copy(String id, String toolName, String argsJson) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            return new Call(id, toolName, argsJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Call)) {
                return false;
            }
            Call call = (Call) other;
            return Intrinsics.areEqual(this.id, call.id) && Intrinsics.areEqual(this.toolName, call.toolName) && Intrinsics.areEqual(this.argsJson, call.argsJson);
        }

        public int hashCode() {
            return (((this.id.hashCode() * 31) + this.toolName.hashCode()) * 31) + this.argsJson.hashCode();
        }

        public String toString() {
            return "Call(id=" + this.id + ", toolName=" + this.toolName + ", argsJson=" + this.argsJson + ")";
        }

        public Call(String id, String toolName, String argsJson) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(toolName, "toolName");
            Intrinsics.checkNotNullParameter(argsJson, "argsJson");
            this.id = id;
            this.toolName = toolName;
            this.argsJson = argsJson;
        }

        public final String getArgsJson() {
            return this.argsJson;
        }

        public final String getId() {
            return this.id;
        }

        public final String getToolName() {
            return this.toolName;
        }
    }

    public ScriptedToolTurn(List<Call> calls) {
        Intrinsics.checkNotNullParameter(calls, "calls");
        this.calls = calls;
    }

    public final List<Call> getCalls() {
        return this.calls;
    }

    public final List<LLMStreamChunk> asStreamChunks() {
        Object objM13175constructorimpl;
        List $this$asStreamChunks_u24lambda_u242 = CollectionsKt.createListBuilder();
        $this$asStreamChunks_u24lambda_u242.add(LLMStreamChunk.Started.INSTANCE);
        for (Call c : this.calls) {
            $this$asStreamChunks_u24lambda_u242.add(new LLMStreamChunk.ToolUseStart(c.getId(), c.getToolName()));
            String id = c.getId();
            String toolName = c.getToolName();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(c.getArgsJson()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                objM13175constructorimpl = new JSONObject();
            }
            $this$asStreamChunks_u24lambda_u242.add(new LLMStreamChunk.ToolCallComplete(id, toolName, (JSONObject) objM13175constructorimpl, null, 8, null));
        }
        $this$asStreamChunks_u24lambda_u242.add(new LLMStreamChunk.Finished(STOP_REASON, null, null, 6, null));
        return CollectionsKt.build($this$asStreamChunks_u24lambda_u242);
    }

    /* JADX INFO: compiled from: PrefilledToolCall.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J$\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/scheduled/ScriptedToolTurn$Companion;", "", "<init>", "()V", "STOP_REASON", "", "isScriptedId", "", "id", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/scheduled/ScriptedToolTurn;", "prefills", "", "Lcom/openminis/app/scheduled/PrefilledToolCall;", "availableTools", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isScriptedId(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return StringsKt.startsWith$default(id, PrefilledToolCall.ID_PREFIX, false, 2, (Object) null);
        }

        public final ScriptedToolTurn from(List<PrefilledToolCall> prefills, Set<String> availableTools) {
            Intrinsics.checkNotNullParameter(prefills, "prefills");
            Intrinsics.checkNotNullParameter(availableTools, "availableTools");
            List<PrefilledToolCall> $this$filter$iv = prefills;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                PrefilledToolCall it = (PrefilledToolCall) element$iv$iv;
                if (it.validationError() == null && availableTools.contains(it.getToolName())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            Iterable $this$map$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                PrefilledToolCall it2 = (PrefilledToolCall) item$iv$iv;
                destination$iv$iv2.add(new Call(PrefilledToolCall.INSTANCE.newToolUseId(), it2.getToolName(), it2.getArgsJson()));
            }
            List calls = (List) destination$iv$iv2;
            if (calls.isEmpty()) {
                return null;
            }
            return new ScriptedToolTurn(calls);
        }
    }
}
