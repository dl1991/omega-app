package com.openminis.app.ui.components;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageGalleryViewer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0001HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/ui/components/ImageGalleryItem;", "", "model", "caption", "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "getModel", "()Ljava/lang/Object;", "getCaption", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ImageGalleryItem {
    public static final int $stable = 8;
    private final String caption;
    private final Object model;

    public static /* synthetic */ ImageGalleryItem copy$default(ImageGalleryItem imageGalleryItem, Object obj, String str, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = imageGalleryItem.model;
        }
        if ((i & 2) != 0) {
            str = imageGalleryItem.caption;
        }
        return imageGalleryItem.copy(obj, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCaption() {
        return this.caption;
    }

    public final ImageGalleryItem copy(Object model, String caption) {
        Intrinsics.checkNotNullParameter(model, "model");
        return new ImageGalleryItem(model, caption);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageGalleryItem)) {
            return false;
        }
        ImageGalleryItem imageGalleryItem = (ImageGalleryItem) other;
        return Intrinsics.areEqual(this.model, imageGalleryItem.model) && Intrinsics.areEqual(this.caption, imageGalleryItem.caption);
    }

    public int hashCode() {
        return (this.model.hashCode() * 31) + (this.caption == null ? 0 : this.caption.hashCode());
    }

    public String toString() {
        return "ImageGalleryItem(model=" + this.model + ", caption=" + this.caption + ")";
    }

    public ImageGalleryItem(Object model, String caption) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
        this.caption = caption;
    }

    public /* synthetic */ ImageGalleryItem(Object obj, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? null : str);
    }

    public final Object getModel() {
        return this.model;
    }

    public final String getCaption() {
        return this.caption;
    }
}
