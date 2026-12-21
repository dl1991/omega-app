package com.mibot.core.cap.sandbox;

import androidx.core.app.NotificationCompat;
import com.mibot.core.guard.GuardVerdict;
import com.mibot.core.guard.OffScreenGuard;
import com.mibot.core.guard.OperationGuardsKt;
import com.mibot.core.guard.Severity;
import com.mibot.core.model.Part;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: SandboxGuard.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0011H\u0016J&\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00182\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxGuard;", "Lcom/mibot/core/guard/OffScreenGuard;", "budgetMs", "", "<init>", "(J)V", "usedMs", "lastSignature", "", "repeats", "", "value", "Lcom/mibot/core/guard/GuardVerdict;", "stop", "getStop", "()Lcom/mibot/core/guard/GuardVerdict;", "exhausted", "Lkotlinx/serialization/json/JsonObject;", "tool", "capTimeout", "Lcom/mibot/core/model/Part$ToolCall;", NotificationCompat.CATEGORY_CALL, "args", "result", "", "content", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxGuard implements OffScreenGuard {
    private final long budgetMs;
    private String lastSignature;
    private int repeats;
    private GuardVerdict stop;
    private long usedMs;

    public SandboxGuard() {
        this(0L, 1, null);
    }

    public SandboxGuard(long budgetMs) {
        this.budgetMs = budgetMs;
    }

    public /* synthetic */ SandboxGuard(long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 1800000L : j);
    }

    @Override // com.mibot.core.guard.OffScreenGuard
    public GuardVerdict getStop() {
        return this.stop;
    }

    @Override // com.mibot.core.guard.OffScreenGuard
    public JsonObject exhausted(String tool) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        if (!SandboxGuardKt.SANDBOX_COMMANDS.contains(tool) || this.usedMs < this.budgetMs) {
            return null;
        }
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", "sandbox_budget_exhausted");
        JsonElementBuildersKt.put(builder$iv, "message", "Sandbox commands in this task have used their 30 minutes. Finish with what you have, or end_not_done.");
        JsonElementBuildersKt.put(builder$iv, "recoverable", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "usedMs", Long.valueOf(this.usedMs));
        return builder$iv.build();
    }

    @Override // com.mibot.core.guard.OffScreenGuard
    public Part.ToolCall capTimeout(Part.ToolCall call, JsonObject args) {
        Integer intOrNull;
        long jIntValue;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(args, "args");
        if (!SandboxGuardKt.SANDBOX_COMMANDS.contains(call.getName()) || args.isEmpty()) {
            return call;
        }
        long leftSec = RangesKt.coerceAtLeast((this.budgetMs - this.usedMs) / ((long) 1000), 1L);
        JsonElement given = (JsonElement) args.get("timeoutSec");
        if (given != null) {
            JsonPrimitive jsonPrimitive = given instanceof JsonPrimitive ? (JsonPrimitive) given : null;
            if (jsonPrimitive != null) {
                JsonPrimitive it = jsonPrimitive;
                JsonPrimitive jsonPrimitive2 = it.getIsString() ? null : jsonPrimitive;
                jIntValue = (jsonPrimitive2 == null || (intOrNull = JsonElementKt.getIntOrNull(jsonPrimitive2)) == null) ? 60L : intOrNull.intValue();
            }
            return call;
        }
        long requested = jIntValue;
        boolean z = false;
        if (1 <= requested && requested < 601) {
            z = true;
        }
        return (!z || requested <= leftSec) ? call : Part.ToolCall.copy$default(call, null, null, new JsonObject(MapsKt.plus(args, TuplesKt.to("timeoutSec", JsonElementKt.JsonPrimitive(Long.valueOf(leftSec))))).toString(), null, 11, null);
    }

    @Override // com.mibot.core.guard.OffScreenGuard
    public List<GuardVerdict> result(String tool, JsonObject args, JsonObject content) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(tool, "tool");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!SandboxGuardKt.SANDBOX_COMMANDS.contains(tool)) {
            return CollectionsKt.emptyList();
        }
        Object obj = content.get("durationMs");
        JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
        if (jsonPrimitive != null && (longOrNull = JsonElementKt.getLongOrNull(jsonPrimitive)) != null) {
            long it = longOrNull.longValue();
            this.usedMs += it;
        }
        Object obj2 = content.get("ok");
        JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
        if (!(jsonPrimitive2 != null ? Intrinsics.areEqual((Object) JsonElementKt.getBooleanOrNull(jsonPrimitive2), (Object) false) : false)) {
            this.lastSignature = null;
            this.repeats = 0;
            return CollectionsKt.emptyList();
        }
        String sig = OperationGuardsKt.actionSignature(tool, args);
        this.repeats = Intrinsics.areEqual(sig, this.lastSignature) ? 1 + this.repeats : 1;
        this.lastSignature = sig;
        if (this.repeats < 3) {
            return CollectionsKt.emptyList();
        }
        Severity severity = this.repeats >= 5 ? Severity.Stop : Severity.Warn;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "tool", tool);
        JsonElementBuildersKt.put(builder$iv, "repeatCount", Integer.valueOf(this.repeats));
        JsonElementBuildersKt.put(builder$iv, "hint", "This exact command has failed several times in a row. Do not repeat it unchanged: read the error, then try a different approach.");
        Unit unit = Unit.INSTANCE;
        GuardVerdict v = new GuardVerdict("sandbox_loop", severity, builder$iv.build(), null, 8, null);
        if (v.getSeverity() == Severity.Stop) {
            this.stop = v;
        }
        return CollectionsKt.listOf(v);
    }
}
