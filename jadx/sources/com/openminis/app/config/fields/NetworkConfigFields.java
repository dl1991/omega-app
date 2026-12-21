package com.openminis.app.config.fields;

import com.mibot.cap.phone.a11y.WheelDriver;
import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.collections.ProvidersCollectionKt;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.ReadableArg;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.network.NetworkHub;
import com.openminis.app.network.NetworkScope;
import com.openminis.app.network.NetworkSettings;
import com.openminis.app.network.ProxyServer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetworkConfigFields.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005H\u0002R\u0018\u0010\r\u001a\u00020\u000e*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u00020\u000e*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/config/fields/NetworkConfigFields;", "", "<init>", "()V", "build", "", "Lcom/openminis/app/config/ConfigField;", "envVars", "Lcom/openminis/app/data/repository/EnvVarRepository;", "routing", "tailscale", "proxies", "Lcom/openminis/app/network/ProxyServer;", "configDisplayName", "", "Lcom/openminis/app/network/NetworkScope;", "getConfigDisplayName", "(Lcom/openminis/app/network/NetworkScope;)Ljava/lang/String;", "configWhat", "getConfigWhat", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
public final class NetworkConfigFields {
    public static final int $stable = 0;
    public static final NetworkConfigFields INSTANCE = new NetworkConfigFields();

