package com.mibot.core.tool;

import com.google.android.gms.common.Scopes;
import com.mibot.core.child.ChildRunHost;
import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.memory.MemoryStore;
import com.mibot.core.memory.ProfileStore;
import com.mibot.core.memory.UserUtterances;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunRecords;
import com.mibot.core.run.RunSpec;
import com.mibot.core.search.WebSearch;
import com.mibot.core.settings.SelfConfig;
import com.mibot.core.skills.PersonalSkills;
import com.mibot.core.trigger.ScheduleAdmin;
import com.mibot.core.trigger.Scheduled;
import com.mibot.core.trigger.TriggerDefinition;
import com.mibot.core.userscreen.UserScreenSource;
import com.mibot.core.vision.ImageOps;
import com.mibot.core.vision.VisionService;
import com.openminis.app.ui.navigation.Routes;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ToolContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\b\u0000\u0018\u00002\u00020\u0001Bå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(¢\u0006\u0004\b)\u0010*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010,R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010,R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\bB\u0010CR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u0013\u0010%\u001a\u0004\u0018\u00010&¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\bN\u0010O¨\u0006P"}, d2 = {"Lcom/mibot/core/tool/ToolConfig;", "", "visionEnabled", "", Routes.SKILLS, "Lcom/mibot/core/knowledge/GuideCatalog;", "recordFrames", "vision", "Lcom/mibot/core/vision/VisionService;", "inlineScreen", "adaptiveVision", Routes.MEMORY, "Lcom/mibot/core/memory/MemoryStore;", Scopes.PROFILE, "Lcom/mibot/core/memory/ProfileStore;", "utterances", "Lcom/mibot/core/memory/UserUtterances;", "conversationId", "", "imageOps", "Lcom/mibot/core/vision/ImageOps;", "scheduleTrigger", "Lkotlin/Function1;", "Lcom/mibot/core/trigger/TriggerDefinition;", "Lcom/mibot/core/trigger/Scheduled;", "scheduleAdmin", "Lcom/mibot/core/trigger/ScheduleAdmin;", "runSpec", "Lcom/mibot/core/run/RunSpec;", "childHost", "Lcom/mibot/core/child/ChildRunHost;", "userScreens", "Lcom/mibot/core/userscreen/UserScreenSource;", "personalSkills", "Lcom/mibot/core/skills/PersonalSkills;", "selfConfig", "Lcom/mibot/core/settings/SelfConfig;", "runRecords", "Lcom/mibot/core/record/RunRecords;", "webSearch", "Lcom/mibot/core/search/WebSearch;", "<init>", "(ZLcom/mibot/core/knowledge/GuideCatalog;ZLcom/mibot/core/vision/VisionService;ZZLcom/mibot/core/memory/MemoryStore;Lcom/mibot/core/memory/ProfileStore;Lcom/mibot/core/memory/UserUtterances;Ljava/lang/String;Lcom/mibot/core/vision/ImageOps;Lkotlin/jvm/functions/Function1;Lcom/mibot/core/trigger/ScheduleAdmin;Lcom/mibot/core/run/RunSpec;Lcom/mibot/core/child/ChildRunHost;Lcom/mibot/core/userscreen/UserScreenSource;Lcom/mibot/core/skills/PersonalSkills;Lcom/mibot/core/settings/SelfConfig;Lcom/mibot/core/record/RunRecords;Lcom/mibot/core/search/WebSearch;)V", "getVisionEnabled", "()Z", "getSkills", "()Lcom/mibot/core/knowledge/GuideCatalog;", "getRecordFrames", "getVision", "()Lcom/mibot/core/vision/VisionService;", "getInlineScreen", "getAdaptiveVision", "getMemory", "()Lcom/mibot/core/memory/MemoryStore;", "getProfile", "()Lcom/mibot/core/memory/ProfileStore;", "getUtterances", "()Lcom/mibot/core/memory/UserUtterances;", "getConversationId", "()Ljava/lang/String;", "getImageOps", "()Lcom/mibot/core/vision/ImageOps;", "getScheduleTrigger", "()Lkotlin/jvm/functions/Function1;", "getScheduleAdmin", "()Lcom/mibot/core/trigger/ScheduleAdmin;", "getRunSpec", "()Lcom/mibot/core/run/RunSpec;", "getChildHost", "()Lcom/mibot/core/child/ChildRunHost;", "getUserScreens", "()Lcom/mibot/core/userscreen/UserScreenSource;", "getPersonalSkills", "()Lcom/mibot/core/skills/PersonalSkills;", "getSelfConfig", "()Lcom/mibot/core/settings/SelfConfig;", "getRunRecords", "()Lcom/mibot/core/record/RunRecords;", "getWebSearch", "()Lcom/mibot/core/search/WebSearch;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ToolConfig {
    private final boolean adaptiveVision;
    private final ChildRunHost childHost;
    private final String conversationId;
    private final ImageOps imageOps;
    private final boolean inlineScreen;
    private final MemoryStore memory;
    private final PersonalSkills personalSkills;
    private final ProfileStore profile;
    private final boolean recordFrames;
    private final RunRecords runRecords;
    private final RunSpec runSpec;
    private final ScheduleAdmin scheduleAdmin;
    private final Function1<TriggerDefinition, Scheduled> scheduleTrigger;
    private final SelfConfig selfConfig;
    private final GuideCatalog skills;
    private final UserScreenSource userScreens;
    private final UserUtterances utterances;
    private final VisionService vision;
    private final boolean visionEnabled;
    private final WebSearch webSearch;

    /* JADX WARN: Multi-variable type inference failed */
    public ToolConfig(boolean visionEnabled, GuideCatalog skills, boolean recordFrames, VisionService vision, boolean inlineScreen, boolean adaptiveVision, MemoryStore memory, ProfileStore profile, UserUtterances utterances, String conversationId, ImageOps imageOps, Function1<? super TriggerDefinition, Scheduled> function1, ScheduleAdmin scheduleAdmin, RunSpec runSpec, ChildRunHost childHost, UserScreenSource userScreens, PersonalSkills personalSkills, SelfConfig selfConfig, RunRecords runRecords, WebSearch webSearch) {
        this.visionEnabled = visionEnabled;
        this.skills = skills;
        this.recordFrames = recordFrames;
        this.vision = vision;
        this.inlineScreen = inlineScreen;
        this.adaptiveVision = adaptiveVision;
        this.memory = memory;
        this.profile = profile;
        this.utterances = utterances;
        this.conversationId = conversationId;
        this.imageOps = imageOps;
        this.scheduleTrigger = function1;
        this.scheduleAdmin = scheduleAdmin;
        this.runSpec = runSpec;
        this.childHost = childHost;
        this.userScreens = userScreens;
        this.personalSkills = personalSkills;
        this.selfConfig = selfConfig;
        this.runRecords = runRecords;
        this.webSearch = webSearch;
    }

    public /* synthetic */ ToolConfig(boolean z, GuideCatalog guideCatalog, boolean z2, VisionService visionService, boolean z3, boolean z4, MemoryStore memoryStore, ProfileStore profileStore, UserUtterances userUtterances, String str, ImageOps imageOps, Function1 function1, ScheduleAdmin scheduleAdmin, RunSpec runSpec, ChildRunHost childRunHost, UserScreenSource userScreenSource, PersonalSkills personalSkills, SelfConfig selfConfig, RunRecords runRecords, WebSearch webSearch, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, guideCatalog, z2, visionService, z3, z4, memoryStore, profileStore, userUtterances, str, imageOps, (i & 2048) != 0 ? null : function1, (i & 4096) != 0 ? null : scheduleAdmin, (i & 8192) != 0 ? null : runSpec, (i & 16384) != 0 ? null : childRunHost, (32768 & i) != 0 ? null : userScreenSource, (65536 & i) != 0 ? null : personalSkills, (131072 & i) != 0 ? null : selfConfig, (262144 & i) != 0 ? null : runRecords, (i & 524288) != 0 ? null : webSearch);
    }

    public final boolean getVisionEnabled() {
        return this.visionEnabled;
    }

    public final GuideCatalog getSkills() {
        return this.skills;
    }

    public final boolean getRecordFrames() {
        return this.recordFrames;
    }

    public final VisionService getVision() {
        return this.vision;
    }

    public final boolean getInlineScreen() {
        return this.inlineScreen;
    }

    public final boolean getAdaptiveVision() {
        return this.adaptiveVision;
    }

    public final MemoryStore getMemory() {
        return this.memory;
    }

    public final ProfileStore getProfile() {
        return this.profile;
    }

    public final UserUtterances getUtterances() {
        return this.utterances;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final ImageOps getImageOps() {
        return this.imageOps;
    }

    public final Function1<TriggerDefinition, Scheduled> getScheduleTrigger() {
        return this.scheduleTrigger;
    }

    public final ScheduleAdmin getScheduleAdmin() {
        return this.scheduleAdmin;
    }

    public final RunSpec getRunSpec() {
        return this.runSpec;
    }

    public final ChildRunHost getChildHost() {
        return this.childHost;
    }

    public final UserScreenSource getUserScreens() {
        return this.userScreens;
    }

    public final PersonalSkills getPersonalSkills() {
        return this.personalSkills;
    }

    public final SelfConfig getSelfConfig() {
        return this.selfConfig;
    }

    public final RunRecords getRunRecords() {
        return this.runRecords;
    }

    public final WebSearch getWebSearch() {
        return this.webSearch;
    }
}
