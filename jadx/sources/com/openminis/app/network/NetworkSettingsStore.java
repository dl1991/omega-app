package com.openminis.app.network;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: NetworkSettings.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/network/NetworkSettingsStore;", "", "<init>", "()V", "PREFS", "", "KEY", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "decode", "Lcom/openminis/app/network/NetworkSettings;", "raw", "encode", "s", "load", "context", "Landroid/content/Context;", "save", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NetworkSettingsStore {
    public static final String KEY = "network.settings.v1";
    private static final String PREFS = "minis_network";
    public static final NetworkSettingsStore INSTANCE = new NetworkSettingsStore();
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.network.NetworkSettingsStore$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return NetworkSettingsStore.json$lambda$0((JsonBuilder) obj);
        }
    }, 1, null);
    public static final int $stable = 8;

    private NetworkSettingsStore() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        Json.setExplicitNulls(false);
        return Unit.INSTANCE;
    }

    public final Json getJson() {
        return json;
    }

    public final NetworkSettings decode(String raw) {
        Object objM13175constructorimpl;
        if (raw != null) {
            NetworkSettingsStore networkSettingsStore = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                Json this_$iv = json;
                this_$iv.getSerializersModule();
                objM13175constructorimpl = Result.m13175constructorimpl((NetworkSettings) this_$iv.decodeFromString(NetworkSettings.INSTANCE.serializer(), raw));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            NetworkSettings networkSettings = (NetworkSettings) objM13175constructorimpl;
            if (networkSettings != null) {
                return networkSettings;
            }
        }
        return new NetworkSettings(false, (String) null, false, (String) null, (String) null, (Map) null, (List) null, (Map) null, false, false, false, 2047, (DefaultConstructorMarker) null);
    }

    public final String encode(NetworkSettings s) {
        Intrinsics.checkNotNullParameter(s, "s");
        StringFormat $this$encodeToString$iv = json;
        $this$encodeToString$iv.getSerializersModule();
        return $this$encodeToString$iv.encodeToString(NetworkSettings.INSTANCE.serializer(), s);
    }

    public final NetworkSettings load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return decode(context.getSharedPreferences(PREFS, 0).getString(KEY, null));
    }

    public final void save(Context context, NetworkSettings s) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(s, "s");
        context.getSharedPreferences(PREFS, 0).edit().putString(KEY, encode(s)).apply();
    }
}
