package com.openminis.app.webapp;

import android.net.Uri;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddToHomeSheet.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/webapp/WebAppSource;", "", "<init>", "()V", "ChatAttachment", "HostFile", "Lcom/openminis/app/webapp/WebAppSource$ChatAttachment;", "Lcom/openminis/app/webapp/WebAppSource$HostFile;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class WebAppSource {
    public static final int $stable = 0;

    public /* synthetic */ WebAppSource(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WebAppSource() {
    }

    /* JADX INFO: compiled from: AddToHomeSheet.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/webapp/WebAppSource$ChatAttachment;", "Lcom/openminis/app/webapp/WebAppSource;", "uri", "Landroid/net/Uri;", "fileName", "", "sessionId", "sessionTitle", "<init>", "(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUri", "()Landroid/net/Uri;", "getFileName", "()Ljava/lang/String;", "getSessionId", "getSessionTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ChatAttachment extends WebAppSource {
        public static final int $stable = 8;
        private final String fileName;
        private final String sessionId;
        private final String sessionTitle;
        private final Uri uri;

        public static /* synthetic */ ChatAttachment copy$default(ChatAttachment chatAttachment, Uri uri, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                uri = chatAttachment.uri;
            }
            if ((i & 2) != 0) {
                str = chatAttachment.fileName;
            }
            if ((i & 4) != 0) {
                str2 = chatAttachment.sessionId;
            }
            if ((i & 8) != 0) {
                str3 = chatAttachment.sessionTitle;
            }
            return chatAttachment.copy(uri, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSessionTitle() {
            return this.sessionTitle;
        }

        public final ChatAttachment copy(Uri uri, String fileName, String sessionId, String sessionTitle) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new ChatAttachment(uri, fileName, sessionId, sessionTitle);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatAttachment)) {
                return false;
            }
            ChatAttachment chatAttachment = (ChatAttachment) other;
            return Intrinsics.areEqual(this.uri, chatAttachment.uri) && Intrinsics.areEqual(this.fileName, chatAttachment.fileName) && Intrinsics.areEqual(this.sessionId, chatAttachment.sessionId) && Intrinsics.areEqual(this.sessionTitle, chatAttachment.sessionTitle);
        }

        public int hashCode() {
            return (((((this.uri.hashCode() * 31) + this.fileName.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + (this.sessionTitle == null ? 0 : this.sessionTitle.hashCode());
        }

        public String toString() {
            return "ChatAttachment(uri=" + this.uri + ", fileName=" + this.fileName + ", sessionId=" + this.sessionId + ", sessionTitle=" + this.sessionTitle + ")";
        }

        public final Uri getUri() {
            return this.uri;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final String getSessionId() {
            return this.sessionId;
        }

        public final String getSessionTitle() {
            return this.sessionTitle;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChatAttachment(Uri uri, String fileName, String sessionId, String sessionTitle) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.uri = uri;
            this.fileName = fileName;
            this.sessionId = sessionId;
            this.sessionTitle = sessionTitle;
        }
    }

    /* JADX INFO: compiled from: AddToHomeSheet.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/webapp/WebAppSource$HostFile;", "Lcom/openminis/app/webapp/WebAppSource;", "file", "Ljava/io/File;", "fileName", "", "pathScope", "scopeContext", "linuxPath", "<init>", "(Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFile", "()Ljava/io/File;", "getFileName", "()Ljava/lang/String;", "getPathScope", "getScopeContext", "getLinuxPath", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HostFile extends WebAppSource {
        public static final int $stable = 8;
        private final File file;
        private final String fileName;
        private final String linuxPath;
        private final String pathScope;
        private final String scopeContext;

        public static /* synthetic */ HostFile copy$default(HostFile hostFile, File file, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                file = hostFile.file;
            }
            if ((i & 2) != 0) {
                str = hostFile.fileName;
            }
            String str5 = str;
            if ((i & 4) != 0) {
                str2 = hostFile.pathScope;
            }
            String str6 = str2;
            if ((i & 8) != 0) {
                str3 = hostFile.scopeContext;
            }
            String str7 = str3;
            if ((i & 16) != 0) {
                str4 = hostFile.linuxPath;
            }
            return hostFile.copy(file, str5, str6, str7, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPathScope() {
            return this.pathScope;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getScopeContext() {
            return this.scopeContext;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getLinuxPath() {
            return this.linuxPath;
        }

        public final HostFile copy(File file, String fileName, String pathScope, String scopeContext, String linuxPath) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(pathScope, "pathScope");
            Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
            return new HostFile(file, fileName, pathScope, scopeContext, linuxPath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HostFile)) {
                return false;
            }
            HostFile hostFile = (HostFile) other;
            return Intrinsics.areEqual(this.file, hostFile.file) && Intrinsics.areEqual(this.fileName, hostFile.fileName) && Intrinsics.areEqual(this.pathScope, hostFile.pathScope) && Intrinsics.areEqual(this.scopeContext, hostFile.scopeContext) && Intrinsics.areEqual(this.linuxPath, hostFile.linuxPath);
        }

        public int hashCode() {
            return (((((((this.file.hashCode() * 31) + this.fileName.hashCode()) * 31) + this.pathScope.hashCode()) * 31) + (this.scopeContext == null ? 0 : this.scopeContext.hashCode())) * 31) + this.linuxPath.hashCode();
        }

        public String toString() {
            return "HostFile(file=" + this.file + ", fileName=" + this.fileName + ", pathScope=" + this.pathScope + ", scopeContext=" + this.scopeContext + ", linuxPath=" + this.linuxPath + ")";
        }

        public final File getFile() {
            return this.file;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final String getPathScope() {
            return this.pathScope;
        }

        public final String getScopeContext() {
            return this.scopeContext;
        }

        public final String getLinuxPath() {
            return this.linuxPath;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HostFile(File file, String fileName, String pathScope, String scopeContext, String linuxPath) {
            super(null);
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(pathScope, "pathScope");
            Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
            this.file = file;
            this.fileName = fileName;
            this.pathScope = pathScope;
            this.scopeContext = scopeContext;
            this.linuxPath = linuxPath;
        }
    }
}
