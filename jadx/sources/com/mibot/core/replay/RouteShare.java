package com.mibot.core.replay;

import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: RouteShare.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002,-B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u000fJ\u0006\u0010\u0018\u001a\u00020\u0007J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0007HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015¨\u0006."}, d2 = {"Lcom/mibot/core/replay/RouteShare;", "", "schema", "", "route", "Lcom/mibot/core/replay/Route;", ChatSearchUnits.TITLE, "", ShellService.KEY_COPY_SUMMARY, "fingerprint", "<init>", "(ILcom/mibot/core/replay/Route;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IILcom/mibot/core/replay/Route;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getSchema", "()I", "getRoute", "()Lcom/mibot/core/replay/Route;", "getTitle", "()Ljava/lang/String;", "getSummary", "getFingerprint", "encode", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "Companion", "$serializer", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class RouteShare {
    public static final int SCHEMA = 1;
    private final String fingerprint;
    private final Route route;
    private final int schema;
    private final String summary;
    private final String title;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Json json = JsonKt.Json$default(null, new Function1() { // from class: com.mibot.core.replay.RouteShare$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RouteShare.json$lambda$2((JsonBuilder) obj);
        }
    }, 1, null);

    public static /* synthetic */ RouteShare copy$default(RouteShare routeShare, int i, Route route, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = routeShare.schema;
        }
        if ((i2 & 2) != 0) {
            route = routeShare.route;
        }
        Route route2 = route;
        if ((i2 & 4) != 0) {
            str = routeShare.title;
        }
        String str4 = str;
        if ((i2 & 8) != 0) {
            str2 = routeShare.summary;
        }
        String str5 = str2;
        if ((i2 & 16) != 0) {
            str3 = routeShare.fingerprint;
        }
        return routeShare.copy(i, route2, str4, str5, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSchema() {
        return this.schema;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Route getRoute() {
        return this.route;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final RouteShare copy(int schema, Route route, String title, String summary, String fingerprint) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        return new RouteShare(schema, route, title, summary, fingerprint);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteShare)) {
            return false;
        }
        RouteShare routeShare = (RouteShare) other;
        return this.schema == routeShare.schema && Intrinsics.areEqual(this.route, routeShare.route) && Intrinsics.areEqual(this.title, routeShare.title) && Intrinsics.areEqual(this.summary, routeShare.summary) && Intrinsics.areEqual(this.fingerprint, routeShare.fingerprint);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.schema) * 31) + this.route.hashCode()) * 31) + this.title.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.fingerprint.hashCode();
    }

    public String toString() {
        return "RouteShare(schema=" + this.schema + ", route=" + this.route + ", title=" + this.title + ", summary=" + this.summary + ", fingerprint=" + this.fingerprint + ")";
    }

    public /* synthetic */ RouteShare(int seen0, int schema, Route route, String title, String summary, String fingerprint, SerializationConstructorMarker serializationConstructorMarker) {
        if (22 != (seen0 & 22)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 22, RouteShare$$serializer.INSTANCE.getDescriptor());
        }
        if ((seen0 & 1) == 0) {
            this.schema = 1;
        } else {
            this.schema = schema;
        }
        this.route = route;
        this.title = title;
        if ((seen0 & 8) == 0) {
            this.summary = "";
        } else {
            this.summary = summary;
        }
        this.fingerprint = fingerprint;
        if (this.schema == 1) {
        } else {
            throw new IllegalArgumentException(("unsupported route share schema: " + this.schema).toString());
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(RouteShare self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || self.schema != 1) {
            output.encodeIntElement(serialDesc, 0, self.schema);
        }
        output.encodeSerializableElement(serialDesc, 1, Route$$serializer.INSTANCE, self.route);
        output.encodeStringElement(serialDesc, 2, self.title);
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.summary, "")) {
            output.encodeStringElement(serialDesc, 3, self.summary);
        }
        output.encodeStringElement(serialDesc, 4, self.fingerprint);
    }

    public RouteShare(int schema, Route route, String title, String summary, String fingerprint) {
        Intrinsics.checkNotNullParameter(route, "route");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(fingerprint, "fingerprint");
        this.schema = schema;
        this.route = route;
        this.title = title;
        this.summary = summary;
        this.fingerprint = fingerprint;
        if (this.schema == 1) {
        } else {
            throw new IllegalArgumentException(("unsupported route share schema: " + this.schema).toString());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RouteShare(int i, Route route, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        int i3;
        String str4;
        if ((i2 & 1) == 0) {
            i3 = i;
        } else {
            i3 = 1;
        }
        if ((i2 & 8) == 0) {
            str4 = str2;
        } else {
            str4 = "";
        }
        this(i3, route, str, str4, str3);
    }

    public final int getSchema() {
        return this.schema;
    }

    public final Route getRoute() {
        return this.route;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final String encode() {
        return json.encodeToString(INSTANCE.serializer(), this);
    }

    /* JADX INFO: compiled from: RouteShare.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\rJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/mibot/core/replay/RouteShare$Companion;", "", "<init>", "()V", "SCHEMA", "", "json", "Lkotlinx/serialization/json/Json;", "of", "Lcom/mibot/core/replay/RouteShare;", "route", "Lcom/mibot/core/replay/Route;", ChatSearchUnits.TITLE, "", ShellService.KEY_COPY_SUMMARY, "decode", "s", "serializer", "Lkotlinx/serialization/KSerializer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final KSerializer<RouteShare> serializer() {
            return RouteShare$$serializer.INSTANCE;
        }

        public static /* synthetic */ RouteShare of$default(Companion companion, Route route, String str, String str2, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = "";
            }
            return companion.of(route, str, str2);
        }

        public final RouteShare of(Route route, String title, String summary) {
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(summary, "summary");
            return new RouteShare(0, route, title, summary, RouteFingerprint.INSTANCE.of(route), 1, (DefaultConstructorMarker) null);
        }

        public final RouteShare decode(String s) {
            Intrinsics.checkNotNullParameter(s, "s");
            return (RouteShare) RouteShare.json.decodeFromString(serializer(), s);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$2(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
