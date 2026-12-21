package com.openminis.app.ui.chat;

import android.net.Uri;
import com.openminis.app.data.model.LLMMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bw\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003HÆ\u0003J\u0087\u0001\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011¨\u0006)"}, d2 = {"Lcom/openminis/app/ui/chat/PreparedAttachments;", "", "imageParts", "", "Lcom/openminis/app/data/model/LLMMessage$ImagePart;", "imageUris", "Landroid/net/Uri;", "attachmentNames", "", "mediaRefPartsJson", "imageUploadPaths", "attachedFilesXml", "nonImageUris", "imageModelNotes", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getImageParts", "()Ljava/util/List;", "getImageUris", "getAttachmentNames", "getMediaRefPartsJson", "getImageUploadPaths", "getAttachedFilesXml", "()Ljava/lang/String;", "getNonImageUris", "getImageModelNotes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PreparedAttachments {
    public static final int $stable = 8;
    private final String attachedFilesXml;
    private final List<String> attachmentNames;
    private final List<String> imageModelNotes;
    private final List<LLMMessage.ImagePart> imageParts;
    private final List<String> imageUploadPaths;
    private final List<Uri> imageUris;
    private final List<String> mediaRefPartsJson;
    private final List<Uri> nonImageUris;

    public final List<LLMMessage.ImagePart> component1() {
        return this.imageParts;
    }

    public final List<Uri> component2() {
        return this.imageUris;
    }

    public final List<String> component3() {
        return this.attachmentNames;
    }

    public final List<String> component4() {
        return this.mediaRefPartsJson;
    }

    public final List<String> component5() {
        return this.imageUploadPaths;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAttachedFilesXml() {
        return this.attachedFilesXml;
    }

    public final List<Uri> component7() {
        return this.nonImageUris;
    }

    public final List<String> component8() {
        return this.imageModelNotes;
    }

    public final PreparedAttachments copy(List<LLMMessage.ImagePart> imageParts, List<? extends Uri> imageUris, List<String> attachmentNames, List<String> mediaRefPartsJson, List<String> imageUploadPaths, String attachedFilesXml, List<? extends Uri> nonImageUris, List<String> imageModelNotes) {
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        Intrinsics.checkNotNullParameter(attachmentNames, "attachmentNames");
        Intrinsics.checkNotNullParameter(mediaRefPartsJson, "mediaRefPartsJson");
        Intrinsics.checkNotNullParameter(imageUploadPaths, "imageUploadPaths");
        Intrinsics.checkNotNullParameter(nonImageUris, "nonImageUris");
        Intrinsics.checkNotNullParameter(imageModelNotes, "imageModelNotes");
        return new PreparedAttachments(imageParts, imageUris, attachmentNames, mediaRefPartsJson, imageUploadPaths, attachedFilesXml, nonImageUris, imageModelNotes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreparedAttachments)) {
            return false;
        }
        PreparedAttachments preparedAttachments = (PreparedAttachments) other;
        return Intrinsics.areEqual(this.imageParts, preparedAttachments.imageParts) && Intrinsics.areEqual(this.imageUris, preparedAttachments.imageUris) && Intrinsics.areEqual(this.attachmentNames, preparedAttachments.attachmentNames) && Intrinsics.areEqual(this.mediaRefPartsJson, preparedAttachments.mediaRefPartsJson) && Intrinsics.areEqual(this.imageUploadPaths, preparedAttachments.imageUploadPaths) && Intrinsics.areEqual(this.attachedFilesXml, preparedAttachments.attachedFilesXml) && Intrinsics.areEqual(this.nonImageUris, preparedAttachments.nonImageUris) && Intrinsics.areEqual(this.imageModelNotes, preparedAttachments.imageModelNotes);
    }

    public int hashCode() {
        return (((((((((((((this.imageParts.hashCode() * 31) + this.imageUris.hashCode()) * 31) + this.attachmentNames.hashCode()) * 31) + this.mediaRefPartsJson.hashCode()) * 31) + this.imageUploadPaths.hashCode()) * 31) + (this.attachedFilesXml == null ? 0 : this.attachedFilesXml.hashCode())) * 31) + this.nonImageUris.hashCode()) * 31) + this.imageModelNotes.hashCode();
    }

    public String toString() {
        return "PreparedAttachments(imageParts=" + this.imageParts + ", imageUris=" + this.imageUris + ", attachmentNames=" + this.attachmentNames + ", mediaRefPartsJson=" + this.mediaRefPartsJson + ", imageUploadPaths=" + this.imageUploadPaths + ", attachedFilesXml=" + this.attachedFilesXml + ", nonImageUris=" + this.nonImageUris + ", imageModelNotes=" + this.imageModelNotes + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreparedAttachments(List<LLMMessage.ImagePart> imageParts, List<? extends Uri> imageUris, List<String> attachmentNames, List<String> mediaRefPartsJson, List<String> imageUploadPaths, String attachedFilesXml, List<? extends Uri> nonImageUris, List<String> imageModelNotes) {
        Intrinsics.checkNotNullParameter(imageParts, "imageParts");
        Intrinsics.checkNotNullParameter(imageUris, "imageUris");
        Intrinsics.checkNotNullParameter(attachmentNames, "attachmentNames");
        Intrinsics.checkNotNullParameter(mediaRefPartsJson, "mediaRefPartsJson");
        Intrinsics.checkNotNullParameter(imageUploadPaths, "imageUploadPaths");
        Intrinsics.checkNotNullParameter(nonImageUris, "nonImageUris");
        Intrinsics.checkNotNullParameter(imageModelNotes, "imageModelNotes");
        this.imageParts = imageParts;
        this.imageUris = imageUris;
        this.attachmentNames = attachmentNames;
        this.mediaRefPartsJson = mediaRefPartsJson;
        this.imageUploadPaths = imageUploadPaths;
        this.attachedFilesXml = attachedFilesXml;
        this.nonImageUris = nonImageUris;
        this.imageModelNotes = imageModelNotes;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreparedAttachments(List list, List list2, List list3, List list4, List list5, String str, List list6, List list7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        if ((i & 128) == 0) {
            listEmptyList = list7;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this(list, list2, list3, list4, list5, str, list6, listEmptyList);
    }

    public final List<LLMMessage.ImagePart> getImageParts() {
        return this.imageParts;
    }

    public final List<Uri> getImageUris() {
        return this.imageUris;
    }

    public final List<String> getAttachmentNames() {
        return this.attachmentNames;
    }

    public final List<String> getMediaRefPartsJson() {
        return this.mediaRefPartsJson;
    }

    public final List<String> getImageUploadPaths() {
        return this.imageUploadPaths;
    }

    public final String getAttachedFilesXml() {
        return this.attachedFilesXml;
    }

    public final List<Uri> getNonImageUris() {
        return this.nonImageUris;
    }

    public final List<String> getImageModelNotes() {
        return this.imageModelNotes;
    }
}
