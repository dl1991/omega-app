package com.openminis.app.config.readable;

import com.openminis.app.config.ConfigValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigReadable.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/config/readable/RedactedConfigValue;", "", "value", "Lcom/openminis/app/config/ConfigValue;", "<init>", "(Lcom/openminis/app/config/ConfigValue;)V", "getValue", "()Lcom/openminis/app/config/ConfigValue;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedactedConfigValue {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ConfigValue value;

    public /* synthetic */ RedactedConfigValue(ConfigValue configValue, DefaultConstructorMarker defaultConstructorMarker) {
        this(configValue);
    }

    /* JADX INFO: compiled from: ConfigReadable.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0002¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/config/readable/RedactedConfigValue$Companion;", "", "<init>", "()V", "field", "Lcom/openminis/app/config/readable/RedactedConfigValue;", "fieldLeaf", "", "value", "Lcom/openminis/app/config/ConfigValue;", "payload", "isInlineImage", "", "s", "maskImages", "v", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RedactedConfigValue field(String fieldLeaf, ConfigValue value) {
            Intrinsics.checkNotNullParameter(fieldLeaf, "fieldLeaf");
            Intrinsics.checkNotNullParameter(value, "value");
            Object v = value;
            if (ConfigValue.INSTANCE.getSECRET_KEYS().contains(fieldLeaf)) {
                ConfigValue configValueRedactingSecrets = new ConfigValue.Obj(MapsKt.mapOf(TuplesKt.to(fieldLeaf, value))).redactingSecrets();
                Intrinsics.checkNotNull(configValueRedactingSecrets, "null cannot be cast to non-null type com.openminis.app.config.ConfigValue.Obj");
                Object it = (ConfigValue) ((ConfigValue.Obj) configValueRedactingSecrets).getValue().get(fieldLeaf);
                if (it != null) {
                    v = it;
                }
            }
            if ((v instanceof ConfigValue.Str) && isInlineImage(((ConfigValue.Str) v).getValue())) {
                v = new ConfigValue.Str("<image>");
            }
            return new RedactedConfigValue((ConfigValue) v, null);
        }

        public final RedactedConfigValue payload(ConfigValue payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            return new RedactedConfigValue(maskImages(payload.redactingSecrets()), null);
        }

        public final boolean isInlineImage(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return StringsKt.startsWith$default(s, "data:image/", false, 2, (Object) null);
        }

        private final ConfigValue maskImages(ConfigValue v) {
            if (v instanceof ConfigValue.Str) {
                return isInlineImage(((ConfigValue.Str) v).getValue()) ? new ConfigValue.Str("<image>") : (ConfigValue.Str) v;
            }
            if (!(v instanceof ConfigValue.Arr)) {
                if (!(v instanceof ConfigValue.Obj)) {
                    return v;
                }
                Map<String, ConfigValue> value = ((ConfigValue.Obj) v).getValue();
                Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(value.size()));
                Iterable $this$associateByTo$iv$iv$iv = value.entrySet();
                for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                    Map.Entry it$iv$iv = (Map.Entry) element$iv$iv$iv;
                    Map.Entry it = (Map.Entry) element$iv$iv$iv;
                    destination$iv$iv.put(it$iv$iv.getKey(), RedactedConfigValue.INSTANCE.maskImages((ConfigValue) it.getValue()));
                }
                return new ConfigValue.Obj(destination$iv$iv);
            }
            Iterable $this$map$iv = ((ConfigValue.Arr) v).getValue();
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ConfigValue p0 = (ConfigValue) item$iv$iv;
                destination$iv$iv2.add(maskImages(p0));
            }
            return new ConfigValue.Arr((List) destination$iv$iv2);
        }
    }

    private RedactedConfigValue(ConfigValue value) {
        this.value = value;
    }

    public final ConfigValue getValue() {
        return this.value;
    }
}
