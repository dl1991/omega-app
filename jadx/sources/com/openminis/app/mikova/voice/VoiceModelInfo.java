package com.openminis.app.mikova.voice;

import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceEngine.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/openminis/app/mikova/voice/VoiceModelInfo;", "", "kind", "Lcom/openminis/app/mikova/voice/VoiceModelKind;", "id", "", "filename", ImagesContract.URL, "approxBytes", "", ChatSearchUnits.TITLE, "subtitle", "<init>", "(Lcom/openminis/app/mikova/voice/VoiceModelKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getKind", "()Lcom/openminis/app/mikova/voice/VoiceModelKind;", "getId", "()Ljava/lang/String;", "getFilename", "getUrl", "getApproxBytes", "()J", "getTitle", "getSubtitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VoiceModelInfo {
    public static final int $stable = 0;
    private final long approxBytes;
    private final String filename;
    private final String id;
    private final VoiceModelKind kind;
    private final String subtitle;
    private final String title;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VoiceModelKind getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFilename() {
        return this.filename;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getApproxBytes() {
        return this.approxBytes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final VoiceModelInfo copy(VoiceModelKind kind, String id, String filename, String url, long approxBytes, String title, String subtitle) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        return new VoiceModelInfo(kind, id, filename, url, approxBytes, title, subtitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceModelInfo)) {
            return false;
        }
        VoiceModelInfo voiceModelInfo = (VoiceModelInfo) other;
        return this.kind == voiceModelInfo.kind && Intrinsics.areEqual(this.id, voiceModelInfo.id) && Intrinsics.areEqual(this.filename, voiceModelInfo.filename) && Intrinsics.areEqual(this.url, voiceModelInfo.url) && this.approxBytes == voiceModelInfo.approxBytes && Intrinsics.areEqual(this.title, voiceModelInfo.title) && Intrinsics.areEqual(this.subtitle, voiceModelInfo.subtitle);
    }

    public int hashCode() {
        return (((((((((((this.kind.hashCode() * 31) + this.id.hashCode()) * 31) + this.filename.hashCode()) * 31) + this.url.hashCode()) * 31) + Long.hashCode(this.approxBytes)) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode();
    }

    public String toString() {
        return "VoiceModelInfo(kind=" + this.kind + ", id=" + this.id + ", filename=" + this.filename + ", url=" + this.url + ", approxBytes=" + this.approxBytes + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
    }

    public VoiceModelInfo(VoiceModelKind kind, String id, String filename, String url, long approxBytes, String title, String subtitle) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.kind = kind;
        this.id = id;
        this.filename = filename;
        this.url = url;
        this.approxBytes = approxBytes;
        this.title = title;
        this.subtitle = subtitle;
    }

    public final VoiceModelKind getKind() {
        return this.kind;
    }

    public final String getId() {
        return this.id;
    }

    public final String getFilename() {
        return this.filename;
    }

    public final String getUrl() {
        return this.url;
    }

    public final long getApproxBytes() {
        return this.approxBytes;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }
}
