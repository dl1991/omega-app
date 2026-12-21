package com.mibot.core.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageDigest.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/mibot/core/cap/web/PageRead;", "", "maxChars", "", "offset", "unfold", "", ImagesContract.URL, "", "lazy", "<init>", "(IIZLjava/lang/String;Z)V", "getMaxChars", "()I", "getOffset", "getUnfold", "()Z", "getUrl", "()Ljava/lang/String;", "getLazy", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PageRead {
    private final boolean lazy;
    private final int maxChars;
    private final int offset;
    private final boolean unfold;
    private final String url;

    public static /* synthetic */ PageRead copy$default(PageRead pageRead, int i, int i2, boolean z, String str, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = pageRead.maxChars;
        }
        if ((i3 & 2) != 0) {
            i2 = pageRead.offset;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            z = pageRead.unfold;
        }
        boolean z3 = z;
        if ((i3 & 8) != 0) {
            str = pageRead.url;
        }
        String str2 = str;
        if ((i3 & 16) != 0) {
            z2 = pageRead.lazy;
        }
        return pageRead.copy(i, i4, z3, str2, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMaxChars() {
        return this.maxChars;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOffset() {
        return this.offset;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUnfold() {
        return this.unfold;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getLazy() {
        return this.lazy;
    }

    public final PageRead copy(int maxChars, int offset, boolean unfold, String url, boolean lazy) {
        return new PageRead(maxChars, offset, unfold, url, lazy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageRead)) {
            return false;
        }
        PageRead pageRead = (PageRead) other;
        return this.maxChars == pageRead.maxChars && this.offset == pageRead.offset && this.unfold == pageRead.unfold && Intrinsics.areEqual(this.url, pageRead.url) && this.lazy == pageRead.lazy;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.maxChars) * 31) + Integer.hashCode(this.offset)) * 31) + Boolean.hashCode(this.unfold)) * 31) + (this.url == null ? 0 : this.url.hashCode())) * 31) + Boolean.hashCode(this.lazy);
    }

    public String toString() {
        return "PageRead(maxChars=" + this.maxChars + ", offset=" + this.offset + ", unfold=" + this.unfold + ", url=" + this.url + ", lazy=" + this.lazy + ")";
    }

    public PageRead(int maxChars, int offset, boolean unfold, String url, boolean lazy) {
        this.maxChars = maxChars;
        this.offset = offset;
        this.unfold = unfold;
        this.url = url;
        this.lazy = lazy;
    }

    public /* synthetic */ PageRead(int i, int i2, boolean z, String str, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? true : z2);
    }

    public final int getMaxChars() {
        return this.maxChars;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final boolean getUnfold() {
        return this.unfold;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean getLazy() {
        return this.lazy;
    }
}
