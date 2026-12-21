package com.mibot.core.tool;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: AgentTool.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\bO\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bO¨\u0006P"}, d2 = {"Lcom/mibot/core/tool/Verb;", "", "<init>", "(Ljava/lang/String;I)V", "Observe", "ListElements", "Query", "Collect", "PhoneRun", "PhoneFind", "PhoneExtract", "PhoneDialog", "PhoneEvent", "PhoneGesture", "PhoneCommand", "Screenshot", "ViewPastScreens", "ViewUserScreen", "Describe", "FindVisually", "Diagnose", "Tap", "TypeText", "ClearText", "Scroll", "Swipe", "Back", "PressKey", "ListApps", "LaunchApp", "OpenLink", "ShareText", "AppAfterTask", "SetAlarm", "SetTimer", "ShowAlarms", "AddCalendarEvent", "BulkAddCalendarEvents", "SetWheel", "Navigate", "ReadPage", "EvaluateJs", "SiteCommand", "Tabs", "Downloads", "Upload", "SiteMode", "Script", "Interact", "Capture", "WaitFor", "KeepOpen", "RunCommand", "RunBundledScript", "ReadFile", "WriteFile", "SearchFiles", "ShareFile", "RootCommand", "Wait", "AskUser", "RequestConfirmation", "HandToUser", "HandleObstacle", "EndNotDone", "KnowledgeSearch", "KnowledgeRead", "SkillSearch", "SkillRead", "SkillSave", "MemorySearch", "MemorySave", "MemoryEdit", "ProfileEdit", "HistoryRead", "WebSearch", "ScheduleTask", "SpawnAgent", "SettingsList", "SettingsSet", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum Verb {
    Observe,
    ListElements,
    Query,
    Collect,
    PhoneRun,
    PhoneFind,
    PhoneExtract,
    PhoneDialog,
    PhoneEvent,
    PhoneGesture,
    PhoneCommand,
    Screenshot,
    ViewPastScreens,
    ViewUserScreen,
    Describe,
    FindVisually,
    Diagnose,
    Tap,
    TypeText,
    ClearText,
    Scroll,
    Swipe,
    Back,
    PressKey,
    ListApps,
    LaunchApp,
    OpenLink,
    ShareText,
    AppAfterTask,
    SetAlarm,
    SetTimer,
    ShowAlarms,
    AddCalendarEvent,
    BulkAddCalendarEvents,
    SetWheel,
    Navigate,
    ReadPage,
    EvaluateJs,
    SiteCommand,
    Tabs,
    Downloads,
    Upload,
    SiteMode,
    Script,
    Interact,
    Capture,
    WaitFor,
    KeepOpen,
    RunCommand,
    RunBundledScript,
    ReadFile,
    WriteFile,
    SearchFiles,
    ShareFile,
    RootCommand,
    Wait,
    AskUser,
    RequestConfirmation,
    HandToUser,
    HandleObstacle,
    EndNotDone,
    KnowledgeSearch,
    KnowledgeRead,
    SkillSearch,
    SkillRead,
    SkillSave,
    MemorySearch,
    MemorySave,
    MemoryEdit,
    ProfileEdit,
    HistoryRead,
    WebSearch,
    ScheduleTask,
    SpawnAgent,
    SettingsList,
    SettingsSet;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<Verb> getEntries() {
        return $ENTRIES;
    }
}
