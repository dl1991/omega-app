package com.mibot.core.action;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ToolExecution;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: FollowUp.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/action/Presented;", "", "exec", "Lcom/mibot/core/tool/ToolExecution;", "content", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lcom/mibot/core/tool/ToolExecution;Lkotlinx/serialization/json/JsonObject;)V", "getExec", "()Lcom/mibot/core/tool/ToolExecution;", "getContent", "()Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Presented {
    private final JsonObject content;
    private final ToolExecution exec;

    public static /* synthetic */ Presented copy$default(Presented presented, ToolExecution toolExecution, JsonObject jsonObject, int i, Object obj) {
        if ((i & 1) != 0) {
            toolExecution = presented.exec;
        }
        if ((i & 2) != 0) {
            jsonObject = presented.content;
        }
        return presented.copy(toolExecution, jsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ToolExecution getExec() {
        return this.exec;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getContent() {
        return this.content;
    }

    public final Presented copy(ToolExecution exec, JsonObject content) {
        Intrinsics.checkNotNullParameter(exec, "exec");
        Intrinsics.checkNotNullParameter(content, "content");
        return new Presented(exec, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Presented)) {
            return false;
        }
        Presented presented = (Presented) other;
        return Intrinsics.areEqual(this.exec, presented.exec) && Intrinsics.areEqual(this.content, presented.content);
    }

    public int hashCode() {
        return (this.exec.hashCode() * 31) + this.content.hashCode();
    }

    public String toString() {
        return "Presented(exec=" + this.exec + ", content=" + this.content + ")";
    }

    public Presented(ToolExecution exec, JsonObject content) {
        Intrinsics.checkNotNullParameter(exec, "exec");
        Intrinsics.checkNotNullParameter(content, "content");
        this.exec = exec;
        this.content = content;
    }

    public final JsonObject getContent() {
        return this.content;
    }

    public final ToolExecution getExec() {
        return this.exec;
    }
}
