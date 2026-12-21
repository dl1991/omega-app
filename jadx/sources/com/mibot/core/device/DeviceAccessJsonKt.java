package com.mibot.core.device;

import androidx.core.app.NotificationCompat;
import com.mibot.core.observation.ObservationKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: DeviceAccessJson.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toJson", "Lkotlinx/serialization/json/JsonObject;", "Lcom/mibot/core/device/DeviceAccessResult;", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DeviceAccessJsonKt {
    public static final JsonObject toJson(DeviceAccessResult $this$toJson) {
        Intrinsics.checkNotNullParameter($this$toJson, "<this>");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, NotificationCompat.CATEGORY_STATUS, $this$toJson.getStatus());
        JsonElementBuildersKt.put(builder$iv, "enabled", Boolean.valueOf($this$toJson.getEnabled()));
        JsonElementBuildersKt.put(builder$iv, "credential_configured", Boolean.valueOf($this$toJson.getCredentialConfigured()));
        JsonElementBuildersKt.put(builder$iv, "attempt_blocked", Boolean.valueOf($this$toJson.getAttemptBlocked()));
        CredentialKind it = $this$toJson.getStoredKind();
        if (it != null) {
            String lowerCase = it.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            JsonElementBuildersKt.put(builder$iv, "stored_kind", lowerCase);
        }
        CredentialKind it2 = $this$toJson.getDetectedKind();
        if (it2 != null) {
            String lowerCase2 = it2.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            JsonElementBuildersKt.put(builder$iv, "detected_kind", lowerCase2);
        }
        if (!$this$toJson.getKeyguardDiagnostics().isEmpty()) {
            Iterable $this$map$iv = $this$toJson.getKeyguardDiagnostics();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                String p0 = (String) item$iv$iv;
                destination$iv$iv.add(JsonElementKt.JsonPrimitive(p0));
            }
            builder$iv.put("keyguard_diagnostics", new JsonArray((List) destination$iv$iv));
        }
        if (Intrinsics.areEqual($this$toJson.getStatus(), "credential_kind_mismatch")) {
            JsonElementBuildersKt.put(builder$iv, "message", "Re-enter the credential on the phone using the current lock-screen method (PIN or password).");
        }
        final DeviceState s = $this$toJson.getState();
        if (s != null) {
            JsonElementBuildersKt.putJsonObject(builder$iv, "device", new Function1() { // from class: com.mibot.core.device.DeviceAccessJsonKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceAccessJsonKt.toJson$lambda$4$lambda$3$lambda$2(s, (JsonObjectBuilder) obj);
                }
            });
        }
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toJson$lambda$4$lambda$3$lambda$2(DeviceState $s, JsonObjectBuilder putJsonObject) {
        Intrinsics.checkNotNullParameter(putJsonObject, "$this$putJsonObject");
        JsonElementBuildersKt.put(putJsonObject, "interactive", Boolean.valueOf($s.getInteractive()));
        JsonElementBuildersKt.put(putJsonObject, "keyguard_showing", Boolean.valueOf($s.getKeyguardShowing()));
        JsonElementBuildersKt.put(putJsonObject, "device_locked", Boolean.valueOf($s.getDeviceLocked()));
        JsonElementBuildersKt.put(putJsonObject, "secure", Boolean.valueOf($s.getSecure()));
        JsonElementBuildersKt.put(putJsonObject, "helper_available", Boolean.valueOf($s.getHelperAvailable()));
        JsonElementBuildersKt.put(putJsonObject, "user_unlocked", Boolean.valueOf($s.getUserUnlocked()));
        JsonElementBuildersKt.put(putJsonObject, "ready", Boolean.valueOf($s.getReady()));
        return Unit.INSTANCE;
    }
}
