package com.mibot.core.visual;

import com.mibot.core.observation.ObservationKt;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolResultsKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: Shots.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/visual/Shots;", "", "<init>", "()V", "step", "", "getStep", "()I", "setStep", "(I)V", "value", "lastId", "getLastId", "recalls", "Lkotlin/collections/ArrayDeque;", "Lcom/mibot/core/visual/Recall;", "getRecalls", "()Lkotlin/collections/ArrayDeque;", HelperHandoff.KEY_NEXT, "remember", "", "r", "idAsSnapshot", "Lcom/mibot/core/tool/ToolExecution;", "o", "Lkotlinx/serialization/json/JsonObject;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Shots {
    private int lastId;
    private final ArrayDeque<Recall> recalls = new ArrayDeque<>();
    private int step;

    public final int getStep() {
        return this.step;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    public final int getLastId() {
        return this.lastId;
    }

    public final ArrayDeque<Recall> getRecalls() {
        return this.recalls;
    }

    public final int next() {
        this.lastId++;
        return this.lastId;
    }

    public final void remember(Recall r) {
        Intrinsics.checkNotNullParameter(r, "r");
        this.recalls.addLast(r);
        while (this.recalls.size() > 20) {
            this.recalls.removeFirst();
        }
    }

    public final ToolExecution idAsSnapshot(JsonObject o) {
        Integer intOrNull;
        int n;
        Intrinsics.checkNotNullParameter(o, "o");
        Object obj = o.get("snapshotId");
        JsonPrimitive p = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (p != null && (intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) p.getContent()).toString())) != null && (n = intOrNull.intValue()) >= 1 && n <= this.lastId) {
            return ToolResultsKt.refExpired(Feedback.INSTANCE.format("screenshot_id_as_snapshot", TuplesKt.to("id", Integer.valueOf(n))), "screenshot_id");
        }
        return null;
    }
}
