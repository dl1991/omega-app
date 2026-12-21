package com.openminis.app.agent.userask;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskRecovery.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0014\u001a\u00020\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J9\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskRecord;", "", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "assistantPartsJson", "", "siblingToolUseIds", "", "assistantPersisted", "", "<init>", "(Lcom/openminis/app/agent/userask/PendingAsk;Ljava/lang/String;Ljava/util/List;Z)V", "getAsk", "()Lcom/openminis/app/agent/userask/PendingAsk;", "getAssistantPartsJson", "()Ljava/lang/String;", "getSiblingToolUseIds", "()Ljava/util/List;", "getAssistantPersisted", "()Z", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAskRecord {
    private final PendingAsk ask;
    private final String assistantPartsJson;
    private final boolean assistantPersisted;
    private final List<String> siblingToolUseIds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserAskRecord copy$default(UserAskRecord userAskRecord, PendingAsk pendingAsk, String str, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            pendingAsk = userAskRecord.ask;
        }
        if ((i & 2) != 0) {
            str = userAskRecord.assistantPartsJson;
        }
        if ((i & 4) != 0) {
            list = userAskRecord.siblingToolUseIds;
        }
        if ((i & 8) != 0) {
            z = userAskRecord.assistantPersisted;
        }
        return userAskRecord.copy(pendingAsk, str, list, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PendingAsk getAsk() {
        return this.ask;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAssistantPartsJson() {
        return this.assistantPartsJson;
    }

    public final List<String> component3() {
        return this.siblingToolUseIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAssistantPersisted() {
        return this.assistantPersisted;
    }

    public final UserAskRecord copy(PendingAsk ask, String assistantPartsJson, List<String> siblingToolUseIds, boolean assistantPersisted) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        Intrinsics.checkNotNullParameter(siblingToolUseIds, "siblingToolUseIds");
        return new UserAskRecord(ask, assistantPartsJson, siblingToolUseIds, assistantPersisted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAskRecord)) {
            return false;
        }
        UserAskRecord userAskRecord = (UserAskRecord) other;
        return Intrinsics.areEqual(this.ask, userAskRecord.ask) && Intrinsics.areEqual(this.assistantPartsJson, userAskRecord.assistantPartsJson) && Intrinsics.areEqual(this.siblingToolUseIds, userAskRecord.siblingToolUseIds) && this.assistantPersisted == userAskRecord.assistantPersisted;
    }

    public int hashCode() {
        return (((((this.ask.hashCode() * 31) + (this.assistantPartsJson == null ? 0 : this.assistantPartsJson.hashCode())) * 31) + this.siblingToolUseIds.hashCode()) * 31) + Boolean.hashCode(this.assistantPersisted);
    }

    public String toString() {
        return "UserAskRecord(ask=" + this.ask + ", assistantPartsJson=" + this.assistantPartsJson + ", siblingToolUseIds=" + this.siblingToolUseIds + ", assistantPersisted=" + this.assistantPersisted + ")";
    }

    public UserAskRecord(PendingAsk ask, String assistantPartsJson, List<String> siblingToolUseIds, boolean assistantPersisted) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        Intrinsics.checkNotNullParameter(siblingToolUseIds, "siblingToolUseIds");
        this.ask = ask;
        this.assistantPartsJson = assistantPartsJson;
        this.siblingToolUseIds = siblingToolUseIds;
        this.assistantPersisted = assistantPersisted;
    }

    public /* synthetic */ UserAskRecord(PendingAsk pendingAsk, String str, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pendingAsk, (i & 2) != 0 ? null : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? false : z);
    }

    public final PendingAsk getAsk() {
        return this.ask;
    }

    public final String getAssistantPartsJson() {
        return this.assistantPartsJson;
    }

    public final List<String> getSiblingToolUseIds() {
        return this.siblingToolUseIds;
    }

    public final boolean getAssistantPersisted() {
        return this.assistantPersisted;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("ask", UserAskCodec.INSTANCE.toJson(this.ask));
        Object obj = this.assistantPartsJson;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("assistantPartsJson", obj).put("siblingToolUseIds", new JSONArray((Collection) this.siblingToolUseIds)).put("assistantPersisted", this.assistantPersisted);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    /* JADX INFO: compiled from: UserAskRecovery.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskRecord$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/agent/userask/UserAskRecord;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserAskRecord fromJson(JSONObject o) {
            PendingAsk ask;
            List listEmptyList;
            Intrinsics.checkNotNullParameter(o, "o");
            JSONObject it = o.optJSONObject("ask");
            if (it == null || (ask = UserAskCodec.INSTANCE.fromJson(it)) == null) {
                return null;
            }
            JSONArray a = o.optJSONArray("siblingToolUseIds");
            if (a != null) {
                Iterable $this$map$iv = RangesKt.until(0, a.length());
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                Iterator<Integer> it2 = $this$map$iv.iterator();
                while (it2.hasNext()) {
                    int item$iv$iv = ((IntIterator) it2).nextInt();
                    destination$iv$iv.add(a.optString(item$iv$iv));
                }
                listEmptyList = (List) destination$iv$iv;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List siblings = listEmptyList;
            String it3 = o.optString("assistantPartsJson", "");
            Intrinsics.checkNotNull(it3);
            return new UserAskRecord(ask, (it3.length() > 0) && !o.isNull("assistantPartsJson") ? it3 : null, siblings, o.optBoolean("assistantPersisted", false));
        }
    }
}
