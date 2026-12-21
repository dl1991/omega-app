package com.openminis.app.sandbox.offload;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechSystem.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0003JC\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006!"}, d2 = {"Lcom/openminis/app/sandbox/offload/RecognizeRequest;", "", "language", "", "maxResults", "", "durationSec", "", "onDevice", "", "isCancelled", "Lkotlin/Function0;", "<init>", "(Ljava/lang/String;IJZLkotlin/jvm/functions/Function0;)V", "getLanguage", "()Ljava/lang/String;", "getMaxResults", "()I", "getDurationSec", "()J", "getOnDevice", "()Z", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecognizeRequest {
    public static final int $stable = 0;
    private final long durationSec;
    private final Function0<Boolean> isCancelled;
    private final String language;
    private final int maxResults;
    private final boolean onDevice;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecognizeRequest copy$default(RecognizeRequest recognizeRequest, String str, int i, long j, boolean z, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recognizeRequest.language;
        }
        if ((i2 & 2) != 0) {
            i = recognizeRequest.maxResults;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            j = recognizeRequest.durationSec;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            z = recognizeRequest.onDevice;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            function0 = recognizeRequest.isCancelled;
        }
        return recognizeRequest.copy(str, i3, j2, z2, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxResults() {
        return this.maxResults;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getDurationSec() {
        return this.durationSec;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getOnDevice() {
        return this.onDevice;
    }

    public final Function0<Boolean> component5() {
        return this.isCancelled;
    }

    public final RecognizeRequest copy(String language, int maxResults, long durationSec, boolean onDevice, Function0<Boolean> isCancelled) {
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        return new RecognizeRequest(language, maxResults, durationSec, onDevice, isCancelled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecognizeRequest)) {
            return false;
        }
        RecognizeRequest recognizeRequest = (RecognizeRequest) other;
        return Intrinsics.areEqual(this.language, recognizeRequest.language) && this.maxResults == recognizeRequest.maxResults && this.durationSec == recognizeRequest.durationSec && this.onDevice == recognizeRequest.onDevice && Intrinsics.areEqual(this.isCancelled, recognizeRequest.isCancelled);
    }

    public int hashCode() {
        return ((((((((this.language == null ? 0 : this.language.hashCode()) * 31) + Integer.hashCode(this.maxResults)) * 31) + Long.hashCode(this.durationSec)) * 31) + Boolean.hashCode(this.onDevice)) * 31) + this.isCancelled.hashCode();
    }

    public String toString() {
        return "RecognizeRequest(language=" + this.language + ", maxResults=" + this.maxResults + ", durationSec=" + this.durationSec + ", onDevice=" + this.onDevice + ", isCancelled=" + this.isCancelled + ")";
    }

    public RecognizeRequest(String language, int maxResults, long durationSec, boolean onDevice, Function0<Boolean> isCancelled) {
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        this.language = language;
        this.maxResults = maxResults;
        this.durationSec = durationSec;
        this.onDevice = onDevice;
        this.isCancelled = isCancelled;
    }

    public /* synthetic */ RecognizeRequest(String str, int i, long j, boolean z, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        Function0 function1;
        if ((i2 & 8) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        if ((i2 & 16) == 0) {
            function1 = function0;
        } else {
            function1 = new Function0() { // from class: com.openminis.app.sandbox.offload.RecognizeRequest$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(RecognizeRequest._init_$lambda$0());
                }
            };
        }
        this(str, i, j, z2, function1);
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getMaxResults() {
        return this.maxResults;
    }

    public final long getDurationSec() {
        return this.durationSec;
    }

    public final boolean getOnDevice() {
        return this.onDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    public final Function0<Boolean> isCancelled() {
        return this.isCancelled;
    }
}
