package com.openminis.app.mibot.vault;

import com.mibot.cap.phone.shell.ShellService;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultModel.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 42\u00020\u0001:\u00014B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010\u001c\u001a\u00020\u001dJ,\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030 0\u001f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\"J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J}\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u00065"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultStatus;", "", "balance", "", "points", "credits", "quota", "expiry", "updatedAt", "", "error", "lastCheckinAt", "lastCheckinState", "lastCheckinMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getBalance", "()Ljava/lang/String;", "getPoints", "getCredits", "getQuota", "getExpiry", "getUpdatedAt", "()J", "getError", "getLastCheckinAt", "getLastCheckinState", "getLastCheckinMessage", "toJson", "Lorg/json/JSONObject;", ShellService.KEY_COPY_SUMMARY, "", "Lkotlin/Pair;", "labels", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VaultStatus {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String balance;
    private final String credits;
    private final String error;
    private final String expiry;
    private final long lastCheckinAt;
    private final String lastCheckinMessage;
    private final String lastCheckinState;
    private final String points;
    private final String quota;
    private final long updatedAt;

    public VaultStatus() {
        this(null, null, null, null, null, 0L, null, 0L, null, null, 1023, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLastCheckinMessage() {
        return this.lastCheckinMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPoints() {
        return this.points;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCredits() {
        return this.credits;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuota() {
        return this.quota;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getExpiry() {
        return this.expiry;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastCheckinAt() {
        return this.lastCheckinAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLastCheckinState() {
        return this.lastCheckinState;
    }

    public final VaultStatus copy(String balance, String points, String credits, String quota, String expiry, long updatedAt, String error, long lastCheckinAt, String lastCheckinState, String lastCheckinMessage) {
        return new VaultStatus(balance, points, credits, quota, expiry, updatedAt, error, lastCheckinAt, lastCheckinState, lastCheckinMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VaultStatus)) {
            return false;
        }
        VaultStatus vaultStatus = (VaultStatus) other;
        return Intrinsics.areEqual(this.balance, vaultStatus.balance) && Intrinsics.areEqual(this.points, vaultStatus.points) && Intrinsics.areEqual(this.credits, vaultStatus.credits) && Intrinsics.areEqual(this.quota, vaultStatus.quota) && Intrinsics.areEqual(this.expiry, vaultStatus.expiry) && this.updatedAt == vaultStatus.updatedAt && Intrinsics.areEqual(this.error, vaultStatus.error) && this.lastCheckinAt == vaultStatus.lastCheckinAt && Intrinsics.areEqual(this.lastCheckinState, vaultStatus.lastCheckinState) && Intrinsics.areEqual(this.lastCheckinMessage, vaultStatus.lastCheckinMessage);
    }

    public int hashCode() {
        return ((((((((((((((((((this.balance == null ? 0 : this.balance.hashCode()) * 31) + (this.points == null ? 0 : this.points.hashCode())) * 31) + (this.credits == null ? 0 : this.credits.hashCode())) * 31) + (this.quota == null ? 0 : this.quota.hashCode())) * 31) + (this.expiry == null ? 0 : this.expiry.hashCode())) * 31) + Long.hashCode(this.updatedAt)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + Long.hashCode(this.lastCheckinAt)) * 31) + (this.lastCheckinState == null ? 0 : this.lastCheckinState.hashCode())) * 31) + (this.lastCheckinMessage != null ? this.lastCheckinMessage.hashCode() : 0);
    }

    public String toString() {
        return "VaultStatus(balance=" + this.balance + ", points=" + this.points + ", credits=" + this.credits + ", quota=" + this.quota + ", expiry=" + this.expiry + ", updatedAt=" + this.updatedAt + ", error=" + this.error + ", lastCheckinAt=" + this.lastCheckinAt + ", lastCheckinState=" + this.lastCheckinState + ", lastCheckinMessage=" + this.lastCheckinMessage + ")";
    }

    public VaultStatus(String balance, String points, String credits, String quota, String expiry, long updatedAt, String error, long lastCheckinAt, String lastCheckinState, String lastCheckinMessage) {
        this.balance = balance;
        this.points = points;
        this.credits = credits;
        this.quota = quota;
        this.expiry = expiry;
        this.updatedAt = updatedAt;
        this.error = error;
        this.lastCheckinAt = lastCheckinAt;
        this.lastCheckinState = lastCheckinState;
        this.lastCheckinMessage = lastCheckinMessage;
    }

    public /* synthetic */ VaultStatus(String str, String str2, String str3, String str4, String str5, long j, String str6, long j2, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? 0L : j, (i & 64) != 0 ? null : str6, (i & 128) == 0 ? j2 : 0L, (i & 256) != 0 ? null : str7, (i & 512) == 0 ? str8 : null);
    }

    public final String getBalance() {
        return this.balance;
    }

    public final String getPoints() {
        return this.points;
    }

    public final String getCredits() {
        return this.credits;
    }

    public final String getQuota() {
        return this.quota;
    }

    public final String getExpiry() {
        return this.expiry;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final String getError() {
        return this.error;
    }

    public final long getLastCheckinAt() {
        return this.lastCheckinAt;
    }

    public final String getLastCheckinState() {
        return this.lastCheckinState;
    }

    public final String getLastCheckinMessage() {
        return this.lastCheckinMessage;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject $this$toJson_u24lambda_u248 = new JSONObject();
        String it = this.balance;
        if (it != null) {
            $this$toJson_u24lambda_u248.put("balance", it);
        }
        String it2 = this.points;
        if (it2 != null) {
            $this$toJson_u24lambda_u248.put("points", it2);
        }
        String it3 = this.credits;
        if (it3 != null) {
            $this$toJson_u24lambda_u248.put("credits", it3);
        }
        String it4 = this.quota;
        if (it4 != null) {
            $this$toJson_u24lambda_u248.put("quota", it4);
        }
        String it5 = this.expiry;
        if (it5 != null) {
            $this$toJson_u24lambda_u248.put("expiry", it5);
        }
        $this$toJson_u24lambda_u248.put("updatedAt", this.updatedAt);
        String it6 = this.error;
        if (it6 != null) {
            $this$toJson_u24lambda_u248.put("error", it6);
        }
        $this$toJson_u24lambda_u248.put("lastCheckinAt", this.lastCheckinAt);
        String it7 = this.lastCheckinState;
        if (it7 != null) {
            $this$toJson_u24lambda_u248.put("lastCheckinState", it7);
        }
        String it8 = this.lastCheckinMessage;
        if (it8 != null) {
            $this$toJson_u24lambda_u248.put("lastCheckinMessage", it8);
        }
        return $this$toJson_u24lambda_u248;
    }

    public final List<Pair<String, String>> summary(Map<String, String> labels) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        List $this$summary_u24lambda_u2414 = CollectionsKt.createListBuilder();
        String it = this.balance;
        if (it != null) {
            String str = labels.get("balance");
            $this$summary_u24lambda_u2414.add(TuplesKt.to(str != null ? str : "balance", it));
        }
        String it2 = this.points;
        if (it2 != null) {
            String str2 = labels.get("points");
            $this$summary_u24lambda_u2414.add(TuplesKt.to(str2 != null ? str2 : "points", it2));
        }
        String it3 = this.credits;
        if (it3 != null) {
            String str3 = labels.get("credits");
            $this$summary_u24lambda_u2414.add(TuplesKt.to(str3 != null ? str3 : "credits", it3));
        }
        String it4 = this.quota;
        if (it4 != null) {
            String str4 = labels.get("quota");
            $this$summary_u24lambda_u2414.add(TuplesKt.to(str4 != null ? str4 : "quota", it4));
        }
        String it5 = this.expiry;
        if (it5 != null) {
            String str5 = labels.get("expiry");
            $this$summary_u24lambda_u2414.add(TuplesKt.to(str5 != null ? str5 : "expiry", it5));
        }
        return CollectionsKt.build($this$summary_u24lambda_u2414);
    }

    /* JADX INFO: compiled from: VaultModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultStatus$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/mibot/vault/VaultStatus;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VaultStatus fromJson(JSONObject o) {
            if (o != null) {
                return new VaultStatus(VaultModelKt.optStringOrNull(o, "balance"), VaultModelKt.optStringOrNull(o, "points"), VaultModelKt.optStringOrNull(o, "credits"), VaultModelKt.optStringOrNull(o, "quota"), VaultModelKt.optStringOrNull(o, "expiry"), o.optLong("updatedAt", 0L), VaultModelKt.optStringOrNull(o, "error"), o.optLong("lastCheckinAt", 0L), VaultModelKt.optStringOrNull(o, "lastCheckinState"), VaultModelKt.optStringOrNull(o, "lastCheckinMessage"));
            }
            return null;
        }
    }
}
