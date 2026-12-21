package com.openminis.app.backup;

import androidx.autofill.HintConstants;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: BackupFormat.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0005*+,-.BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\u0004\b\u000b\u0010\fBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0010J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003JC\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001J%\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\b)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006/"}, d2 = {"Lcom/openminis/app/backup/BackupSecrets;", "", "v", "", Routes.PROVIDER_LIST, "", "Lcom/openminis/app/backup/BackupSecrets$ProviderSecret;", "envVars", "Lcom/openminis/app/backup/BackupSecrets$EnvVarSecret;", "mcpOAuth", "Lcom/openminis/app/backup/BackupSecrets$MCPOAuthSecret;", "<init>", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILjava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getV", "()I", "getProviders", "()Ljava/util/List;", "getEnvVars", "getMcpOAuth", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "ProviderSecret", "EnvVarSecret", "MCPOAuthSecret", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class BackupSecrets {
    private final List<EnvVarSecret> envVars;
    private final List<MCPOAuthSecret> mcpOAuth;
    private final List<ProviderSecret> providers;
    private final int v;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final KSerializer<Object>[] $childSerializers = {null, new ArrayListSerializer(BackupSecrets$ProviderSecret$$serializer.INSTANCE), new ArrayListSerializer(BackupSecrets$EnvVarSecret$$serializer.INSTANCE), new ArrayListSerializer(BackupSecrets$MCPOAuthSecret$$serializer.INSTANCE)};

    public BackupSecrets() {
        this(0, (List) null, (List) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BackupSecrets copy$default(BackupSecrets backupSecrets, int i, List list, List list2, List list3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = backupSecrets.v;
        }
        if ((i2 & 2) != 0) {
            list = backupSecrets.providers;
        }
        if ((i2 & 4) != 0) {
            list2 = backupSecrets.envVars;
        }
        if ((i2 & 8) != 0) {
            list3 = backupSecrets.mcpOAuth;
        }
        return backupSecrets.copy(i, list, list2, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getV() {
        return this.v;
    }

    public final List<ProviderSecret> component2() {
        return this.providers;
    }

    public final List<EnvVarSecret> component3() {
        return this.envVars;
    }

    public final List<MCPOAuthSecret> component4() {
        return this.mcpOAuth;
    }

    public final BackupSecrets copy(int v, List<ProviderSecret> providers, List<EnvVarSecret> envVars, List<MCPOAuthSecret> mcpOAuth) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(envVars, "envVars");
        Intrinsics.checkNotNullParameter(mcpOAuth, "mcpOAuth");
        return new BackupSecrets(v, providers, envVars, mcpOAuth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupSecrets)) {
            return false;
        }
        BackupSecrets backupSecrets = (BackupSecrets) other;
        return this.v == backupSecrets.v && Intrinsics.areEqual(this.providers, backupSecrets.providers) && Intrinsics.areEqual(this.envVars, backupSecrets.envVars) && Intrinsics.areEqual(this.mcpOAuth, backupSecrets.mcpOAuth);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.v) * 31) + this.providers.hashCode()) * 31) + this.envVars.hashCode()) * 31) + this.mcpOAuth.hashCode();
    }

    public String toString() {
        return "BackupSecrets(v=" + this.v + ", providers=" + this.providers + ", envVars=" + this.envVars + ", mcpOAuth=" + this.mcpOAuth + ")";
    }

    /* JADX INFO: compiled from: BackupFormat.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupSecrets$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupSecrets;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<BackupSecrets> serializer() {
            return new GeneratedSerializer<BackupSecrets>() { // from class: com.openminis.app.backup.BackupSecrets$$serializer
                private static final SerialDescriptor descriptor;
                public static final int $stable = 8;

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }

                static {
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.openminis.app.backup.BackupSecrets", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: RETURN 
                          (wrap com.openminis.app.backup.BackupSecrets$$serializer:0x0002: SGET  A[WRAPPED] (LINE:453) com.openminis.app.backup.BackupSecrets$$serializer.INSTANCE com.openminis.app.backup.BackupSecrets$$serializer)
                         (LINE:453) in method: com.openminis.app.backup.BackupSecrets.Companion.serializer():kotlinx.serialization.KSerializer<com.openminis.app.backup.BackupSecrets>, file: classes23.dex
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
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0014: CONSTRUCTOR (r0v2 'pluginGeneratedSerialDescriptor' kotlinx.serialization.internal.PluginGeneratedSerialDescriptor) = 
                          ("com.openminis.app.backup.BackupSecrets")
                          (wrap com.openminis.app.backup.BackupSecrets$$serializer:0x000d: SGET  A[WRAPPED] com.openminis.app.backup.BackupSecrets$$serializer.INSTANCE com.openminis.app.backup.BackupSecrets$$serializer)
                          (4 int)
                         A[DECLARE_VAR, MD:(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer<?>, int):void (m)] (LINE:453) call: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.<init>(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer, int):void type: CONSTRUCTOR in method: com.openminis.app.backup.BackupSecrets$$serializer.<clinit>():void, file: classes23.dex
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
                        Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.openminis.app.backup.BackupSecrets$$serializer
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
                        com.openminis.app.backup.BackupSecrets$$serializer r0 = com.openminis.app.backup.BackupSecrets$$serializer.INSTANCE
                        kotlinx.serialization.KSerializer r0 = (kotlinx.serialization.KSerializer) r0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupSecrets.Companion.serializer():kotlinx.serialization.KSerializer");
                }
            }

            public /* synthetic */ BackupSecrets(int seen0, int v, List providers, List envVars, List mcpOAuth, SerializationConstructorMarker serializationConstructorMarker) {
                if ((seen0 & 1) == 0) {
                    this.v = 1;
                } else {
                    this.v = v;
                }
                if ((seen0 & 2) == 0) {
                    this.providers = CollectionsKt.emptyList();
                } else {
                    this.providers = providers;
                }
                if ((seen0 & 4) == 0) {
                    this.envVars = CollectionsKt.emptyList();
                } else {
                    this.envVars = envVars;
                }
                if ((seen0 & 8) == 0) {
                    this.mcpOAuth = CollectionsKt.emptyList();
                } else {
                    this.mcpOAuth = mcpOAuth;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$app_githubDebug(BackupSecrets self, CompositeEncoder output, SerialDescriptor serialDesc) {
                KSerializer<Object>[] kSerializerArr = $childSerializers;
                if (output.shouldEncodeElementDefault(serialDesc, 0) || self.v != 1) {
                    output.encodeIntElement(serialDesc, 0, self.v);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.providers, CollectionsKt.emptyList())) {
                    output.encodeSerializableElement(serialDesc, 1, kSerializerArr[1], self.providers);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.envVars, CollectionsKt.emptyList())) {
                    output.encodeSerializableElement(serialDesc, 2, kSerializerArr[2], self.envVars);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.mcpOAuth, CollectionsKt.emptyList())) {
                    output.encodeSerializableElement(serialDesc, 3, kSerializerArr[3], self.mcpOAuth);
                }
            }

            public BackupSecrets(int v, List<ProviderSecret> providers, List<EnvVarSecret> envVars, List<MCPOAuthSecret> mcpOAuth) {
                Intrinsics.checkNotNullParameter(providers, "providers");
                Intrinsics.checkNotNullParameter(envVars, "envVars");
                Intrinsics.checkNotNullParameter(mcpOAuth, "mcpOAuth");
                this.v = v;
                this.providers = providers;
                this.envVars = envVars;
                this.mcpOAuth = mcpOAuth;
            }

            public /* synthetic */ BackupSecrets(int i, List list, List list2, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? CollectionsKt.emptyList() : list, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 8) != 0 ? CollectionsKt.emptyList() : list3);
            }

            public final int getV() {
                return this.v;
            }

            public final List<ProviderSecret> getProviders() {
                return this.providers;
            }

            public final List<EnvVarSecret> getEnvVars() {
                return this.envVars;
            }

            /* JADX INFO: compiled from: BackupFormat.kt */
            @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000234Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fBk\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020\u001c2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000eHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J%\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0001¢\u0006\u0002\b2R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001d¨\u00065"}, d2 = {"Lcom/openminis/app/backup/BackupSecrets$ProviderSecret;", "", "instanceId", "", "label", "providerType", "apiKey", "manualOAuthToken", "oauthToken", "oauthEmail", "oauthGcpProject", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getInstanceId", "()Ljava/lang/String;", "getLabel", "getProviderType", "getApiKey", "getManualOAuthToken", "getOauthToken", "getOauthEmail", "getOauthGcpProject", "isEmpty", "", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Serializable
            public static final /* data */ class ProviderSecret {
                public static final int $stable = 0;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final String apiKey;
                private final String instanceId;
                private final String label;
                private final String manualOAuthToken;
                private final String oauthEmail;
                private final String oauthGcpProject;
                private final String oauthToken;
                private final String providerType;

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getInstanceId() {
                    return this.instanceId;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getLabel() {
                    return this.label;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getProviderType() {
                    return this.providerType;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getApiKey() {
                    return this.apiKey;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getManualOAuthToken() {
                    return this.manualOAuthToken;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getOauthToken() {
                    return this.oauthToken;
                }

                /* JADX INFO: renamed from: component7, reason: from getter */
                public final String getOauthEmail() {
                    return this.oauthEmail;
                }

                /* JADX INFO: renamed from: component8, reason: from getter */
                public final String getOauthGcpProject() {
                    return this.oauthGcpProject;
                }

                public final ProviderSecret copy(String instanceId, String label, String providerType, String apiKey, String manualOAuthToken, String oauthToken, String oauthEmail, String oauthGcpProject) {
                    Intrinsics.checkNotNullParameter(instanceId, "instanceId");
                    return new ProviderSecret(instanceId, label, providerType, apiKey, manualOAuthToken, oauthToken, oauthEmail, oauthGcpProject);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ProviderSecret)) {
                        return false;
                    }
                    ProviderSecret providerSecret = (ProviderSecret) other;
                    return Intrinsics.areEqual(this.instanceId, providerSecret.instanceId) && Intrinsics.areEqual(this.label, providerSecret.label) && Intrinsics.areEqual(this.providerType, providerSecret.providerType) && Intrinsics.areEqual(this.apiKey, providerSecret.apiKey) && Intrinsics.areEqual(this.manualOAuthToken, providerSecret.manualOAuthToken) && Intrinsics.areEqual(this.oauthToken, providerSecret.oauthToken) && Intrinsics.areEqual(this.oauthEmail, providerSecret.oauthEmail) && Intrinsics.areEqual(this.oauthGcpProject, providerSecret.oauthGcpProject);
                }

                public int hashCode() {
                    return (((((((((((((this.instanceId.hashCode() * 31) + (this.label == null ? 0 : this.label.hashCode())) * 31) + (this.providerType == null ? 0 : this.providerType.hashCode())) * 31) + (this.apiKey == null ? 0 : this.apiKey.hashCode())) * 31) + (this.manualOAuthToken == null ? 0 : this.manualOAuthToken.hashCode())) * 31) + (this.oauthToken == null ? 0 : this.oauthToken.hashCode())) * 31) + (this.oauthEmail == null ? 0 : this.oauthEmail.hashCode())) * 31) + (this.oauthGcpProject != null ? this.oauthGcpProject.hashCode() : 0);
                }

                public String toString() {
                    return "ProviderSecret(instanceId=" + this.instanceId + ", label=" + this.label + ", providerType=" + this.providerType + ", apiKey=" + this.apiKey + ", manualOAuthToken=" + this.manualOAuthToken + ", oauthToken=" + this.oauthToken + ", oauthEmail=" + this.oauthEmail + ", oauthGcpProject=" + this.oauthGcpProject + ")";
                }

                /* JADX INFO: compiled from: BackupFormat.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupSecrets$ProviderSecret$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupSecrets$ProviderSecret;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer<ProviderSecret> serializer() {
                        return BackupSecrets$ProviderSecret$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ ProviderSecret(int seen0, String instanceId, String label, String providerType, String apiKey, String manualOAuthToken, String oauthToken, String oauthEmail, String oauthGcpProject, SerializationConstructorMarker serializationConstructorMarker) {
                    if (1 != (seen0 & 1)) {
                        PluginExceptionsKt.throwMissingFieldException(seen0, 1, BackupSecrets$ProviderSecret$$serializer.INSTANCE.getDescriptor());
                    }
                    this.instanceId = instanceId;
                    if ((seen0 & 2) == 0) {
                        this.label = null;
                    } else {
                        this.label = label;
                    }
                    if ((seen0 & 4) == 0) {
                        this.providerType = null;
                    } else {
                        this.providerType = providerType;
                    }
                    if ((seen0 & 8) == 0) {
                        this.apiKey = null;
                    } else {
                        this.apiKey = apiKey;
                    }
                    if ((seen0 & 16) == 0) {
                        this.manualOAuthToken = null;
                    } else {
                        this.manualOAuthToken = manualOAuthToken;
                    }
                    if ((seen0 & 32) == 0) {
                        this.oauthToken = null;
                    } else {
                        this.oauthToken = oauthToken;
                    }
                    if ((seen0 & 64) == 0) {
                        this.oauthEmail = null;
                    } else {
                        this.oauthEmail = oauthEmail;
                    }
                    if ((seen0 & 128) == 0) {
                        this.oauthGcpProject = null;
                    } else {
                        this.oauthGcpProject = oauthGcpProject;
                    }
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$app_githubDebug(ProviderSecret self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    output.encodeStringElement(serialDesc, 0, self.instanceId);
                    if (output.shouldEncodeElementDefault(serialDesc, 1) || self.label != null) {
                        output.encodeNullableSerializableElement(serialDesc, 1, StringSerializer.INSTANCE, self.label);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 2) || self.providerType != null) {
                        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.providerType);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 3) || self.apiKey != null) {
                        output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.apiKey);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 4) || self.manualOAuthToken != null) {
                        output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.manualOAuthToken);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 5) || self.oauthToken != null) {
                        output.encodeNullableSerializableElement(serialDesc, 5, StringSerializer.INSTANCE, self.oauthToken);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 6) || self.oauthEmail != null) {
                        output.encodeNullableSerializableElement(serialDesc, 6, StringSerializer.INSTANCE, self.oauthEmail);
                    }
                    if (output.shouldEncodeElementDefault(serialDesc, 7) || self.oauthGcpProject != null) {
                        output.encodeNullableSerializableElement(serialDesc, 7, StringSerializer.INSTANCE, self.oauthGcpProject);
                    }
                }

                public ProviderSecret(String instanceId, String label, String providerType, String apiKey, String manualOAuthToken, String oauthToken, String oauthEmail, String oauthGcpProject) {
                    Intrinsics.checkNotNullParameter(instanceId, "instanceId");
                    this.instanceId = instanceId;
                    this.label = label;
                    this.providerType = providerType;
                    this.apiKey = apiKey;
                    this.manualOAuthToken = manualOAuthToken;
                    this.oauthToken = oauthToken;
                    this.oauthEmail = oauthEmail;
                    this.oauthGcpProject = oauthGcpProject;
                }

                public /* synthetic */ ProviderSecret(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) == 0 ? str8 : null);
                }

                public final String getInstanceId() {
                    return this.instanceId;
                }

                public final String getLabel() {
                    return this.label;
                }

                public final String getProviderType() {
                    return this.providerType;
                }

                public final String getApiKey() {
                    return this.apiKey;
                }

                public final String getManualOAuthToken() {
                    return this.manualOAuthToken;
                }

                public final String getOauthToken() {
                    return this.oauthToken;
                }

                public final String getOauthEmail() {
                    return this.oauthEmail;
                }

                public final String getOauthGcpProject() {
                    return this.oauthGcpProject;
                }

                public final boolean isEmpty() {
                    return this.apiKey == null && this.manualOAuthToken == null && this.oauthToken == null && this.oauthEmail == null && this.oauthGcpProject == null;
                }
            }

            public final List<MCPOAuthSecret> getMcpOAuth() {
                return this.mcpOAuth;
            }

            /* JADX INFO: compiled from: BackupFormat.kt */
            @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0002\u001f B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\u000bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\bHÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J%\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\b\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006!"}, d2 = {"Lcom/openminis/app/backup/BackupSecrets$EnvVarSecret;", "", HintConstants.AUTOFILL_HINT_NAME, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Serializable
            public static final /* data */ class EnvVarSecret {
                public static final int $stable = 0;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final String name;
                private final String value;

                public static /* synthetic */ EnvVarSecret copy$default(EnvVarSecret envVarSecret, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = envVarSecret.name;
                    }
                    if ((i & 2) != 0) {
                        str2 = envVarSecret.value;
                    }
                    return envVarSecret.copy(str, str2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getName() {
                    return this.name;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getValue() {
                    return this.value;
                }

                public final EnvVarSecret copy(String name, String value) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(value, "value");
                    return new EnvVarSecret(name, value);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof EnvVarSecret)) {
                        return false;
                    }
                    EnvVarSecret envVarSecret = (EnvVarSecret) other;
                    return Intrinsics.areEqual(this.name, envVarSecret.name) && Intrinsics.areEqual(this.value, envVarSecret.value);
                }

                public int hashCode() {
                    return (this.name.hashCode() * 31) + this.value.hashCode();
                }

                public String toString() {
                    return "EnvVarSecret(name=" + this.name + ", value=" + this.value + ")";
                }

                /* JADX INFO: compiled from: BackupFormat.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupSecrets$EnvVarSecret$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupSecrets$EnvVarSecret;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer<EnvVarSecret> serializer() {
                        return BackupSecrets$EnvVarSecret$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ EnvVarSecret(int seen0, String name, String value, SerializationConstructorMarker serializationConstructorMarker) {
                    if (3 != (seen0 & 3)) {
                        PluginExceptionsKt.throwMissingFieldException(seen0, 3, BackupSecrets$EnvVarSecret$$serializer.INSTANCE.getDescriptor());
                    }
                    this.name = name;
                    this.value = value;
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$app_githubDebug(EnvVarSecret self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    output.encodeStringElement(serialDesc, 0, self.name);
                    output.encodeStringElement(serialDesc, 1, self.value);
                }

                public EnvVarSecret(String name, String value) {
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.name = name;
                    this.value = value;
                }

                public final String getName() {
                    return this.name;
                }

                public final String getValue() {
                    return this.value;
                }
            }

            /* JADX INFO: compiled from: BackupFormat.kt */
            @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\"#B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\fJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J%\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0001¢\u0006\u0002\b!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006$"}, d2 = {"Lcom/openminis/app/backup/BackupSecrets$MCPOAuthSecret;", "", "serverId", "", HelperHandoff.KEY_TOKEN, "clientSecret", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getServerId", "()Ljava/lang/String;", "getToken", "getClientSecret", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
            @Serializable
            public static final /* data */ class MCPOAuthSecret {
                public static final int $stable = 0;

                /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
                public static final Companion INSTANCE = new Companion(null);
                private final String clientSecret;
                private final String serverId;
                private final String token;

                public static /* synthetic */ MCPOAuthSecret copy$default(MCPOAuthSecret mCPOAuthSecret, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = mCPOAuthSecret.serverId;
                    }
                    if ((i & 2) != 0) {
                        str2 = mCPOAuthSecret.token;
                    }
                    if ((i & 4) != 0) {
                        str3 = mCPOAuthSecret.clientSecret;
                    }
                    return mCPOAuthSecret.copy(str, str2, str3);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getServerId() {
                    return this.serverId;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getToken() {
                    return this.token;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getClientSecret() {
                    return this.clientSecret;
                }

                public final MCPOAuthSecret copy(String serverId, String token, String clientSecret) {
                    Intrinsics.checkNotNullParameter(serverId, "serverId");
                    Intrinsics.checkNotNullParameter(token, "token");
                    return new MCPOAuthSecret(serverId, token, clientSecret);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof MCPOAuthSecret)) {
                        return false;
                    }
                    MCPOAuthSecret mCPOAuthSecret = (MCPOAuthSecret) other;
                    return Intrinsics.areEqual(this.serverId, mCPOAuthSecret.serverId) && Intrinsics.areEqual(this.token, mCPOAuthSecret.token) && Intrinsics.areEqual(this.clientSecret, mCPOAuthSecret.clientSecret);
                }

                public int hashCode() {
                    return (((this.serverId.hashCode() * 31) + this.token.hashCode()) * 31) + (this.clientSecret == null ? 0 : this.clientSecret.hashCode());
                }

                public String toString() {
                    return "MCPOAuthSecret(serverId=" + this.serverId + ", token=" + this.token + ", clientSecret=" + this.clientSecret + ")";
                }

                /* JADX INFO: compiled from: BackupFormat.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupSecrets$MCPOAuthSecret$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupSecrets$MCPOAuthSecret;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Companion {
                    private Companion() {
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    public final KSerializer<MCPOAuthSecret> serializer() {
                        return BackupSecrets$MCPOAuthSecret$$serializer.INSTANCE;
                    }
                }

                public /* synthetic */ MCPOAuthSecret(int seen0, String serverId, String token, String clientSecret, SerializationConstructorMarker serializationConstructorMarker) {
                    if (3 != (seen0 & 3)) {
                        PluginExceptionsKt.throwMissingFieldException(seen0, 3, BackupSecrets$MCPOAuthSecret$$serializer.INSTANCE.getDescriptor());
                    }
                    this.serverId = serverId;
                    this.token = token;
                    if ((seen0 & 4) == 0) {
                        this.clientSecret = null;
                    } else {
                        this.clientSecret = clientSecret;
                    }
                }

                @JvmStatic
                public static final /* synthetic */ void write$Self$app_githubDebug(MCPOAuthSecret self, CompositeEncoder output, SerialDescriptor serialDesc) {
                    output.encodeStringElement(serialDesc, 0, self.serverId);
                    output.encodeStringElement(serialDesc, 1, self.token);
                    if (output.shouldEncodeElementDefault(serialDesc, 2) || self.clientSecret != null) {
                        output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.clientSecret);
                    }
                }

                public MCPOAuthSecret(String serverId, String token, String clientSecret) {
                    Intrinsics.checkNotNullParameter(serverId, "serverId");
                    Intrinsics.checkNotNullParameter(token, "token");
                    this.serverId = serverId;
                    this.token = token;
                    this.clientSecret = clientSecret;
                }

                public /* synthetic */ MCPOAuthSecret(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, (i & 4) != 0 ? null : str3);
                }

                public final String getServerId() {
                    return this.serverId;
                }

                public final String getToken() {
                    return this.token;
                }

                public final String getClientSecret() {
                    return this.clientSecret;
                }
            }
        }
