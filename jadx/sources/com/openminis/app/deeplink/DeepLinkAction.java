package com.openminis.app.deeplink;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeepLinkHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\f\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction;", "", "<init>", "()V", "OpenShare", "OpenAlarmList", "OpenTerminal", "CreateEnvironmentVariable", "OpenPermissionSettings", "OpenSession", "NewChat", "NewVoiceChat", "NewCameraChat", "OpenSettingsScreen", "OpenHtmlPreview", "Unknown", "Lcom/openminis/app/deeplink/DeepLinkAction$CreateEnvironmentVariable;", "Lcom/openminis/app/deeplink/DeepLinkAction$NewCameraChat;", "Lcom/openminis/app/deeplink/DeepLinkAction$NewChat;", "Lcom/openminis/app/deeplink/DeepLinkAction$NewVoiceChat;", "Lcom/openminis/app/deeplink/DeepLinkAction$OpenAlarmList;", "Lcom/openminis/app/deeplink/DeepLinkAction$OpenHtmlPreview;", "Lcom/openminis/app/deeplink/DeepLinkAction$OpenPermissionSettings;", "Lcom/openminis/app/deeplink/DeepLinkAction$OpenSession;", "Lcom/openminis/app/deeplink/DeepLinkAction$OpenSettingsScreen;", "Lcom/openminis/app/deeplink/DeepLinkAction$OpenShare;", "Lcom/openminis/app/deeplink/DeepLinkAction$OpenTerminal;", "Lcom/openminis/app/deeplink/DeepLinkAction$Unknown;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DeepLinkAction {
    public static final int $stable = 0;

    public /* synthetic */ DeepLinkAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$OpenShare;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenShare extends DeepLinkAction {
        public static final int $stable = 0;
        public static final OpenShare INSTANCE = new OpenShare();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenShare)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -377998795;
        }

        public String toString() {
            return "OpenShare";
        }

        private OpenShare() {
            super(null);
        }
    }

    private DeepLinkAction() {
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$OpenAlarmList;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenAlarmList extends DeepLinkAction {
        public static final int $stable = 0;
        public static final OpenAlarmList INSTANCE = new OpenAlarmList();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenAlarmList)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1682167269;
        }

        public String toString() {
            return "OpenAlarmList";
        }

        private OpenAlarmList() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$OpenTerminal;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "initCommand", "", "<init>", "(Ljava/lang/String;)V", "getInitCommand", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenTerminal extends DeepLinkAction {
        public static final int $stable = 0;
        private final String initCommand;

        public static /* synthetic */ OpenTerminal copy$default(OpenTerminal openTerminal, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openTerminal.initCommand;
            }
            return openTerminal.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getInitCommand() {
            return this.initCommand;
        }

        public final OpenTerminal copy(String initCommand) {
            return new OpenTerminal(initCommand);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenTerminal) && Intrinsics.areEqual(this.initCommand, ((OpenTerminal) other).initCommand);
        }

        public int hashCode() {
            if (this.initCommand == null) {
                return 0;
            }
            return this.initCommand.hashCode();
        }

        public String toString() {
            return "OpenTerminal(initCommand=" + this.initCommand + ")";
        }

        public OpenTerminal(String initCommand) {
            super(null);
            this.initCommand = initCommand;
        }

        public final String getInitCommand() {
            return this.initCommand;
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$CreateEnvironmentVariable;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "key", "", "value", AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getValue", "getNote", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CreateEnvironmentVariable extends DeepLinkAction {
        public static final int $stable = 0;
        private final String key;
        private final String note;
        private final String value;

        public static /* synthetic */ CreateEnvironmentVariable copy$default(CreateEnvironmentVariable createEnvironmentVariable, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = createEnvironmentVariable.key;
            }
            if ((i & 2) != 0) {
                str2 = createEnvironmentVariable.value;
            }
            if ((i & 4) != 0) {
                str3 = createEnvironmentVariable.note;
            }
            return createEnvironmentVariable.copy(str, str2, str3);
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

        public final CreateEnvironmentVariable copy(String key, String value, String note) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(note, "note");
            return new CreateEnvironmentVariable(key, value, note);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreateEnvironmentVariable)) {
                return false;
            }
            CreateEnvironmentVariable createEnvironmentVariable = (CreateEnvironmentVariable) other;
            return Intrinsics.areEqual(this.key, createEnvironmentVariable.key) && Intrinsics.areEqual(this.value, createEnvironmentVariable.value) && Intrinsics.areEqual(this.note, createEnvironmentVariable.note);
        }

        public int hashCode() {
            return (((this.key.hashCode() * 31) + this.value.hashCode()) * 31) + this.note.hashCode();
        }

        public String toString() {
            return "CreateEnvironmentVariable(key=" + this.key + ", value=" + this.value + ", note=" + this.note + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreateEnvironmentVariable(String key, String value, String note) {
            super(null);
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

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$OpenPermissionSettings;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenPermissionSettings extends DeepLinkAction {
        public static final int $stable = 0;
        public static final OpenPermissionSettings INSTANCE = new OpenPermissionSettings();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenPermissionSettings)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1964097660;
        }

        public String toString() {
            return "OpenPermissionSettings";
        }

        private OpenPermissionSettings() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$OpenSession;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenSession extends DeepLinkAction {
        public static final int $stable = 0;
        private final String sessionId;

        public static /* synthetic */ OpenSession copy$default(OpenSession openSession, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openSession.sessionId;
            }
            return openSession.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final OpenSession copy(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new OpenSession(sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenSession) && Intrinsics.areEqual(this.sessionId, ((OpenSession) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return "OpenSession(sessionId=" + this.sessionId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenSession(String sessionId) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$NewChat;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NewChat extends DeepLinkAction {
        public static final int $stable = 0;
        public static final NewChat INSTANCE = new NewChat();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewChat)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1022092392;
        }

        public String toString() {
            return "NewChat";
        }

        private NewChat() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$NewVoiceChat;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NewVoiceChat extends DeepLinkAction {
        public static final int $stable = 0;
        public static final NewVoiceChat INSTANCE = new NewVoiceChat();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewVoiceChat)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -2017419414;
        }

        public String toString() {
            return "NewVoiceChat";
        }

        private NewVoiceChat() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$NewCameraChat;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NewCameraChat extends DeepLinkAction {
        public static final int $stable = 0;
        public static final NewCameraChat INSTANCE = new NewCameraChat();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewCameraChat)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1412958301;
        }

        public String toString() {
            return "NewCameraChat";
        }

        private NewCameraChat() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$OpenSettingsScreen;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "route", "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenSettingsScreen extends DeepLinkAction {
        public static final int $stable = 0;
        private final String route;

        public static /* synthetic */ OpenSettingsScreen copy$default(OpenSettingsScreen openSettingsScreen, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openSettingsScreen.route;
            }
            return openSettingsScreen.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getRoute() {
            return this.route;
        }

        public final OpenSettingsScreen copy(String route) {
            Intrinsics.checkNotNullParameter(route, "route");
            return new OpenSettingsScreen(route);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenSettingsScreen) && Intrinsics.areEqual(this.route, ((OpenSettingsScreen) other).route);
        }

        public int hashCode() {
            return this.route.hashCode();
        }

        public String toString() {
            return "OpenSettingsScreen(route=" + this.route + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenSettingsScreen(String route) {
            super(null);
            Intrinsics.checkNotNullParameter(route, "route");
            this.route = route;
        }

        public final String getRoute() {
            return this.route;
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$OpenHtmlPreview;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "sessionId", "", "resourcePath", ChatSearchUnits.TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getResourcePath", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenHtmlPreview extends DeepLinkAction {
        public static final int $stable = 0;
        private final String resourcePath;
        private final String sessionId;
        private final String title;

        public static /* synthetic */ OpenHtmlPreview copy$default(OpenHtmlPreview openHtmlPreview, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openHtmlPreview.sessionId;
            }
            if ((i & 2) != 0) {
                str2 = openHtmlPreview.resourcePath;
            }
            if ((i & 4) != 0) {
                str3 = openHtmlPreview.title;
            }
            return openHtmlPreview.copy(str, str2, str3);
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

        public final OpenHtmlPreview copy(String sessionId, String resourcePath, String title) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
            Intrinsics.checkNotNullParameter(title, "title");
            return new OpenHtmlPreview(sessionId, resourcePath, title);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenHtmlPreview)) {
                return false;
            }
            OpenHtmlPreview openHtmlPreview = (OpenHtmlPreview) other;
            return Intrinsics.areEqual(this.sessionId, openHtmlPreview.sessionId) && Intrinsics.areEqual(this.resourcePath, openHtmlPreview.resourcePath) && Intrinsics.areEqual(this.title, openHtmlPreview.title);
        }

        public int hashCode() {
            return (((this.sessionId.hashCode() * 31) + this.resourcePath.hashCode()) * 31) + this.title.hashCode();
        }

        public String toString() {
            return "OpenHtmlPreview(sessionId=" + this.sessionId + ", resourcePath=" + this.resourcePath + ", title=" + this.title + ")";
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getResourcePath() {
            return this.resourcePath;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenHtmlPreview(String sessionId, String resourcePath, String title) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
            Intrinsics.checkNotNullParameter(title, "title");
            this.sessionId = sessionId;
            this.resourcePath = resourcePath;
            this.title = title;
        }
    }

    /* JADX INFO: compiled from: DeepLinkHandler.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/deeplink/DeepLinkAction$Unknown;", "Lcom/openminis/app/deeplink/DeepLinkAction;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unknown extends DeepLinkAction {
        public static final int $stable = 0;
        public static final Unknown INSTANCE = new Unknown();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Unknown)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1143334602;
        }

        public String toString() {
            return "Unknown";
        }

        private Unknown() {
            super(null);
        }
    }
}
