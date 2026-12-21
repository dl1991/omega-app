package com.openminis.app.ui.chat;

import android.net.Uri;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputAttachment.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\"B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00152\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016¨\u0006#"}, d2 = {"Lcom/openminis/app/ui/chat/InputAttachment;", "", "id", "", "fileName", "uri", "Landroid/net/Uri;", "mimeType", "kind", "Lcom/openminis/app/ui/chat/InputAttachment$Kind;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lcom/openminis/app/ui/chat/InputAttachment$Kind;)V", "getId", "()Ljava/lang/String;", "getFileName", "getUri", "()Landroid/net/Uri;", "getMimeType", "getKind", "()Lcom/openminis/app/ui/chat/InputAttachment$Kind;", "isImage", "", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "Kind", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InputAttachment {
    public static final int $stable = 8;
    private final String fileName;
    private final String id;
    private final Kind kind;
    private final String mimeType;
    private final Uri uri;

    public static /* synthetic */ InputAttachment copy$default(InputAttachment inputAttachment, String str, String str2, Uri uri, String str3, Kind kind, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inputAttachment.id;
        }
        if ((i & 2) != 0) {
            str2 = inputAttachment.fileName;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            uri = inputAttachment.uri;
        }
        Uri uri2 = uri;
        if ((i & 8) != 0) {
            str3 = inputAttachment.mimeType;
        }
        String str5 = str3;
        if ((i & 16) != 0) {
            kind = inputAttachment.kind;
        }
        return inputAttachment.copy(str, str4, uri2, str5, kind);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Kind getKind() {
        return this.kind;
    }

    public final InputAttachment copy(String id, String fileName, Uri uri, String mimeType, Kind kind) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new InputAttachment(id, fileName, uri, mimeType, kind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputAttachment)) {
            return false;
        }
        InputAttachment inputAttachment = (InputAttachment) other;
        return Intrinsics.areEqual(this.id, inputAttachment.id) && Intrinsics.areEqual(this.fileName, inputAttachment.fileName) && Intrinsics.areEqual(this.uri, inputAttachment.uri) && Intrinsics.areEqual(this.mimeType, inputAttachment.mimeType) && this.kind == inputAttachment.kind;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.fileName.hashCode()) * 31) + this.uri.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + this.kind.hashCode();
    }

    public String toString() {
        return "InputAttachment(id=" + this.id + ", fileName=" + this.fileName + ", uri=" + this.uri + ", mimeType=" + this.mimeType + ", kind=" + this.kind + ")";
    }

    public InputAttachment(String id, String fileName, Uri uri, String mimeType, Kind kind) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.id = id;
        this.fileName = fileName;
        this.uri = uri;
        this.mimeType = mimeType;
        this.kind = kind;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InputAttachment(String str, String str2, Uri uri, String str3, Kind kind, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String string;
        if ((i & 1) == 0) {
            string = str;
        } else {
            string = UUID.randomUUID().toString();
        }
        this(string, str2, uri, str3, kind);
    }

    public final String getId() {
        return this.id;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final Kind getKind() {
        return this.kind;
    }

    /* JADX INFO: compiled from: InputAttachment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/chat/InputAttachment$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "IMAGE", "DOCUMENT", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Kind {
        IMAGE,
        DOCUMENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }
    }

    public final boolean isImage() {
        return this.kind == Kind.IMAGE;
    }
}
