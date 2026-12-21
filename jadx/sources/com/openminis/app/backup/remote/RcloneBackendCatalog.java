package com.openminis.app.backup.remote;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.openminis.app.network.NetworkDiagnostics;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RcloneBackendCatalog.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u0007J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBackendCatalog;", "", "<init>", "()V", "usesAbsolutePaths", "", "backendType", "", "all", "", "Lcom/openminis/app/backup/remote/RcloneBackendCatalog$Backend;", "getAll", "()Ljava/util/List;", "backend", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "secretField", "Field", "KeyboardKind", "Backend", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RcloneBackendCatalog {
    public static final int $stable;
    public static final RcloneBackendCatalog INSTANCE = new RcloneBackendCatalog();
    private static final List<Backend> all;

    private RcloneBackendCatalog() {
    }

    /* JADX INFO: compiled from: RcloneBackendCatalog.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBackendCatalog$Field;", "", "key", "", "label", "placeholder", "isSecret", "", "isOptional", "keyboard", "Lcom/openminis/app/backup/remote/RcloneBackendCatalog$KeyboardKind;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLcom/openminis/app/backup/remote/RcloneBackendCatalog$KeyboardKind;)V", "getKey", "()Ljava/lang/String;", "getLabel", "getPlaceholder", "()Z", "getKeyboard", "()Lcom/openminis/app/backup/remote/RcloneBackendCatalog$KeyboardKind;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Field {
        public static final int $stable = 0;
        private final boolean isOptional;
        private final boolean isSecret;
        private final String key;
        private final KeyboardKind keyboard;
        private final String label;
        private final String placeholder;

        public static /* synthetic */ Field copy$default(Field field, String str, String str2, String str3, boolean z, boolean z2, KeyboardKind keyboardKind, int i, Object obj) {
            if ((i & 1) != 0) {
                str = field.key;
            }
            if ((i & 2) != 0) {
                str2 = field.label;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                str3 = field.placeholder;
            }
            String str5 = str3;
            if ((i & 8) != 0) {
                z = field.isSecret;
            }
            boolean z3 = z;
            if ((i & 16) != 0) {
                z2 = field.isOptional;
            }
            boolean z4 = z2;
            if ((i & 32) != 0) {
                keyboardKind = field.keyboard;
            }
            return field.copy(str, str4, str5, z3, z4, keyboardKind);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPlaceholder() {
            return this.placeholder;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsSecret() {
            return this.isSecret;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsOptional() {
            return this.isOptional;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final KeyboardKind getKeyboard() {
            return this.keyboard;
        }

        public final Field copy(String key, String label, String placeholder, boolean isSecret, boolean isOptional, KeyboardKind keyboard) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            Intrinsics.checkNotNullParameter(keyboard, "keyboard");
            return new Field(key, label, placeholder, isSecret, isOptional, keyboard);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Field)) {
                return false;
            }
            Field field = (Field) other;
            return Intrinsics.areEqual(this.key, field.key) && Intrinsics.areEqual(this.label, field.label) && Intrinsics.areEqual(this.placeholder, field.placeholder) && this.isSecret == field.isSecret && this.isOptional == field.isOptional && this.keyboard == field.keyboard;
        }

        public int hashCode() {
            return (((((((((this.key.hashCode() * 31) + this.label.hashCode()) * 31) + this.placeholder.hashCode()) * 31) + Boolean.hashCode(this.isSecret)) * 31) + Boolean.hashCode(this.isOptional)) * 31) + this.keyboard.hashCode();
        }

        public String toString() {
            return "Field(key=" + this.key + ", label=" + this.label + ", placeholder=" + this.placeholder + ", isSecret=" + this.isSecret + ", isOptional=" + this.isOptional + ", keyboard=" + this.keyboard + ")";
        }

        public Field(String key, String label, String placeholder, boolean isSecret, boolean isOptional, KeyboardKind keyboard) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(placeholder, "placeholder");
            Intrinsics.checkNotNullParameter(keyboard, "keyboard");
            this.key = key;
            this.label = label;
            this.placeholder = placeholder;
            this.isSecret = isSecret;
            this.isOptional = isOptional;
            this.keyboard = keyboard;
        }

        public /* synthetic */ Field(String str, String str2, String str3, boolean z, boolean z2, KeyboardKind keyboardKind, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? KeyboardKind.DEFAULT : keyboardKind);
        }

        public final String getKey() {
            return this.key;
        }

        public final String getLabel() {
            return this.label;
        }

        public final String getPlaceholder() {
            return this.placeholder;
        }

        public final boolean isSecret() {
            return this.isSecret;
        }

        public final boolean isOptional() {
            return this.isOptional;
        }

        public final KeyboardKind getKeyboard() {
            return this.keyboard;
        }
    }

    /* JADX INFO: compiled from: RcloneBackendCatalog.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBackendCatalog$KeyboardKind;", "", "<init>", "(Ljava/lang/String;I)V", "DEFAULT", "URL", "NUMERIC", "EMAIL", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum KeyboardKind {
        DEFAULT,
        URL,
        NUMERIC,
        EMAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<KeyboardKind> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: RcloneBackendCatalog.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/backup/remote/RcloneBackendCatalog$Backend;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", ChatSearchUnits.TITLE, "subtitle", "fields", "", "Lcom/openminis/app/backup/remote/RcloneBackendCatalog$Field;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getTitle", "getSubtitle", "getFields", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Backend {
        public static final int $stable = 8;
        private final List<Field> fields;
        private final String subtitle;
        private final String title;
        private final String type;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Backend copy$default(Backend backend, String str, String str2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = backend.type;
            }
            if ((i & 2) != 0) {
                str2 = backend.title;
            }
            if ((i & 4) != 0) {
                str3 = backend.subtitle;
            }
            if ((i & 8) != 0) {
                list = backend.fields;
            }
            return backend.copy(str, str2, str3, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final List<Field> component4() {
            return this.fields;
        }

        public final Backend copy(String type, String title, String subtitle, List<Field> fields) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(fields, "fields");
            return new Backend(type, title, subtitle, fields);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Backend)) {
                return false;
            }
            Backend backend = (Backend) other;
            return Intrinsics.areEqual(this.type, backend.type) && Intrinsics.areEqual(this.title, backend.title) && Intrinsics.areEqual(this.subtitle, backend.subtitle) && Intrinsics.areEqual(this.fields, backend.fields);
        }

        public int hashCode() {
            return (((((this.type.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.fields.hashCode();
        }

        public String toString() {
            return "Backend(type=" + this.type + ", title=" + this.title + ", subtitle=" + this.subtitle + ", fields=" + this.fields + ")";
        }

        public Backend(String type, String title, String subtitle, List<Field> fields) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(fields, "fields");
            this.type = type;
            this.title = title;
            this.subtitle = subtitle;
            this.fields = fields;
        }

        public final String getType() {
            return this.type;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final List<Field> getFields() {
            return this.fields;
        }
    }

    public final boolean usesAbsolutePaths(String backendType) {
        Intrinsics.checkNotNullParameter(backendType, "backendType");
        return Intrinsics.areEqual(backendType, "sftp");
    }

    static {
        Field[] fieldArr = {new Field("host", HttpHeaders.SERVER, "192.168.1.10", false, false, null, 56, null), new Field("user", "Username", "admin", false, true, null, 40, null), new Field("pass", "Password", "", true, true, null, 32, null), new Field("domain", "Domain", "WORKGROUP", false, true, null, 40, null)};
        DefaultConstructorMarker defaultConstructorMarker = null;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        boolean z = false;
        KeyboardKind keyboardKind = null;
        KeyboardKind keyboardKind2 = null;
        Field[] fieldArr2 = {new Field(ImagesContract.URL, "URL", "https://example.com/dav", false, false, KeyboardKind.URL, 24, defaultConstructorMarker), new Field("user", "Username", "", z, true, keyboardKind, 40, defaultConstructorMarker2), new Field("pass", "Password", "", true, true, keyboardKind2, 32, defaultConstructorMarker)};
        boolean z2 = false;
        Field[] fieldArr3 = {new Field("host", HttpHeaders.SERVER, NetworkDiagnostics.ROUTE_PROBE_HOST, false, z2, keyboardKind2, 56, defaultConstructorMarker), new Field("user", "Username", "", z, false, keyboardKind, 56, defaultConstructorMarker2), new Field("pass", "Password", "", true, z2, keyboardKind2, 48, defaultConstructorMarker), new Field("port", "Port", "22", z, true, KeyboardKind.NUMERIC, 8, defaultConstructorMarker2)};
        KeyboardKind keyboardKind3 = null;
        KeyboardKind keyboardKind4 = null;
        int i = 40;
        boolean z3 = true;
        all = CollectionsKt.listOf((Object[]) new Backend[]{new Backend("smb", "SMB / Windows Share", "NAS, Windows shared folder, Samba", CollectionsKt.listOf((Object[]) fieldArr)), new Backend("webdav", "WebDAV", "Nextcloud, ownCloud, Synology, alist", CollectionsKt.listOf((Object[]) fieldArr2)), new Backend("sftp", "SFTP", "SSH file transfer", CollectionsKt.listOf((Object[]) fieldArr3)), new Backend("s3", "S3-Compatible Storage", "MinIO, Cloudflare R2, Wasabi, Alibaba OSS, Tencent COS…", CollectionsKt.listOf((Object[]) new Field[]{new Field("endpoint", "Endpoint", "s3.example.com", false, z2, KeyboardKind.URL, 24, defaultConstructorMarker), new Field("access_key_id", "Access Key ID", "", z, false, keyboardKind3, 56, defaultConstructorMarker2), new Field("secret_access_key", "Secret Access Key", "", true, z2, keyboardKind4, 48, defaultConstructorMarker), new Field("region", "Region", "us-east-1", z, z3, keyboardKind3, i, defaultConstructorMarker2)})), new Backend("ftp", "FTP", "Plain or explicit TLS", CollectionsKt.listOf((Object[]) new Field[]{new Field("host", HttpHeaders.SERVER, "ftp.example.com", false, z2, keyboardKind4, 56, defaultConstructorMarker), new Field("user", "Username", "", z, z3, keyboardKind3, i, defaultConstructorMarker2), new Field("pass", "Password", "", true, true, keyboardKind4, 32, defaultConstructorMarker), new Field("port", "Port", "21", z, z3, KeyboardKind.NUMERIC, 8, defaultConstructorMarker2)}))});
        $stable = 8;
    }

    public final List<Backend> getAll() {
        return all;
    }

    public final Backend backend(String type) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(type, "type");
        Iterable $this$firstOrNull$iv = all;
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            Backend it2 = (Backend) element$iv;
            if (Intrinsics.areEqual(it2.getType(), type)) {
                return (Backend) element$iv;
            }
        }
        element$iv = null;
        return (Backend) element$iv;
    }

    public final String secretField(String type) {
        Iterable fields;
        Object element$iv;
        Field it;
        Intrinsics.checkNotNullParameter(type, "type");
        Backend backend = backend(type);
        if (backend == null || (fields = backend.getFields()) == null) {
            return null;
        }
        Iterable $this$firstOrNull$iv = fields;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (Field) element$iv;
        } while (!it.isSecret());
        Field field = (Field) element$iv;
        if (field != null) {
            return field.getKey();
        }
        return null;
    }
}
