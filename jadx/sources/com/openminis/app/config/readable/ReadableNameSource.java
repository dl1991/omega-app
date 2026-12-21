package com.openminis.app.config.readable;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfigReadableRenderer.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H&J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0003H&J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/config/readable/ReadableNameSource;", "", "modelEntryLabel", "", "id", "instanceLabel", "groupName", "thinkingRuleLabel", "instanceId", "ruleId", "groupsContaining", "", "entryId", "modelCountOf", "", "subAgentName", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ReadableNameSource {
    String groupName(String id);

    List<String> groupsContaining(String entryId);

    String instanceLabel(String id);

    int modelCountOf(String instanceId);

    String modelEntryLabel(String id);

    String subAgentName(String id);

    String thinkingRuleLabel(String instanceId, String ruleId);

    /* JADX INFO: compiled from: ConfigReadableRenderer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String subAgentName(ReadableNameSource $this, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return null;
        }
    }
}
