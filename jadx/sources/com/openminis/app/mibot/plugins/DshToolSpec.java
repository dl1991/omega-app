package com.openminis.app.mibot.plugins;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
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
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshToolRegistry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013JB\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolSpec;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "parametersJson", "risk", "Lcom/openminis/app/mibot/plugins/DshToolRisk;", "timeoutMs", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/plugins/DshToolRisk;Ljava/lang/Long;)V", "getName", "()Ljava/lang/String;", "getDescription", "getParametersJson", "getRisk", "()Lcom/openminis/app/mibot/plugins/DshToolRisk;", "getTimeoutMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/mibot/plugins/DshToolRisk;Ljava/lang/Long;)Lcom/openminis/app/mibot/plugins/DshToolSpec;", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DshToolSpec {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String description;
    private final String name;
    private final String parametersJson;
    private final DshToolRisk risk;
    private final Long timeoutMs;

    public static /* synthetic */ DshToolSpec copy$default(DshToolSpec dshToolSpec, String str, String str2, String str3, DshToolRisk dshToolRisk, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dshToolSpec.name;
        }
        if ((i & 2) != 0) {
            str2 = dshToolSpec.description;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = dshToolSpec.parametersJson;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            dshToolRisk = dshToolSpec.risk;
        }
        DshToolRisk dshToolRisk2 = dshToolRisk;
        if ((i & 16) != 0) {
            l = dshToolSpec.timeoutMs;
        }
        return dshToolSpec.copy(str, str4, str5, dshToolRisk2, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getParametersJson() {
        return this.parametersJson;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DshToolRisk getRisk() {
        return this.risk;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final DshToolSpec copy(String name, String description, String parametersJson, DshToolRisk risk, Long timeoutMs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(parametersJson, "parametersJson");
        Intrinsics.checkNotNullParameter(risk, "risk");
        return new DshToolSpec(name, description, parametersJson, risk, timeoutMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DshToolSpec)) {
            return false;
        }
        DshToolSpec dshToolSpec = (DshToolSpec) other;
        return Intrinsics.areEqual(this.name, dshToolSpec.name) && Intrinsics.areEqual(this.description, dshToolSpec.description) && Intrinsics.areEqual(this.parametersJson, dshToolSpec.parametersJson) && this.risk == dshToolSpec.risk && Intrinsics.areEqual(this.timeoutMs, dshToolSpec.timeoutMs);
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.parametersJson.hashCode()) * 31) + this.risk.hashCode()) * 31) + (this.timeoutMs == null ? 0 : this.timeoutMs.hashCode());
    }

    public String toString() {
        return "DshToolSpec(name=" + this.name + ", description=" + this.description + ", parametersJson=" + this.parametersJson + ", risk=" + this.risk + ", timeoutMs=" + this.timeoutMs + ")";
    }

    public DshToolSpec(String name, String description, String parametersJson, DshToolRisk risk, Long timeoutMs) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(parametersJson, "parametersJson");
        Intrinsics.checkNotNullParameter(risk, "risk");
        this.name = name;
        this.description = description;
        this.parametersJson = parametersJson;
        this.risk = risk;
        this.timeoutMs = timeoutMs;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DshToolSpec(String str, String str2, String str3, DshToolRisk dshToolRisk, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Long l2;
        if ((i & 16) == 0) {
            l2 = l;
        } else {
            l2 = null;
        }
        this(str, str2, str3, dshToolRisk, l2);
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getParametersJson() {
        return this.parametersJson;
    }

    public final DshToolRisk getRisk() {
        return this.risk;
    }

    public final Long getTimeoutMs() {
        return this.timeoutMs;
    }

    /* JADX INFO: compiled from: DshToolRegistry.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshToolSpec$Companion;", "", "<init>", "()V", "fromJson", "Lcom/openminis/app/mibot/plugins/DshToolSpec;", "o", "Lorg/json/JSONObject;", "listFrom", "", "a", "Lorg/json/JSONArray;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DshToolSpec fromJson(JSONObject o) throws JSONException {
            Intrinsics.checkNotNullParameter(o, "o");
            String strOptString = o.optString(HintConstants.AUTOFILL_HINT_NAME);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String string = StringsKt.trim((CharSequence) strOptString).toString();
            if (string.length() == 0) {
                return null;
            }
            String name = string;
            JSONObject params = o.optJSONObject("parameters");
            if (params == null) {
                params = new JSONObject().put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "object").put("properties", new JSONObject());
            }
            String strOptString2 = o.optString("description");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String string2 = params.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            DshToolRisk dshToolRisk = DshToolRisk.INSTANCE.parse(o.optString("risk"));
            Long lValueOf = Long.valueOf(o.optLong("timeoutMs"));
            long it = lValueOf.longValue();
            return new DshToolSpec(name, strOptString2, string2, dshToolRisk, it > 0 ? lValueOf : null);
        }

        public final List<DshToolSpec> listFrom(JSONArray a) {
            if (a == null) {
                return CollectionsKt.emptyList();
            }
            Iterable $this$mapNotNull$iv = RangesKt.until(0, a.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it = $this$mapNotNull$iv.iterator();
            while (it.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it).nextInt();
                JSONObject p0 = a.optJSONObject(element$iv$iv$iv);
                DshToolSpec dshToolSpecFromJson = p0 != null ? DshToolSpec.INSTANCE.fromJson(p0) : null;
                if (dshToolSpecFromJson != null) {
                    destination$iv$iv.add(dshToolSpecFromJson);
                }
            }
            return (List) destination$iv$iv;
        }
    }
}
