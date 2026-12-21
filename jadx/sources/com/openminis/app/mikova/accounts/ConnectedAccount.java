package com.openminis.app.mikova.accounts;

import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AccountModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0001.BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001e\u001a\u00020\u001fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003Ja\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0007HÆ\u0001J\u0013\u0010)\u001a\u00020\u001b2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"}, d2 = {"Lcom/openminis/app/mikova/accounts/ConnectedAccount;", "", "id", "", "serviceId", "displayName", "connectedAt", "", "scopes", "", "secretEnc", "kind", "expiresAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;Ljava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getServiceId", "getDisplayName", "getConnectedAt", "()J", "getScopes", "()Ljava/util/List;", "getSecretEnc", "getKind", "getExpiresAt", "hasSecret", "", "getHasSecret", "()Z", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConnectedAccount {
    private final long connectedAt;
    private final String displayName;
    private final long expiresAt;
    private final String id;
    private final String kind;
    private final List<String> scopes;
    private final String secretEnc;
    private final String serviceId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getConnectedAt() {
        return this.connectedAt;
    }

    public final List<String> component5() {
        return this.scopes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSecretEnc() {
        return this.secretEnc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getExpiresAt() {
        return this.expiresAt;
    }

    public final ConnectedAccount copy(String id, String serviceId, String displayName, long connectedAt, List<String> scopes, String secretEnc, String kind, long expiresAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new ConnectedAccount(id, serviceId, displayName, connectedAt, scopes, secretEnc, kind, expiresAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectedAccount)) {
            return false;
        }
        ConnectedAccount connectedAccount = (ConnectedAccount) other;
        return Intrinsics.areEqual(this.id, connectedAccount.id) && Intrinsics.areEqual(this.serviceId, connectedAccount.serviceId) && Intrinsics.areEqual(this.displayName, connectedAccount.displayName) && this.connectedAt == connectedAccount.connectedAt && Intrinsics.areEqual(this.scopes, connectedAccount.scopes) && Intrinsics.areEqual(this.secretEnc, connectedAccount.secretEnc) && Intrinsics.areEqual(this.kind, connectedAccount.kind) && this.expiresAt == connectedAccount.expiresAt;
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.serviceId.hashCode()) * 31) + this.displayName.hashCode()) * 31) + Long.hashCode(this.connectedAt)) * 31) + this.scopes.hashCode()) * 31) + (this.secretEnc == null ? 0 : this.secretEnc.hashCode())) * 31) + this.kind.hashCode()) * 31) + Long.hashCode(this.expiresAt);
    }

    public String toString() {
        return "ConnectedAccount(id=" + this.id + ", serviceId=" + this.serviceId + ", displayName=" + this.displayName + ", connectedAt=" + this.connectedAt + ", scopes=" + this.scopes + ", secretEnc=" + this.secretEnc + ", kind=" + this.kind + ", expiresAt=" + this.expiresAt + ")";
    }

    public ConnectedAccount(String id, String serviceId, String displayName, long connectedAt, List<String> scopes, String secretEnc, String kind, long expiresAt) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.id = id;
        this.serviceId = serviceId;
        this.displayName = displayName;
        this.connectedAt = connectedAt;
        this.scopes = scopes;
        this.secretEnc = secretEnc;
        this.kind = kind;
        this.expiresAt = expiresAt;
    }

    public /* synthetic */ ConnectedAccount(String str, String str2, String str3, long j, List list, String str4, String str5, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? HelperHandoff.KEY_TOKEN : str5, (i & 128) != 0 ? 0L : j2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getServiceId() {
        return this.serviceId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final long getConnectedAt() {
        return this.connectedAt;
    }

    public final List<String> getScopes() {
        return this.scopes;
    }

    public final String getSecretEnc() {
        return this.secretEnc;
    }

    public final String getKind() {
        return this.kind;
    }

    public final long getExpiresAt() {
        return this.expiresAt;
    }

    public final boolean getHasSecret() {
        String str = this.secretEnc;
        return !(str == null || str.length() == 0);
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject $this$toJson_u24lambda_u243 = new JSONObject();
        $this$toJson_u24lambda_u243.put("id", this.id);
        $this$toJson_u24lambda_u243.put("serviceId", this.serviceId);
        $this$toJson_u24lambda_u243.put("displayName", this.displayName);
        $this$toJson_u24lambda_u243.put("connectedAt", this.connectedAt);
        JSONArray $this$toJson_u24lambda_u243_u24lambda_u241 = new JSONArray();
        Iterable $this$forEach$iv = this.scopes;
        for (Object element$iv : $this$forEach$iv) {
            $this$toJson_u24lambda_u243_u24lambda_u241.put((String) element$iv);
        }
        Unit unit = Unit.INSTANCE;
        $this$toJson_u24lambda_u243.put("scopes", $this$toJson_u24lambda_u243_u24lambda_u241);
        String it = this.secretEnc;
        if (it != null) {
            $this$toJson_u24lambda_u243.put("secretEnc", it);
        }
        $this$toJson_u24lambda_u243.put("kind", this.kind);
        $this$toJson_u24lambda_u243.put("expiresAt", this.expiresAt);
        return $this$toJson_u24lambda_u243;
    }

    /* JADX INFO: compiled from: AccountModels.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mikova/accounts/ConnectedAccount$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/mikova/accounts/ConnectedAccount;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00d0  */
        public final ConnectedAccount fromJson(JSONObject o) throws JSONException {
            List listEmptyList;
            String str;
            Intrinsics.checkNotNullParameter(o, "o");
            String string = o.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strOptString = o.optString("serviceId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = o.optString("displayName");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            long jOptLong = o.optLong("connectedAt", System.currentTimeMillis());
            JSONArray a = o.optJSONArray("scopes");
            if (a != null) {
                Iterable $this$mapNotNull$iv = RangesKt.until(0, a.length());
                Collection destination$iv$iv = new ArrayList();
                Iterator<Integer> it = $this$mapNotNull$iv.iterator();
                while (it.hasNext()) {
                    int element$iv$iv$iv = ((IntIterator) it).nextInt();
                    String s = a.optString(element$iv$iv$iv);
                    Intrinsics.checkNotNull(s);
                    if (!(s.length() > 0)) {
                        s = null;
                    }
                    if (s != null) {
                        destination$iv$iv.add(s);
                    }
                }
                listEmptyList = (List) destination$iv$iv;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (!o.has("secretEnc") || o.isNull("secretEnc")) {
                str = null;
            } else {
                String it2 = o.optString("secretEnc");
                Intrinsics.checkNotNull(it2);
                if (it2.length() > 0) {
                    str = it2;
                } else {
                    str = null;
                }
            }
            String str2 = HelperHandoff.KEY_TOKEN;
            String strOptString3 = o.optString("kind", HelperHandoff.KEY_TOKEN);
            if (!StringsKt.isBlank(strOptString3)) {
                str2 = strOptString3;
            }
            Intrinsics.checkNotNullExpressionValue(str2, "ifBlank(...)");
            return new ConnectedAccount(string, strOptString, strOptString2, jOptLong, listEmptyList, str, str2, o.optLong("expiresAt", 0L));
        }
    }
}
