package com.openminis.app.backup;

import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0087\b\u0018\u0000 N2\u00020\u0001:\u0006IJKLMNB\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014B¡\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0013\u0010\u0019J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u0015\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\t\u00107\u001a\u00020\u000eHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u0015\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0095\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0016HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001J%\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u00002\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0001¢\u0006\u0002\bHR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001c\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\u001bR\u001c\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001bR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\u001b¨\u0006O"}, d2 = {"Lcom/openminis/app/backup/BackupManifest;", "", "format", "", "createdAt", "snapshotAt", KnowledgeIndex.APP, "Lcom/openminis/app/backup/BackupManifest$AppInfo;", "deviceName", "backupId", "categories", "", "Lcom/openminis/app/backup/BackupManifest$CategoryStat;", "limits", "Lcom/openminis/app/backup/BackupManifest$Limits;", "encryption", "Lcom/openminis/app/backup/BackupManifest$Encryption;", "integrity", "manifestMac", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/backup/BackupManifest$AppInfo;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/openminis/app/backup/BackupManifest$Limits;Lcom/openminis/app/backup/BackupManifest$Encryption;Ljava/util/Map;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/backup/BackupManifest$AppInfo;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/openminis/app/backup/BackupManifest$Limits;Lcom/openminis/app/backup/BackupManifest$Encryption;Ljava/util/Map;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFormat", "()Ljava/lang/String;", "getCreatedAt$annotations", "()V", "getCreatedAt", "getSnapshotAt$annotations", "getSnapshotAt", "getApp", "()Lcom/openminis/app/backup/BackupManifest$AppInfo;", "getDeviceName$annotations", "getDeviceName", "getBackupId$annotations", "getBackupId", "getCategories", "()Ljava/util/Map;", "getLimits", "()Lcom/openminis/app/backup/BackupManifest$Limits;", "getEncryption", "()Lcom/openminis/app/backup/BackupManifest$Encryption;", "getIntegrity", "getManifestMac$annotations", "getManifestMac", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "AppInfo", "CategoryStat", "Limits", "Encryption", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupManifest {
    private final AppInfo app;
    private final String backupId;
    private final Map<String, CategoryStat> categories;
    private final String createdAt;
    private final String deviceName;
    private final Encryption encryption;
    private final String format;
    private final Map<String, String> integrity;
    private final Limits limits;
    private final String manifestMac;
    private final String snapshotAt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, null, null, new LinkedHashMapSerializer(StringSerializer.INSTANCE, BackupManifest$CategoryStat$$serializer.INSTANCE), null, null, new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE), null};

    public BackupManifest() {
        this((String) null, (String) null, (String) null, (AppInfo) null, (String) null, (String) null, (Map) null, (Limits) null, (Encryption) null, (Map) null, (String) null, 2047, (DefaultConstructorMarker) null);
    }

    @SerialName("backup_id")
    public static /* synthetic */ void getBackupId$annotations() {
    }

    @SerialName("created_at")
    public static /* synthetic */ void getCreatedAt$annotations() {
    }

    @SerialName("device_name")
    public static /* synthetic */ void getDeviceName$annotations() {
    }

    @SerialName("manifest_mac")
    public static /* synthetic */ void getManifestMac$annotations() {
    }

    @SerialName("snapshot_at")
    public static /* synthetic */ void getSnapshotAt$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    public final Map<String, String> component10() {
        return this.integrity;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getManifestMac() {
        return this.manifestMac;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSnapshotAt() {
        return this.snapshotAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AppInfo getApp() {
        return this.app;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBackupId() {
        return this.backupId;
    }

    public final Map<String, CategoryStat> component7() {
        return this.categories;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Limits getLimits() {
        return this.limits;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Encryption getEncryption() {
        return this.encryption;
    }

    public final BackupManifest copy(String format, String createdAt, String snapshotAt, AppInfo app, String deviceName, String backupId, Map<String, CategoryStat> categories, Limits limits, Encryption encryption, Map<String, String> integrity, String manifestMac) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(backupId, "backupId");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(limits, "limits");
        Intrinsics.checkNotNullParameter(integrity, "integrity");
        return new BackupManifest(format, createdAt, snapshotAt, app, deviceName, backupId, categories, limits, encryption, integrity, manifestMac);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupManifest)) {
            return false;
        }
        BackupManifest backupManifest = (BackupManifest) other;
        return Intrinsics.areEqual(this.format, backupManifest.format) && Intrinsics.areEqual(this.createdAt, backupManifest.createdAt) && Intrinsics.areEqual(this.snapshotAt, backupManifest.snapshotAt) && Intrinsics.areEqual(this.app, backupManifest.app) && Intrinsics.areEqual(this.deviceName, backupManifest.deviceName) && Intrinsics.areEqual(this.backupId, backupManifest.backupId) && Intrinsics.areEqual(this.categories, backupManifest.categories) && Intrinsics.areEqual(this.limits, backupManifest.limits) && Intrinsics.areEqual(this.encryption, backupManifest.encryption) && Intrinsics.areEqual(this.integrity, backupManifest.integrity) && Intrinsics.areEqual(this.manifestMac, backupManifest.manifestMac);
    }

    public int hashCode() {
        return (((((((((((((((((((this.format.hashCode() * 31) + this.createdAt.hashCode()) * 31) + (this.snapshotAt == null ? 0 : this.snapshotAt.hashCode())) * 31) + this.app.hashCode()) * 31) + this.deviceName.hashCode()) * 31) + this.backupId.hashCode()) * 31) + this.categories.hashCode()) * 31) + this.limits.hashCode()) * 31) + (this.encryption == null ? 0 : this.encryption.hashCode())) * 31) + this.integrity.hashCode()) * 31) + (this.manifestMac != null ? this.manifestMac.hashCode() : 0);
    }

    public String toString() {
        return "BackupManifest(format=" + this.format + ", createdAt=" + this.createdAt + ", snapshotAt=" + this.snapshotAt + ", app=" + this.app + ", deviceName=" + this.deviceName + ", backupId=" + this.backupId + ", categories=" + this.categories + ", limits=" + this.limits + ", encryption=" + this.encryption + ", integrity=" + this.integrity + ", manifestMac=" + this.manifestMac + ")";
    }

    /* JADX INFO: compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupManifest;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BackupManifest> serializer() {
            return new GeneratedSerializer<BackupManifest>() { // from class: com.openminis.app.backup.BackupManifest$$serializer
                private static final SerialDescriptor descriptor;
                public static final int $stable = 8;

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }

                static {
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.backup.BackupManifest", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: RETURN 
                          (wrap com.openminis.app.backup.BackupManifest$$serializer:0x0002: SGET  A[WRAPPED] (LINE:215) com.openminis.app.backup.BackupManifest$$serializer.INSTANCE com.openminis.app.backup.BackupManifest$$serializer)
                         (LINE:215) in method: com.openminis.app.backup.BackupManifest.Companion.serializer():kotlinx.serialization.KSerializer<com.openminis.app.backup.BackupManifest>, file: classes23.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Method generation error
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:348)
                        	... 5 more
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0015: CONSTRUCTOR (r0v2 'pluginGeneratedSerialDescriptor' kotlinx.serialization.internal.PluginGeneratedSerialDescriptor) = 
                          ("com.openminis.app.backup.BackupManifest")
                          (wrap com.openminis.app.backup.BackupManifest$$serializer:0x000d: SGET  A[WRAPPED] com.openminis.app.backup.BackupManifest$$serializer.INSTANCE com.openminis.app.backup.BackupManifest$$serializer)
                          (11 int)
                         A[DECLARE_VAR, MD:(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer<?>, int):void (m)] (LINE:215) call: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.<init>(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer, int):void type: CONSTRUCTOR in method: com.openminis.app.backup.BackupManifest$$serializer.<clinit>():void, file: classes23.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	... 5 more
                        Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.openminis.app.backup.BackupManifest$$serializer
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:813)
                        	at jadx.core.codegen.InsnGen.staticField(InsnGen.java:225)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:492)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:782)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 15 more
                        */
                    /*
                        this = this;
                        com.openminis.app.backup.BackupManifest$$serializer r0 = com.openminis.app.backup.BackupManifest$$serializer.INSTANCE
                        kotlinx.serialization.KSerializer r0 = (kotlinx.serialization.KSerializer) r0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupManifest.Companion.serializer():kotlinx.serialization.KSerializer");
                }
            }

            public /* synthetic */ BackupManifest(int seen0, String format, String createdAt, String snapshotAt, AppInfo app, String deviceName, String backupId, Map categories, Limits limits, Encryption encryption, Map integrity, String manifestMac, SerializationConstructorMarker serializationConstructorMarker) {
                if ((seen0 & 1) == 0) {
                    this.format = BackupFormat.CURRENT;
                } else {
                    this.format = format;
                }
                if ((seen0 & 2) == 0) {
                    this.createdAt = "";
                } else {
                    this.createdAt = createdAt;
                }
                if ((seen0 & 4) == 0) {
                    this.snapshotAt = null;
                } else {
                    this.snapshotAt = snapshotAt;
                }
                if ((seen0 & 8) == 0) {
                    this.app = new AppInfo((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
                } else {
                    this.app = app;
                }
                if ((seen0 & 16) == 0) {
                    this.deviceName = "Unknown device";
                } else {
                    this.deviceName = deviceName;
                }
                if ((seen0 & 32) == 0) {
                    this.backupId = "";
                } else {
                    this.backupId = backupId;
                }
                if ((seen0 & 64) == 0) {
                    this.categories = MapsKt.emptyMap();
                } else {
                    this.categories = categories;
                }
                if ((seen0 & 128) == 0) {
                    this.limits = new Limits((Long) null, 0, 0L, 7, (DefaultConstructorMarker) null);
                } else {
                    this.limits = limits;
                }
                if ((seen0 & 256) == 0) {
                    this.encryption = null;
                } else {
                    this.encryption = encryption;
                }
                if ((seen0 & 512) == 0) {
                    this.integrity = MapsKt.emptyMap();
                } else {
                    this.integrity = integrity;
                }
                if ((seen0 & 1024) == 0) {
                    this.manifestMac = null;
                } else {
                    this.manifestMac = manifestMac;
                }
            }

            /* JADX WARN: Code duplicated, block: B:31:0x005d  */
            /* JADX WARN: Code duplicated, block: B:67:0x00e0  */
            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(BackupManifest self, CompositeEncoder output, SerialDescriptor serialDesc) {
                boolean z;
                boolean z2;
                KSerializer<Object>[] kSerializerArr = $childSerializers;
                if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.format, BackupFormat.CURRENT)) {
                    output.encodeStringElement(serialDesc, 0, self.format);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.createdAt, "")) {
                    output.encodeStringElement(serialDesc, 1, self.createdAt);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 2) || self.snapshotAt != null) {
                    output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.snapshotAt);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 3)) {
                    z = true;
                } else {
                    if (Intrinsics.areEqual(self.app, new AppInfo((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null))) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                if (z) {
                    output.encodeSerializableElement(serialDesc, 3, BackupManifest$AppInfo$$serializer.INSTANCE, self.app);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.deviceName, "Unknown device")) {
                    output.encodeStringElement(serialDesc, 4, self.deviceName);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.backupId, "")) {
                    output.encodeStringElement(serialDesc, 5, self.backupId);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.categories, MapsKt.emptyMap())) {
                    output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.categories);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 7)) {
                    z2 = true;
                } else {
                    if (Intrinsics.areEqual(self.limits, new Limits((Long) null, 0, 0L, 7, (DefaultConstructorMarker) null))) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                }
                if (z2) {
                    output.encodeSerializableElement(serialDesc, 7, BackupManifest$Limits$$serializer.INSTANCE, self.limits);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 8) || self.encryption != null) {
                    output.encodeNullableSerializableElement(serialDesc, 8, BackupManifest$Encryption$$serializer.INSTANCE, self.encryption);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.integrity, MapsKt.emptyMap())) {
                    output.encodeSerializableElement(serialDesc, 9, kSerializerArr[9], self.integrity);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 10) || self.manifestMac != null) {
                    output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.manifestMac);
                }
            }

            public BackupManifest(String format, String createdAt, String snapshotAt, AppInfo app, String deviceName, String backupId, Map<String, CategoryStat> categories, Limits limits, Encryption encryption, Map<String, String> integrity, String manifestMac) {
                Intrinsics.checkNotNullParameter(format, "format");
                Intrinsics.checkNotNullParameter(createdAt, "createdAt");
                Intrinsics.checkNotNullParameter(app, "app");
                Intrinsics.checkNotNullParameter(deviceName, "deviceName");
                Intrinsics.checkNotNullParameter(backupId, "backupId");
                Intrinsics.checkNotNullParameter(categories, "categories");
                Intrinsics.checkNotNullParameter(limits, "limits");
                Intrinsics.checkNotNullParameter(integrity, "integrity");
                this.format = format;
                this.createdAt = createdAt;
                this.snapshotAt = snapshotAt;
                this.app = app;
                this.deviceName = deviceName;
                this.backupId = backupId;
                this.categories = categories;
                this.limits = limits;
                this.encryption = encryption;
                this.integrity = integrity;
                this.manifestMac = manifestMac;
            }

            public /* synthetic */ BackupManifest(String str, String str2, String str3, AppInfo appInfo, String str4, String str5, Map map, Limits limits, Encryption encryption, Map map2, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
                AppInfo appInfo2;
                String str7 = (i & 1) != 0 ? BackupFormat.CURRENT : str;
                String str8 = (i & 2) != 0 ? "" : str2;
                String str9 = (i & 4) != 0 ? null : str3;
                if ((i & 8) != 0) {
                    appInfo2 = new AppInfo((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
                } else {
                    appInfo2 = appInfo;
                }
                this(str7, str8, str9, appInfo2, (i & 16) != 0 ? "Unknown device" : str4, (i & 32) == 0 ? str5 : "", (i & 64) != 0 ? MapsKt.emptyMap() : map, (i & 128) != 0 ? new Limits((Long) null, 0, 0L, 7, (DefaultConstructorMarker) null) : limits, (i & 256) != 0 ? null : encryption, (i & 512) != 0 ? MapsKt.emptyMap() : map2, (i & 1024) == 0 ? str6 : null);
            }

            public final String getFormat() {
                return this.format;
            }

            public final String getCreatedAt() {
                return this.createdAt;
            }

            public final String getSnapshotAt() {
                return this.snapshotAt;
            }

            public final AppInfo getApp() {
                return this.app;
            }

            public final String getDeviceName() {
                return this.deviceName;
            }

            public final String getBackupId() {
                return this.backupId;
            }

            public final Map<String, CategoryStat> getCategories() {
                return this.categories;
            }

            public final Limits getLimits() {
                return this.limits;
            }

            public final Encryption getEncryption() {
                return this.encryption;
            }

            public final Map<String, String> getIntegrity() {
                return this.integrity;
            }

            /* JADX INFO: compiled from: BackupFormat.kt */
            @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006$"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$AppInfo;", "", "platform", "", "version", "build", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPlatform", "()Ljava/lang/String;", "getVersion", "getBuild", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Serializable
            public static final /* data */ class AppInfo {
                public static final int $stable = 0;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final String build;
                private final String platform;
                private final String version;

                public AppInfo() {
                    this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
                }

                public static /* synthetic */ AppInfo copy$default(AppInfo appInfo, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = appInfo.platform;
                    }
                    if ((i & 2) != 0) {
                        str2 = appInfo.version;
                    }
                    if ((i & 4) != 0) {
                        str3 = appInfo.build;
                    }
                    return appInfo.copy(str, str2, str3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getPlatform() {
                    return this.platform;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getVersion() {
                    return this.version;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getBuild() {
                    return this.build;
                }

                public final AppInfo copy(String platform, String version, String build) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(version, "version");
                    Intrinsics.checkNotNullParameter(build, "build");
                    return new AppInfo(platform, version, build);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof AppInfo)) {
                        return false;
                    }
                    AppInfo appInfo = (AppInfo) other;
                    return Intrinsics.areEqual(this.platform, appInfo.platform) && Intrinsics.areEqual(this.version, appInfo.version) && Intrinsics.areEqual(this.build, appInfo.build);
                }

                public int hashCode() {
                    return (((this.platform.hashCode() * 31) + this.version.hashCode()) * 31) + this.build.hashCode();
                }

                public String toString() {
                    return "AppInfo(platform=" + this.platform + ", version=" + this.version + ", build=" + this.build + ")";
                }

                /* JADX INFO: compiled from: BackupFormat.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$AppInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupManifest$AppInfo;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer<AppInfo> serializer() {
                        return BackupManifest$AppInfo$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ AppInfo(int seen0, String platform, String version, String build, SerializationConstructorMarker serializationConstructorMarker) {
                    if ((seen0 & 1) == 0) {
                        this.platform = "unknown";
                    } else {
                        this.platform = platform;
                    }
                    if ((seen0 & 2) == 0) {
                        this.version = "?";
                    } else {
                        this.version = version;
                    }
                    if ((seen0 & 4) == 0) {
                        this.build = "?";
                    } else {
                        this.build = build;
                    }
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$app_githubDebug(AppInfo self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.platform, "unknown")) {
                        output.encodeStringElement(serialDesc, 0, self.platform);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.version, "?")) {
                        output.encodeStringElement(serialDesc, 1, self.version);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.build, "?")) {
                        output.encodeStringElement(serialDesc, 2, self.build);
                    }
                }

                public AppInfo(String platform, String version, String build) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(version, "version");
                    Intrinsics.checkNotNullParameter(build, "build");
                    this.platform = platform;
                    this.version = version;
                    this.build = build;
                }

                public /* synthetic */ AppInfo(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? "unknown" : str, (i & 2) != 0 ? "?" : str2, (i & 4) != 0 ? "?" : str3);
                }

                public final String getPlatform() {
                    return this.platform;
                }

                public final String getVersion() {
                    return this.version;
                }

                public final String getBuild() {
                    return this.build;
                }
            }

            public final String getManifestMac() {
                return this.manifestMac;
            }

            /* JADX INFO: compiled from: BackupFormat.kt */
            @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u00029:BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rB[\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0011J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0019J\\\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u000200HÖ\u0001J%\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000207H\u0001¢\u0006\u0002\b8R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R \u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010 \u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u001a\u0012\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0019¨\u0006;"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$CategoryStat;", "", "entries", "", "bytes", "", "encrypted", "", "messages", "files", "includesCredentials", "thinkingRules", "<init>", "(IJZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IIJZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEntries", "()I", "getBytes", "()J", "getEncrypted", "()Z", "getMessages", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFiles", "getIncludesCredentials$annotations", "()V", "getIncludesCredentials", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getThinkingRules$annotations", "getThinkingRules", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IJZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/openminis/app/backup/BackupManifest$CategoryStat;", "equals", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Serializable
            public static final /* data */ class CategoryStat {
                public static final int $stable = 0;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final long bytes;
                private final boolean encrypted;
                private final int entries;
                private final Integer files;
                private final Boolean includesCredentials;
                private final Integer messages;
                private final Integer thinkingRules;

                public CategoryStat() {
                    this(0, 0L, false, (Integer) null, (Integer) null, (Boolean) null, (Integer) null, 127, (DefaultConstructorMarker) null);
                }

                @SerialName("includes_credentials")
                public static /* synthetic */ void getIncludesCredentials$annotations() {
                }

                @SerialName("thinking_rules")
                public static /* synthetic */ void getThinkingRules$annotations() {
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final int getEntries() {
                    return this.entries;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final long getBytes() {
                    return this.bytes;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final boolean getEncrypted() {
                    return this.encrypted;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final Integer getMessages() {
                    return this.messages;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final Integer getFiles() {
                    return this.files;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final Boolean getIncludesCredentials() {
                    return this.includesCredentials;
                }

                /* JADX INFO: renamed from: component7, reason: from getter */
                public final Integer getThinkingRules() {
                    return this.thinkingRules;
                }

                public final CategoryStat copy(int entries, long bytes, boolean encrypted, Integer messages, Integer files, Boolean includesCredentials, Integer thinkingRules) {
                    return new CategoryStat(entries, bytes, encrypted, messages, files, includesCredentials, thinkingRules);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof CategoryStat)) {
                        return false;
                    }
                    CategoryStat categoryStat = (CategoryStat) other;
                    return this.entries == categoryStat.entries && this.bytes == categoryStat.bytes && this.encrypted == categoryStat.encrypted && Intrinsics.areEqual(this.messages, categoryStat.messages) && Intrinsics.areEqual(this.files, categoryStat.files) && Intrinsics.areEqual(this.includesCredentials, categoryStat.includesCredentials) && Intrinsics.areEqual(this.thinkingRules, categoryStat.thinkingRules);
                }

                public int hashCode() {
                    return (((((((((((Integer.hashCode(this.entries) * 31) + Long.hashCode(this.bytes)) * 31) + Boolean.hashCode(this.encrypted)) * 31) + (this.messages == null ? 0 : this.messages.hashCode())) * 31) + (this.files == null ? 0 : this.files.hashCode())) * 31) + (this.includesCredentials == null ? 0 : this.includesCredentials.hashCode())) * 31) + (this.thinkingRules != null ? this.thinkingRules.hashCode() : 0);
                }

                public String toString() {
                    return "CategoryStat(entries=" + this.entries + ", bytes=" + this.bytes + ", encrypted=" + this.encrypted + ", messages=" + this.messages + ", files=" + this.files + ", includesCredentials=" + this.includesCredentials + ", thinkingRules=" + this.thinkingRules + ")";
                }

                /* JADX INFO: compiled from: BackupFormat.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$CategoryStat$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupManifest$CategoryStat;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer<CategoryStat> serializer() {
                        return BackupManifest$CategoryStat$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ CategoryStat(int seen0, int entries, long bytes, boolean encrypted, Integer messages, Integer files, Boolean includesCredentials, Integer thinkingRules, SerializationConstructorMarker serializationConstructorMarker) {
                    if ((seen0 & 1) == 0) {
                        this.entries = 0;
                    } else {
                        this.entries = entries;
                    }
                    if ((seen0 & 2) == 0) {
                        this.bytes = 0L;
                    } else {
                        this.bytes = bytes;
                    }
                    if ((seen0 & 4) == 0) {
                        this.encrypted = false;
                    } else {
                        this.encrypted = encrypted;
                    }
                    if ((seen0 & 8) == 0) {
                        this.messages = null;
                    } else {
                        this.messages = messages;
                    }
                    if ((seen0 & 16) == 0) {
                        this.files = null;
                    } else {
                        this.files = files;
                    }
                    if ((seen0 & 32) == 0) {
                        this.includesCredentials = null;
                    } else {
                        this.includesCredentials = includesCredentials;
                    }
                    if ((seen0 & 64) == 0) {
                        this.thinkingRules = null;
                    } else {
                        this.thinkingRules = thinkingRules;
                    }
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$app_githubDebug(CategoryStat self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    if (output.shouldEncodeElementDefault(serialDesc, 0) || self.entries != 0) {
                        output.encodeIntElement(serialDesc, 0, self.entries);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 1) || self.bytes != 0) {
                        output.encodeLongElement(serialDesc, 1, self.bytes);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 2) || self.encrypted) {
                        output.encodeBooleanElement(serialDesc, 2, self.encrypted);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 3) || self.messages != null) {
                        output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.messages);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 4) || self.files != null) {
                        output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.files);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 5) || self.includesCredentials != null) {
                        output.encodeNullableSerializableElement(serialDesc, 5, BooleanSerializer.INSTANCE, self.includesCredentials);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 6) || self.thinkingRules != null) {
                        output.encodeNullableSerializableElement(serialDesc, 6, IntSerializer.INSTANCE, self.thinkingRules);
                    }
                }

                public CategoryStat(int entries, long bytes, boolean encrypted, Integer messages, Integer files, Boolean includesCredentials, Integer thinkingRules) {
                    this.entries = entries;
                    this.bytes = bytes;
                    this.encrypted = encrypted;
                    this.messages = messages;
                    this.files = files;
                    this.includesCredentials = includesCredentials;
                    this.thinkingRules = thinkingRules;
                }

                public /* synthetic */ CategoryStat(int i, long j, boolean z, Integer num, Integer num2, Boolean bool, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? 0L : j, (i2 & 4) == 0 ? z : false, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : bool, (i2 & 64) == 0 ? num3 : null);
                }

                public final int getEntries() {
                    return this.entries;
                }

                public final long getBytes() {
                    return this.bytes;
                }

                public final boolean getEncrypted() {
                    return this.encrypted;
                }

                public final Integer getMessages() {
                    return this.messages;
                }

                public final Integer getFiles() {
                    return this.files;
                }

                public final Boolean getIncludesCredentials() {
                    return this.includesCredentials;
                }

                public final Integer getThinkingRules() {
                    return this.thinkingRules;
                }
            }

            /* JADX INFO: compiled from: BackupFormat.kt */
            @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002+,B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J.\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0005HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J%\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0011\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0017¨\u0006-"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$Limits;", "", "maxFileBytes", "", "skippedFiles", "", "skippedBytes", "<init>", "(Ljava/lang/Long;IJ)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/Long;IJLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getMaxFileBytes$annotations", "()V", "getMaxFileBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSkippedFiles$annotations", "getSkippedFiles", "()I", "getSkippedBytes$annotations", "getSkippedBytes", "()J", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;IJ)Lcom/openminis/app/backup/BackupManifest$Limits;", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Serializable
            public static final /* data */ class Limits {
                public static final int $stable = 0;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final Long maxFileBytes;
                private final long skippedBytes;
                private final int skippedFiles;

                public Limits() {
                    this((Long) null, 0, 0L, 7, (DefaultConstructorMarker) null);
                }

                public static /* synthetic */ Limits copy$default(Limits limits, Long l, int i, long j, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        l = limits.maxFileBytes;
                    }
                    if ((i2 & 2) != 0) {
                        i = limits.skippedFiles;
                    }
                    if ((i2 & 4) != 0) {
                        j = limits.skippedBytes;
                    }
                    return limits.copy(l, i, j);
                }

                @SerialName("max_file_bytes")
                public static /* synthetic */ void getMaxFileBytes$annotations() {
                }

                @SerialName("skipped_bytes")
                public static /* synthetic */ void getSkippedBytes$annotations() {
                }

                @SerialName("skipped_files")
                public static /* synthetic */ void getSkippedFiles$annotations() {
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final Long getMaxFileBytes() {
                    return this.maxFileBytes;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final int getSkippedFiles() {
                    return this.skippedFiles;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final long getSkippedBytes() {
                    return this.skippedBytes;
                }

                public final Limits copy(Long maxFileBytes, int skippedFiles, long skippedBytes) {
                    return new Limits(maxFileBytes, skippedFiles, skippedBytes);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Limits)) {
                        return false;
                    }
                    Limits limits = (Limits) other;
                    return Intrinsics.areEqual(this.maxFileBytes, limits.maxFileBytes) && this.skippedFiles == limits.skippedFiles && this.skippedBytes == limits.skippedBytes;
                }

                public int hashCode() {
                    return ((((this.maxFileBytes == null ? 0 : this.maxFileBytes.hashCode()) * 31) + Integer.hashCode(this.skippedFiles)) * 31) + Long.hashCode(this.skippedBytes);
                }

                public String toString() {
                    return "Limits(maxFileBytes=" + this.maxFileBytes + ", skippedFiles=" + this.skippedFiles + ", skippedBytes=" + this.skippedBytes + ")";
                }

                /* JADX INFO: compiled from: BackupFormat.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$Limits$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupManifest$Limits;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer<Limits> serializer() {
                        return BackupManifest$Limits$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ Limits(int seen0, Long maxFileBytes, int skippedFiles, long skippedBytes, SerializationConstructorMarker serializationConstructorMarker) {
                    if ((seen0 & 1) == 0) {
                        this.maxFileBytes = null;
                    } else {
                        this.maxFileBytes = maxFileBytes;
                    }
                    if ((seen0 & 2) == 0) {
                        this.skippedFiles = 0;
                    } else {
                        this.skippedFiles = skippedFiles;
                    }
                    if ((seen0 & 4) == 0) {
                        this.skippedBytes = 0L;
                    } else {
                        this.skippedBytes = skippedBytes;
                    }
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$app_githubDebug(Limits self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    if (output.shouldEncodeElementDefault(serialDesc, 0) || self.maxFileBytes != null) {
                        output.encodeNullableSerializableElement(serialDesc, 0, LongSerializer.INSTANCE, self.maxFileBytes);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 1) || self.skippedFiles != 0) {
                        output.encodeIntElement(serialDesc, 1, self.skippedFiles);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 2) || self.skippedBytes != 0) {
                        output.encodeLongElement(serialDesc, 2, self.skippedBytes);
                    }
                }

                public Limits(Long maxFileBytes, int skippedFiles, long skippedBytes) {
                    this.maxFileBytes = maxFileBytes;
                    this.skippedFiles = skippedFiles;
                    this.skippedBytes = skippedBytes;
                }

                public /* synthetic */ Limits(Long l, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i2 & 1) != 0 ? null : l, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? 0L : j);
                }

                public final Long getMaxFileBytes() {
                    return this.maxFileBytes;
                }

                public final int getSkippedFiles() {
                    return this.skippedFiles;
                }

                public final long getSkippedBytes() {
                    return this.skippedBytes;
                }
            }

            /* JADX INFO: compiled from: BackupFormat.kt */
            @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0003$%&B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\nHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J%\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0001¢\u0006\u0002\b#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006'"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$Encryption;", "", "scheme", "", "kdf", "Lcom/openminis/app/backup/BackupManifest$Encryption$KDF;", "verifier", "<init>", "(Ljava/lang/String;Lcom/openminis/app/backup/BackupManifest$Encryption$KDF;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Lcom/openminis/app/backup/BackupManifest$Encryption$KDF;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getScheme", "()Ljava/lang/String;", "getKdf", "()Lcom/openminis/app/backup/BackupManifest$Encryption$KDF;", "getVerifier", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "KDF", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Serializable
            public static final /* data */ class Encryption {
                public static final int $stable = 0;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final KDF kdf;
                private final String scheme;
                private final String verifier;

                public static /* synthetic */ Encryption copy$default(Encryption encryption, String str, KDF kdf, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = encryption.scheme;
                    }
                    if ((i & 2) != 0) {
                        kdf = encryption.kdf;
                    }
                    if ((i & 4) != 0) {
                        str2 = encryption.verifier;
                    }
                    return encryption.copy(str, kdf, str2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getScheme() {
                    return this.scheme;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final KDF getKdf() {
                    return this.kdf;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getVerifier() {
                    return this.verifier;
                }

                public final Encryption copy(String scheme, KDF kdf, String verifier) {
                    Intrinsics.checkNotNullParameter(scheme, "scheme");
                    Intrinsics.checkNotNullParameter(kdf, "kdf");
                    Intrinsics.checkNotNullParameter(verifier, "verifier");
                    return new Encryption(scheme, kdf, verifier);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Encryption)) {
                        return false;
                    }
                    Encryption encryption = (Encryption) other;
                    return Intrinsics.areEqual(this.scheme, encryption.scheme) && Intrinsics.areEqual(this.kdf, encryption.kdf) && Intrinsics.areEqual(this.verifier, encryption.verifier);
                }

                public int hashCode() {
                    return (((this.scheme.hashCode() * 31) + this.kdf.hashCode()) * 31) + this.verifier.hashCode();
                }

                public String toString() {
                    return "Encryption(scheme=" + this.scheme + ", kdf=" + this.kdf + ", verifier=" + this.verifier + ")";
                }

                /* JADX INFO: compiled from: BackupFormat.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$Encryption$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupManifest$Encryption;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer<Encryption> serializer() {
                        return BackupManifest$Encryption$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ Encryption(int seen0, String scheme, KDF kdf, String verifier, SerializationConstructorMarker serializationConstructorMarker) {
                    if (2 != (seen0 & 2)) {
                        PluginExceptionsKt.throwMissingFieldException(seen0, 2, BackupManifest$Encryption$$serializer.INSTANCE.getDescriptor());
                    }
                    if ((seen0 & 1) == 0) {
                        this.scheme = "";
                    } else {
                        this.scheme = scheme;
                    }
                    this.kdf = kdf;
                    if ((seen0 & 4) == 0) {
                        this.verifier = "";
                    } else {
                        this.verifier = verifier;
                    }
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$app_githubDebug(Encryption self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.scheme, "")) {
                        output.encodeStringElement(serialDesc, 0, self.scheme);
                    }
                    output.encodeSerializableElement(serialDesc, 1, BackupManifest$Encryption$KDF$$serializer.INSTANCE, self.kdf);
                    if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.verifier, "")) {
                        output.encodeStringElement(serialDesc, 2, self.verifier);
                    }
                }

                public Encryption(String scheme, KDF kdf, String verifier) {
                    Intrinsics.checkNotNullParameter(scheme, "scheme");
                    Intrinsics.checkNotNullParameter(kdf, "kdf");
                    Intrinsics.checkNotNullParameter(verifier, "verifier");
                    this.scheme = scheme;
                    this.kdf = kdf;
                    this.verifier = verifier;
                }

                public /* synthetic */ Encryption(String str, KDF kdf, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? "" : str, kdf, (i & 4) != 0 ? "" : str2);
                }

                public final String getScheme() {
                    return this.scheme;
                }

                public final KDF getKdf() {
                    return this.kdf;
                }

                /* JADX INFO: compiled from: BackupFormat.kt */
                @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000201BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bBW\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016JR\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0010\n\u0002\u0010\u0017\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001a\u0010\u0016¨\u00062"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$Encryption$KDF;", "", "alg", "", "salt", "mKib", "", "t", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "iterations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAlg", "()Ljava/lang/String;", "getSalt", "getMKib$annotations", "()V", "getMKib", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getT", "getP", "getIterations", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/openminis/app/backup/BackupManifest$Encryption$KDF;", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                @Serializable
                public static final /* data */ class KDF {
                    public static final int $stable = 0;

                    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                    public static final Companion INSTANCE = new Companion(null);
                    private final String alg;
                    private final Integer iterations;
                    private final Integer mKib;
                    private final Integer p;
                    private final String salt;
                    private final Integer t;

                    public static /* synthetic */ KDF copy$default(KDF kdf, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = kdf.alg;
                        }
                        if ((i & 2) != 0) {
                            str2 = kdf.salt;
                        }
                        String str3 = str2;
                        if ((i & 4) != 0) {
                            num = kdf.mKib;
                        }
                        Integer num5 = num;
                        if ((i & 8) != 0) {
                            num2 = kdf.t;
                        }
                        Integer num6 = num2;
                        if ((i & 16) != 0) {
                            num3 = kdf.p;
                        }
                        Integer num7 = num3;
                        if ((i & 32) != 0) {
                            num4 = kdf.iterations;
                        }
                        return kdf.copy(str, str3, num5, num6, num7, num4);
                    }

                    @SerialName("m_kib")
                    public static /* synthetic */ void getMKib$annotations() {
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getAlg() {
                        return this.alg;
                    }

                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final String getSalt() {
                        return this.salt;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final Integer getMKib() {
                        return this.mKib;
                    }

                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final Integer getT() {
                        return this.t;
                    }

                    /* JADX INFO: renamed from: component5, reason: from getter */
                    public final Integer getP() {
                        return this.p;
                    }

                    /* JADX INFO: renamed from: component6, reason: from getter */
                    public final Integer getIterations() {
                        return this.iterations;
                    }

                    public final KDF copy(String alg, String salt, Integer mKib, Integer t, Integer p, Integer iterations) {
                        Intrinsics.checkNotNullParameter(alg, "alg");
                        Intrinsics.checkNotNullParameter(salt, "salt");
                        return new KDF(alg, salt, mKib, t, p, iterations);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof KDF)) {
                            return false;
                        }
                        KDF kdf = (KDF) other;
                        return Intrinsics.areEqual(this.alg, kdf.alg) && Intrinsics.areEqual(this.salt, kdf.salt) && Intrinsics.areEqual(this.mKib, kdf.mKib) && Intrinsics.areEqual(this.t, kdf.t) && Intrinsics.areEqual(this.p, kdf.p) && Intrinsics.areEqual(this.iterations, kdf.iterations);
                    }

                    public int hashCode() {
                        return (((((((((this.alg.hashCode() * 31) + this.salt.hashCode()) * 31) + (this.mKib == null ? 0 : this.mKib.hashCode())) * 31) + (this.t == null ? 0 : this.t.hashCode())) * 31) + (this.p == null ? 0 : this.p.hashCode())) * 31) + (this.iterations != null ? this.iterations.hashCode() : 0);
                    }

                    public String toString() {
                        return "KDF(alg=" + this.alg + ", salt=" + this.salt + ", mKib=" + this.mKib + ", t=" + this.t + ", p=" + this.p + ", iterations=" + this.iterations + ")";
                    }

                    /* JADX INFO: compiled from: BackupFormat.kt */
                    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupManifest$Encryption$KDF$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupManifest$Encryption$KDF;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                    public static final class Companion {
                        private Companion() {
                        }

                        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                            this();
                        }

                        public final KSerializer<KDF> serializer() {
                            return BackupManifest$Encryption$KDF$$serializer.INSTANCE;
                        }
                    }

                    public /* synthetic */ KDF(int seen0, String alg, String salt, Integer mKib, Integer t, Integer p, Integer iterations, SerializationConstructorMarker serializationConstructorMarker) {
                        if (3 != (seen0 & 3)) {
                            PluginExceptionsKt.throwMissingFieldException(seen0, 3, BackupManifest$Encryption$KDF$$serializer.INSTANCE.getDescriptor());
                        }
                        this.alg = alg;
                        this.salt = salt;
                        if ((seen0 & 4) == 0) {
                            this.mKib = null;
                        } else {
                            this.mKib = mKib;
                        }
                        if ((seen0 & 8) == 0) {
                            this.t = null;
                        } else {
                            this.t = t;
                        }
                        if ((seen0 & 16) == 0) {
                            this.p = null;
                        } else {
                            this.p = p;
                        }
                        if ((seen0 & 32) == 0) {
                            this.iterations = null;
                        } else {
                            this.iterations = iterations;
                        }
                    }

                    @JvmStatic
                    public static final /* synthetic */ void write$Self$app_githubDebug(KDF self, CompositeEncoder output, SerialDescriptor serialDesc) {
                        output.encodeStringElement(serialDesc, 0, self.alg);
                        output.encodeStringElement(serialDesc, 1, self.salt);
                        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.mKib != null) {
                            output.encodeNullableSerializableElement(serialDesc, 2, IntSerializer.INSTANCE, self.mKib);
                        }
                        if (output.shouldEncodeElementDefault(serialDesc, 3) || self.t != null) {
                            output.encodeNullableSerializableElement(serialDesc, 3, IntSerializer.INSTANCE, self.t);
                        }
                        if (output.shouldEncodeElementDefault(serialDesc, 4) || self.p != null) {
                            output.encodeNullableSerializableElement(serialDesc, 4, IntSerializer.INSTANCE, self.p);
                        }
                        if (output.shouldEncodeElementDefault(serialDesc, 5) || self.iterations != null) {
                            output.encodeNullableSerializableElement(serialDesc, 5, IntSerializer.INSTANCE, self.iterations);
                        }
                    }

                    public KDF(String alg, String salt, Integer mKib, Integer t, Integer p, Integer iterations) {
                        Intrinsics.checkNotNullParameter(alg, "alg");
                        Intrinsics.checkNotNullParameter(salt, "salt");
                        this.alg = alg;
                        this.salt = salt;
                        this.mKib = mKib;
                        this.t = t;
                        this.p = p;
                        this.iterations = iterations;
                    }

                    public /* synthetic */ KDF(String str, String str2, Integer num, Integer num2, Integer num3, Integer num4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : num3, (i & 32) != 0 ? null : num4);
                    }

                    public final String getAlg() {
                        return this.alg;
                    }

                    public final String getSalt() {
                        return this.salt;
                    }

                    public final Integer getMKib() {
                        return this.mKib;
                    }

                    public final Integer getT() {
                        return this.t;
                    }

                    public final Integer getP() {
                        return this.p;
                    }

                    public final Integer getIterations() {
                        return this.iterations;
                    }
                }

                public final String getVerifier() {
                    return this.verifier;
                }
            }
        }
