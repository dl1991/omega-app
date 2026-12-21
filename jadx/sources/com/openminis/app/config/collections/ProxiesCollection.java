package com.openminis.app.config.collections;

import com.openminis.app.config.ConfigAccess;
import com.openminis.app.config.ConfigCollection;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.fields.ClosureField;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.NumberUnit;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.config.readable.ReadableLine;
import com.openminis.app.config.readable.RedactedConfigValue;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkSettings;
import com.openminis.app.network.ProxyServer;
import com.openminis.app.ui.chat.SendReturnMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ProxiesCollection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001a\u001a\u00020\u0007H\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0012\u0010#\u001a\u0004\u0018\u00010\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00172\u0006\u0010\u001c\u001a\u00020&H\u0016J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u00172\u0006\u0010 \u001a\u00020\u0007H\u0016J\u0012\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010 \u001a\u00020\u0007H\u0002J$\u0010*\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00072\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0,H\u0002Jf\u0010-\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00070,2\u0018\u00104\u001a\u0014\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020)05H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010!\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\t¨\u00067"}, d2 = {"Lcom/openminis/app/config/collections/ProxiesCollection;", "Lcom/openminis/app/config/ConfigCollection;", "envVars", "Lcom/openminis/app/data/repository/EnvVarRepository;", "<init>", "(Lcom/openminis/app/data/repository/EnvVarRepository;)V", "basePath", "", "getBasePath", "()Ljava/lang/String;", "displayName", "getDisplayName", "description", "getDescription", "risk", "Lcom/openminis/app/config/ConfigRisk;", "getRisk", "()Lcom/openminis/app/config/ConfigRisk;", "addPayloadSchema", "Lcom/openminis/app/config/ConfigSchema;", "getAddPayloadSchema", "()Lcom/openminis/app/config/ConfigSchema;", "childIds", "", "fields", "Lcom/openminis/app/config/ConfigField;", "forId", "add", "payload", "Lcom/openminis/app/config/ConfigValue;", "remove", "", "id", "readableSubjectFormat", "getReadableSubjectFormat", "entityLabel", "readableForAdd", "Lcom/openminis/app/config/readable/ReadableLine;", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "readableForRemove", "proxy", "Lcom/openminis/app/network/ProxyServer;", "mutate", "change", "Lkotlin/Function1;", "stringField", "leaf", "max", "", "readable", "Lcom/openminis/app/config/readable/ConfigReadable;", "get", "set", "Lkotlin/Function2;", "Companion", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ProxiesCollection implements ConfigCollection {
    private final EnvVarRepository envVars;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ProxiesCollection(EnvVarRepository envVars) {
        Intrinsics.checkNotNullParameter(envVars, "envVars");
        this.envVars = envVars;
    }

    public boolean getAddable() {
        return ConfigCollection.DefaultImpls.getAddable(this);
    }

    public boolean getRemovable() {
        return ConfigCollection.DefaultImpls.getRemovable(this);
    }

    public String getBasePath() {
        return "proxies";
    }

    public String getDisplayName() {
        return "Proxies";
    }

    public String getDescription() {
        return "Upstream HTTP, HTTPS or SOCKS5 proxies (Settings › Network › Proxies). Use one as a route with proxy:<id> in network.defaultRoute, network.routes.<scope> or providers.<id>.networkRoute. Removing a proxy sends routes that used it back to direct / default.";
    }

    public ConfigRisk getRisk() {
        return ConfigRisk.SENSITIVE;
    }

    public ConfigSchema getAddPayloadSchema() {
        return ConfigSchema.Json.INSTANCE;
    }

    public List<String> childIds() {
        Iterable $this$map$iv = ((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getProxies();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProxyServer it = (ProxyServer) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        return (List) destination$iv$iv;
    }

    public List<ConfigField> fields(final String forId) {
        Intrinsics.checkNotNullParameter(forId, "forId");
        return proxy(forId) == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new ConfigField[]{stringField(forId, "name", "Name", "Shown in route pickers; empty = host:port.", 100, new ConfigReadable(new ConfigValueFormatter.Text(0, "(empty)", 1, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$1((ProxyServer) obj);
            }
        }, new Function2() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda17
            public final Object invoke(Object obj, Object obj2) {
                return ProxiesCollection.fields$lambda$2((ProxyServer) obj, (String) obj2);
            }
        }), new ClosureField("proxies." + forId + ".type", "Type", "socks5, http or https.", new ConfigSchema.StrEnum(ProxyServer.Companion.getKINDS()), (ConfigAccess) null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.EnumLabels(MapsKt.mapOf(new Pair[]{TuplesKt.to("socks5", "SOCKS5"), TuplesKt.to("http", "HTTP"), TuplesKt.to("https", "HTTPS")})), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda18
            public final Object invoke() {
                return ProxiesCollection.fields$lambda$4(this.f$0, forId);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda19
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$6(this.f$0, forId, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3152, (DefaultConstructorMarker) null), stringField(forId, "host", "Server", "Proxy host name or IP address.", 253, new ConfigReadable(new ConfigValueFormatter.Text(0, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda20
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$7((ProxyServer) obj);
            }
        }, new Function2() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda21
            public final Object invoke(Object obj, Object obj2) {
                return ProxiesCollection.fields$lambda$8((ProxyServer) obj, (String) obj2);
            }
        }), new ClosureField("proxies." + forId + ".port", "Port", "1-65535.", new ConfigSchema.Int(1, 65535), (ConfigAccess) null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Number((NumberUnit) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda1
            public final Object invoke() {
                return ProxiesCollection.fields$lambda$10(this.f$0, forId);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$12(this.f$0, forId, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3152, (DefaultConstructorMarker) null), stringField(forId, "username", "Username", "Empty = no authentication.", 256, new ConfigReadable(new ConfigValueFormatter.Text(0, "(empty)", 1, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$13((ProxyServer) obj);
            }
        }, new Function2() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda4
            public final Object invoke(Object obj, Object obj2) {
                return ProxiesCollection.fields$lambda$14((ProxyServer) obj, (String) obj2);
            }
        }), new ClosureField("proxies." + forId + ".password", "Password", "Write-only. The proxy password (or a `$$ENV_VAR` reference); empty clears it. Kept in the encrypted store; cannot be read back.", new ConfigSchema.Str(1000, (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.SENSITIVE, false, new ConfigReadable(ConfigValueFormatter.Secret.INSTANCE, (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda11
            public final Object invoke() {
                return ProxiesCollection.fields$lambda$15();
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda14
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$16(this.f$0, forId, (ConfigValue) obj);
            }
        }, (Function1) null, (Function1) null, 3088, (DefaultConstructorMarker) null), new ClosureField("proxies." + forId + ".bypass", "Bypass Hosts", "Hosts that connect directly instead of through this proxy: exact host, *.example.com (also matches subdomains), CIDR or IP. Accepts a JSON array or one comma/newline-separated list; .append/.remove take one entry. Local addresses always bypass the proxy.", new ConfigSchema.Array(new ConfigSchema.Str(253, (String) null, 2, (DefaultConstructorMarker) null)), (ConfigAccess) null, ConfigRisk.NORMAL, false, new ConfigReadable(new ConfigValueFormatter.StringList(false, (Map) null, (Function1) null, 6, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda15
            public final Object invoke() {
                return ProxiesCollection.fields$lambda$19(this.f$0, forId);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda16
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$22(this.f$0, forId, (ConfigValue) obj);
            }
        }, new AnonymousClass15(INSTANCE), (Function1) null, 2128, (DefaultConstructorMarker) null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fields$lambda$1(ProxyServer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProxyServer fields$lambda$2(ProxyServer p, String s) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(s, "s");
        return ProxyServer.copy$default(p, (String) null, s, (String) null, (String) null, 0, (String) null, (List) null, 125, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue fields$lambda$4(ProxiesCollection this$0, String $id) {
        ProxyServer it = this$0.proxy($id);
        return it != null ? new ConfigValue.Str(it.getKind()) : ConfigValue.Null.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit fields$lambda$6(ProxiesCollection this$0, String $id, final ConfigValue v) throws ConfigError.UnknownPath {
        Intrinsics.checkNotNullParameter(v, "v");
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$6$lambda$5(v, (ProxyServer) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProxyServer fields$lambda$6$lambda$5(ConfigValue $v, ProxyServer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Str");
        return ProxyServer.copy$default(it, (String) null, (String) null, ((ConfigValue.Str) $v).getValue(), (String) null, 0, (String) null, (List) null, 123, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fields$lambda$7(ProxyServer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getHost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProxyServer fields$lambda$8(ProxyServer p, String s) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(s, "s");
        return ProxyServer.copy$default(p, (String) null, (String) null, (String) null, s, 0, (String) null, (List) null, 119, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue fields$lambda$10(ProxiesCollection this$0, String $id) {
        ProxyServer it = this$0.proxy($id);
        return it != null ? new ConfigValue.Int(it.getPort()) : ConfigValue.Null.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit fields$lambda$12(ProxiesCollection this$0, String $id, final ConfigValue v) throws ConfigError.UnknownPath {
        Intrinsics.checkNotNullParameter(v, "v");
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda13
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$12$lambda$11(v, (ProxyServer) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProxyServer fields$lambda$12$lambda$11(ConfigValue $v, ProxyServer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Int");
        return ProxyServer.copy$default(it, (String) null, (String) null, (String) null, (String) null, ((ConfigValue.Int) $v).getValue(), (String) null, (List) null, 111, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fields$lambda$13(ProxyServer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUsername();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProxyServer fields$lambda$14(ProxyServer p, String s) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(s, "s");
        return ProxyServer.copy$default(p, (String) null, (String) null, (String) null, (String) null, 0, s, (List) null, 95, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    public static final ConfigValue fields$lambda$15() throws ConfigError.PermissionDenied {
        throw new ConfigError.PermissionDenied("Proxy passwords are kept encrypted and never exposed to omega-config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit fields$lambda$16(ProxiesCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath {
        Intrinsics.checkNotNullParameter(v, "v");
        String raw = ((ConfigValue.Str) v).getValue();
        ProxyServer p = this$0.proxy($id);
        if (p == null) {
            throw new ConfigError.UnknownPath("proxies." + $id);
        }
        NetworkHub.INSTANCE.saveProxy(p, raw.length() == 0 ? "" : ProvidersCollectionKt.resolveEnvReference(this$0.envVars, raw, "password"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue fields$lambda$19(ProxiesCollection this$0, String $id) {
        ProxyServer p = this$0.proxy($id);
        if (p == null) {
            return ConfigValue.Null.INSTANCE;
        }
        Iterable $this$map$iv = p.getBypass();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(new ConfigValue.Str(it));
        }
        return new ConfigValue.Arr((List) destination$iv$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit fields$lambda$22(ProxiesCollection this$0, String $id, ConfigValue v) throws ConfigError.UnknownPath {
        Intrinsics.checkNotNullParameter(v, "v");
        Iterable $this$mapNotNull$iv = ((ConfigValue.Arr) v).getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ConfigValue.Str str = (ConfigValue) element$iv$iv$iv;
            ConfigValue.Str str2 = str instanceof ConfigValue.Str ? str : null;
            String value = str2 != null ? str2.getValue() : null;
            if (value != null) {
                destination$iv$iv.add(value);
            }
        }
        final List list = (List) destination$iv$iv;
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return ProxiesCollection.fields$lambda$22$lambda$21(list, (ProxyServer) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProxyServer fields$lambda$22$lambda$21(List $list, ProxyServer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ProxyServer.copy$default(it, (String) null, (String) null, (String) null, (String) null, 0, (String) null, $list, 63, (Object) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.config.collections.ProxiesCollection$fields$15, reason: invalid class name */
    /* JADX INFO: compiled from: ProxiesCollection.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements Function1<ConfigValue, ConfigValue> {
        AnonymousClass15(Object obj) {
            super(1, obj, Companion.class, "normalizeBypass", "normalizeBypass$app_githubDebug(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/ConfigValue;", 0);
        }

        public final ConfigValue invoke(ConfigValue p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((Companion) this.receiver).normalizeBypass$app_githubDebug(p0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    public String add(ConfigValue payload) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        String value;
        String it;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ProxyServer p = INSTANCE.proxyFromPayload$app_githubDebug(payload);
        Object obj = ((ConfigValue.Obj) payload).getValue().get("password");
        String strResolveEnvReference = null;
        ConfigValue.Str str = obj instanceof ConfigValue.Str ? (ConfigValue.Str) obj : null;
        if (str != null && (value = str.getValue()) != null && (it = StringsKt.trim(value).toString()) != null) {
            strResolveEnvReference = ProvidersCollectionKt.resolveEnvReference(this.envVars, it, "password");
        }
        String password = strResolveEnvReference;
        NetworkHub.INSTANCE.saveProxy(p, password);
        return p.getId();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public void remove(String id) throws ConfigError.UnknownPath {
        Intrinsics.checkNotNullParameter(id, "id");
        if (proxy(id) == null) {
            throw new ConfigError.UnknownPath("proxies." + id);
        }
        NetworkHub.INSTANCE.deleteProxy(id);
    }

    public String getReadableSubjectFormat() {
        return "Proxy “%1$@” – %2$@";
    }

    public String entityLabel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ProxyServer proxyServerProxy = proxy(id);
        if (proxyServerProxy != null) {
            return proxyServerProxy.getDisplayName();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    public List<ReadableLine> readableForAdd(RedactedConfigValue payload) {
        Map d;
        String lowerCase;
        Intrinsics.checkNotNullParameter(payload, "payload");
        ConfigValue.Obj value = payload.getValue();
        ConfigValue.Obj obj = value instanceof ConfigValue.Obj ? value : null;
        if (obj == null || (d = obj.getValue()) == null) {
            return CollectionsKt.emptyList();
        }
        Object obj2 = d.get("port");
        ConfigValue.Int r1 = obj2 instanceof ConfigValue.Int ? (ConfigValue.Int) obj2 : null;
        String port = r1 != null ? Integer.valueOf(r1.getValue()).toString() : null;
        if (port == null) {
            port = "";
        }
        ProxyServer.Companion companion = ProxyServer.Companion;
        String str = readableForAdd$text(d, "type");
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "socks5";
            }
        } else {
            lowerCase = "socks5";
        }
        String kind = companion.kindLabel(lowerCase);
        String str2 = "?";
        if (port.length() == 0) {
            String str3 = readableForAdd$text(d, "host");
            if (str3 != null) {
                str2 = str3;
            }
        } else {
            String str4 = readableForAdd$text(d, "host");
            str2 = (str4 != null ? str4 : "?") + ":" + port;
        }
        String server = str2;
        ReadableLine[] readableLineArr = new ReadableLine[1];
        ReadableArg.Text[] textArr = new ReadableArg.Text[2];
        textArr[0] = new ReadableArg.Text(kind);
        String str5 = readableForAdd$text(d, "name");
        if (str5 == null) {
            str5 = server;
        }
        textArr[1] = new ReadableArg.Text(str5);
        readableLineArr[0] = new ReadableLine("Add %1$@ proxy %2$@", CollectionsKt.listOf(textArr));
        List<ReadableLine> listMutableListOf = CollectionsKt.mutableListOf(readableLineArr);
        if (readableForAdd$text(d, "password") != null) {
            listMutableListOf.add(new ReadableLine("Password provided (value hidden)", (List) null, 2, (DefaultConstructorMarker) null));
        }
        return listMutableListOf;
    }

    private static final String readableForAdd$text(Map<String, ? extends ConfigValue> map, String key) {
        String it;
        ConfigValue.Str str = map.get(key);
        ConfigValue.Str str2 = str instanceof ConfigValue.Str ? str : null;
        if (str2 == null || (it = str2.getValue()) == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }

    public List<ReadableLine> readableForRemove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ProxyServer p = proxy(id);
        return p == null ? CollectionsKt.emptyList() : CollectionsKt.listOf(new ReadableLine("Delete proxy “%@”; routes that used it connect directly", CollectionsKt.listOf(new ReadableArg.Text(p.getDisplayName()))));
    }

    private final ProxyServer proxy(String id) {
        Object element$iv;
        Iterable $this$firstOrNull$iv = ((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getProxies();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ProxyServer it2 = (ProxyServer) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ProxyServer) element$iv;
            }
        }
        element$iv = null;
        return (ProxyServer) element$iv;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    private final void mutate(String id, Function1<? super ProxyServer, ProxyServer> change) throws ConfigError.UnknownPath {
        ProxyServer p = proxy(id);
        if (p == null) {
            throw new ConfigError.UnknownPath("proxies." + id);
        }
        NetworkHub.INSTANCE.saveProxy((ProxyServer) change.invoke(p), (String) null);
    }

    private final ConfigField stringField(final String id, final String leaf, String displayName, String description, int max, ConfigReadable readable, final Function1<? super ProxyServer, String> get, final Function2<? super ProxyServer, ? super String, ProxyServer> set) {
        return new ClosureField("proxies." + id + "." + leaf, displayName, description, new ConfigSchema.Str(Integer.valueOf(max), (String) null, 2, (DefaultConstructorMarker) null), (ConfigAccess) null, ConfigRisk.SENSITIVE, false, readable, new Function0() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda6
            public final Object invoke() {
                return ProxiesCollection.stringField$lambda$27(this.f$0, id, get);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return ProxiesCollection.stringField$lambda$29(this.f$0, id, set, (ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return ProxiesCollection.stringField$lambda$30((ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return ProxiesCollection.stringField$lambda$31(leaf, (ConfigValue) obj);
            }
        }, 80, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue stringField$lambda$27(ProxiesCollection this$0, String $id, Function1 $get) {
        ProxyServer it = this$0.proxy($id);
        return it != null ? new ConfigValue.Str((String) $get.invoke(it)) : ConfigValue.Null.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$UnknownPath */
    public static final Unit stringField$lambda$29(ProxiesCollection this$0, String $id, final Function2 $set, final ConfigValue v) throws ConfigError.UnknownPath {
        Intrinsics.checkNotNullParameter(v, "v");
        this$0.mutate($id, new Function1() { // from class: com.openminis.app.config.collections.ProxiesCollection$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return ProxiesCollection.stringField$lambda$29$lambda$28($set, v, (ProxyServer) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProxyServer stringField$lambda$29$lambda$28(Function2 $set, ConfigValue $v, ProxyServer p) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Str");
        return (ProxyServer) $set.invoke(p, ((ConfigValue.Str) $v).getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue stringField$lambda$30(ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return v instanceof ConfigValue.Str ? new ConfigValue.Str(StringsKt.trim(((ConfigValue.Str) v).getValue()).toString()) : v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    public static final Unit stringField$lambda$31(String $leaf, ConfigValue v) throws ConfigError.InvalidValue {
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual($leaf, "host")) {
            ConfigValue.Str str = v instanceof ConfigValue.Str ? (ConfigValue.Str) v : null;
            String value = str != null ? str.getValue() : null;
            if (value == null || value.length() == 0) {
                throw new ConfigError.InvalidValue("host cannot be empty");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: ProxiesCollection.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/config/collections/ProxiesCollection$Companion;", "", "<init>", "()V", "proxyFromPayload", "Lcom/openminis/app/network/ProxyServer;", "payload", "Lcom/openminis/app/config/ConfigValue;", "proxyFromPayload$app_githubDebug", "normalizeBypass", "v", "normalizeBypass$app_githubDebug", "splitList", "", "", "s", "app_githubDebug"}, k = SendReturnMode.PREF_SEND, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
        /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
        /* JADX WARN: Code duplicated, block: B:18:0x0045  */
        public final ProxyServer proxyFromPayload$app_githubDebug(ConfigValue payload) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
            Map d;
            String it;
            int port;
            List<String> listEmptyList;
            String value;
            Intrinsics.checkNotNullParameter(payload, "payload");
            ConfigValue.Obj obj = payload instanceof ConfigValue.Obj ? (ConfigValue.Obj) payload : null;
            if (obj == null || (d = obj.getValue()) == null) {
                throw new ConfigError.TypeMismatch("object, e.g. {\"type\":\"socks5\",\"host\":\"10.0.0.2\",\"port\":1080}");
            }
            String strProxyFromPayload$string = proxyFromPayload$string(d, "type");
            if (strProxyFromPayload$string != null) {
                it = strProxyFromPayload$string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(it, "toLowerCase(...)");
                if (it == null) {
                    it = "socks5";
                } else if (!ProxyServer.Companion.getKINDS().contains(it)) {
                    throw new ConfigError.InvalidValue("type must be one of: socks5, http, https");
                }
            } else {
                it = "socks5";
            }
            String it2 = proxyFromPayload$string(d, "host");
            if (it2 != null) {
                String host = it2.length() > 0 ? it2 : null;
                if (host != null) {
                    ConfigValue.Int r4 = (ConfigValue) d.get("port");
                    if (r4 == null || Intrinsics.areEqual(r4, ConfigValue.Null.INSTANCE)) {
                        port = ProxyServer.Companion.defaultPort(it);
                    } else {
                        if (!(r4 instanceof ConfigValue.Int)) {
                            throw new ConfigError.InvalidValue("port must be an integer 1-65535");
                        }
                        Integer numValueOf = Integer.valueOf(r4.getValue());
                        int it3 = numValueOf.intValue();
                        int it4 = (1 > it3 || it3 >= 65536) ? 0 : 1;
                        if (it4 == 0) {
                            numValueOf = null;
                        }
                        if (numValueOf == null) {
                            throw new ConfigError.InvalidValue("port must be an integer 1-65535");
                        }
                        port = numValueOf.intValue();
                    }
                    ConfigValue.Str str = (ConfigValue) d.get("bypass");
                    if (str == null || Intrinsics.areEqual(str, ConfigValue.Null.INSTANCE)) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else if (str instanceof ConfigValue.Str) {
                        listEmptyList = splitList(str.getValue());
                    } else {
                        if (!(str instanceof ConfigValue.Arr)) {
                            throw new ConfigError.InvalidValue("bypass must be an array of strings or a comma-separated string");
                        }
                        Iterable $this$mapNotNull$iv = ((ConfigValue.Arr) str).getValue();
                        Collection destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                            ConfigValue.Str str2 = (ConfigValue) element$iv$iv$iv;
                            ConfigValue.Str str3 = str2 instanceof ConfigValue.Str ? str2 : null;
                            String string = (str3 == null || (value = str3.getValue()) == null) ? null : StringsKt.trim(value).toString();
                            if (string != null) {
                                destination$iv$iv.add(string);
                            }
                        }
                        Iterable $this$filter$iv = (List) destination$iv$iv;
                        Collection destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            String it5 = (String) element$iv$iv;
                            if (it5.length() > 0) {
                                destination$iv$iv2.add(element$iv$iv);
                            }
                        }
                        listEmptyList = (List) destination$iv$iv2;
                    }
                    String strProxyFromPayload$string2 = proxyFromPayload$string(d, "name");
                    String str4 = strProxyFromPayload$string2 == null ? "" : strProxyFromPayload$string2;
                    String strProxyFromPayload$string3 = proxyFromPayload$string(d, "username");
                    return new ProxyServer((String) null, str4, it, host, port, strProxyFromPayload$string3 == null ? "" : strProxyFromPayload$string3, listEmptyList, 1, (DefaultConstructorMarker) null);
                }
            }
            throw new ConfigError.InvalidValue("host is required");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
        private static final String proxyFromPayload$string(Map<String, ? extends ConfigValue> map, String key) throws ConfigError.InvalidValue {
            ConfigValue.Str str = (ConfigValue) map.get(key);
            if (str == null || Intrinsics.areEqual(str, ConfigValue.Null.INSTANCE)) {
                return null;
            }
            if (str instanceof ConfigValue.Str) {
                return StringsKt.trim(str.getValue()).toString();
            }
            throw new ConfigError.InvalidValue(key + " must be a string");
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
        public final ConfigValue normalizeBypass$app_githubDebug(ConfigValue v) throws ConfigError.TypeMismatch {
            String value;
            String string;
            Intrinsics.checkNotNullParameter(v, "v");
            if (!(v instanceof ConfigValue.Str)) {
                if (v instanceof ConfigValue.Arr) {
                    Iterable $this$map$iv = ((ConfigValue.Arr) v).getValue();
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ConfigValue.Str str = (ConfigValue) item$iv$iv;
                        ConfigValue.Str str2 = str instanceof ConfigValue.Str ? str : null;
                        if (str2 == null || (value = str2.getValue()) == null || (string = StringsKt.trim(value).toString()) == null) {
                            throw new ConfigError.TypeMismatch("string");
                        }
                        destination$iv$iv.add(new ConfigValue.Str(string));
                    }
                    Iterable $this$filter$iv = (List) destination$iv$iv;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        ConfigValue.Str it = (ConfigValue.Str) element$iv$iv;
                        if (it.getValue().length() > 0) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    return new ConfigValue.Arr((List) destination$iv$iv2);
                }
                throw new ConfigError.TypeMismatch("array of strings, or a comma/newline-separated string");
            }
            Iterable $this$map$iv2 = splitList(((ConfigValue.Str) v).getValue());
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                String it2 = (String) item$iv$iv2;
                destination$iv$iv3.add(new ConfigValue.Str(it2));
            }
            return new ConfigValue.Arr((List) destination$iv$iv3);
        }

        private final List<String> splitList(String s) {
            Iterable $this$map$iv = StringsKt.split$default(s, new char[]{',', '\n'}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String it = (String) item$iv$iv;
                destination$iv$iv.add(StringsKt.trim(it).toString());
            }
            Iterable $this$filter$iv = (List) destination$iv$iv;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it2 = (String) element$iv$iv;
                if (it2.length() > 0) {
                    destination$iv$iv2.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv2;
        }
    }
}
