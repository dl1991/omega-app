package com.openminis.app.deeplink;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: DeepLinkCoordinator.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003()*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eJ\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eJ\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eJ\u001e\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eJ\b\u0010 \u001a\u0004\u0018\u00010\u0019J\u000e\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\"J\b\u0010'\u001a\u0004\u0018\u00010\"R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\nR\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\n¨\u0006+"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkCoordinator;", "", "<init>", "()V", "_pendingEnvVarCreate", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/deeplink/DeepLinkCoordinator$EnvVarCreate;", "pendingEnvVarCreate", "Lkotlinx/coroutines/flow/StateFlow;", "getPendingEnvVarCreate", "()Lkotlinx/coroutines/flow/StateFlow;", "setPendingEnvVarCreate", "", "key", "", "value", AppsAfterTask.KEY_NOTE, "consumePendingEnvVarCreate", "_pendingLogsTab", "pendingLogsTab", "getPendingLogsTab", "setPendingLogsTab", "tab", "consumePendingLogsTab", "_pendingHtmlPreview", "Lcom/openminis/app/deeplink/DeepLinkCoordinator$HtmlPreview;", "pendingHtmlPreview", "getPendingHtmlPreview", "setPendingHtmlPreview", "sessionId", "resourcePath", ChatSearchUnits.TITLE, "consumePendingHtmlPreview", "_pendingChatAction", "Lcom/openminis/app/deeplink/DeepLinkCoordinator$ChatAction;", "pendingChatAction", "getPendingChatAction", "setPendingChatAction", "action", "consumePendingChatAction", "EnvVarCreate", "HtmlPreview", "ChatAction", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeepLinkCoordinator {
    public static final DeepLinkCoordinator INSTANCE = new DeepLinkCoordinator();
    private static final MutableStateFlow<EnvVarCreate> _pendingEnvVarCreate = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<EnvVarCreate> pendingEnvVarCreate = FlowKt.asStateFlow(_pendingEnvVarCreate);
    private static final MutableStateFlow<String> _pendingLogsTab = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<String> pendingLogsTab = FlowKt.asStateFlow(_pendingLogsTab);
    private static final MutableStateFlow<HtmlPreview> _pendingHtmlPreview = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<HtmlPreview> pendingHtmlPreview = FlowKt.asStateFlow(_pendingHtmlPreview);
    private static final MutableStateFlow<ChatAction> _pendingChatAction = StateFlowKt.MutableStateFlow(null);
    private static final StateFlow<ChatAction> pendingChatAction = FlowKt.asStateFlow(_pendingChatAction);
    public static final int $stable = 8;

    private DeepLinkCoordinator() {
    }

    /* JADX INFO: compiled from: DeepLinkCoordinator.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkCoordinator$EnvVarCreate;", "", "key", "", "value", AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getValue", "getNote", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EnvVarCreate {
        public static final int $stable = 0;
        private final String key;
        private final String note;
        private final String value;

        public static /* synthetic */ EnvVarCreate copy$default(EnvVarCreate envVarCreate, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = envVarCreate.key;
            }
            if ((i & 2) != 0) {
                str2 = envVarCreate.value;
            }
            if ((i & 4) != 0) {
                str3 = envVarCreate.note;
            }
            return envVarCreate.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final EnvVarCreate copy(String key, String value, String note) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(note, "note");
            return new EnvVarCreate(key, value, note);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EnvVarCreate)) {
                return false;
            }
            EnvVarCreate envVarCreate = (EnvVarCreate) other;
            return Intrinsics.areEqual(this.key, envVarCreate.key) && Intrinsics.areEqual(this.value, envVarCreate.value) && Intrinsics.areEqual(this.note, envVarCreate.note);
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.value.hashCode()) * 31) + this.note.hashCode();
        }

        public String toString() {
            return "EnvVarCreate(key=" + this.key + ", value=" + this.value + ", note=" + this.note + ")";
        }

        public EnvVarCreate(String key, String value, String note) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(note, "note");
            this.key = key;
            this.value = value;
            this.note = note;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getNote() {
            return this.note;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public final StateFlow<EnvVarCreate> getPendingEnvVarCreate() {
        return pendingEnvVarCreate;
    }

    public static /* synthetic */ void setPendingEnvVarCreate$default(DeepLinkCoordinator deepLinkCoordinator, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        deepLinkCoordinator.setPendingEnvVarCreate(str, str2, str3);
    }

    public final void setPendingEnvVarCreate(String key, String value, String note) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(note, "note");
        _pendingEnvVarCreate.setValue(new EnvVarCreate(key, value, note));
    }

    public final EnvVarCreate consumePendingEnvVarCreate() {
        EnvVarCreate current = _pendingEnvVarCreate.getValue();
        _pendingEnvVarCreate.setValue(null);
        return current;
    }

    public final StateFlow<String> getPendingLogsTab() {
        return pendingLogsTab;
    }

    public final void setPendingLogsTab(String tab) {
        _pendingLogsTab.setValue(tab);
    }

    public final String consumePendingLogsTab() {
        String current = _pendingLogsTab.getValue();
        _pendingLogsTab.setValue(null);
        return current;
    }

    /* JADX INFO: compiled from: DeepLinkCoordinator.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkCoordinator$HtmlPreview;", "", "sessionId", "", "resourcePath", ChatSearchUnits.TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getResourcePath", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HtmlPreview {
        public static final int $stable = 0;
        private final String resourcePath;
        private final String sessionId;
        private final String title;

        public static /* synthetic */ HtmlPreview copy$default(HtmlPreview htmlPreview, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = htmlPreview.sessionId;
            }
            if ((i & 2) != 0) {
                str2 = htmlPreview.resourcePath;
            }
            if ((i & 4) != 0) {
                str3 = htmlPreview.title;
            }
            return htmlPreview.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getResourcePath() {
            return this.resourcePath;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final HtmlPreview copy(String sessionId, String resourcePath, String title) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
            Intrinsics.checkNotNullParameter(title, "title");
            return new HtmlPreview(sessionId, resourcePath, title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HtmlPreview)) {
                return false;
            }
            HtmlPreview htmlPreview = (HtmlPreview) other;
            return Intrinsics.areEqual(this.sessionId, htmlPreview.sessionId) && Intrinsics.areEqual(this.resourcePath, htmlPreview.resourcePath) && Intrinsics.areEqual(this.title, htmlPreview.title);
        }

        public int hashCode() {
            return (((this.sessionId.hashCode() * 31) + this.resourcePath.hashCode()) * 31) + this.title.hashCode();
        }

        public String toString() {
            return "HtmlPreview(sessionId=" + this.sessionId + ", resourcePath=" + this.resourcePath + ", title=" + this.title + ")";
        }

        public HtmlPreview(String sessionId, String resourcePath, String title) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
            Intrinsics.checkNotNullParameter(title, "title");
            this.sessionId = sessionId;
            this.resourcePath = resourcePath;
            this.title = title;
        }

        public final String getResourcePath() {
            return this.resourcePath;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public final StateFlow<HtmlPreview> getPendingHtmlPreview() {
        return pendingHtmlPreview;
    }

    public final void setPendingHtmlPreview(String sessionId, String resourcePath, String title) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(title, "title");
        _pendingHtmlPreview.setValue(new HtmlPreview(sessionId, resourcePath, title));
    }

    public final HtmlPreview consumePendingHtmlPreview() {
        HtmlPreview current = _pendingHtmlPreview.getValue();
        _pendingHtmlPreview.setValue(null);
        return current;
    }

    /* JADX INFO: compiled from: DeepLinkCoordinator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkCoordinator$ChatAction;", "", "<init>", "(Ljava/lang/String;I)V", "START_VOICE", "OPEN_CAMERA", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ChatAction {
        START_VOICE,
        OPEN_CAMERA;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<ChatAction> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<ChatAction> getPendingChatAction() {
        return pendingChatAction;
    }

    public final void setPendingChatAction(ChatAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        _pendingChatAction.setValue(action);
    }

    public final ChatAction consumePendingChatAction() {
        ChatAction current = _pendingChatAction.getValue();
        _pendingChatAction.setValue(null);
        return current;
    }
}
