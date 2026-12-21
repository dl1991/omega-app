package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: PageScripts.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/cap/web/ScriptCall;", "", "id", "", "op", "", "args", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(ILjava/lang/String;Lkotlinx/serialization/json/JsonObject;)V", "getId", "()I", "getOp", "()Ljava/lang/String;", "getArgs", "()Lkotlinx/serialization/json/JsonObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScriptCall {
    private final JsonObject args;
    private final int id;
    private final String op;

    public static /* synthetic */ ScriptCall copy$default(ScriptCall scriptCall, int i, String str, JsonObject jsonObject, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = scriptCall.id;
        }
        if ((i2 & 2) != 0) {
            str = scriptCall.op;
        }
        if ((i2 & 4) != 0) {
            jsonObject = scriptCall.args;
        }
        return scriptCall.copy(i, str, jsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOp() {
        return this.op;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getArgs() {
        return this.args;
    }

    public final ScriptCall copy(int id, String op, JsonObject args) {
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(args, "args");
        return new ScriptCall(id, op, args);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScriptCall)) {
            return false;
        }
        ScriptCall scriptCall = (ScriptCall) other;
        return this.id == scriptCall.id && Intrinsics.areEqual(this.op, scriptCall.op) && Intrinsics.areEqual(this.args, scriptCall.args);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.op.hashCode()) * 31) + this.args.hashCode();
    }

    public String toString() {
        return "ScriptCall(id=" + this.id + ", op=" + this.op + ", args=" + this.args + ")";
    }

    public ScriptCall(int id, String op, JsonObject args) {
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(args, "args");
        this.id = id;
        this.op = op;
        this.args = args;
    }

    public final JsonObject getArgs() {
        return this.args;
    }

    public final int getId() {
        return this.id;
    }

    public final String getOp() {
        return this.op;
    }
}
