package com.mibot.core.tool;

import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.capability.CapabilityKey;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.knowledge.BundledScripts;
import com.mibot.core.memory.Change;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.visual.Shots;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ(\u0010\u001c\u001a\u0004\u0018\u0001H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u001aH\u0086\u0002¢\u0006\u0002\u0010\u001fJ.\u0010 \u001a\u00020!\"\b\b\u0000\u0010\u001d*\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u001a2\u0006\u0010\"\u001a\u0002H\u001dH\u0086\u0002¢\u0006\u0002\u0010#J\u000e\u0010O\u001a\u00020!2\u0006\u0010P\u001a\u00020JJ\u0014\u0010R\u001a\u00020!2\f\u0010S\u001a\b\u0012\u0004\u0012\u0002010LJ\u000e\u0010T\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010LR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R2\u0010\u0018\u001a&\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a\u0012\u0004\u0012\u00020\u00010\u0019j\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a\u0012\u0004\u0012\u00020\u0001`\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010$\u001a\u0004\u0018\u00010%X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u000201X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001c\u00106\u001a\u0004\u0018\u000107X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020=8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR%\u0010C\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000201\u0012\u0006\u0012\u0004\u0018\u0001010E0D¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0014\u0010H\u001a\b\u0012\u0004\u0012\u00020J0IX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020J0L8F¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0016\u0010Q\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010LX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010U\u001a\u00020+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010-\"\u0004\bW\u0010/R\u001a\u0010X\u001a\u00020YX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001a\u0010^\u001a\u00020=X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010@\"\u0004\b`\u0010B¨\u0006a"}, d2 = {"Lcom/mibot/core/tool/ToolContext;", "", "config", "Lcom/mibot/core/tool/ToolConfig;", "evidence", "Lcom/mibot/core/tool/EvidenceLog;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "scripts", "Lcom/mibot/core/knowledge/BundledScripts;", "shots", "Lcom/mibot/core/visual/Shots;", "<init>", "(Lcom/mibot/core/tool/ToolConfig;Lcom/mibot/core/tool/EvidenceLog;Lcom/mibot/core/tool/ToolIndex;Lcom/mibot/core/knowledge/BundledScripts;Lcom/mibot/core/visual/Shots;)V", "getConfig", "()Lcom/mibot/core/tool/ToolConfig;", "getEvidence", "()Lcom/mibot/core/tool/EvidenceLog;", "getTools", "()Lcom/mibot/core/tool/ToolIndex;", "getScripts", "()Lcom/mibot/core/knowledge/BundledScripts;", "getShots", "()Lcom/mibot/core/visual/Shots;", "parts", "Ljava/util/HashMap;", "Lcom/mibot/core/capability/CapabilityKey;", "Lkotlin/collections/HashMap;", "get", ExifInterface.GPS_DIRECTION_TRUE, "key", "(Lcom/mibot/core/capability/CapabilityKey;)Ljava/lang/Object;", "set", "", "value", "(Lcom/mibot/core/capability/CapabilityKey;Ljava/lang/Object;)V", "refusedPay", "Lcom/mibot/core/gate/ConfirmationRequest;", "getRefusedPay", "()Lcom/mibot/core/gate/ConfirmationRequest;", "setRefusedPay", "(Lcom/mibot/core/gate/ConfirmationRequest;)V", "appOpened", "", "getAppOpened", "()Z", "setAppOpened", "(Z)V", "callId", "", "getCallId", "()Ljava/lang/String;", "setCallId", "(Ljava/lang/String;)V", "sub", "Lcom/mibot/core/tool/SubActions;", "getSub", "()Lcom/mibot/core/tool/SubActions;", "setSub", "(Lcom/mibot/core/tool/SubActions;)V", "v", "", "currentStep", "getCurrentStep", "()I", "setCurrentStep", "(I)V", "allowedLinks", "", "Lkotlin/Pair;", "getAllowedLinks", "()Ljava/util/Set;", "saved", "", "Lcom/mibot/core/memory/Change;", "savedChanges", "", "getSavedChanges", "()Ljava/util/List;", "noteSaved", "c", "memoryCandidates", "noteMemorySearch", "ids", "memorySearchCandidates", "reportsEffect", "getReportsEffect", "setReportsEffect", "pacedWaitMs", "", "getPacedWaitMs", "()J", "setPacedWaitMs", "(J)V", "idleScrolls", "getIdleScrolls", "setIdleScrolls", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolContext {
    private final Set<Pair<String, String>> allowedLinks;
    private boolean appOpened;
    private String callId;
    private final ToolConfig config;
    private final EvidenceLog evidence;
    private int idleScrolls;
    private volatile List<String> memoryCandidates;
    private long pacedWaitMs;
    private final HashMap<CapabilityKey<?>, Object> parts;
    private ConfirmationRequest refusedPay;
    private boolean reportsEffect;
    private final List<Change> saved;
    private final BundledScripts scripts;
    private final Shots shots;
    private SubActions sub;
    private final ToolIndex tools;

    public ToolContext(ToolConfig config, EvidenceLog evidence, ToolIndex tools, BundledScripts scripts, Shots shots) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(evidence, "evidence");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(shots, "shots");
        this.config = config;
        this.evidence = evidence;
        this.tools = tools;
        this.scripts = scripts;
        this.shots = shots;
        this.parts = new HashMap<>();
        this.callId = "";
        this.allowedLinks = new LinkedHashSet();
        this.saved = new ArrayList();
    }

    public final ToolConfig getConfig() {
        return this.config;
    }

    public final EvidenceLog getEvidence() {
        return this.evidence;
    }

    public final ToolIndex getTools() {
        return this.tools;
    }

    public final BundledScripts getScripts() {
        return this.scripts;
    }

    public final Shots getShots() {
        return this.shots;
    }

    public final <T> T get(CapabilityKey<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) this.parts.get(key);
    }

    public final <T> void set(CapabilityKey<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.parts.put(key, value);
    }

    public final ConfirmationRequest getRefusedPay() {
        return this.refusedPay;
    }

    public final void setRefusedPay(ConfirmationRequest confirmationRequest) {
        this.refusedPay = confirmationRequest;
    }

    public final boolean getAppOpened() {
        return this.appOpened;
    }

    public final void setAppOpened(boolean z) {
        this.appOpened = z;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final void setCallId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callId = str;
    }

    public final SubActions getSub() {
        return this.sub;
    }

    public final void setSub(SubActions subActions) {
        this.sub = subActions;
    }

    public final int getCurrentStep() {
        return this.shots.getStep();
    }

    public final void setCurrentStep(int v) {
        this.shots.setStep(v);
    }

    public final Set<Pair<String, String>> getAllowedLinks() {
        return this.allowedLinks;
    }

    public final List<Change> getSavedChanges() {
        List<Change> list;
        synchronized (this.saved) {
            list = CollectionsKt.toList(this.saved);
        }
        return list;
    }

    public final void noteSaved(Change c) {
        Intrinsics.checkNotNullParameter(c, "c");
        synchronized (this.saved) {
            this.saved.add(c);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void noteMemorySearch(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.memoryCandidates = ids;
    }

    public final List<String> memorySearchCandidates() {
        return this.memoryCandidates;
    }

    public final boolean getReportsEffect() {
        return this.reportsEffect;
    }

    public final void setReportsEffect(boolean z) {
        this.reportsEffect = z;
    }

    public final long getPacedWaitMs() {
        return this.pacedWaitMs;
    }

    public final void setPacedWaitMs(long j) {
        this.pacedWaitMs = j;
    }

    public final int getIdleScrolls() {
        return this.idleScrolls;
    }

    public final void setIdleScrolls(int i) {
        this.idleScrolls = i;
    }
}
