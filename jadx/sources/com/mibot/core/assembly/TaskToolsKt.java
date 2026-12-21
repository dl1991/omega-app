package com.mibot.core.assembly;

import com.mibot.core.cap.mcp.McpConnection;
import com.mibot.core.cap.phone.AppPacing;
import com.mibot.core.cap.phone.PhoneCapability;
import com.mibot.core.cap.root.RootCapability;
import com.mibot.core.cap.root.RootGroup;
import com.mibot.core.cap.root.RootPort;
import com.mibot.core.cap.sandbox.SandboxCapability;
import com.mibot.core.cap.sandbox.SandboxGroup;
import com.mibot.core.cap.sandbox.SandboxPort;
import com.mibot.core.cap.web.PagePacing;
import com.mibot.core.cap.web.WebCapability;
import com.mibot.core.cap.web.WebGroup;
import com.mibot.core.cap.web.WebPort;
import com.mibot.core.child.ChildRunHost;
import com.mibot.core.general.GeneralGroup;
import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.memory.MemoryStore;
import com.mibot.core.memory.ProfileStore;
import com.mibot.core.memory.UserUtterances;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.record.RunRecords;
import com.mibot.core.run.RunId;
import com.mibot.core.run.RunProvenance;
import com.mibot.core.run.RunSpec;
import com.mibot.core.search.WebSearch;
import com.mibot.core.settings.SelfConfig;
import com.mibot.core.shell.RestoreWish;
import com.mibot.core.skills.PersonalSkills;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.tool.LegacyNames;
import com.mibot.core.tool.ToolConfig;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.trigger.ScheduleAdmin;
import com.mibot.core.trigger.Scheduled;
import com.mibot.core.trigger.TriggerDefinition;
import com.mibot.core.uistate.IdleScroll;
import com.mibot.core.uistate.PlacePace;
import com.mibot.core.uistate.ScreenPort;
import com.mibot.core.userscreen.UserScreenSource;
import com.mibot.core.vision.ImageOps;
import com.mibot.core.vision.VisionService;
import com.mibot.core.workspace.WorkspacePathCheck;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TaskTools.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes2.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\u001a´\u0004\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u000e2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00122\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00122\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u000e2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00122\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010(2\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0014\b\u0002\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020+0\u000e2\u0014\b\u0002\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020+0\u000e2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020+0\u00122\u0016\b\u0002\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020+\u0018\u00010\u000e2\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\b\b\u0002\u00101\u001a\u0002022\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u000205042\u0016\b\u0002\u00106\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000208\u0018\u00010\u000e2\n\b\u0002\u00109\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010<2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010@2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010B2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010H\u001a\u0006\u0010O\u001a\u00020P\u001a\u0006\u0010Q\u001a\u00020R\u001a\u000e\u0010S\u001a\b\u0012\u0004\u0012\u00020T04H\u0000\u001a\u0006\u0010U\u001a\u00020R\u001a\f\u0010V\u001a\b\u0012\u0004\u0012\u00020\u000f0W\"\u001a\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0JX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0JX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0JX\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010M\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f040JX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0JX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"toolDispatcher", "Lcom/mibot/core/tool/ToolDispatcher;", "screen", "Lcom/mibot/core/uistate/ScreenPort;", "visionEnabled", "", "skills", "Lcom/mibot/core/knowledge/GuideCatalog;", "recordFrames", "vision", "Lcom/mibot/core/vision/VisionService;", "web", "Lcom/mibot/core/cap/web/WebPort;", "workspacePath", "Lkotlin/Function1;", "", "Lcom/mibot/core/workspace/WorkspacePathCheck;", "webPacing", "Lkotlin/Function0;", "Lcom/mibot/core/cap/web/PagePacing;", "webPlacePace", "Lcom/mibot/core/uistate/PlacePace;", "webIdleScroll", "Lcom/mibot/core/uistate/IdleScroll;", "appPacing", "Lcom/mibot/core/cap/phone/AppPacing;", "appPace", "appIdleScroll", "stableRefs", "inlineScreen", "adaptiveVision", "deepLinks", "memory", "Lcom/mibot/core/memory/MemoryStore;", "profile", "Lcom/mibot/core/memory/ProfileStore;", "utterances", "Lcom/mibot/core/memory/UserUtterances;", "conversationId", "sandbox", "Lcom/mibot/core/cap/sandbox/SandboxPort;", "workspace", "onSandboxCommand", "", "onSandboxProgress", "onSandboxPreparing", "onSandboxScript", "imageOps", "Lcom/mibot/core/vision/ImageOps;", "runSpec", "Lcom/mibot/core/run/RunSpec;", "mcpServers", "", "Lcom/mibot/core/cap/mcp/McpConnection;", "scheduleTrigger", "Lcom/mibot/core/trigger/TriggerDefinition;", "Lcom/mibot/core/trigger/Scheduled;", "scheduleAdmin", "Lcom/mibot/core/trigger/ScheduleAdmin;", "childHost", "Lcom/mibot/core/child/ChildRunHost;", "userScreens", "Lcom/mibot/core/userscreen/UserScreenSource;", "personalSkills", "Lcom/mibot/core/skills/PersonalSkills;", "selfConfig", "Lcom/mibot/core/settings/SelfConfig;", "runRecords", "Lcom/mibot/core/record/RunRecords;", "root", "Lcom/mibot/core/cap/root/RootPort;", "webSearch", "Lcom/mibot/core/search/WebSearch;", "FORMER_PREFIX", "", "SCREEN_VERBS_MOVED", "RENAMED", "MOVED", "RETIRED", "legacyNames", "Lcom/mibot/core/tool/LegacyNames;", "recordedTools", "Lcom/mibot/core/tool/ToolIndex;", "allTools", "Lcom/mibot/core/tool/AgentTool;", "knownTools", "knownToolNames", "", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, RestoreWish.REVIVE, 0}, xi = 48)
public final class TaskToolsKt {
    private static final Map<String, List<String>> MOVED;
    private static final Map<String, String> RENAMED;
    private static final Map<String, String> RETIRED;
    private static final Map<String, String> FORMER_PREFIX = MapsKt.mapOf(new Pair[]{TuplesKt.to("phone", ""), TuplesKt.to("web", "browser_")});
    private static final Map<String, String> SCREEN_VERBS_MOVED = MapsKt.mapOf(new Pair[]{TuplesKt.to("dump_elements", "list_elements"), TuplesKt.to("locate_on_screen", "find_visually"), TuplesKt.to("screen_description", "describe"), TuplesKt.to("check_screen", "diagnose")});

    public static /* synthetic */ ToolDispatcher toolDispatcher$default(ScreenPort screenPort, boolean z, GuideCatalog guideCatalog, boolean z2, VisionService visionService, WebPort webPort, Function1 function1, Function0 function0, Function1 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, boolean z3, boolean z4, boolean z5, boolean z6, MemoryStore memoryStore, ProfileStore profileStore, UserUtterances userUtterances, String str, SandboxPort sandboxPort, Function0 function7, Function1 function8, Function1 function9, Function0 function10, Function1 function11, ImageOps imageOps, RunSpec runSpec, List list, Function1 function12, ScheduleAdmin scheduleAdmin, ChildRunHost childRunHost, UserScreenSource userScreenSource, PersonalSkills personalSkills, SelfConfig selfConfig, RunRecords runRecords, RootPort rootPort, WebSearch webSearch, int i, int i2, Object obj) {
        ImageOps ops;
        boolean z7 = (i & 2) != 0 ? false : z;
        final GuideCatalog guideCatalog2 = (i & 4) != 0 ? null : guideCatalog;
        boolean z8 = (i & 8) != 0 ? false : z2;
        VisionService visionService2 = (i & 16) != 0 ? null : visionService;
        WebPort webPort2 = (i & 32) != 0 ? null : webPort;
        Function1 function13 = (i & 64) != 0 ? null : function1;
        Function0 function14 = (i & 128) != 0 ? new Function0() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda1
            public final Object invoke() {
                return TaskToolsKt.toolDispatcher$lambda$0();
            }
        } : function0;
        Function1 function15 = (i & 256) != 0 ? new Function1() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda2
            public final Object invoke(Object obj2) {
                return TaskToolsKt.toolDispatcher$lambda$1(guideCatalog2, (String) obj2);
            }
        } : function2;
        AnonymousClass3 anonymousClass3 = (i & 512) != 0 ? new Function0() { // from class: com.mibot.core.assembly.TaskToolsKt.toolDispatcher.3
            public final Void invoke() {
                return null;
            }
        } : function3;
        Function0 function16 = (i & 1024) != 0 ? new Function0() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda3
            public final Object invoke() {
                return TaskToolsKt.toolDispatcher$lambda$2();
            }
        } : function4;
        Function1 function17 = (i & 2048) != 0 ? new Function1() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda4
            public final Object invoke(Object obj2) {
                return TaskToolsKt.toolDispatcher$lambda$3(guideCatalog2, (String) obj2);
            }
        } : function5;
        AnonymousClass6 anonymousClass6 = (i & 4096) != 0 ? new Function0() { // from class: com.mibot.core.assembly.TaskToolsKt.toolDispatcher.6
            public final Void invoke() {
                return null;
            }
        } : function6;
        boolean z9 = (i & 8192) != 0 ? false : z3;
        boolean z10 = (i & 16384) != 0 ? false : z4;
        boolean z11 = (i & 32768) != 0 ? false : z5;
        boolean z12 = (i & 65536) != 0 ? false : z6;
        MemoryStore memoryStore2 = (i & 131072) != 0 ? null : memoryStore;
        ProfileStore profileStore2 = (i & 262144) != 0 ? null : profileStore;
        UserUtterances userUtterances2 = (i & 524288) != 0 ? null : userUtterances;
        String str2 = (i & 1048576) != 0 ? null : str;
        SandboxPort sandboxPort2 = (i & 2097152) != 0 ? null : sandboxPort;
        Function0 function18 = (i & 4194304) != 0 ? new Function0() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda5
            public final Object invoke() {
                return TaskToolsKt.toolDispatcher$lambda$4();
            }
        } : function7;
        Function1 function19 = (i & 8388608) != 0 ? new Function1() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda6
            public final Object invoke(Object obj2) {
                return TaskToolsKt.toolDispatcher$lambda$5((String) obj2);
            }
        } : function8;
        Function1 function20 = (i & 16777216) != 0 ? new Function1() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda7
            public final Object invoke(Object obj2) {
                return TaskToolsKt.toolDispatcher$lambda$6((String) obj2);
            }
        } : function9;
        Function0 function21 = (i & 33554432) != 0 ? new Function0() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda8
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function10;
        Function1 function22 = (i & 67108864) != 0 ? null : function11;
        if ((i & 134217728) != 0) {
            ops = visionService2 != null ? visionService2.getOps() : null;
        } else {
            ops = imageOps;
        }
        return toolDispatcher(screenPort, z7, guideCatalog2, z8, visionService2, webPort2, function13, function14, function15, anonymousClass3, function16, function17, anonymousClass6, z9, z10, z11, z12, memoryStore2, profileStore2, userUtterances2, str2, sandboxPort2, function18, function19, function20, function21, function22, ops, (i & 268435456) != 0 ? new RunSpec(RunId.constructor-impl("legacy"), "legacy", "legacy", (List) null, (RunProvenance) null, (Set) null, false, (String) null, (Integer) null, 504, (DefaultConstructorMarker) null) : runSpec, (i & 536870912) != 0 ? CollectionsKt.emptyList() : list, (i & 1073741824) != 0 ? null : function12, (i & Integer.MIN_VALUE) != 0 ? null : scheduleAdmin, (i2 & 1) != 0 ? null : childRunHost, (i2 & 2) != 0 ? null : userScreenSource, (i2 & 4) != 0 ? null : personalSkills, (i2 & 8) != 0 ? null : selfConfig, (i2 & 16) != 0 ? null : runRecords, (i2 & 32) != 0 ? null : rootPort, (i2 & 64) == 0 ? webSearch : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagePacing toolDispatcher$lambda$0() {
        return PagePacing.Companion.getOff();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace toolDispatcher$lambda$1(GuideCatalog $skills, String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return PlacePace.Companion.of($skills != null ? $skills.sitePace(host) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppPacing toolDispatcher$lambda$2() {
        return AppPacing.Companion.getOff();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlacePace toolDispatcher$lambda$3(GuideCatalog $skills, String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        return PlacePace.Companion.of($skills != null ? $skills.appPace(pkg) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String toolDispatcher$lambda$4() {
        return "default";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolDispatcher$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toolDispatcher$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final ToolDispatcher toolDispatcher(final ScreenPort screen, final boolean visionEnabled, GuideCatalog skills, boolean recordFrames, VisionService vision, final WebPort web, final Function1<? super String, ? extends WorkspacePathCheck> function1, final Function0<PagePacing> function0, final Function1<? super String, ? extends PlacePace> function2, final Function0<IdleScroll> function3, final Function0<AppPacing> function4, final Function1<? super String, ? extends PlacePace> function5, final Function0<IdleScroll> function6, boolean stableRefs, boolean inlineScreen, boolean adaptiveVision, final boolean deepLinks, MemoryStore memory, ProfileStore profile, UserUtterances utterances, String conversationId, final SandboxPort sandbox, final Function0<String> function7, final Function1<? super String, Unit> function8, final Function1<? super String, Unit> function9, final Function0<Unit> function10, final Function1<? super String, Unit> function11, ImageOps imageOps, RunSpec runSpec, List<McpConnection> list, Function1<? super TriggerDefinition, Scheduled> function12, ScheduleAdmin scheduleAdmin, ChildRunHost childHost, UserScreenSource userScreens, PersonalSkills personalSkills, SelfConfig selfConfig, RunRecords runRecords, final RootPort root, WebSearch webSearch) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(function0, "webPacing");
        Intrinsics.checkNotNullParameter(function2, "webPlacePace");
        Intrinsics.checkNotNullParameter(function3, "webIdleScroll");
        Intrinsics.checkNotNullParameter(function4, "appPacing");
        Intrinsics.checkNotNullParameter(function5, "appPace");
        Intrinsics.checkNotNullParameter(function6, "appIdleScroll");
        Intrinsics.checkNotNullParameter(function7, "workspace");
        Intrinsics.checkNotNullParameter(function8, "onSandboxCommand");
        Intrinsics.checkNotNullParameter(function9, "onSandboxProgress");
        Intrinsics.checkNotNullParameter(function10, "onSandboxPreparing");
        Intrinsics.checkNotNullParameter(runSpec, "runSpec");
        Intrinsics.checkNotNullParameter(list, "mcpServers");
        ToolConfig config = new ToolConfig(visionEnabled, skills, recordFrames, vision, inlineScreen, adaptiveVision, memory, profile, utterances, conversationId, imageOps, function12, scheduleAdmin, runSpec, childHost, userScreens, personalSkills, selfConfig, runRecords, webSearch);
        List listPlus = CollectionsKt.plus(CollectionsKt.listOf(new CapabilityProvider[]{new CapabilityProvider() { // from class: com.mibot.core.assembly.TaskToolsKt$toolDispatcher$providers$1
            private final String id = "phone";

            @Override // com.mibot.core.assembly.CapabilityProvider
            public String getId() {
                return this.id;
            }

            @Override // com.mibot.core.assembly.CapabilityProvider
            /* JADX INFO: renamed from: open, reason: merged with bridge method [inline-methods] */
            public PhoneCapability mo7open(RunSpec spec) {
                Intrinsics.checkNotNullParameter(spec, "spec");
                return new PhoneCapability(screen, deepLinks, (AppPacing) function4.invoke(), function5, (IdleScroll) function6.invoke());
            }
        }, new CapabilityProvider() { // from class: com.mibot.core.assembly.TaskToolsKt$toolDispatcher$providers$2
            private final String id = "web";

            @Override // com.mibot.core.assembly.CapabilityProvider
            public String getId() {
                return this.id;
            }

            @Override // com.mibot.core.assembly.CapabilityProvider
            /* JADX INFO: renamed from: open, reason: merged with bridge method [inline-methods] */
            public WebCapability mo7open(RunSpec spec) {
                Intrinsics.checkNotNullParameter(spec, "spec");
                return new WebCapability(web, function1, (PagePacing) function0.invoke(), function2, (IdleScroll) function3.invoke());
            }
        }, new CapabilityProvider() { // from class: com.mibot.core.assembly.TaskToolsKt$toolDispatcher$providers$3
            private final String id = "sandbox";

            @Override // com.mibot.core.assembly.CapabilityProvider
            public String getId() {
                return this.id;
            }

            @Override // com.mibot.core.assembly.CapabilityProvider
            /* JADX INFO: renamed from: open, reason: merged with bridge method [inline-methods] */
            public SandboxCapability mo7open(RunSpec spec) {
                Intrinsics.checkNotNullParameter(spec, "spec");
                return new SandboxCapability(sandbox, function7, visionEnabled, function8, function9, function10, function11);
            }
        }}), CollectionsKt.listOfNotNull(root != null ? new CapabilityProvider() { // from class: com.mibot.core.assembly.TaskToolsKt$toolDispatcher$providers$4$1
            private final String id = RootCapability.Companion.getKEY().getName();

            @Override // com.mibot.core.assembly.CapabilityProvider
            public String getId() {
                return this.id;
            }

            @Override // com.mibot.core.assembly.CapabilityProvider
            /* JADX INFO: renamed from: open, reason: merged with bridge method [inline-methods] */
            public RootCapability mo7open(RunSpec spec) {
                Intrinsics.checkNotNullParameter(spec, "spec");
                return new RootCapability(root);
            }
        } : null));
        List<McpConnection> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            McpConnection p0 = (McpConnection) item$iv$iv;
            destination$iv$iv.add(new McpClientProvider(p0));
        }
        List providers = CollectionsKt.plus(listPlus, (List) destination$iv$iv);
        return new RunAssembler(providers).assemble(runSpec, config, stableRefs, FORMER_PREFIX, RENAMED, RETIRED, MOVED);
    }

    static {
        int i = 2;
        String str = "phone";
        char c = 0;
        String str2 = "web";
        char c2 = 1;
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("web_wait_for", "browser_wait"));
        Map<String, String> map = SCREEN_VERBS_MOVED;
        Collection destination$iv$iv = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String old = entry.getKey();
            String now = entry.getValue();
            Map<String, String> map2 = map;
            String[] strArr = new String[i];
            strArr[c] = "phone";
            strArr[c2] = "web";
            Iterable $this$map$iv = CollectionsKt.listOf(strArr);
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                destination$iv$iv2.add(TuplesKt.to(((String) item$iv$iv) + "_" + now, old));
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            Iterable list$iv$iv = (List) destination$iv$iv2;
            CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
            map = map2;
            i = 2;
            c = 0;
            c2 = 1;
        }
        RENAMED = MapsKt.plus(mapMapOf, (List) destination$iv$iv);
        Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("find_skills", CollectionsKt.listOf(new String[]{"knowledge_search", "skill_search"})), TuplesKt.to("skill_view", CollectionsKt.listOf(new String[]{"knowledge_read", "skill_read"})), TuplesKt.to("run_script", CollectionsKt.listOf("run_bundled_script")), TuplesKt.to("report_barrier", CollectionsKt.listOf("handle_obstacle")), TuplesKt.to("report_failure", CollectionsKt.listOf("end_not_done")), TuplesKt.to("request_input", CollectionsKt.listOf("ask_user")), TuplesKt.to("user_takeover", CollectionsKt.listOf("hand_to_user")), TuplesKt.to("recall_screenshot", CollectionsKt.listOf("view_past_screens"))});
        Map<String, String> map3 = SCREEN_VERBS_MOVED;
        int $i$f$flatMap = 0;
        Collection destination$iv$iv3 = new ArrayList();
        for (Map.Entry<String, String> entry2 : map3.entrySet()) {
            String old2 = entry2.getKey();
            String now2 = entry2.getValue();
            Iterable $this$map$iv2 = CollectionsKt.listOf(new String[]{str, str2});
            Map<String, String> map4 = map3;
            String str3 = str;
            int $i$f$flatMap2 = $i$f$flatMap;
            int $i$f$flatMap3 = CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10);
            Collection destination$iv$iv4 = new ArrayList($i$f$flatMap3);
            Iterable $this$mapTo$iv$iv2 = $this$map$iv2;
            for (Object item$iv$iv2 : $this$mapTo$iv$iv2) {
                String it = (String) item$iv$iv2;
                destination$iv$iv4.add(TuplesKt.to(it + "_" + old2, CollectionsKt.listOf(it + "_" + now2)));
                $this$mapTo$iv$iv2 = $this$mapTo$iv$iv2;
                str2 = str2;
            }
            Iterable list$iv$iv2 = (List) destination$iv$iv4;
            CollectionsKt.addAll(destination$iv$iv3, list$iv$iv2);
            map3 = map4;
            str = str3;
            $i$f$flatMap = $i$f$flatMap2;
        }
        MOVED = MapsKt.plus(mapMapOf2, (List) destination$iv$iv3);
        RETIRED = MapsKt.mapOf(new Pair[]{TuplesKt.to("finish", "reply to the user with your answer as text, without calling any tool"), TuplesKt.to("phone_ask_app_ai", "read the app's own screens yourself (asking an app's built-in AI assistant is no longer available)")});
    }

    public static final LegacyNames legacyNames() {
        return new LegacyNames(knownTools(), FORMER_PREFIX, RENAMED, RETIRED, MOVED);
    }

    public static final ToolIndex recordedTools() {
        final LegacyNames legacy = legacyNames();
        return new ToolIndex(allTools(), new Function1() { // from class: com.mibot.core.assembly.TaskToolsKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return TaskToolsKt.recordedTools$lambda$14$lambda$13(legacy, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String recordedTools$lambda$14$lambda$13(LegacyNames $legacy, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return LegacyNames.resolve$default($legacy, it, null, 2, null);
    }

    public static final List<AgentTool> allTools() {
        return CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(GeneralGroup.INSTANCE.getTools(), PhoneCapability.Companion.tools()), WebGroup.INSTANCE.getTools()), SandboxGroup.INSTANCE.getTools()), RootGroup.INSTANCE.getTools());
    }

    public static final ToolIndex knownTools() {
        return new ToolIndex(allTools(), null, 2, null);
    }

    public static final Set<String> knownToolNames() {
        return SetsKt.plus(knownTools().getNames(), "do_steps");
    }
}
