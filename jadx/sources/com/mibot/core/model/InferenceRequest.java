package com.mibot.core.model;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: compiled from: InferenceRequest.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/mibot/core/model/InferenceRequest;", "", "protocol", "Lcom/mibot/core/model/InferenceProtocol;", "payload", "Lkotlinx/serialization/json/JsonObject;", "provider", "", "<init>", "(Lcom/mibot/core/model/InferenceProtocol;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)V", "getProtocol", "()Lcom/mibot/core/model/InferenceProtocol;", "getPayload", "()Lkotlinx/serialization/json/JsonObject;", "getProvider", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class InferenceRequest {
    private final JsonObject payload;
    private final InferenceProtocol protocol;
    private final String provider;

    public static /* synthetic */ InferenceRequest copy$default(InferenceRequest inferenceRequest, InferenceProtocol inferenceProtocol, JsonObject jsonObject, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            inferenceProtocol = inferenceRequest.protocol;
        }
        if ((i & 2) != 0) {
            jsonObject = inferenceRequest.payload;
        }
        if ((i & 4) != 0) {
            str = inferenceRequest.provider;
        }
        return inferenceRequest.copy(inferenceProtocol, jsonObject, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InferenceProtocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonObject getPayload() {
        return this.payload;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProvider() {
        return this.provider;
    }

    public final InferenceRequest copy(InferenceProtocol protocol, JsonObject payload, String provider) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new InferenceRequest(protocol, payload, provider);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InferenceRequest)) {
            return false;
        }
        InferenceRequest inferenceRequest = (InferenceRequest) other;
        return this.protocol == inferenceRequest.protocol && Intrinsics.areEqual(this.payload, inferenceRequest.payload) && Intrinsics.areEqual(this.provider, inferenceRequest.provider);
    }

    public int hashCode() {
        return (((this.protocol.hashCode() * 31) + this.payload.hashCode()) * 31) + this.provider.hashCode();
    }

    public String toString() {
        return "InferenceRequest(protocol=" + this.protocol + ", payload=" + this.payload + ", provider=" + this.provider + ")";
    }

    public InferenceRequest(InferenceProtocol protocol, JsonObject payload, String provider) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.protocol = protocol;
        this.payload = payload;
        this.provider = provider;
    }

    public final JsonObject getPayload() {
        return this.payload;
    }

    public final InferenceProtocol getProtocol() {
        return this.protocol;
    }

    public final String getProvider() {
        return this.provider;
    }
}
