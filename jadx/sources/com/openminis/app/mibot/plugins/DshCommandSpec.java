package com.openminis.app.mibot.plugins;

import androidx.autofill.HintConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: DshToolRegistry.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshCommandSpec;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DshCommandSpec {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String description;
    private final String name;

    public static /* synthetic */ DshCommandSpec copy$default(DshCommandSpec dshCommandSpec, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dshCommandSpec.name;
        }
        if ((i & 2) != 0) {
            str2 = dshCommandSpec.description;
        }
        return dshCommandSpec.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final DshCommandSpec copy(String name, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        return new DshCommandSpec(name, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DshCommandSpec)) {
            return false;
        }
        DshCommandSpec dshCommandSpec = (DshCommandSpec) other;
        return Intrinsics.areEqual(this.name, dshCommandSpec.name) && Intrinsics.areEqual(this.description, dshCommandSpec.description);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.description.hashCode();
    }

    public String toString() {
        return "DshCommandSpec(name=" + this.name + ", description=" + this.description + ")";
    }

    /* JADX INFO: compiled from: DshToolRegistry.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/mibot/plugins/DshCommandSpec$Companion;", "", "<init>", "()V", "listFrom", "", "Lcom/openminis/app/mibot/plugins/DshCommandSpec;", "a", "Lorg/json/JSONArray;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final List<DshCommandSpec> listFrom(JSONArray a) {
            IntRange intRange;
            int i;
            IntRange intRange2;
            DshCommandSpec dshCommandSpec;
            JSONArray jSONArray = a;
            if (jSONArray == null) {
                return CollectionsKt.emptyList();
            }
            IntRange intRangeUntil = RangesKt.until(0, a.length());
            int i2 = 0;
            ArrayList arrayList = new ArrayList();
            IntRange intRange3 = intRangeUntil;
            Iterator<Integer> it = intRange3.iterator();
            while (it.hasNext()) {
                Object objOpt = jSONArray.opt(((IntIterator) it).nextInt());
                if (objOpt instanceof JSONObject) {
                    String strOptString = ((JSONObject) objOpt).optString(HintConstants.AUTOFILL_HINT_NAME);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    intRange = intRangeUntil;
                    String strRemovePrefix = StringsKt.removePrefix(StringsKt.trim((CharSequence) strOptString).toString(), (CharSequence) "/");
                    if (strRemovePrefix.length() == 0) {
                        strRemovePrefix = null;
                    }
                    String str = strRemovePrefix;
                    if (str != null) {
                        i = i2;
                        intRange2 = intRange3;
                        String strOptString2 = ((JSONObject) objOpt).optString("description");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        dshCommandSpec = new DshCommandSpec(str, strOptString2);
                    } else {
                        i = i2;
                        intRange2 = intRange3;
                        dshCommandSpec = null;
                    }
                } else {
                    intRange = intRangeUntil;
                    i = i2;
                    intRange2 = intRange3;
                    if (objOpt instanceof String) {
                        String strRemovePrefix2 = StringsKt.removePrefix(StringsKt.trim((CharSequence) objOpt).toString(), (CharSequence) "/");
                        if (strRemovePrefix2.length() == 0) {
                            strRemovePrefix2 = null;
                        }
                        String str2 = strRemovePrefix2;
                        dshCommandSpec = str2 != null ? new DshCommandSpec(str2, null, 2, 0 == true ? 1 : 0) : null;
                    } else {
                        dshCommandSpec = null;
                    }
                }
                if (dshCommandSpec != null) {
                    arrayList.add(dshCommandSpec);
                }
                jSONArray = a;
                intRangeUntil = intRange;
                i2 = i;
                intRange3 = intRange2;
            }
            return arrayList;
        }
    }

    public DshCommandSpec(String name, String description) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        this.name = name;
        this.description = description;
    }

    public /* synthetic */ DshCommandSpec(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2);
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getName() {
        return this.name;
    }
}
