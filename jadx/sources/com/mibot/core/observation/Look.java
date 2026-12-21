package com.mibot.core.observation;

import com.mibot.core.verify.Verifier;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Observation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mibot/core/observation/Look;", "", "observations", "", "Lcom/mibot/core/observation/Observation;", Verifier.IMAGE, "", "protected", "", "<init>", "(Ljava/util/List;[BZ)V", "getObservations", "()Ljava/util/List;", "getImage", "()[B", "getProtected", "()Z", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Look {
    private final byte[] image;
    private final List<Observation> observations;
    private final boolean protected;

    public Look(List<Observation> observations, byte[] image, boolean z) {
        Intrinsics.checkNotNullParameter(observations, "observations");
        this.observations = observations;
        this.image = image;
        this.protected = z;
    }

    public /* synthetic */ Look(List list, byte[] bArr, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : bArr, (i & 4) != 0 ? false : z);
    }

    public final byte[] getImage() {
        return this.image;
    }

    public final List<Observation> getObservations() {
        return this.observations;
    }

    public final boolean getProtected() {
        return this.protected;
    }
}
