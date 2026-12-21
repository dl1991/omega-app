package com.openminis.app.mibot.plugins;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0006HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\fHÆ\u0003J\u0015\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u0015\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003J©\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0001J\u0013\u00109\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$¨\u0006>"}, d2 = {"Lcom/openminis/app/mibot/plugins/InstalledPlugin;", "", "fullName", "", "id", "installedAt", "", "pushedAt", "ref", "dir", "sizeBytes", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/mibot/plugins/PluginStatus;", "perms", "", "", "conversion", "Lcom/openminis/app/mibot/plugins/Conversion;", AppsAfterTask.KEY_NOTE, "host", "Lcom/openminis/app/mibot/plugins/HostResult;", "toolPolicy", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;JLcom/openminis/app/mibot/plugins/PluginStatus;Ljava/util/Map;Lcom/openminis/app/mibot/plugins/Conversion;Ljava/lang/String;Lcom/openminis/app/mibot/plugins/HostResult;Ljava/util/Map;)V", "getFullName", "()Ljava/lang/String;", "getId", "getInstalledAt", "()J", "getPushedAt", "getRef", "getDir", "getSizeBytes", "getStatus", "()Lcom/openminis/app/mibot/plugins/PluginStatus;", "getPerms", "()Ljava/util/Map;", "getConversion", "()Lcom/openminis/app/mibot/plugins/Conversion;", "getNote", "getHost", "()Lcom/openminis/app/mibot/plugins/HostResult;", "getToolPolicy", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InstalledPlugin {
    public static final int $stable = 8;
    private final Conversion conversion;
    private final String dir;
    private final String fullName;
    private final HostResult host;
    private final String id;
    private final long installedAt;
    private final String note;
    private final Map<String, Boolean> perms;
    private final long pushedAt;
    private final String ref;
    private final long sizeBytes;
    private final PluginStatus status;
    private final Map<String, String> toolPolicy;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Conversion getConversion() {
        return this.conversion;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final HostResult getHost() {
        return this.host;
    }

    public final Map<String, String> component13() {
        return this.toolPolicy;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getInstalledAt() {
        return this.installedAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getPushedAt() {
        return this.pushedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRef() {
        return this.ref;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDir() {
        return this.dir;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PluginStatus getStatus() {
        return this.status;
    }

    public final Map<String, Boolean> component9() {
        return this.perms;
    }

    public final InstalledPlugin copy(String fullName, String id, long installedAt, long pushedAt, String ref, String dir, long sizeBytes, PluginStatus status, Map<String, Boolean> perms, Conversion conversion, String note, HostResult host, Map<String, String> toolPolicy) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(perms, "perms");
        Intrinsics.checkNotNullParameter(toolPolicy, "toolPolicy");
        return new InstalledPlugin(fullName, id, installedAt, pushedAt, ref, dir, sizeBytes, status, perms, conversion, note, host, toolPolicy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstalledPlugin)) {
            return false;
        }
        InstalledPlugin installedPlugin = (InstalledPlugin) other;
        return Intrinsics.areEqual(this.fullName, installedPlugin.fullName) && Intrinsics.areEqual(this.id, installedPlugin.id) && this.installedAt == installedPlugin.installedAt && this.pushedAt == installedPlugin.pushedAt && Intrinsics.areEqual(this.ref, installedPlugin.ref) && Intrinsics.areEqual(this.dir, installedPlugin.dir) && this.sizeBytes == installedPlugin.sizeBytes && this.status == installedPlugin.status && Intrinsics.areEqual(this.perms, installedPlugin.perms) && Intrinsics.areEqual(this.conversion, installedPlugin.conversion) && Intrinsics.areEqual(this.note, installedPlugin.note) && Intrinsics.areEqual(this.host, installedPlugin.host) && Intrinsics.areEqual(this.toolPolicy, installedPlugin.toolPolicy);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.fullName.hashCode() * 31) + this.id.hashCode()) * 31) + Long.hashCode(this.installedAt)) * 31) + Long.hashCode(this.pushedAt)) * 31) + this.ref.hashCode()) * 31) + this.dir.hashCode()) * 31) + Long.hashCode(this.sizeBytes)) * 31) + this.status.hashCode()) * 31) + this.perms.hashCode()) * 31) + (this.conversion == null ? 0 : this.conversion.hashCode())) * 31) + (this.note == null ? 0 : this.note.hashCode())) * 31) + (this.host != null ? this.host.hashCode() : 0)) * 31) + this.toolPolicy.hashCode();
    }

    public String toString() {
        return "InstalledPlugin(fullName=" + this.fullName + ", id=" + this.id + ", installedAt=" + this.installedAt + ", pushedAt=" + this.pushedAt + ", ref=" + this.ref + ", dir=" + this.dir + ", sizeBytes=" + this.sizeBytes + ", status=" + this.status + ", perms=" + this.perms + ", conversion=" + this.conversion + ", note=" + this.note + ", host=" + this.host + ", toolPolicy=" + this.toolPolicy + ")";
    }

    public InstalledPlugin(String fullName, String id, long installedAt, long pushedAt, String ref, String dir, long sizeBytes, PluginStatus status, Map<String, Boolean> perms, Conversion conversion, String note, HostResult host, Map<String, String> toolPolicy) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(perms, "perms");
        Intrinsics.checkNotNullParameter(toolPolicy, "toolPolicy");
        this.fullName = fullName;
        this.id = id;
        this.installedAt = installedAt;
        this.pushedAt = pushedAt;
        this.ref = ref;
        this.dir = dir;
        this.sizeBytes = sizeBytes;
        this.status = status;
        this.perms = perms;
        this.conversion = conversion;
        this.note = note;
        this.host = host;
        this.toolPolicy = toolPolicy;
    }

    public /* synthetic */ InstalledPlugin(String str, String str2, long j, long j2, String str3, String str4, long j3, PluginStatus pluginStatus, Map map, Conversion conversion, String str5, HostResult hostResult, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, j2, str3, str4, j3, (i & 128) != 0 ? PluginStatus.STOPPED : pluginStatus, (i & 256) != 0 ? MapsKt.emptyMap() : map, (i & 512) != 0 ? null : conversion, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : hostResult, (i & 4096) != 0 ? MapsKt.emptyMap() : map2);
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final String getId() {
        return this.id;
    }

    public final long getInstalledAt() {
        return this.installedAt;
    }

    public final long getPushedAt() {
        return this.pushedAt;
    }

    public final String getRef() {
        return this.ref;
    }

    public final String getDir() {
        return this.dir;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public final PluginStatus getStatus() {
        return this.status;
    }

    public final Map<String, Boolean> getPerms() {
        return this.perms;
    }

    public final Conversion getConversion() {
        return this.conversion;
    }

    public final String getNote() {
        return this.note;
    }

    public final HostResult getHost() {
        return this.host;
    }

    public final Map<String, String> getToolPolicy() {
        return this.toolPolicy;
    }
}
