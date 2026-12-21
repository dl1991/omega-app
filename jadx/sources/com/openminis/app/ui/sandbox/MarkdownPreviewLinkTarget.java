package com.openminis.app.ui.sandbox;

import com.google.android.gms.common.internal.ImagesContract;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MarkdownPreviewLinks.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget;", "", "<init>", "()V", "Ignore", "Relative", "Chat", "Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget$Chat;", "Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget$Ignore;", "Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget$Relative;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class MarkdownPreviewLinkTarget {
    public static final int $stable = 0;

    public /* synthetic */ MarkdownPreviewLinkTarget(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MarkdownPreviewLinkTarget() {
    }

    /* JADX INFO: compiled from: MarkdownPreviewLinks.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget$Ignore;", "Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Ignore extends MarkdownPreviewLinkTarget {
        public static final int $stable = 0;
        public static final Ignore INSTANCE = new Ignore();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ignore)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1602312007;
        }

        public String toString() {
            return "Ignore";
        }

        private Ignore() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: MarkdownPreviewLinks.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget$Relative;", "Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getFile", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Relative extends MarkdownPreviewLinkTarget {
        public static final int $stable = 8;
        private final File file;

        public static /* synthetic */ Relative copy$default(Relative relative, File file, int i, Object obj) {
            if ((i & 1) != 0) {
                file = relative.file;
            }
            return relative.copy(file);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        public final Relative copy(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            return new Relative(file);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Relative) && Intrinsics.areEqual(this.file, ((Relative) other).file);
        }

        public int hashCode() {
            return this.file.hashCode();
        }

        public String toString() {
            return "Relative(file=" + this.file + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Relative(File file) {
            super(null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
        }

        public final File getFile() {
            return this.file;
        }
    }

    /* JADX INFO: compiled from: MarkdownPreviewLinks.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget$Chat;", "Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget;", ImagesContract.URL, "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Chat extends MarkdownPreviewLinkTarget {
        public static final int $stable = 0;
        private final String url;

        public static /* synthetic */ Chat copy$default(Chat chat, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chat.url;
            }
            return chat.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final Chat copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new Chat(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Chat) && Intrinsics.areEqual(this.url, ((Chat) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "Chat(url=" + this.url + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Chat(String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        public final String getUrl() {
            return this.url;
        }
    }
}
