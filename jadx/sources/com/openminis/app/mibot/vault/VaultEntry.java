package com.openminis.app.mibot.vault;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.core.knowledge.KnowledgeIndex;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: VaultModel.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 F2\u00020\u0001:\u0001FB¥\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0006\u0010.\u001a\u00020/J\u0006\u00100\u001a\u00020/J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0013HÆ\u0003J\t\u0010?\u001a\u00020\u0013HÆ\u0003J\u00ad\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013HÆ\u0001J\u0013\u0010A\u001a\u00020+2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010*\u001a\u00020+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006G"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultEntry;", "", "id", "", KnowledgeIndex.SITE, HintConstants.AUTOFILL_HINT_USERNAME, "category", "secretEnc", "notes", "permission", "Lcom/openminis/app/mibot/vault/VaultPermission;", "manifestId", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/mibot/vault/VaultStatus;", "serviceId", "kind", "member", "identity", "createdAt", "", "updatedAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/vault/VaultPermission;Ljava/lang/String;Lcom/openminis/app/mibot/vault/VaultStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getId", "()Ljava/lang/String;", "getSite", "getUsername", "getCategory", "getSecretEnc", "getNotes", "getPermission", "()Lcom/openminis/app/mibot/vault/VaultPermission;", "getManifestId", "getStatus", "()Lcom/openminis/app/mibot/vault/VaultStatus;", "getServiceId", "getKind", "getMember", "getIdentity", "getCreatedAt", "()J", "getUpdatedAt", "hasSecret", "", "getHasSecret", "()Z", "toJson", "Lorg/json/JSONObject;", "toPublicJson", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VaultEntry {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String category;
    private final long createdAt;
    private final String id;
    private final String identity;
    private final String kind;
    private final String manifestId;
    private final String member;
    private final String notes;
    private final VaultPermission permission;
    private final String secretEnc;
    private final String serviceId;
    private final String site;
    private final VaultStatus status;
    private final long updatedAt;
    private final String username;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMember() {
        return this.member;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getIdentity() {
        return this.identity;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSite() {
        return this.site;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSecretEnc() {
        return this.secretEnc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VaultPermission getPermission() {
        return this.permission;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getManifestId() {
        return this.manifestId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final VaultStatus getStatus() {
        return this.status;
    }

    public final VaultEntry copy(String id, String site, String username, String category, String secretEnc, String notes, VaultPermission permission, String manifestId, VaultStatus status, String serviceId, String kind, String member, String identity, long createdAt, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return new VaultEntry(id, site, username, category, secretEnc, notes, permission, manifestId, status, serviceId, kind, member, identity, createdAt, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VaultEntry)) {
            return false;
        }
        VaultEntry vaultEntry = (VaultEntry) other;
        return Intrinsics.areEqual(this.id, vaultEntry.id) && Intrinsics.areEqual(this.site, vaultEntry.site) && Intrinsics.areEqual(this.username, vaultEntry.username) && Intrinsics.areEqual(this.category, vaultEntry.category) && Intrinsics.areEqual(this.secretEnc, vaultEntry.secretEnc) && Intrinsics.areEqual(this.notes, vaultEntry.notes) && this.permission == vaultEntry.permission && Intrinsics.areEqual(this.manifestId, vaultEntry.manifestId) && Intrinsics.areEqual(this.status, vaultEntry.status) && Intrinsics.areEqual(this.serviceId, vaultEntry.serviceId) && Intrinsics.areEqual(this.kind, vaultEntry.kind) && Intrinsics.areEqual(this.member, vaultEntry.member) && Intrinsics.areEqual(this.identity, vaultEntry.identity) && this.createdAt == vaultEntry.createdAt && this.updatedAt == vaultEntry.updatedAt;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.id.hashCode() * 31) + this.site.hashCode()) * 31) + this.username.hashCode()) * 31) + this.category.hashCode()) * 31) + (this.secretEnc == null ? 0 : this.secretEnc.hashCode())) * 31) + this.notes.hashCode()) * 31) + this.permission.hashCode()) * 31) + (this.manifestId == null ? 0 : this.manifestId.hashCode())) * 31) + (this.status == null ? 0 : this.status.hashCode())) * 31) + (this.serviceId == null ? 0 : this.serviceId.hashCode())) * 31) + (this.kind == null ? 0 : this.kind.hashCode())) * 31) + (this.member == null ? 0 : this.member.hashCode())) * 31) + (this.identity != null ? this.identity.hashCode() : 0)) * 31) + Long.hashCode(this.createdAt)) * 31) + Long.hashCode(this.updatedAt);
    }

    public String toString() {
        return "VaultEntry(id=" + this.id + ", site=" + this.site + ", username=" + this.username + ", category=" + this.category + ", secretEnc=" + this.secretEnc + ", notes=" + this.notes + ", permission=" + this.permission + ", manifestId=" + this.manifestId + ", status=" + this.status + ", serviceId=" + this.serviceId + ", kind=" + this.kind + ", member=" + this.member + ", identity=" + this.identity + ", createdAt=" + this.createdAt + ", updatedAt=" + this.updatedAt + ")";
    }

    public VaultEntry(String id, String site, String username, String category, String secretEnc, String notes, VaultPermission permission, String manifestId, VaultStatus status, String serviceId, String kind, String member, String identity, long createdAt, long updatedAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(notes, "notes");
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.id = id;
        this.site = site;
        this.username = username;
        this.category = category;
        this.secretEnc = secretEnc;
        this.notes = notes;
        this.permission = permission;
        this.manifestId = manifestId;
        this.status = status;
        this.serviceId = serviceId;
        this.kind = kind;
        this.member = member;
        this.identity = identity;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public /* synthetic */ VaultEntry(String str, String str2, String str3, String str4, String str5, String str6, VaultPermission vaultPermission, String str7, VaultStatus vaultStatus, String str8, String str9, String str10, String str11, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? "其他" : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? VaultPermission.ASK : vaultPermission, (i & 128) != 0 ? null : str7, (i & 256) != 0 ? null : vaultStatus, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? System.currentTimeMillis() : j, (i & 16384) != 0 ? System.currentTimeMillis() : j2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getSite() {
        return this.site;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getSecretEnc() {
        return this.secretEnc;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final VaultPermission getPermission() {
        return this.permission;
    }

    public final String getManifestId() {
        return this.manifestId;
    }

    public final VaultStatus getStatus() {
        return this.status;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getMember() {
        return this.member;
    }

    public final String getIdentity() {
        return this.identity;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final boolean getHasSecret() {
        String str = this.secretEnc;
        return !(str == null || str.length() == 0);
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject $this$toJson_u24lambda_u247 = new JSONObject();
        $this$toJson_u24lambda_u247.put("id", this.id);
        $this$toJson_u24lambda_u247.put(KnowledgeIndex.SITE, this.site);
        $this$toJson_u24lambda_u247.put(HintConstants.AUTOFILL_HINT_USERNAME, this.username);
        $this$toJson_u24lambda_u247.put("category", this.category);
        String it = this.secretEnc;
        if (it != null) {
            $this$toJson_u24lambda_u247.put("secretEnc", it);
        }
        $this$toJson_u24lambda_u247.put("notes", this.notes);
        $this$toJson_u24lambda_u247.put("permission", this.permission.name());
        String it2 = this.manifestId;
        if (it2 != null) {
            $this$toJson_u24lambda_u247.put("manifestId", it2);
        }
        VaultStatus it3 = this.status;
        if (it3 != null) {
            $this$toJson_u24lambda_u247.put(NotificationCompat.CATEGORY_STATUS, it3.toJson());
        }
        String it4 = this.serviceId;
        if (it4 != null) {
            $this$toJson_u24lambda_u247.put("serviceId", it4);
        }
        String it5 = this.kind;
        if (it5 != null) {
            $this$toJson_u24lambda_u247.put("kind", it5);
        }
        String it6 = this.member;
        if (it6 != null) {
            $this$toJson_u24lambda_u247.put("member", it6);
        }
        String it7 = this.identity;
        if (it7 != null) {
            $this$toJson_u24lambda_u247.put("identity", it7);
        }
        $this$toJson_u24lambda_u247.put("createdAt", this.createdAt);
        $this$toJson_u24lambda_u247.put("updatedAt", this.updatedAt);
        return $this$toJson_u24lambda_u247;
    }

    public final JSONObject toPublicJson() throws JSONException {
        JSONObject $this$toPublicJson_u24lambda_u2413 = new JSONObject();
        $this$toPublicJson_u24lambda_u2413.put("id", this.id);
        $this$toPublicJson_u24lambda_u2413.put(KnowledgeIndex.SITE, this.site);
        $this$toPublicJson_u24lambda_u2413.put(HintConstants.AUTOFILL_HINT_USERNAME, this.username);
        $this$toPublicJson_u24lambda_u2413.put("category", this.category);
        $this$toPublicJson_u24lambda_u2413.put("has_secret", getHasSecret());
        String lowerCase = this.permission.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        $this$toPublicJson_u24lambda_u2413.put("permission", lowerCase);
        if (!StringsKt.isBlank(this.notes)) {
            $this$toPublicJson_u24lambda_u2413.put("notes", this.notes);
        }
        String it = this.serviceId;
        if (it != null) {
            $this$toPublicJson_u24lambda_u2413.put(NotificationCompat.CATEGORY_SERVICE, it);
        }
        String it2 = this.kind;
        if (it2 != null) {
            $this$toPublicJson_u24lambda_u2413.put("kind", it2);
        }
        String it3 = this.member;
        if (it3 != null) {
            $this$toPublicJson_u24lambda_u2413.put("member", it3);
        }
        String it4 = this.identity;
        if (it4 != null) {
            $this$toPublicJson_u24lambda_u2413.put("identity", it4);
        }
        VaultStatus it5 = this.status;
        if (it5 != null) {
            $this$toPublicJson_u24lambda_u2413.put(NotificationCompat.CATEGORY_STATUS, it5.toJson());
        }
        return $this$toPublicJson_u24lambda_u2413;
    }

    /* JADX INFO: compiled from: VaultModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultEntry$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/mibot/vault/VaultEntry;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VaultEntry fromJson(JSONObject o) throws JSONException {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(o, "o");
            String string = o.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = o.optString(KnowledgeIndex.SITE);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = o.optString(HintConstants.AUTOFILL_HINT_USERNAME);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String str = "其他";
            String strOptString3 = o.optString("category", "其他");
            if (!StringsKt.isBlank(strOptString3)) {
                str = strOptString3;
            }
            Intrinsics.checkNotNullExpressionValue(str, "ifBlank(...)");
            String str2 = str;
            String strOptStringOrNull = VaultModelKt.optStringOrNull(o, "secretEnc");
            String strOptString4 = o.optString("notes");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                String strOptString5 = o.optString("permission");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(VaultPermission.valueOf(strOptString5));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            VaultPermission vaultPermission = VaultPermission.ASK;
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = vaultPermission;
            }
            return new VaultEntry(string, strOptString, strOptString2, str2, strOptStringOrNull, strOptString4, (VaultPermission) objM13175constructorimpl, VaultModelKt.optStringOrNull(o, "manifestId"), VaultStatus.INSTANCE.fromJson(o.optJSONObject(NotificationCompat.CATEGORY_STATUS)), VaultModelKt.optStringOrNull(o, "serviceId"), VaultModelKt.optStringOrNull(o, "kind"), VaultModelKt.optStringOrNull(o, "member"), VaultModelKt.optStringOrNull(o, "identity"), o.optLong("createdAt", System.currentTimeMillis()), o.optLong("updatedAt", System.currentTimeMillis()));
        }
    }
}