    /* JADX INFO: compiled from: NetworkConfigFields.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetworkScope.values().length];
            try {
                iArr[NetworkScope.SHELL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[NetworkScope.BROWSER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[NetworkScope.MCP.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[NetworkScope.BACKUP.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private NetworkConfigFields() {
    }

    public final List<ConfigField> build(EnvVarRepository envVars) {
        Intrinsics.checkNotNullParameter(envVars, "envVars");
        return CollectionsKt.plus(routing(), tailscale(envVars));
    }

    private final List<ConfigField> routing() {
        Integer num = 128;
        List listListOf = CollectionsKt.listOf(new ClosureField[]{new ClosureField("network.routingEnabled", "Network Routing", "Master switch of Settings › Network. false = everything connects directly, exactly as before the Network settings existed (\"Restore Direct Connections\"); Tailscale, proxies and routes are paused but kept. Takes effect at once.", ConfigSchema.Bool.INSTANCE, null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda24
            public final Object invoke() {
                return NetworkConfigFields.routing$lambda$0();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda26
            public final Object invoke(Object obj) {
                return NetworkConfigFields.routing$lambda$1((ConfigValue) obj);
            }
        }, null, null, 3152, null), new ClosureField("network.defaultRoute", "Default Route", "Route for every part of the app set to follow the default: direct, tailscale, or proxy:<id> (a proxy's name is accepted too, see `omega-config get proxies`). Addresses in the tailnet always go through Tailscale while it is on.", new ConfigSchema.Str(num, (String) null, 2, (DefaultConstructorMarker) null), null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Custom(new AnonymousClass3(NetworkConfigRoute.INSTANCE)), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda27
            public final Object invoke() {
                return NetworkConfigFields.routing$lambda$2();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda28
            public final Object invoke(Object obj) {
                return NetworkConfigFields.routing$lambda$4((ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda29
            public final Object invoke(Object obj) {
                return NetworkConfigFields.routing$lambda$5((ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda30
            public final Object invoke(Object obj) {
                return NetworkConfigFields.routing$lambda$6((ConfigValue) obj);
            }
        }, 80, null)});
        Iterable $this$map$iv = NetworkScope.getEntries();
        int $i$f$map = 0;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            final NetworkScope scope = (NetworkScope) item$iv$iv;
            destination$iv$iv.add(new ClosureField("network.routes." + scope.getTag(), INSTANCE.getConfigDisplayName(scope), "Route for " + INSTANCE.getConfigWhat(scope) + ": default (follow network.defaultRoute), direct, tailscale, or proxy:<id or name>.", new ConfigSchema.Str(num, (String) null, 2, (DefaultConstructorMarker) null), null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Custom(new NetworkConfigFields$routing$8$1(NetworkConfigRoute.INSTANCE)), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda31
                public final Object invoke() {
                    return NetworkConfigFields.routing$lambda$12$lambda$7(scope);
                }
            }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda32
                public final Object invoke(Object obj) {
                    return NetworkConfigFields.routing$lambda$12$lambda$9(scope, (ConfigValue) obj);
                }
            }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda34
                public final Object invoke(Object obj) {
                    return NetworkConfigFields.routing$lambda$12$lambda$10((ConfigValue) obj);
                }
            }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda35
                public final Object invoke(Object obj) {
                    return NetworkConfigFields.routing$lambda$12$lambda$11((ConfigValue) obj);
                }
            }, 80, null));
            $this$map$iv = $this$map$iv;
            $i$f$map = $i$f$map;
            num = num;
        }
        return CollectionsKt.plus(CollectionsKt.plus(listListOf, (List) destination$iv$iv), new ReadOnlyField("network.status", "Network status", "Read-only: whether the local entry (the SOCKS5 endpoint clients use) is listening, its port, whether settings are being applied, and the last error shown on the Network page.", ConfigSchema.Json.INSTANCE, null, new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda25
            public final Object invoke() {
                return NetworkConfigFields.routing$lambda$15();
            }
        }, 16, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue routing$lambda$0() {
        return new ConfigValue.Bool(!((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getForceDirect());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit routing$lambda$1(ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (((ConfigValue.Bool) v).getValue()) {
            NetworkHub.INSTANCE.resume();
        } else {
            NetworkHub.INSTANCE.restoreDirect();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.config.fields.NetworkConfigFields$routing$3, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkConfigFields.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<ConfigValue, ReadableArg> {
        AnonymousClass3(Object obj) {
            super(1, obj, NetworkConfigRoute.class, "phrase", "phrase(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/readable/ReadableArg;", 0);
        }

        public final ReadableArg invoke(ConfigValue p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((NetworkConfigRoute) this.receiver).phrase(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue routing$lambda$2() {
        return new ConfigValue.Str(((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getDefaultRoute());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit routing$lambda$4(final ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda19
            public final Object invoke(Object obj) {
                return NetworkConfigFields.routing$lambda$4$lambda$3(v, (NetworkSettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings routing$lambda$4$lambda$3(ConfigValue $v, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Str");
        return NetworkSettings.copy$default(it, false, (String) null, false, (String) null, ((ConfigValue.Str) $v).getValue(), (Map) null, (List) null, (Map) null, false, false, false, 2031, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue routing$lambda$5(ConfigValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkConfigRoute.INSTANCE.normalize(it, INSTANCE.proxies());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    public static final Unit routing$lambda$6(ConfigValue it) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(it, "it");
        NetworkConfigRoute.INSTANCE.validate(it, false, INSTANCE.proxies());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue routing$lambda$12$lambda$7(NetworkScope $scope) {
        return new ConfigValue.Str(((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).route($scope).getRaw());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit routing$lambda$12$lambda$9(final NetworkScope $scope, final ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda20
            public final Object invoke(Object obj) {
                return NetworkConfigFields.routing$lambda$12$lambda$9$lambda$8($scope, v, (NetworkSettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings routing$lambda$12$lambda$9$lambda$8(NetworkScope $scope, ConfigValue $v, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Map scopes = it.getScopes();
        String tag = $scope.getTag();
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Str");
        return NetworkSettings.copy$default(it, false, (String) null, false, (String) null, (String) null, MapsKt.plus(scopes, TuplesKt.to(tag, ((ConfigValue.Str) $v).getValue())), (List) null, (Map) null, false, false, false, 2015, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue routing$lambda$12$lambda$10(ConfigValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkConfigRoute.INSTANCE.normalize(it, INSTANCE.proxies());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    public static final Unit routing$lambda$12$lambda$11(ConfigValue it) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(it, "it");
        NetworkConfigRoute.INSTANCE.validate(it, true, INSTANCE.proxies());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue routing$lambda$15() {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("routingEnabled", new ConfigValue.Bool(!((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getForceDirect()));
        pairArr[1] = TuplesKt.to("entryListening", new ConfigValue.Bool(NetworkHub.INSTANCE.getEntryPort().getValue() != null));
        pairArr[2] = TuplesKt.to("applying", new ConfigValue.Bool(((Boolean) NetworkHub.INSTANCE.getApplying().getValue()).booleanValue()));
        String it = (String) NetworkHub.INSTANCE.getLastError().getValue();
        pairArr[3] = TuplesKt.to("lastError", it != null ? (ConfigValue) new ConfigValue.Str(it) : ConfigValue.Null.INSTANCE);
        LinkedHashMap out = MapsKt.linkedMapOf(pairArr);
        Integer num = (Integer) NetworkHub.INSTANCE.getEntryPort().getValue();
        if (num != null) {
            out.put("entryPort", new ConfigValue.Int(num.intValue()));
        }
        return new ConfigValue.Obj(out);
    }

    private final List<ConfigField> tailscale(final EnvVarRepository envVars) {
        return CollectionsKt.listOf(new ConfigField[]{new ClosureField("network.tailscale.enabled", "Use Tailscale", "Run the built-in Tailscale node (inside Omega, no VPN). Needs network.routingEnabled. After turning it on, log in with network.tailscale.authKey or open the login link in network.tailscale.status.", ConfigSchema.Bool.INSTANCE, null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda22
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$16();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$18((ConfigValue) obj);
            }
        }, null, null, 3152, null), new ClosureField("network.tailscale.hostname", "Device Name", "This device's name in the tailnet. Empty = automatic (minis-android). Letters, digits and '-' only; changing it restarts the node.", new ConfigSchema.Str(63, "^[A-Za-z0-9-]*$"), null, ConfigRisk.NORMAL, false, new ConfigReadable(new ConfigValueFormatter.Text(0, "Automatic", 1, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda8
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$19();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$21((ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda10
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$22((ConfigValue) obj);
            }
        }, null, 2128, null), new ClosureField("network.tailscale.acceptRoutes", "Use Subnet Routes", "Let addresses that other tailnet devices share (such as a home network) go through Tailscale.", ConfigSchema.Bool.INSTANCE, null, ConfigRisk.NORMAL, false, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda12
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$23();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda13
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$25((ConfigValue) obj);
            }
        }, null, null, 3152, null), new ClosureField("network.tailscale.exitNodeDNS", "Exit Node DNS", "With an exit node in use, the shell's DNS lookups of non-tailnet names go through the exit node too. Off (default): they go to this device's own DNS server, as without Tailscale - that server sees the names looked up, but DNS that only works on this device (a VPN app's, a company's) keeps working. Tailnet names always resolve through Tailscale.", ConfigSchema.Bool.INSTANCE, null, ConfigRisk.NORMAL, false, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda14
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$26();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$28((ConfigValue) obj);
            }
        }, null, null, 3152, null), new ClosureField("network.tailscale.exitNodeFailClosed", "Block Shell Traffic When the Exit Node Is Unreachable", "With an exit node in use, a shell connection that the app's local network entry cannot take fails instead of going out directly. Off (default): it goes out directly, which shows the destination this device's own address. On: a stopped entry cuts the shell off until it is back.", ConfigSchema.Bool.INSTANCE, null, ConfigRisk.NORMAL, false, new ConfigReadable(new ConfigValueFormatter.Bool((String) null, (String) null, 3, (DefaultConstructorMarker) null), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda16
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$29();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda33
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$31((ConfigValue) obj);
            }
        }, null, null, 3152, null), new ClosureField("network.tailscale.exitNode", "Exit Node", "Tailnet device that internet traffic sent over Tailscale leaves through. Empty (or none) = no exit node. Accepts the device's Tailscale IPv4, name or MagicDNS name; it must offer itself as an exit node (exitNodeOption in network.tailscale.status). Stored as the IPv4.", new ConfigSchema.Str(253, (String) null, 2, (DefaultConstructorMarker) null), null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Custom(new AnonymousClass12(NetworkConfigTailscale.INSTANCE)), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda37
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$32();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda38
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$35((ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda39
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$36((ConfigValue) obj);
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda40
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$37((ConfigValue) obj);
            }
        }, 80, null), new ClosureField("network.tailscale.loggedIn", "Tailscale login", "Whether the node is logged in to a tailnet. Set false to Sign Out (Tailscale stays on and waits for a new login; the device identity is kept). It cannot be set true: log in with network.tailscale.authKey, or have the user open the login link from network.tailscale.status.", ConfigSchema.Bool.INSTANCE, null, ConfigRisk.SENSITIVE, false, new ConfigReadable(new ConfigValueFormatter.Bool("Logged in", "Signed out"), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda41
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$38();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda42
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$39((ConfigValue) obj);
            }
        }, null, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$40((ConfigValue) obj);
            }
        }, 1040, null), new ClosureField("network.tailscale.authKey", "Tailscale auth key", "Write-only. Log In with Auth Key: write a tskey-auth-… key (or a `$$ENV_VAR` reference) to add this device to the tailnet. Used once and not stored; turns Tailscale on if it is off. Cannot be read back.", new ConfigSchema.Str(1000, (String) null, 2, (DefaultConstructorMarker) null), null, ConfigRisk.SENSITIVE, false, new ConfigReadable(ConfigValueFormatter.Secret.INSTANCE, (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda2
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$41();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$43(envVars, (ConfigValue) obj);
            }
        }, null, null, 3088, null), new ClosureField("network.tailscale.signOutAndClear", "Sign Out and Clear", "Write true to sign out, turn Tailscale off and delete the device key: turning Tailscale on again adds this device as a new machine. Always reads false.", ConfigSchema.Bool.INSTANCE, null, ConfigRisk.DESTRUCTIVE, false, new ConfigReadable(new ConfigValueFormatter.Bool("Sign out and delete the device key", "No change"), (String) null, 2, (DefaultConstructorMarker) null), new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda5
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$44();
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$45((ConfigValue) obj);
            }
        }, null, null, 3088, null), new ReadOnlyField("network.tailscale.status", "Tailscale status", "Read-only: state (off / starting / connecting / needsLogin / connected), loginURL (the browser login link while logged out - give it to the user to open), tailnet, this device's IPs and MagicDNS name, and devices[] (name, ips, os, online, exitNodeOption, exitNode).", ConfigSchema.Json.INSTANCE, null, new Function0() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda7
            public final Object invoke() {
                return NetworkConfigFields.tailscale$lambda$46();
            }
        }, 16, null)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$16() {
        return new ConfigValue.Bool(((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getTailscaleEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tailscale$lambda$18(final ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda17
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$18$lambda$17(v, (NetworkSettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings tailscale$lambda$18$lambda$17(ConfigValue $v, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Bool");
        return NetworkSettings.copy$default(it, ((ConfigValue.Bool) $v).getValue(), (String) null, false, (String) null, (String) null, (Map) null, (List) null, (Map) null, false, false, false, 2046, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$19() {
        return new ConfigValue.Str(((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getHostname());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tailscale$lambda$21(final ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$21$lambda$20(v, (NetworkSettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings tailscale$lambda$21$lambda$20(ConfigValue $v, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Str");
        return NetworkSettings.copy$default(it, false, ((ConfigValue.Str) $v).getValue(), false, (String) null, (String) null, (Map) null, (List) null, (Map) null, false, false, false, 2045, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$22(ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        return v instanceof ConfigValue.Str ? new ConfigValue.Str(StringsKt.trim(((ConfigValue.Str) v).getValue()).toString()) : v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$23() {
        return new ConfigValue.Bool(((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getAcceptRoutes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tailscale$lambda$25(final ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$25$lambda$24(v, (NetworkSettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings tailscale$lambda$25$lambda$24(ConfigValue $v, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Bool");
        return NetworkSettings.copy$default(it, false, (String) null, ((ConfigValue.Bool) $v).getValue(), (String) null, (String) null, (Map) null, (List) null, (Map) null, false, false, false, 2043, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$26() {
        return new ConfigValue.Bool(((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getExitNodeDNS());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tailscale$lambda$28(final ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda36
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$28$lambda$27(v, (NetworkSettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings tailscale$lambda$28$lambda$27(ConfigValue $v, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Bool");
        return NetworkSettings.copy$default(it, false, (String) null, false, (String) null, (String) null, (Map) null, (List) null, (Map) null, false, false, ((ConfigValue.Bool) $v).getValue(), 1023, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$29() {
        return new ConfigValue.Bool(((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getExitNodeFailClosed());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tailscale$lambda$31(final ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda18
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$31$lambda$30(v, (NetworkSettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings tailscale$lambda$31$lambda$30(ConfigValue $v, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull($v, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Bool");
        return NetworkSettings.copy$default(it, false, (String) null, false, (String) null, (String) null, (Map) null, (List) null, (Map) null, false, ((ConfigValue.Bool) $v).getValue(), false, 1535, (Object) null);
    }

    /* JADX INFO: renamed from: com.openminis.app.config.fields.NetworkConfigFields$tailscale$12, reason: invalid class name */
    /* JADX INFO: compiled from: NetworkConfigFields.kt */
    @Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
    /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements Function1<ConfigValue, ReadableArg> {
        AnonymousClass12(Object obj) {
            super(1, obj, NetworkConfigTailscale.class, "exitNodePhrase", "exitNodePhrase(Lcom/openminis/app/config/ConfigValue;)Lcom/openminis/app/config/readable/ReadableArg;", 0);
        }

        public final ReadableArg invoke(ConfigValue p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((NetworkConfigTailscale) this.receiver).exitNodePhrase(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$32() {
        String exitNodeIP = ((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getExitNodeIP();
        if (exitNodeIP == null) {
            exitNodeIP = "";
        }
        return new ConfigValue.Str(exitNodeIP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tailscale$lambda$35(ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        final String ip = ((ConfigValue.Str) v).getValue();
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda23
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$35$lambda$34(ip, (NetworkSettings) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings tailscale$lambda$35$lambda$34(String $ip, NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = $ip;
        if (str.length() == 0) {
            str = null;
        }
        return NetworkSettings.copy$default(it, false, (String) null, false, str, (String) null, (Map) null, (List) null, (Map) null, false, false, false, 2039, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$36(ConfigValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkConfigTailscale.INSTANCE.normalizeExitNode(it, NetworkConfigTailscale.INSTANCE.status());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$TypeMismatch */
    public static final Unit tailscale$lambda$37(ConfigValue it) throws ConfigError.InvalidValue, ConfigError.TypeMismatch {
        Intrinsics.checkNotNullParameter(it, "it");
        NetworkConfigTailscale.INSTANCE.validateExitNode(it, NetworkConfigTailscale.INSTANCE.status());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$38() {
        return new ConfigValue.Bool(NetworkConfigTailscale.INSTANCE.status().isLoggedIn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tailscale$lambda$39(ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (!((ConfigValue.Bool) v).getValue()) {
            NetworkHub.INSTANCE.logout();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    public static final Unit tailscale$lambda$40(ConfigValue v) throws ConfigError.InvalidValue {
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(v, new ConfigValue.Bool(true))) {
            throw new ConfigError.InvalidValue("Log in with network.tailscale.authKey, or open the login link from network.tailscale.status");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$PermissionDenied */
    public static final ConfigValue tailscale$lambda$41() throws ConfigError.PermissionDenied {
        throw new ConfigError.PermissionDenied("Tailscale auth keys are used once and never stored or exposed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.openminis.app.config.ConfigError$InvalidValue */
    public static final Unit tailscale$lambda$43(EnvVarRepository $envVars, ConfigValue v) throws ConfigError.InvalidValue {
        Intrinsics.checkNotNullParameter(v, "v");
        String key = ProvidersCollectionKt.resolveEnvReference($envVars, StringsKt.trim(((ConfigValue.Str) v).getValue()).toString(), "network.tailscale.authKey");
        if (!StringsKt.startsWith$default(key, "tskey-", false, 2, (Object) null)) {
            throw new ConfigError.InvalidValue("A Tailscale auth key starts with tskey-");
        }
        if (((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getForceDirect()) {
            throw new ConfigError.InvalidValue("Network routing is off; set network.routingEnabled true first");
        }
        NetworkHub.INSTANCE.update(new Function1() { // from class: com.openminis.app.config.fields.NetworkConfigFields$$ExternalSyntheticLambda21
            public final Object invoke(Object obj) {
                return NetworkConfigFields.tailscale$lambda$43$lambda$42((NetworkSettings) obj);
            }
        });
        NetworkHub.INSTANCE.login(key);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkSettings tailscale$lambda$43$lambda$42(NetworkSettings it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return NetworkSettings.copy$default(it, true, (String) null, false, (String) null, (String) null, (Map) null, (List) null, (Map) null, false, false, false, 2046, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$44() {
        return new ConfigValue.Bool(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tailscale$lambda$45(ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (((ConfigValue.Bool) v).getValue()) {
            NetworkHub.INSTANCE.clearTailscale();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue tailscale$lambda$46() {
        return NetworkConfigTailscale.INSTANCE.statusValue(((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getNodeWanted(), NetworkConfigTailscale.INSTANCE.status());
    }

    private final List<ProxyServer> proxies() {
        return ((NetworkSettings) NetworkHub.INSTANCE.getSettings().getValue()).getProxies();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getConfigDisplayName(NetworkScope $this$configDisplayName) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[$this$configDisplayName.ordinal()]) {
            case 1:
                return "Route for Shell";
            case 2:
                return "Route for Browser";
            case WheelDriver.MIN_DRAG_ROWS /* 3 */:
                return "Route for MCP";
            case 4:
                return "Route for Backup";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getConfigWhat(NetworkScope $this$configWhat) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[$this$configWhat.ordinal()]) {
            case 1:
                return "the sandbox shell (curl, git, pip, … via ALL_PROXY / HTTP(S)_PROXY; open shells pick a change up from their next command)";
            case 2:
                return "the in-app browser, browser_use and web previews (needs a WebView with proxy override)";
            case WheelDriver.MIN_DRAG_ROWS /* 3 */:
                return "MCP servers";
            case 4:
                return "backups and mounted network folders (rclone)";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
