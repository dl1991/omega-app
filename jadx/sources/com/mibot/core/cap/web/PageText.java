package com.mibot.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebPort.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u001b\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007HÆ\u0003J\u001b\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0092\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u00072\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\rHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R#\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R#\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00061"}, d2 = {"Lcom/mibot/core/cap/web/PageText;", "", ImagesContract.URL, "", ChatSearchUnits.TITLE, "text", "links", "", "Lkotlin/Pair;", "images", "truncated", "", "nextOffset", "", "quality", "Lcom/mibot/core/cap/web/ReadQuality;", "netError", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Lcom/mibot/core/cap/web/ReadQuality;Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "getTitle", "getText", "getLinks", "()Ljava/util/List;", "getImages", "getTruncated", "()Z", "getNextOffset", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getQuality", "()Lcom/mibot/core/cap/web/ReadQuality;", "getNetError", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZLjava/lang/Integer;Lcom/mibot/core/cap/web/ReadQuality;Ljava/lang/String;)Lcom/mibot/core/cap/web/PageText;", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PageText {
    private final List<Pair<String, String>> images;
    private final List<Pair<String, String>> links;
    private final String netError;
    private final Integer nextOffset;
    private final ReadQuality quality;
    private final String text;
    private final String title;
    private final boolean truncated;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<Pair<String, String>> component4() {
        return this.links;
    }

    public final List<Pair<String, String>> component5() {
        return this.images;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getTruncated() {
        return this.truncated;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getNextOffset() {
        return this.nextOffset;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ReadQuality getQuality() {
        return this.quality;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNetError() {
        return this.netError;
    }

    public final PageText copy(String url, String title, String text, List<Pair<String, String>> links, List<Pair<String, String>> images, boolean truncated, Integer nextOffset, ReadQuality quality, String netError) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(images, "images");
        return new PageText(url, title, text, links, images, truncated, nextOffset, quality, netError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageText)) {
            return false;
        }
        PageText pageText = (PageText) other;
        return Intrinsics.areEqual(this.url, pageText.url) && Intrinsics.areEqual(this.title, pageText.title) && Intrinsics.areEqual(this.text, pageText.text) && Intrinsics.areEqual(this.links, pageText.links) && Intrinsics.areEqual(this.images, pageText.images) && this.truncated == pageText.truncated && Intrinsics.areEqual(this.nextOffset, pageText.nextOffset) && Intrinsics.areEqual(this.quality, pageText.quality) && Intrinsics.areEqual(this.netError, pageText.netError);
    }

    public int hashCode() {
        return (((((((((((((((this.url.hashCode() * 31) + this.title.hashCode()) * 31) + this.text.hashCode()) * 31) + this.links.hashCode()) * 31) + this.images.hashCode()) * 31) + Boolean.hashCode(this.truncated)) * 31) + (this.nextOffset == null ? 0 : this.nextOffset.hashCode())) * 31) + (this.quality == null ? 0 : this.quality.hashCode())) * 31) + (this.netError != null ? this.netError.hashCode() : 0);
    }

    public String toString() {
        return "PageText(url=" + this.url + ", title=" + this.title + ", text=" + this.text + ", links=" + this.links + ", images=" + this.images + ", truncated=" + this.truncated + ", nextOffset=" + this.nextOffset + ", quality=" + this.quality + ", netError=" + this.netError + ")";
    }

    public PageText(String url, String title, String text, List<Pair<String, String>> links, List<Pair<String, String>> images, boolean truncated, Integer nextOffset, ReadQuality quality, String netError) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(images, "images");
        this.url = url;
        this.title = title;
        this.text = text;
        this.links = links;
        this.images = images;
        this.truncated = truncated;
        this.nextOffset = nextOffset;
        this.quality = quality;
        this.netError = netError;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PageText(String str, String str2, String str3, List list, List list2, boolean z, Integer num, ReadQuality readQuality, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        ReadQuality readQuality2;
        String str5;
        if ((i & 128) == 0) {
            readQuality2 = readQuality;
        } else {
            readQuality2 = null;
        }
        if ((i & 256) == 0) {
            str5 = str4;
        } else {
            str5 = null;
        }
        this(str, str2, str3, list, list2, z, num, readQuality2, str5);
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getText() {
        return this.text;
    }

    public final List<Pair<String, String>> getLinks() {
        return this.links;
    }

    public final List<Pair<String, String>> getImages() {
        return this.images;
    }

    public final boolean getTruncated() {
        return this.truncated;
    }

    public final Integer getNextOffset() {
        return this.nextOffset;
    }

    public final ReadQuality getQuality() {
        return this.quality;
    }

    public final String getNetError() {
        return this.netError;
    }
}
