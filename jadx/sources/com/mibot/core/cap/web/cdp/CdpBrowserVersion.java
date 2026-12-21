package com.mibot.core.cap.web.cdp;

import com.google.common.net.HttpHeaders;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: CdpTransport.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B1\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006+"}, d2 = {"Lcom/mibot/core/cap/web/cdp/CdpBrowserVersion;", "", "browser", "", "protocolVersion", "userAgent", "webSocketDebuggerUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getBrowser$annotations", "()V", "getBrowser", "()Ljava/lang/String;", "getProtocolVersion$annotations", "getProtocolVersion", "getUserAgent$annotations", "getUserAgent", "getWebSocketDebuggerUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class CdpBrowserVersion {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String browser;
    private final String protocolVersion;
    private final String userAgent;
    private final String webSocketDebuggerUrl;

    public CdpBrowserVersion() {
        this((String) null, (String) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ CdpBrowserVersion copy$default(CdpBrowserVersion cdpBrowserVersion, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cdpBrowserVersion.browser;
        }
        if ((i & 2) != 0) {
            str2 = cdpBrowserVersion.protocolVersion;
        }
        if ((i & 4) != 0) {
            str3 = cdpBrowserVersion.userAgent;
        }
        if ((i & 8) != 0) {
            str4 = cdpBrowserVersion.webSocketDebuggerUrl;
        }
        return cdpBrowserVersion.copy(str, str2, str3, str4);
    }

    @SerialName("Browser")
    public static /* synthetic */ void getBrowser$annotations() {
    }

    @SerialName("Protocol-Version")
    public static /* synthetic */ void getProtocolVersion$annotations() {
    }

    @SerialName(HttpHeaders.USER_AGENT)
    public static /* synthetic */ void getUserAgent$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrowser() {
        return this.browser;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProtocolVersion() {
        return this.protocolVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserAgent() {
        return this.userAgent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWebSocketDebuggerUrl() {
        return this.webSocketDebuggerUrl;
    }

    public final CdpBrowserVersion copy(String browser, String protocolVersion, String userAgent, String webSocketDebuggerUrl) {
        Intrinsics.checkNotNullParameter(browser, "browser");
        Intrinsics.checkNotNullParameter(protocolVersion, "protocolVersion");
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        return new CdpBrowserVersion(browser, protocolVersion, userAgent, webSocketDebuggerUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdpBrowserVersion)) {
            return false;
        }
        CdpBrowserVersion cdpBrowserVersion = (CdpBrowserVersion) other;
        return Intrinsics.areEqual(this.browser, cdpBrowserVersion.browser) && Intrinsics.areEqual(this.protocolVersion, cdpBrowserVersion.protocolVersion) && Intrinsics.areEqual(this.userAgent, cdpBrowserVersion.userAgent) && Intrinsics.areEqual(this.webSocketDebuggerUrl, cdpBrowserVersion.webSocketDebuggerUrl);
    }

    public int hashCode() {
        return (((((this.browser.hashCode() * 31) + this.protocolVersion.hashCode()) * 31) + this.userAgent.hashCode()) * 31) + (this.webSocketDebuggerUrl == null ? 0 : this.webSocketDebuggerUrl.hashCode());
    }

    public String toString() {
        return "CdpBrowserVersion(browser=" + this.browser + ", protocolVersion=" + this.protocolVersion + ", userAgent=" + this.userAgent + ", webSocketDebuggerUrl=" + this.webSocketDebuggerUrl + ")";
    }

    /* JADX INFO: compiled from: CdpTransport.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/cap/web/cdp/CdpBrowserVersion$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/cap/web/cdp/CdpBrowserVersion;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<CdpBrowserVersion> serializer() {
            return new GeneratedSerializer<CdpBrowserVersion>() { // from class: com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer
                private static final SerialDescriptor descriptor;

                @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
                public final SerialDescriptor getDescriptor() {
                    return descriptor;
                }

                static {
                    PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.mibot.core.cap.web.cdp.CdpBrowserVersion", 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0004: RETURN 
                          (wrap com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer:0x0002: SGET  A[WRAPPED] (LINE:44) com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer.INSTANCE com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer)
                         (LINE:44) in method: com.mibot.core.cap.web.cdp.CdpBrowserVersion.Companion.serializer():kotlinx.serialization.KSerializer<com.mibot.core.cap.web.cdp.CdpBrowserVersion>, file: classes12.dex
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
                        Caused by: jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0010: CONSTRUCTOR (r0v1 'pluginGeneratedSerialDescriptor' kotlinx.serialization.internal.PluginGeneratedSerialDescriptor) = 
                          ("com.mibot.core.cap.web.cdp.CdpBrowserVersion")
                          (wrap com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer:0x0009: SGET  A[WRAPPED] com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer.INSTANCE com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer)
                          (4 int)
                         A[DECLARE_VAR, MD:(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer<?>, int):void (m)] (LINE:44) call: kotlinx.serialization.internal.PluginGeneratedSerialDescriptor.<init>(java.lang.String, kotlinx.serialization.internal.GeneratedSerializer, int):void type: CONSTRUCTOR in method: com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer.<clinit>():void, file: classes12.dex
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
                        Caused by: jadx.core.utils.exceptions.CodegenException: Anonymous inner class unlimited recursion detected. Convert class to inner: com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer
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
                        com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer r0 = com.mibot.core.cap.web.cdp.CdpBrowserVersion$$serializer.INSTANCE
                        kotlinx.serialization.KSerializer r0 = (kotlinx.serialization.KSerializer) r0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.mibot.core.cap.web.cdp.CdpBrowserVersion.Companion.serializer():kotlinx.serialization.KSerializer");
                }
            }

            public /* synthetic */ CdpBrowserVersion(int seen0, String browser, String protocolVersion, String userAgent, String webSocketDebuggerUrl, SerializationConstructorMarker serializationConstructorMarker) {
                if ((seen0 & 1) == 0) {
                    this.browser = "";
                } else {
                    this.browser = browser;
                }
                if ((seen0 & 2) == 0) {
                    this.protocolVersion = "";
                } else {
                    this.protocolVersion = protocolVersion;
                }
                if ((seen0 & 4) == 0) {
                    this.userAgent = "";
                } else {
                    this.userAgent = userAgent;
                }
                if ((seen0 & 8) == 0) {
                    this.webSocketDebuggerUrl = null;
                } else {
                    this.webSocketDebuggerUrl = webSocketDebuggerUrl;
                }
            }

            @JvmStatic
            public static final /* synthetic */ void write$Self$core(CdpBrowserVersion self, CompositeEncoder output, SerialDescriptor serialDesc) {
                if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.browser, "")) {
                    output.encodeStringElement(serialDesc, 0, self.browser);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.protocolVersion, "")) {
                    output.encodeStringElement(serialDesc, 1, self.protocolVersion);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.userAgent, "")) {
                    output.encodeStringElement(serialDesc, 2, self.userAgent);
                }
                if (output.shouldEncodeElementDefault(serialDesc, 3) || self.webSocketDebuggerUrl != null) {
                    output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.webSocketDebuggerUrl);
                }
            }

            public CdpBrowserVersion(String browser, String protocolVersion, String userAgent, String webSocketDebuggerUrl) {
                Intrinsics.checkNotNullParameter(browser, "browser");
                Intrinsics.checkNotNullParameter(protocolVersion, "protocolVersion");
                Intrinsics.checkNotNullParameter(userAgent, "userAgent");
                this.browser = browser;
                this.protocolVersion = protocolVersion;
                this.userAgent = userAgent;
                this.webSocketDebuggerUrl = webSocketDebuggerUrl;
            }

            public /* synthetic */ CdpBrowserVersion(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : str4);
            }

            public final String getBrowser() {
                return this.browser;
            }

            public final String getProtocolVersion() {
                return this.protocolVersion;
            }

            public final String getUserAgent() {
                return this.userAgent;
            }

            public final String getWebSocketDebuggerUrl() {
                return this.webSocketDebuggerUrl;
            }
        }
