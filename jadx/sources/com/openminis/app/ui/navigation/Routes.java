package com.openminis.app.ui.navigation;

import android.net.Uri;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b`\n\u0002\u0010\u000b\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005J\u000e\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005J\u0018\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u00020\u0005J\u001e\u00101\u001a\u00020\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0005J\u001a\u00105\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u00052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0005J\u000e\u00108\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005J\u000e\u0010N\u001a\u00020\u00052\u0006\u0010O\u001a\u00020\u0005J\u000e\u0010R\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u0005J\u0012\u0010V\u001a\u00020\u00052\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u0005J\u000e\u0010^\u001a\u00020\u00052\u0006\u0010W\u001a\u00020\u0005J\u000e\u0010_\u001a\u00020\u00052\u0006\u0010`\u001a\u00020\u0005J\u000e\u0010a\u001a\u00020\u00052\u0006\u0010b\u001a\u00020\u0005J\u000e\u0010c\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005J\u0016\u0010d\u001a\u00020\u00052\u0006\u0010`\u001a\u00020\u00052\u0006\u0010e\u001a\u00020fJ\u000e\u0010g\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005J\u000e\u0010h\u001a\u00020\u00052\u0006\u0010i\u001a\u00020\u0005J\u000e\u0010j\u001a\u00020\u00052\u0006\u0010i\u001a\u00020\u0005J\u000e\u0010k\u001a\u00020\u00052\u0006\u0010l\u001a\u00020\u0005J\u000e\u0010m\u001a\u00020\u00052\u0006\u0010l\u001a\u00020\u0005J\u0016\u0010n\u001a\u00020\u00052\u0006\u0010i\u001a\u00020\u00052\u0006\u0010o\u001a\u00020\u0005J\u000e\u0010p\u001a\u00020\u00052\u0006\u0010i\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006q"}, d2 = {"Lcom/openminis/app/ui/navigation/Routes;", "", "<init>", "()V", "SESSION_LIST", "", "CHAT", "SETTINGS", "PROVIDER_LIST", "ADD_PROVIDER", "PROVIDER_DETAIL", "SHADOW_VOICE_DETAIL", "MODEL_GROUPS", "MODEL_GROUP_DETAIL", "ADD_MODELS_TO_GROUP", "ADD_MODELS_TO_AGENT_LOOP", "ADD_GROUPS_TO_AGENT_LOOP", "AGENT_LOOP_MODELS", "MODEL_ENTRY_DETAIL", "ADD_CUSTOM_MODEL", "STORAGE", "BACKUP", "BACKUP_INITIAL_TAB_KEY", "BACKUP_DESTINATIONS", "BACKUP_HISTORY_DETAIL", "BACKUP_DESTINATION_BROWSE", "RESTORE_BROWSE", "RESTORE_SERVERS", "SESSION_STORAGE_DETAIL", "ROOTFS_MANAGEMENT", "MIRROR_CATEGORY_DETAIL", "mirrorCategoryDetail", "categoryKey", "FILE_BROWSER", "FILE_PREVIEW", "ENV_VARS", "NETWORK", "NETWORK_TAILSCALE", "NETWORK_PROXIES", "CONTAINER_DNS", "SKILLS", "SKILL_DETAIL", "SKILL_FILE", "MINIS_SKILLS_BROWSER", "skillDetail", "skillId", "skillFile", "relativePath", "TERMINAL", "terminal", "initCommand", "sessionId", "CHAT_FILES", "chatFiles", "path", "AGENT_TRANSCRIPT", "agentTranscript", "MEMORY", "AGENTS", "SUB_AGENTS", "SUB_AGENT_DETAIL", "AGENT_TOOLS", "MCP", "SOUL", "MEMORY_FILE_EDIT", "PERMISSIONS", "SHIZUKU", "SYSTEM_PERMISSIONS", "USAGE_STATS", "LOGS", "LOG_DETAIL", "CONFIG_AUDIT_DETAIL", "APPEARANCE", "BACKGROUND", "ABOUT", "ONBOARDING_MODELS", "MOUNTED_FOLDERS", "MOUNTED_FOLDERS_DETAIL", "mountedFoldersDetail", "mountId", "SHARED_FOLDERS", "SHARED_FOLDERS_DETAIL", "sharedFoldersDetail", "folderId", "SCHEDULED_TASKS", "SCHEDULED_TASK_EDIT", "scheduledTaskEdit", "taskId", "SCHEDULED_TASK_RUNS", "MIBOT_WECHAT", "MIBOT_APP_ACCESS", "MIBOT_WALLET", "MIBOT_VOICE", "MIBOT_TASK_QUEUE", "scheduledTaskRuns", "logDetail", "fileName", "configAuditDetail", "auditId", "sessionStorageDetail", "memoryFileEdit", "isGlobal", "", "chat", "providerDetail", "instanceId", "shadowVoiceDetail", "modelGroupDetail", "groupId", "addModelsToGroup", "modelEntryDetail", "entryId", "addCustomModel", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Routes {
    public static final int $stable = 0;
    public static final String ABOUT = "about";
    public static final String ADD_CUSTOM_MODEL = "add_custom_model/{instanceId}";
    public static final String ADD_GROUPS_TO_AGENT_LOOP = "add_groups_to_agent_loop";
    public static final String ADD_MODELS_TO_AGENT_LOOP = "add_models_to_agent_loop";
    public static final String ADD_MODELS_TO_GROUP = "add_models_to_group/{groupId}";
    public static final String ADD_PROVIDER = "add_provider";
    public static final String AGENTS = "agents";
    public static final String AGENT_LOOP_MODELS = "agent_loop_models";
    public static final String AGENT_TOOLS = "agent_tools";
    public static final String AGENT_TRANSCRIPT = "agent_transcript/{sessionId}";
    public static final String APPEARANCE = "appearance";
    public static final String BACKGROUND = "background";
    public static final String BACKUP = "backup";
    public static final String BACKUP_DESTINATIONS = "backup_destinations";
    public static final String BACKUP_DESTINATION_BROWSE = "backup_destination_browse";
    public static final String BACKUP_HISTORY_DETAIL = "backup_history_detail";
    public static final String BACKUP_INITIAL_TAB_KEY = "backup_initial_tab";
    public static final String CHAT = "chat/{sessionId}";
    public static final String CHAT_FILES = "chat_files/{sessionId}?path={path}";
    public static final String CONFIG_AUDIT_DETAIL = "config_audit_detail/{auditId}";
    public static final String CONTAINER_DNS = "container_dns";
    public static final String ENV_VARS = "env_vars";
    public static final String FILE_BROWSER = "file_browser";
    public static final String FILE_PREVIEW = "file_preview";
    public static final Routes INSTANCE = new Routes();
    public static final String LOGS = "logs";
    public static final String LOG_DETAIL = "log_detail/{fileName}";
    public static final String MCP = "mcp";
    public static final String MEMORY = "memory";
    public static final String MEMORY_FILE_EDIT = "memory_file/{fileName}/{isGlobal}";
    public static final String MIBOT_APP_ACCESS = "mibot_app_access";
    public static final String MIBOT_TASK_QUEUE = "mibot_task_queue";
    public static final String MIBOT_VOICE = "mibot_voice";
    public static final String MIBOT_WALLET = "mibot_wallet";
    public static final String MIBOT_WECHAT = "mibot_wechat";
    public static final String MINIS_SKILLS_BROWSER = "minis_skills_browser";
    public static final String MIRROR_CATEGORY_DETAIL = "mirror_category/{categoryKey}";
    public static final String MODEL_ENTRY_DETAIL = "model_entry/{instanceId}/{entryId}";
    public static final String MODEL_GROUPS = "model_groups";
    public static final String MODEL_GROUP_DETAIL = "model_group/{groupId}";
    public static final String MOUNTED_FOLDERS = "mounted_folders";
    public static final String MOUNTED_FOLDERS_DETAIL = "mounted_folders_detail/{mountId}";
    public static final String NETWORK = "network";
    public static final String NETWORK_PROXIES = "network_proxies";
    public static final String NETWORK_TAILSCALE = "network_tailscale";
    public static final String ONBOARDING_MODELS = "onboarding_models";
    public static final String PERMISSIONS = "permissions";
    public static final String PROVIDER_DETAIL = "provider/{instanceId}";
    public static final String PROVIDER_LIST = "providers";
    public static final String RESTORE_BROWSE = "restore_browse";
    public static final String RESTORE_SERVERS = "restore_servers";
    public static final String ROOTFS_MANAGEMENT = "rootfs_management";
    public static final String SCHEDULED_TASKS = "scheduled_tasks";
    public static final String SCHEDULED_TASK_EDIT = "scheduled_tasks/edit?taskId={taskId}";
    public static final String SCHEDULED_TASK_RUNS = "scheduled_tasks/runs/{taskId}";
    public static final String SESSION_LIST = "sessions";
    public static final String SESSION_STORAGE_DETAIL = "session_storage/{sessionId}";
    public static final String SETTINGS = "settings";
    public static final String SHADOW_VOICE_DETAIL = "voice_service/{instanceId}";
    public static final String SHARED_FOLDERS = "shared_folders";
    public static final String SHARED_FOLDERS_DETAIL = "shared_folders_detail/{folderId}";
    public static final String SHIZUKU = "shizuku";
    public static final String SKILLS = "skills";
    public static final String SKILL_DETAIL = "skill/{skillId}";
    public static final String SKILL_FILE = "skill_file/{skillId}/{relativePath}";
    public static final String SOUL = "soul";
    public static final String STORAGE = "storage";
    public static final String SUB_AGENTS = "sub_agents";
    public static final String SUB_AGENT_DETAIL = "sub_agent/{agentId}";
    public static final String SYSTEM_PERMISSIONS = "system_permissions";
    public static final String TERMINAL = "terminal?initCommand={initCommand}&sessionId={sessionId}";
    public static final String USAGE_STATS = "usage_stats";

    private Routes() {
    }

    public final String mirrorCategoryDetail(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        return "mirror_category/" + categoryKey;
    }

    public final String skillDetail(String skillId) {
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        return "skill/" + skillId;
    }

    public static /* synthetic */ String skillFile$default(Routes routes, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "SKILL.md";
        }
        return routes.skillFile(str, str2);
    }

    public final String skillFile(String skillId, String relativePath) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        String strEncode = URLEncoder.encode(relativePath, ACRAConstants.UTF8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        String encoded = StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
        return "skill_file/" + skillId + "/" + encoded;
    }

    public static /* synthetic */ String terminal$default(Routes routes, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return routes.terminal(str, str2);
    }

    private static final String terminal$enc(String v) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(v, ACRAConstants.UTF8);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
    }

    public final String terminal(String initCommand, String sessionId) throws UnsupportedEncodingException {
        List $this$terminal_u24lambda_u240 = CollectionsKt.createListBuilder();
        if (initCommand != null) {
            $this$terminal_u24lambda_u240.add("initCommand=" + terminal$enc(initCommand));
        }
        if (sessionId != null) {
            $this$terminal_u24lambda_u240.add("sessionId=" + terminal$enc(sessionId));
        }
        List params = CollectionsKt.build($this$terminal_u24lambda_u240);
        if (params.isEmpty()) {
            return "terminal";
        }
        return "terminal?" + CollectionsKt.joinToString$default(params, "&", null, null, 0, null, null, 62, null);
    }

    public static /* synthetic */ String chatFiles$default(Routes routes, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return routes.chatFiles(str, str2);
    }

    public final String chatFiles(String sessionId, String path) {
        StringBuilder sbAppend;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (path == null) {
            sbAppend = new StringBuilder().append("chat_files/").append(sessionId);
        } else {
            sbAppend = new StringBuilder().append("chat_files/").append(sessionId).append("?path=").append(Uri.encode(path));
        }
        return sbAppend.toString();
    }

    public final String agentTranscript(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return "agent_transcript/" + sessionId;
    }

    public final String mountedFoldersDetail(String mountId) {
        Intrinsics.checkNotNullParameter(mountId, "mountId");
        return "mounted_folders_detail/" + mountId;
    }

    public final String sharedFoldersDetail(String folderId) {
        Intrinsics.checkNotNullParameter(folderId, "folderId");
        return "shared_folders_detail/" + folderId;
    }

    public static /* synthetic */ String scheduledTaskEdit$default(Routes routes, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return routes.scheduledTaskEdit(str);
    }

    public final String scheduledTaskEdit(String taskId) {
        return taskId == null ? "scheduled_tasks/edit" : "scheduled_tasks/edit?taskId=" + taskId;
    }

    public final String scheduledTaskRuns(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        return "scheduled_tasks/runs/" + taskId;
    }

    public final String logDetail(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return "log_detail/" + fileName;
    }

    public final String configAuditDetail(String auditId) {
        Intrinsics.checkNotNullParameter(auditId, "auditId");
        return "config_audit_detail/" + auditId;
    }

    public final String sessionStorageDetail(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return "session_storage/" + sessionId;
    }

    public final String memoryFileEdit(String fileName, boolean isGlobal) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return "memory_file/" + fileName + "/" + isGlobal;
    }

    public final String chat(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        return "chat/" + sessionId;
    }

    public final String providerDetail(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return "provider/" + instanceId;
    }

    public final String shadowVoiceDetail(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return "voice_service/" + instanceId;
    }

    public final String modelGroupDetail(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        return "model_group/" + groupId;
    }

    public final String addModelsToGroup(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        return "add_models_to_group/" + groupId;
    }

    public final String modelEntryDetail(String instanceId, String entryId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        return "model_entry/" + Uri.encode(instanceId) + "/" + Uri.encode(entryId);
    }

    public final String addCustomModel(String instanceId) {
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        return "add_custom_model/" + instanceId;
    }
}
