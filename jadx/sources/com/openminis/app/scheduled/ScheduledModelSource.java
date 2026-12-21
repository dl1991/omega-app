package com.openminis.app.scheduled;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledModelSource.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0019\u001a\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nJ,\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nJ\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\nJ\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00160\nJ\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledModelSource;", "", "<init>", "()V", "LOOKUP_HINT", "", "resolve", "Lcom/openminis/app/scheduled/ScheduledModelSource$Resolved;", "raw", "entries", "", "Lcom/openminis/app/scheduled/ScheduledModelSource$EntryRef;", "groups", "Lcom/openminis/app/scheduled/ScheduledModelSource$GroupRef;", "healLegacy", "modelId", "display", "bindingJson", "entryRefs", "Lcom/openminis/app/data/model/ModelEntry;", "visible", "groupRefs", "Lcom/openminis/app/data/model/ModelGroup;", "entry", "e", "EntryRef", "GroupRef", "Resolved", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledModelSource {
    public static final int $stable = 0;
    public static final ScheduledModelSource INSTANCE = new ScheduledModelSource();
    private static final String LOOKUP_HINT = "run `minis-config get models` for entry ids, then pass entry:<id> or group:<id>";

    private ScheduledModelSource() {
    }

    /* JADX INFO: compiled from: ScheduledModelSource.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledModelSource$EntryRef;", "", "entryId", "", "modelId", "visible", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getEntryId", "()Ljava/lang/String;", "getModelId", "getVisible", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EntryRef {
        public static final int $stable = 0;
        private final String entryId;
        private final String modelId;
        private final boolean visible;

        public static /* synthetic */ EntryRef copy$default(EntryRef entryRef, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = entryRef.entryId;
            }
            if ((i & 2) != 0) {
                str2 = entryRef.modelId;
            }
            if ((i & 4) != 0) {
                z = entryRef.visible;
            }
            return entryRef.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getEntryId() {
            return this.entryId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModelId() {
            return this.modelId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getVisible() {
            return this.visible;
        }

        public final EntryRef copy(String entryId, String modelId, boolean visible) {
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            return new EntryRef(entryId, modelId, visible);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntryRef)) {
                return false;
            }
            EntryRef entryRef = (EntryRef) other;
            return Intrinsics.areEqual(this.entryId, entryRef.entryId) && Intrinsics.areEqual(this.modelId, entryRef.modelId) && this.visible == entryRef.visible;
        }

        public int hashCode() {
            return (((this.entryId.hashCode() * 31) + this.modelId.hashCode()) * 31) + Boolean.hashCode(this.visible);
        }

        public String toString() {
            return "EntryRef(entryId=" + this.entryId + ", modelId=" + this.modelId + ", visible=" + this.visible + ")";
        }

        public EntryRef(String entryId, String modelId, boolean visible) {
            Intrinsics.checkNotNullParameter(entryId, "entryId");
            Intrinsics.checkNotNullParameter(modelId, "modelId");
            this.entryId = entryId;
            this.modelId = modelId;
            this.visible = visible;
        }

        public final String getEntryId() {
            return this.entryId;
        }

        public final String getModelId() {
            return this.modelId;
        }

        public final boolean getVisible() {
            return this.visible;
        }
    }

    /* JADX INFO: compiled from: ScheduledModelSource.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledModelSource$GroupRef;", "", "groupId", "", "<init>", "(Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GroupRef {
        public static final int $stable = 0;
        private final String groupId;

        public static /* synthetic */ GroupRef copy$default(GroupRef groupRef, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = groupRef.groupId;
            }
            return groupRef.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        public final GroupRef copy(String groupId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            return new GroupRef(groupId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GroupRef) && Intrinsics.areEqual(this.groupId, ((GroupRef) other).groupId);
        }

        public int hashCode() {
            return this.groupId.hashCode();
        }

        public String toString() {
            return "GroupRef(groupId=" + this.groupId + ")";
        }

        public GroupRef(String groupId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            this.groupId = groupId;
        }

        public final String getGroupId() {
            return this.groupId;
        }
    }

    /* JADX INFO: compiled from: ScheduledModelSource.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledModelSource$Resolved;", "", "bindingJson", "", "modelId", "display", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBindingJson", "()Ljava/lang/String;", "getModelId", "getDisplay", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Resolved {
        public static final int $stable = 0;
        private final String bindingJson;
        private final String display;
        private final String modelId;

        public static /* synthetic */ Resolved copy$default(Resolved resolved, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = resolved.bindingJson;
            }
            if ((i & 2) != 0) {
                str2 = resolved.modelId;
            }
            if ((i & 4) != 0) {
                str3 = resolved.display;
            }
            return resolved.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBindingJson() {
            return this.bindingJson;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getModelId() {
            return this.modelId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDisplay() {
            return this.display;
        }

        public final Resolved copy(String bindingJson, String modelId, String display) {
            Intrinsics.checkNotNullParameter(bindingJson, "bindingJson");
            Intrinsics.checkNotNullParameter(display, "display");
            return new Resolved(bindingJson, modelId, display);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resolved)) {
                return false;
            }
            Resolved resolved = (Resolved) other;
            return Intrinsics.areEqual(this.bindingJson, resolved.bindingJson) && Intrinsics.areEqual(this.modelId, resolved.modelId) && Intrinsics.areEqual(this.display, resolved.display);
        }

        public int hashCode() {
            return (((this.bindingJson.hashCode() * 31) + (this.modelId == null ? 0 : this.modelId.hashCode())) * 31) + this.display.hashCode();
        }

        public String toString() {
            return "Resolved(bindingJson=" + this.bindingJson + ", modelId=" + this.modelId + ", display=" + this.display + ")";
        }

        public Resolved(String bindingJson, String modelId, String display) {
            Intrinsics.checkNotNullParameter(bindingJson, "bindingJson");
            Intrinsics.checkNotNullParameter(display, "display");
            this.bindingJson = bindingJson;
            this.modelId = modelId;
            this.display = display;
        }

        public final String getBindingJson() {
            return this.bindingJson;
        }

        public final String getDisplay() {
            return this.display;
        }

        public final String getModelId() {
            return this.modelId;
        }
    }

    public final Resolved resolve(String raw, List<EntryRef> entries, List<GroupRef> groups) {
        boolean z;
        Intrinsics.checkNotNullParameter(raw, "raw");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(groups, "groups");
        String s = StringsKt.trim((CharSequence) raw).toString();
        if (!(s.length() > 0)) {
            throw new IllegalArgumentException("--model is empty; run `minis-config get models` for entry ids, then pass entry:<id> or group:<id>".toString());
        }
        Object obj = null;
        if (StringsKt.startsWith$default(s, "group:", false, 2, (Object) null)) {
            String gid = StringsKt.removePrefix(s, (CharSequence) "group:");
            if (!(gid.length() > 0)) {
                throw new IllegalArgumentException("--model group id is empty".toString());
            }
            List<GroupRef> $this$any$iv = groups;
            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                z = false;
            } else {
                Iterator it = $this$any$iv.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((GroupRef) it.next()).getGroupId(), gid)) {
                        z = true;
                    }
                }
                z = false;
            }
            if (z) {
                return new Resolved("{\"type\":\"group\",\"groupId\":\"" + gid + "\"}", null, "group:" + gid);
            }
            throw new IllegalArgumentException(("--model: no model group with id '" + gid + "'").toString());
        }
        if (StringsKt.startsWith$default(s, "entry:", false, 2, (Object) null)) {
            String eid = StringsKt.removePrefix(s, (CharSequence) "entry:");
            if (!(eid.length() > 0)) {
                throw new IllegalArgumentException("--model entry id is empty; run `minis-config get models` for entry ids, then pass entry:<id> or group:<id>".toString());
            }
            List<EntryRef> $this$firstOrNull$iv = entries;
            for (Object element$iv : $this$firstOrNull$iv) {
                if (Intrinsics.areEqual(((EntryRef) element$iv).getEntryId(), eid)) {
                    obj = element$iv;
                    break;
                }
            }
            EntryRef e = (EntryRef) obj;
            if (e != null) {
                return entry(e);
            }
            throw new IllegalArgumentException("--model: no model entry with id '" + eid + "'; run `minis-config get models` for entry ids, then pass entry:<id> or group:<id>");
        }
        List<EntryRef> $this$firstOrNull$iv2 = entries;
        for (Object element$iv2 : $this$firstOrNull$iv2) {
            if (Intrinsics.areEqual(((EntryRef) element$iv2).getEntryId(), s)) {
                obj = element$iv2;
                break;
            }
        }
        EntryRef it2 = (EntryRef) obj;
        if (it2 != null) {
            return INSTANCE.entry(it2);
        }
        List<EntryRef> $this$filter$iv = entries;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            EntryRef it3 = (EntryRef) element$iv$iv;
            if (it3.getVisible() && Intrinsics.areEqual(it3.getModelId(), s)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List serving = (List) destination$iv$iv;
        switch (serving.size()) {
            case 0:
                throw new IllegalArgumentException("--model: '" + s + "' is not a model entry, group or visible model id; run `minis-config get models` for entry ids, then pass entry:<id> or group:<id>");
            case 1:
                return entry((EntryRef) CollectionsKt.single(serving));
            default:
                throw new IllegalArgumentException("--model: '" + s + "' is served by " + serving.size() + " model entries; pick one: " + CollectionsKt.joinToString$default(serving, ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.scheduled.ScheduledModelSource$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ScheduledModelSource.resolve$lambda$9((ScheduledModelSource.EntryRef) obj2);
                    }
                }, 30, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence resolve$lambda$9(EntryRef it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "entry:" + it.getEntryId();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public final Resolved healLegacy(String modelId, List<EntryRef> entries, List<GroupRef> groups) {
        boolean z;
        Object objM13175constructorimpl;
        boolean z2;
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(groups, "groups");
        String s = StringsKt.trim((CharSequence) modelId).toString();
        if (!StringsKt.startsWith$default(s, "entry:", false, 2, (Object) null) && !StringsKt.startsWith$default(s, "group:", false, 2, (Object) null)) {
            List<EntryRef> $this$any$iv = entries;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        EntryRef it2 = (EntryRef) element$iv;
                        if (Intrinsics.areEqual(it2.getEntryId(), s)) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = false;
            }
            z = z2;
        }
        boolean named = z;
        if (!named) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            ScheduledModelSource $this$healLegacy_u24lambda_u2411 = this;
            objM13175constructorimpl = Result.m13175constructorimpl($this$healLegacy_u24lambda_u2411.resolve(s, entries, groups));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (Resolved) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public final String display(String bindingJson, String modelId) {
        JSONObject jSONObject;
        String it;
        Object objM13175constructorimpl;
        if (bindingJson != null) {
            ScheduledModelSource scheduledModelSource = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(bindingJson));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            jSONObject = (JSONObject) objM13175constructorimpl;
        } else {
            jSONObject = null;
        }
        JSONObject o = jSONObject;
        String strOptString = o != null ? o.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY) : null;
        if (Intrinsics.areEqual(strOptString, "entry")) {
            String it2 = o.optString("entryId");
            Intrinsics.checkNotNull(it2);
            it = it2.length() > 0 ? it2 : null;
            if (it != null) {
                return "entry:" + it;
            }
        } else if (Intrinsics.areEqual(strOptString, "group")) {
            String it3 = o.optString("groupId");
            Intrinsics.checkNotNull(it3);
            it = it3.length() > 0 ? it3 : null;
            if (it != null) {
                return "group:" + it;
            }
        }
        return modelId;
    }

    public final List<EntryRef> entryRefs(List<ModelEntry> entries, List<ModelEntry> visible) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(visible, "visible");
        List<ModelEntry> $this$mapTo$iv = visible;
        Collection destination$iv = new HashSet();
        for (Object item$iv : $this$mapTo$iv) {
            destination$iv.add(((ModelEntry) item$iv).getId());
        }
        HashSet visibleIds = (HashSet) destination$iv;
        List<ModelEntry> $this$map$iv = entries;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelEntry it = (ModelEntry) item$iv$iv;
            destination$iv$iv.add(new EntryRef(it.getId(), it.getBaseModel().getId(), visibleIds.contains(it.getId())));
        }
        return (List) destination$iv$iv;
    }

    public final List<GroupRef> groupRefs(List<ModelGroup> groups) {
        Intrinsics.checkNotNullParameter(groups, "groups");
        List<ModelGroup> $this$map$iv = groups;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelGroup it = (ModelGroup) item$iv$iv;
            destination$iv$iv.add(new GroupRef(it.getId()));
        }
        return (List) destination$iv$iv;
    }

    private final Resolved entry(EntryRef e) {
        return new Resolved("{\"type\":\"entry\",\"entryId\":\"" + e.getEntryId() + "\"}", e.getModelId(), "entry:" + e.getEntryId());
    }
}
