package com.openminis.app.config.readable;

import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.provider.thinking.ThinkingRule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigReadableRenderer.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0006\u0010\u0014\u001a\u00020\u000bH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/config/readable/ProviderRepositoryNames;", "Lcom/openminis/app/config/readable/ReadableNameSource;", "repo", "Lcom/openminis/app/data/repository/ProviderRepository;", "<init>", "(Lcom/openminis/app/data/repository/ProviderRepository;)V", "cfg", "Lcom/openminis/app/data/model/ProviderConfig;", "getCfg", "()Lcom/openminis/app/data/model/ProviderConfig;", "modelEntryLabel", "", "id", "instanceLabel", "groupName", "thinkingRuleLabel", "instanceId", "ruleId", "groupsContaining", "", "entryId", "modelCountOf", "", "subAgentName", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderRepositoryNames implements ReadableNameSource {
    public static final int $stable = 8;
    private final ProviderRepository repo;

    public ProviderRepositoryNames(ProviderRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.repo = repo;
    }

    private final ProviderConfig getCfg() {
        return (ProviderConfig) this.repo.getConfig().getValue();
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String modelEntryLabel(String id) {
        Object element$iv;
        ModelEntry it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = getCfg().getModelEntries();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelEntry) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), id));
        ModelEntry e = (ModelEntry) element$iv;
        if (e == null) {
            return null;
        }
        String displayName = e.getModel().getDisplayName();
        if (displayName.length() == 0) {
            displayName = e.getBaseModel().getId();
        }
        String model = displayName;
        String label = instanceLabel(e.getProviderInstanceId());
        return label == null ? model : model + " (" + label + ")";
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String instanceLabel(String id) {
        Object element$iv;
        ProviderInstance it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = getCfg().getInstances();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ProviderInstance) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), id));
        ProviderInstance inst = (ProviderInstance) element$iv;
        if (inst == null) {
            return null;
        }
        String string = StringsKt.trim(inst.getLabel()).toString();
        if (string.length() == 0) {
            string = inst.getProviderType().getDisplayName();
        }
        return string;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String groupName(String id) {
        Object element$iv;
        ModelGroup it;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = getCfg().getModelGroups();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ModelGroup) element$iv;
        } while (!Intrinsics.areEqual(it.getId(), id));
        ModelGroup modelGroup = (ModelGroup) element$iv;
        if (modelGroup != null) {
            return modelGroup.getName();
        }
        return null;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String thinkingRuleLabel(String instanceId, String ruleId) {
        ThinkingRule thinkingRule;
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(ruleId, "ruleId");
        int idx = this.repo.thinkingRuleIds(instanceId).indexOf(ruleId);
        if (idx >= 0 && (thinkingRule = (ThinkingRule) CollectionsKt.getOrNull(this.repo.thinkingRules(instanceId), idx)) != null) {
            return thinkingRule.getLabel();
        }
        return null;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public List<String> groupsContaining(String entryId) {
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Iterable $this$filter$iv = getCfg().getModelGroups();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            ModelGroup it = (ModelGroup) element$iv$iv;
            if (it.getMemberEntryIds().contains(entryId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ModelGroup it2 = (ModelGroup) item$iv$iv;
            destination$iv$iv2.add(it2.getName());
        }
        return (List) destination$iv$iv2;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public int modelCountOf(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Iterable $this$count$iv = getCfg().getModelEntries();
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            return 0;
        }
        int count$iv = 0;
        for (Object element$iv : $this$count$iv) {
            ModelEntry it = (ModelEntry) element$iv;
            if (Intrinsics.areEqual(it.getProviderInstanceId(), instanceId) && (count$iv = count$iv + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return count$iv;
    }

    @Override // com.openminis.app.config.readable.ReadableNameSource
    public String subAgentName(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SubAgentDefinition subAgentDefinitionSubAgent = this.repo.subAgent(id);
        if (subAgentDefinitionSubAgent != null) {
            return subAgentDefinitionSubAgent.getName();
        }
        return null;
    }
}
