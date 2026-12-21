package com.openminis.app.ui.chat;

import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.deeplink.DeepLinkAction;
import com.openminis.app.ui.sandbox.FileItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatLinkResolver.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/ChatLinkAction;", "", "<init>", "()V", "DeepLink", "SandboxFile", "SandboxFolder", "ExternalApp", "Web", "Lcom/openminis/app/ui/chat/ChatLinkAction$DeepLink;", "Lcom/openminis/app/ui/chat/ChatLinkAction$ExternalApp;", "Lcom/openminis/app/ui/chat/ChatLinkAction$SandboxFile;", "Lcom/openminis/app/ui/chat/ChatLinkAction$SandboxFolder;", "Lcom/openminis/app/ui/chat/ChatLinkAction$Web;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ChatLinkAction {
    public static final int $stable = 0;

    public /* synthetic */ ChatLinkAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ChatLinkResolver.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/chat/ChatLinkAction$DeepLink;", "Lcom/openminis/app/ui/chat/ChatLinkAction;", "action", "Lcom/openminis/app/deeplink/DeepLinkAction;", "<init>", "(Lcom/openminis/app/deeplink/DeepLinkAction;)V", "getAction", "()Lcom/openminis/app/deeplink/DeepLinkAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeepLink extends ChatLinkAction {
        public static final int $stable = 0;
        private final DeepLinkAction action;

        public static /* synthetic */ DeepLink copy$default(DeepLink deepLink, DeepLinkAction deepLinkAction, int i, Object obj) {
            if ((i & 1) != 0) {
                deepLinkAction = deepLink.action;
            }
            return deepLink.copy(deepLinkAction);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DeepLinkAction getAction() {
            return this.action;
        }

        public final DeepLink copy(DeepLinkAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new DeepLink(action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeepLink) && Intrinsics.areEqual(this.action, ((DeepLink) other).action);
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        public String toString() {
            return "DeepLink(action=" + this.action + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeepLink(DeepLinkAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public final DeepLinkAction getAction() {
            return this.action;
        }
    }

    private ChatLinkAction() {
    }

    /* JADX INFO: compiled from: ChatLinkResolver.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/chat/ChatLinkAction$SandboxFile;", "Lcom/openminis/app/ui/chat/ChatLinkAction;", "item", "Lcom/openminis/app/ui/sandbox/FileItem;", "<init>", "(Lcom/openminis/app/ui/sandbox/FileItem;)V", "getItem", "()Lcom/openminis/app/ui/sandbox/FileItem;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SandboxFile extends ChatLinkAction {
        public static final int $stable = 0;
        private final FileItem item;

        public static /* synthetic */ SandboxFile copy$default(SandboxFile sandboxFile, FileItem fileItem, int i, Object obj) {
            if ((i & 1) != 0) {
                fileItem = sandboxFile.item;
            }
            return sandboxFile.copy(fileItem);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FileItem getItem() {
            return this.item;
        }

        public final SandboxFile copy(FileItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return new SandboxFile(item);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SandboxFile) && Intrinsics.areEqual(this.item, ((SandboxFile) other).item);
        }

        public int hashCode() {
            return this.item.hashCode();
        }

        public String toString() {
            return "SandboxFile(item=" + this.item + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SandboxFile(FileItem item) {
            super(null);
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
        }

        public final FileItem getItem() {
            return this.item;
        }
    }

    /* JADX INFO: compiled from: ChatLinkResolver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/ChatLinkAction$SandboxFolder;", "Lcom/openminis/app/ui/chat/ChatLinkAction;", "linuxPath", "", "<init>", "(Ljava/lang/String;)V", "getLinuxPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SandboxFolder extends ChatLinkAction {
        public static final int $stable = 0;
        private final String linuxPath;

        public static /* synthetic */ SandboxFolder copy$default(SandboxFolder sandboxFolder, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sandboxFolder.linuxPath;
            }
            return sandboxFolder.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLinuxPath() {
            return this.linuxPath;
        }

        public final SandboxFolder copy(String linuxPath) {
            Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
            return new SandboxFolder(linuxPath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SandboxFolder) && Intrinsics.areEqual(this.linuxPath, ((SandboxFolder) other).linuxPath);
        }

        public int hashCode() {
            return this.linuxPath.hashCode();
        }

        public String toString() {
            return "SandboxFolder(linuxPath=" + this.linuxPath + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SandboxFolder(String linuxPath) {
            super(null);
            Intrinsics.checkNotNullParameter(linuxPath, "linuxPath");
            this.linuxPath = linuxPath;
        }

        public final String getLinuxPath() {
            return this.linuxPath;
        }
    }

    /* JADX INFO: compiled from: ChatLinkResolver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/ChatLinkAction$ExternalApp;", "Lcom/openminis/app/ui/chat/ChatLinkAction;", ImagesContract.URL, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExternalApp extends ChatLinkAction {
        public static final int $stable = 0;
        private final String url;

        public static /* synthetic */ ExternalApp copy$default(ExternalApp externalApp, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = externalApp.url;
            }
            return externalApp.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final ExternalApp copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new ExternalApp(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExternalApp) && Intrinsics.areEqual(this.url, ((ExternalApp) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "ExternalApp(url=" + this.url + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ExternalApp(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: ChatLinkResolver.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/chat/ChatLinkAction$Web;", "Lcom/openminis/app/ui/chat/ChatLinkAction;", ImagesContract.URL, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Web extends ChatLinkAction {
        public static final int $stable = 0;
        private final String url;

        public static /* synthetic */ Web copy$default(Web web, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = web.url;
            }
            return web.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final Web copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Web(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Web) && Intrinsics.areEqual(this.url, ((Web) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "Web(url=" + this.url + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Web(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public final String getUrl() {
            return this.url;
        }
    }
}
