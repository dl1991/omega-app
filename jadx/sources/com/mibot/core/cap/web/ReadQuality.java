package com.mibot.core.cap.web;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageDigest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J_\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006*"}, d2 = {"Lcom/mibot/core/cap/web/ReadQuality;", "", "chars", "", "textDensity", "", "verdict", "Lcom/mibot/core/cap/web/ReadVerdict;", "cause", "", "published", "updated", "dialogs", "folded", "<init>", "(IDLcom/mibot/core/cap/web/ReadVerdict;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getChars", "()I", "getTextDensity", "()D", "getVerdict", "()Lcom/mibot/core/cap/web/ReadVerdict;", "getCause", "()Ljava/lang/String;", "getPublished", "getUpdated", "getDialogs", "getFolded", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReadQuality {
    private final String cause;
    private final int chars;
    private final int dialogs;
    private final int folded;
    private final String published;
    private final double textDensity;
    private final String updated;
    private final ReadVerdict verdict;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getChars() {
        return this.chars;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getTextDensity() {
        return this.textDensity;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ReadVerdict getVerdict() {
        return this.verdict;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCause() {
        return this.cause;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPublished() {
        return this.published;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUpdated() {
        return this.updated;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getDialogs() {
        return this.dialogs;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getFolded() {
        return this.folded;
    }

    public final ReadQuality copy(int chars, double textDensity, ReadVerdict verdict, String cause, String published, String updated, int dialogs, int folded) {
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        return new ReadQuality(chars, textDensity, verdict, cause, published, updated, dialogs, folded);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadQuality)) {
            return false;
        }
        ReadQuality readQuality = (ReadQuality) other;
        return this.chars == readQuality.chars && Double.compare(this.textDensity, readQuality.textDensity) == 0 && this.verdict == readQuality.verdict && Intrinsics.areEqual(this.cause, readQuality.cause) && Intrinsics.areEqual(this.published, readQuality.published) && Intrinsics.areEqual(this.updated, readQuality.updated) && this.dialogs == readQuality.dialogs && this.folded == readQuality.folded;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.chars) * 31) + Double.hashCode(this.textDensity)) * 31) + this.verdict.hashCode()) * 31) + (this.cause == null ? 0 : this.cause.hashCode())) * 31) + (this.published == null ? 0 : this.published.hashCode())) * 31) + (this.updated != null ? this.updated.hashCode() : 0)) * 31) + Integer.hashCode(this.dialogs)) * 31) + Integer.hashCode(this.folded);
    }

    public String toString() {
        return "ReadQuality(chars=" + this.chars + ", textDensity=" + this.textDensity + ", verdict=" + this.verdict + ", cause=" + this.cause + ", published=" + this.published + ", updated=" + this.updated + ", dialogs=" + this.dialogs + ", folded=" + this.folded + ")";
    }

    public ReadQuality(int chars, double textDensity, ReadVerdict verdict, String cause, String published, String updated, int dialogs, int folded) {
        Intrinsics.checkNotNullParameter(verdict, "verdict");
        this.chars = chars;
        this.textDensity = textDensity;
        this.verdict = verdict;
        this.cause = cause;
        this.published = published;
        this.updated = updated;
        this.dialogs = dialogs;
        this.folded = folded;
    }

    public /* synthetic */ ReadQuality(int i, double d, ReadVerdict readVerdict, String str, String str2, String str3, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, d, readVerdict, str, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? null : str3, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) != 0 ? 0 : i3);
    }

    public final int getChars() {
        return this.chars;
    }

    public final double getTextDensity() {
        return this.textDensity;
    }

    public final ReadVerdict getVerdict() {
        return this.verdict;
    }

    public final String getCause() {
        return this.cause;
    }

    public final String getPublished() {
        return this.published;
    }

    public final String getUpdated() {
        return this.updated;
    }

    public final int getDialogs() {
        return this.dialogs;
    }

    public final int getFolded() {
        return this.folded;
    }
}
