package com.openminis.app.agent;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SoulStore.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/agent/SoulFile;", "", "metadata", "Lcom/openminis/app/agent/SoulMetadata;", ChatSearchUnits.BODY, "", "<init>", "(Lcom/openminis/app/agent/SoulMetadata;Ljava/lang/String;)V", "getMetadata", "()Lcom/openminis/app/agent/SoulMetadata;", "getBody", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SoulFile {
    public static final int $stable = 0;
    private final String body;
    private final SoulMetadata metadata;

    public static /* synthetic */ SoulFile copy$default(SoulFile soulFile, SoulMetadata soulMetadata, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            soulMetadata = soulFile.metadata;
        }
        if ((i & 2) != 0) {
            str = soulFile.body;
        }
        return soulFile.copy(soulMetadata, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SoulMetadata getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final SoulFile copy(SoulMetadata metadata, String body) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(body, "body");
        return new SoulFile(metadata, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoulFile)) {
            return false;
        }
        SoulFile soulFile = (SoulFile) other;
        return Intrinsics.areEqual(this.metadata, soulFile.metadata) && Intrinsics.areEqual(this.body, soulFile.body);
    }

    public int hashCode() {
        return (this.metadata.hashCode() * 31) + this.body.hashCode();
    }

    public String toString() {
        return "SoulFile(metadata=" + this.metadata + ", body=" + this.body + ")";
    }

    public SoulFile(SoulMetadata metadata, String body) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(body, "body");
        this.metadata = metadata;
        this.body = body;
    }

    public final String getBody() {
        return this.body;
    }

    public final SoulMetadata getMetadata() {
        return this.metadata;
    }
}
