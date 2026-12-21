package com.openminis.app.mibot.vault;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultModel.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0014\u001a\u00020\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006$"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultAuditEvent;", "", MainScreenWatch.KEY_AT, "", "entryId", "", "label", "actor", "action", "result", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAt", "()J", "getEntryId", "()Ljava/lang/String;", "getLabel", "getActor", "getAction", "getResult", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VaultAuditEvent {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String action;
    private final String actor;
    private final long at;
    private final String entryId;
    private final String label;
    private final String result;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntryId() {
        return this.entryId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getActor() {
        return this.actor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    public final VaultAuditEvent copy(long at, String entryId, String label, String actor, String action, String result) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(actor, "actor");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(result, "result");
        return new VaultAuditEvent(at, entryId, label, actor, action, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VaultAuditEvent)) {
            return false;
        }
        VaultAuditEvent vaultAuditEvent = (VaultAuditEvent) other;
        return this.at == vaultAuditEvent.at && Intrinsics.areEqual(this.entryId, vaultAuditEvent.entryId) && Intrinsics.areEqual(this.label, vaultAuditEvent.label) && Intrinsics.areEqual(this.actor, vaultAuditEvent.actor) && Intrinsics.areEqual(this.action, vaultAuditEvent.action) && Intrinsics.areEqual(this.result, vaultAuditEvent.result);
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.at) * 31) + this.entryId.hashCode()) * 31) + this.label.hashCode()) * 31) + this.actor.hashCode()) * 31) + this.action.hashCode()) * 31) + this.result.hashCode();
    }

    public String toString() {
        return "VaultAuditEvent(at=" + this.at + ", entryId=" + this.entryId + ", label=" + this.label + ", actor=" + this.actor + ", action=" + this.action + ", result=" + this.result + ")";
    }

    public VaultAuditEvent(long at, String entryId, String label, String actor, String action, String result) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(actor, "actor");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(result, "result");
        this.at = at;
        this.entryId = entryId;
        this.label = label;
        this.actor = actor;
        this.action = action;
        this.result = result;
    }

    public final long getAt() {
        return this.at;
    }

    public final String getEntryId() {
        return this.entryId;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getActor() {
        return this.actor;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getResult() {
        return this.result;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put(MainScreenWatch.KEY_AT, this.at).put("entryId", this.entryId).put("label", this.label).put("actor", this.actor).put("action", this.action).put("result", this.result);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: compiled from: VaultModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultAuditEvent$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/mibot/vault/VaultAuditEvent;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VaultAuditEvent fromJson(JSONObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            long jOptLong = o.optLong(MainScreenWatch.KEY_AT);
            String strOptString = o.optString("entryId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = o.optString("label");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = o.optString("actor");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = o.optString("action");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = o.optString("result");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            return new VaultAuditEvent(jOptLong, strOptString, strOptString2, strOptString3, strOptString4, strOptString5);
        }
    }
}
