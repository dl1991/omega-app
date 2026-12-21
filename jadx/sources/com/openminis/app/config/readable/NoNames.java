package com.openminis.app.config.readable;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigReadableRenderer.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/config/readable/NoNames;", "Lcom/openminis/app/config/readable/ReadableNameSource;", "<init>", "()V", "modelEntryLabel", "", "id", "instanceLabel", "groupName", "thinkingRuleLabel", "instanceId", "ruleId", "groupsContaining", "", "entryId", "modelCountOf", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class NoNames implements ReadableNameSource {
    public static final NoNames INSTANCE = new NoNames();

    private NoNames() {
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String subAgentName(String id) {
        return ReadableNameSource.DefaultImpls.subAgentName(this, id);
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String modelEntryLabel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return null;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String instanceLabel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return null;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String groupName(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return null;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String thinkingRuleLabel(String instanceId, String ruleId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        return null;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public List<String> groupsContaining(String entryId) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        return CollectionsKt.emptyList();
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public int modelCountOf(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return 0;
    }
}
