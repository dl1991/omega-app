package com.mibot.core.general;

import com.mibot.core.settings.SettingsList;
import com.mibot.core.settings.SettingsSet;
import com.mibot.core.tool.AgentTool;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: GeneralGroup.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/general/GeneralGroup;", "", "<init>", "()V", "tools", "", "Lcom/mibot/core/tool/AgentTool;", "getTools", "()Ljava/util/List;", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GeneralGroup {
    public static final GeneralGroup INSTANCE = new GeneralGroup();
    private static final List<AgentTool> tools = CollectionsKt.listOf(new AgentTool[]{Wait.INSTANCE, ViewPastScreens.INSTANCE, ViewUserScreen.INSTANCE, AskUser.INSTANCE, RequestConfirmation.INSTANCE, HandToUser.INSTANCE, HandleObstacle.INSTANCE, EndNotDone.INSTANCE, KnowledgeSearch.INSTANCE, KnowledgeRead.INSTANCE, SkillSearch.INSTANCE, SkillRead.INSTANCE, SkillSave.INSTANCE, MemorySearch.INSTANCE, MemorySave.INSTANCE, MemoryEdit.INSTANCE, ProfileEdit.INSTANCE, HistoryRead.INSTANCE, WebSearchTool.INSTANCE, ScheduleTask.INSTANCE, SpawnAgent.INSTANCE, SettingsList.INSTANCE, SettingsSet.INSTANCE});

    private GeneralGroup() {
    }

    public final List<AgentTool> getTools() {
        return tools;
    }
}
