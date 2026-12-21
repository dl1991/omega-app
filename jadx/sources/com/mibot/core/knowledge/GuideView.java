package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuideCatalog.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/mibot/core/knowledge/GuideView;", "", "Found", "Failed", "Lcom/mibot/core/knowledge/GuideView$Failed;", "Lcom/mibot/core/knowledge/GuideView$Found;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface GuideView {

    /* JADX INFO: compiled from: GuideCatalog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/mibot/core/knowledge/GuideView$Found;", "Lcom/mibot/core/knowledge/GuideView;", "info", "Lcom/mibot/core/knowledge/GuideInfo;", "file", "", "content", "truncated", "", "totalChars", "", "<init>", "(Lcom/mibot/core/knowledge/GuideInfo;Ljava/lang/String;Ljava/lang/String;ZI)V", "getInfo", "()Lcom/mibot/core/knowledge/GuideInfo;", "getFile", "()Ljava/lang/String;", "getContent", "getTruncated", "()Z", "getTotalChars", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Found implements GuideView {
        private final String content;
        private final String file;
        private final GuideInfo info;
        private final int totalChars;
        private final boolean truncated;

        public static /* synthetic */ Found copy$default(Found found, GuideInfo guideInfo, String str, String str2, boolean z, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                guideInfo = found.info;
            }
            if ((i2 & 2) != 0) {
                str = found.file;
            }
            String str3 = str;
            if ((i2 & 4) != 0) {
                str2 = found.content;
            }
            String str4 = str2;
            if ((i2 & 8) != 0) {
                z = found.truncated;
            }
            boolean z2 = z;
            if ((i2 & 16) != 0) {
                i = found.totalChars;
            }
            return found.copy(guideInfo, str3, str4, z2, i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GuideInfo getInfo() {
            return this.info;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getTruncated() {
            return this.truncated;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getTotalChars() {
            return this.totalChars;
        }

        public final Found copy(GuideInfo info, String file, String content, boolean truncated, int totalChars) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(content, "content");
            return new Found(info, file, content, truncated, totalChars);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Found)) {
                return false;
            }
            Found found = (Found) other;
            return Intrinsics.areEqual(this.info, found.info) && Intrinsics.areEqual(this.file, found.file) && Intrinsics.areEqual(this.content, found.content) && this.truncated == found.truncated && this.totalChars == found.totalChars;
        }

        public int hashCode() {
            return (((((((this.info.hashCode() * 31) + this.file.hashCode()) * 31) + this.content.hashCode()) * 31) + Boolean.hashCode(this.truncated)) * 31) + Integer.hashCode(this.totalChars);
        }

        public String toString() {
            return "Found(info=" + this.info + ", file=" + this.file + ", content=" + this.content + ", truncated=" + this.truncated + ", totalChars=" + this.totalChars + ")";
        }

        public Found(GuideInfo info, String file, String content, boolean truncated, int totalChars) {
            Intrinsics.checkNotNullParameter(info, "info");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(content, "content");
            this.info = info;
            this.file = file;
            this.content = content;
            this.truncated = truncated;
            this.totalChars = totalChars;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getFile() {
            return this.file;
        }

        public final GuideInfo getInfo() {
            return this.info;
        }

        public final int getTotalChars() {
            return this.totalChars;
        }

        public final boolean getTruncated() {
            return this.truncated;
        }
    }

    /* JADX INFO: compiled from: GuideCatalog.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/knowledge/GuideView$Failed;", "Lcom/mibot/core/knowledge/GuideView;", "error", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements GuideView {
        private final String error;
        private final String message;

        public static /* synthetic */ Failed copy$default(Failed failed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = failed.error;
            }
            if ((i & 2) != 0) {
                str2 = failed.message;
            }
            return failed.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        public final Failed copy(String error, String message) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(message, "message");
            return new Failed(error, message);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failed)) {
                return false;
            }
            Failed failed = (Failed) other;
            return Intrinsics.areEqual(this.error, failed.error) && Intrinsics.areEqual(this.message, failed.message);
        }

        public int hashCode() {
            return (this.error.hashCode() * 31) + this.message.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ", message=" + this.message + ")";
        }

        public Failed(String error, String message) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(message, "message");
            this.error = error;
            this.message = message;
        }

        public final String getError() {
            return this.error;
        }

        public final String getMessage() {
            return this.message;
        }
    }
}
