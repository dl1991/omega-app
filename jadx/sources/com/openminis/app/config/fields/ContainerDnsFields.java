package com.openminis.app.config.fields;

import com.openminis.app.config.ConfigError;
import com.openminis.app.config.ConfigField;
import com.openminis.app.config.ConfigRisk;
import com.openminis.app.config.ConfigSchema;
import com.openminis.app.config.ConfigValue;
import com.openminis.app.config.readable.ConfigReadable;
import com.openminis.app.config.readable.ConfigValueFormatter;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.sandbox.ContainerDns;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: ContainerDnsFields.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/config/fields/ContainerDnsFields;", "", "<init>", "()V", "MODE_PATH", "", "SERVERS_PATH", "build", "", "Lcom/openminis/app/config/ConfigField;", "store", "Lcom/openminis/app/sandbox/ContainerDns$Store;", "onChanged", "Lkotlin/Function0;", "", "splitServers", "raw", "splitServers$app_githubDebug", "serversText", "v", "Lcom/openminis/app/config/ConfigValue;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContainerDnsFields {
    public static final int $stable = 0;
    public static final ContainerDnsFields INSTANCE = new ContainerDnsFields();
    public static final String MODE_PATH = "network.dnsMode";
    public static final String SERVERS_PATH = "network.dnsCustomServers";

    private ContainerDnsFields() {
    }

    public final List<ConfigField> build(final ContainerDns.Store store, final Function0<Unit> onChanged) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(onChanged, "onChanged");
        ClosureField[] closureFieldArr = new ClosureField[2];
        ContainerDns.DnsMode[] dnsModeArrValues = ContainerDns.DnsMode.values();
        Collection destination$iv$iv = new ArrayList(dnsModeArrValues.length);
        for (ContainerDns.DnsMode dnsMode : dnsModeArrValues) {
            destination$iv$iv.add(dnsMode.getWire());
        }
        closureFieldArr[0] = new ClosureField("network.dnsMode", "Sandbox DNS mode", "auto (default): the sandbox's /etc/resolv.conf follows the system DNS and is rewritten on every network change — keep this under a proxy's Fake-IP / TUN mode. custom: resolv.conf lists exactly network.dnsCustomServers, and network changes no longer touch it. custom with an empty server list behaves like auto. Applied immediately.", new ConfigSchema.StrEnum((List) destination$iv$iv), null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.EnumLabels(MapsKt.mapOf(TuplesKt.to(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "Automatic (system)"), TuplesKt.to("custom", "Custom"))), "Container DNS mode"), new Function0() { // from class: com.openminis.app.config.fields.ContainerDnsFields$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ContainerDnsFields.build$lambda$1(store);
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.ContainerDnsFields$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContainerDnsFields.build$lambda$2(store, onChanged, (ConfigValue) obj);
            }
        }, null, null, 3088, null);
        closureFieldArr[1] = new ClosureField("network.dnsCustomServers", "Sandbox custom DNS servers", "IPv4 / IPv6 addresses used when network.dnsMode is custom: a string separated by newlines, commas or spaces (quote it: '\"223.5.5.5, 2400:3200::1\"'), or a JSON array of strings. Every entry must be an IP literal — hostnames are rejected. The sandbox resolver (musl) uses the first 3. Stored one per line. Applied immediately when mode is custom.", ConfigSchema.Json.INSTANCE, null, ConfigRisk.NORMAL, true, new ConfigReadable(new ConfigValueFormatter.StringList(true, null, new AnonymousClass4(this), 2, null), "Container custom DNS servers"), new Function0() { // from class: com.openminis.app.config.fields.ContainerDnsFields$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ContainerDnsFields.build$lambda$3(store);
            }
        }, new Function1() { // from class: com.openminis.app.config.fields.ContainerDnsFields$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContainerDnsFields.build$lambda$4(store, onChanged, (ConfigValue) obj);
            }
        }, null, null, 3088, null);
        return CollectionsKt.listOf((Object[]) closureFieldArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue build$lambda$1(ContainerDns.Store $store) {
        return new ConfigValue.Str($store.mode().getWire());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$2(ContainerDns.Store $store, Function0 $onChanged, ConfigValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        $store.save(ContainerDns.DnsMode.INSTANCE.fromWire(((ConfigValue.Str) v).getValue()), $store.rawServers());
        $onChanged.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.config.fields.ContainerDnsFields$build$4, reason: invalid class name */
    /* JADX INFO: compiled from: ContainerDnsFields.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<String, List<? extends String>> {
        AnonymousClass4(Object obj) {
            super(1, obj, ContainerDnsFields.class, "splitServers", "splitServers$app_githubDebug(Ljava/lang/String;)Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final List<String> invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((ContainerDnsFields) this.receiver).splitServers$app_githubDebug(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConfigValue build$lambda$3(ContainerDns.Store $store) {
        return new ConfigValue.Str($store.rawServers());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$4(ContainerDns.Store $store, Function0 $onChanged, ConfigValue v) throws ConfigError.InvalidValue {
        Intrinsics.checkNotNullParameter(v, "v");
        String raw = INSTANCE.serversText(v);
        ContainerDns.ParseResult parsed = ContainerDns.INSTANCE.parse(raw);
        if (!parsed.isValid()) {
            throw new ConfigError.InvalidValue("not an IPv4 / IPv6 address: " + CollectionsKt.joinToString$default(parsed.getInvalid(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null));
        }
        $store.save($store.mode(), raw);
        $onChanged.invoke();
        return Unit.INSTANCE;
    }

    public final List<String> splitServers$app_githubDebug(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) raw, new char[]{'\n', AbstractJsonLexerKt.COMMA, ' ', '\t'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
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

    private final String serversText(ConfigValue v) throws ConfigError.InvalidValue {
        if (v instanceof ConfigValue.Str) {
            return ((ConfigValue.Str) v).getValue();
        }
        if (v instanceof ConfigValue.Arr) {
            return CollectionsKt.joinToString$default(((ConfigValue.Arr) v).getValue(), StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.config.fields.ContainerDnsFields$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ContainerDnsFields.serversText$lambda$7((ConfigValue) obj);
                }
            }, 30, null);
        }
        if (Intrinsics.areEqual(v, ConfigValue.Null.INSTANCE)) {
            return "";
        }
        throw new ConfigError.InvalidValue("expected a string or an array of IP address strings");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence serversText$lambda$7(ConfigValue item) throws ConfigError.InvalidValue {
        String value;
        Intrinsics.checkNotNullParameter(item, "item");
        ConfigValue.Str str = item instanceof ConfigValue.Str ? (ConfigValue.Str) item : null;
        if (str == null || (value = str.getValue()) == null) {
            throw new ConfigError.InvalidValue("array entries must be strings (IP addresses)");
        }
        return value;
    }
}
