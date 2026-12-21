package com.mibot.core.cap.phone;

import com.mibot.core.remote.RunRecordExport;
import com.mibot.core.tool.AgentTool;
import com.mibot.core.uistate.tools.ScreenTool;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: PhoneGroup.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes15.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/core/cap/phone/PhoneGroup;", "", "<init>", "()V", "tools", "", "Lcom/mibot/core/tool/AgentTool;", "getTools", "()Ljava/util/List;", "core"}, k = RunRecordExport.FORMAT, mv = {2, RunRecordExport.FORMAT, 0}, xi = 48)
public final class PhoneGroup {
    public static final PhoneGroup INSTANCE = new PhoneGroup();
    private static final List<AgentTool> tools = CollectionsKt.plus(ScreenTool.Companion.of(PhoneGroupKt.getPHONE_FAMILY()), CollectionsKt.listOf(new PhoneTool[]{PhoneQuery.INSTANCE, PhoneFind.INSTANCE, PhoneExtract.INSTANCE, PhoneCollect.INSTANCE, PhoneWait.INSTANCE, PhoneEventTool.INSTANCE, PhoneDialog.INSTANCE, PhoneGesture.INSTANCE, SetWheel.INSTANCE, PhoneRun.INSTANCE, PhoneCommand.INSTANCE, ListApps.INSTANCE, LaunchApp.INSTANCE, AppAfterTask.INSTANCE, ShareText.INSTANCE, OpenLink.INSTANCE, SetAlarm.INSTANCE, SetTimer.INSTANCE, ShowAlarms.INSTANCE, AddCalendarEvent.INSTANCE, BulkAddCalendarEvents.INSTANCE}));

    private PhoneGroup() {
    }

    public final List<AgentTool> getTools() {
        return tools;
    }
}
