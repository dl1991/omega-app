package com.openminis.app.mibot.plugins;

import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshHost.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001+Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001a\u001a\u00020\u001bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003Ju\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006,"}, d2 = {"Lcom/openminis/app/mibot/plugins/HostResult;", "", "state", "", "missing", "", "requested", "error", Routes.SKILLS, "node", MainScreenWatch.KEY_AT, "", "degraded", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;JLjava/util/List;)V", "getState", "()Ljava/lang/String;", "getMissing", "()Ljava/util/List;", "getRequested", "getError", "getSkills", "getNode", "getAt", "()J", "getDegraded", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HostResult {
    private final long at;
    private final List<String> degraded;
    private final String error;
    private final List<String> missing;
    private final String node;
    private final List<String> requested;
    private final List<String> skills;
    private final String state;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    public final List<String> component2() {
        return this.missing;
    }

    public final List<String> component3() {
        return this.requested;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final List<String> component5() {
        return this.skills;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNode() {
        return this.node;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    public final List<String> component8() {
        return this.degraded;
    }

    public final HostResult copy(String state, List<String> missing, List<String> requested, String error, List<String> skills, String node, long at, List<String> degraded) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(missing, "missing");
        Intrinsics.checkNotNullParameter(requested, "requested");
        Intrinsics.checkNotNullParameter(skills, "skills");
        Intrinsics.checkNotNullParameter(degraded, "degraded");
        return new HostResult(state, missing, requested, error, skills, node, at, degraded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HostResult)) {
            return false;
        }
        HostResult hostResult = (HostResult) other;
        return Intrinsics.areEqual(this.state, hostResult.state) && Intrinsics.areEqual(this.missing, hostResult.missing) && Intrinsics.areEqual(this.requested, hostResult.requested) && Intrinsics.areEqual(this.error, hostResult.error) && Intrinsics.areEqual(this.skills, hostResult.skills) && Intrinsics.areEqual(this.node, hostResult.node) && this.at == hostResult.at && Intrinsics.areEqual(this.degraded, hostResult.degraded);
    }

    public int hashCode() {
        return (((((((((((((this.state.hashCode() * 31) + this.missing.hashCode()) * 31) + this.requested.hashCode()) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + this.skills.hashCode()) * 31) + (this.node != null ? this.node.hashCode() : 0)) * 31) + Long.hashCode(this.at)) * 31) + this.degraded.hashCode();
    }

    public String toString() {
        return "HostResult(state=" + this.state + ", missing=" + this.missing + ", requested=" + this.requested + ", error=" + this.error + ", skills=" + this.skills + ", node=" + this.node + ", at=" + this.at + ", degraded=" + this.degraded + ")";
    }

    public HostResult(String state, List<String> missing, List<String> requested, String error, List<String> skills, String node, long at, List<String> degraded) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(missing, "missing");
        Intrinsics.checkNotNullParameter(requested, "requested");
        Intrinsics.checkNotNullParameter(skills, "skills");
        Intrinsics.checkNotNullParameter(degraded, "degraded");
        this.state = state;
        this.missing = missing;
        this.requested = requested;
        this.error = error;
        this.skills = skills;
        this.node = node;
        this.at = at;
        this.degraded = degraded;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HostResult(String str, List list, List list2, String str2, List list3, String str3, long j, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        if ((i & 128) == 0) {
            listEmptyList = list4;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this(str, list, list2, str2, list3, str3, j, listEmptyList);
    }

    public final String getState() {
        return this.state;
    }

    public final List<String> getMissing() {
        return this.missing;
    }

    public final List<String> getRequested() {
        return this.requested;
    }

    public final String getError() {
        return this.error;
    }

    public final List<String> getSkills() {
        return this.skills;
    }

    public final String getNode() {
        return this.node;
    }

    public final long getAt() {
        return this.at;
    }

    public final List<String> getDegraded() {
        return this.degraded;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("state", this.state).put("missing", new JSONArray((Collection) this.missing)).put("requested", new JSONArray((Collection) this.requested));
        String str = this.error;
        if (str == null) {
            str = "";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("error", str).put(Routes.SKILLS, new JSONArray((Collection) this.skills));
        String str2 = this.node;
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("node", str2 != null ? str2 : "").put(MainScreenWatch.KEY_AT, this.at).put("degraded", new JSONArray((Collection) this.degraded));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return jSONObjectPut3;
    }

    /* JADX INFO: compiled from: DshHost.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/plugins/HostResult$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/mibot/plugins/HostResult;", "j", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HostResult from(JSONObject j) {
            String str = null;
            if (j == null) {
                return null;
            }
            String strOptString = j.optString("state");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            List<String> listFrom$lambda$4$arr = from$lambda$4$arr(j, "missing");
            List<String> listFrom$lambda$4$arr2 = from$lambda$4$arr(j, "requested");
            String strOptString2 = j.optString("error");
            if (StringsKt.isBlank(strOptString2)) {
                strOptString2 = null;
            }
            String str2 = strOptString2;
            List<String> listFrom$lambda$4$arr3 = from$lambda$4$arr(j, Routes.SKILLS);
            String strOptString3 = j.optString("node");
            if (!StringsKt.isBlank(strOptString3)) {
                str = strOptString3;
            }
            return new HostResult(strOptString, listFrom$lambda$4$arr, listFrom$lambda$4$arr2, str2, listFrom$lambda$4$arr3, str, j.optLong(MainScreenWatch.KEY_AT), from$lambda$4$arr(j, "degraded"));
        }

        private static final List<String> from$lambda$4$arr(JSONObject $it, String k) {
            JSONArray a = $it.optJSONArray(k);
            if (a == null) {
                return CollectionsKt.emptyList();
            }
            int length = a.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                int i2 = i;
                arrayList.add(a.optString(i2));
            }
            return arrayList;
        }
    }
}
