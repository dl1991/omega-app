package com.openminis.app.ui.chat;

import android.net.Uri;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JS\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÖ\u0001J\t\u0010 \u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/openminis/app/ui/chat/PastedParts;", "", "partsJson", "", "", "modelText", "uiNames", "uiUris", "Landroid/net/Uri;", "consumedIds", "", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Set;)V", "getPartsJson", "()Ljava/util/List;", "getModelText", "()Ljava/lang/String;", "getUiNames", "getUiUris", "getConsumedIds", "()Ljava/util/Set;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PastedParts {
    public static final int $stable = 8;
    private final Set<Integer> consumedIds;
    private final String modelText;
    private final List<String> partsJson;
    private final List<String> uiNames;
    private final List<Uri> uiUris;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PastedParts copy$default(PastedParts pastedParts, List list, String str, List list2, List list3, Set set, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pastedParts.partsJson;
        }
        if ((i & 2) != 0) {
            str = pastedParts.modelText;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            list2 = pastedParts.uiNames;
        }
        List list4 = list2;
        if ((i & 8) != 0) {
            list3 = pastedParts.uiUris;
        }
        List list5 = list3;
        if ((i & 16) != 0) {
            set = pastedParts.consumedIds;
        }
        return pastedParts.copy(list, str2, list4, list5, set);
    }

    public final List<String> component1() {
        return this.partsJson;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModelText() {
        return this.modelText;
    }

    public final List<String> component3() {
        return this.uiNames;
    }

    public final List<Uri> component4() {
        return this.uiUris;
    }

    public final Set<Integer> component5() {
        return this.consumedIds;
    }

    public final PastedParts copy(List<String> partsJson, String modelText, List<String> uiNames, List<? extends Uri> uiUris, Set<Integer> consumedIds) {
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        Intrinsics.checkNotNullParameter(modelText, "modelText");
        Intrinsics.checkNotNullParameter(uiNames, "uiNames");
        Intrinsics.checkNotNullParameter(uiUris, "uiUris");
        Intrinsics.checkNotNullParameter(consumedIds, "consumedIds");
        return new PastedParts(partsJson, modelText, uiNames, uiUris, consumedIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PastedParts)) {
            return false;
        }
        PastedParts pastedParts = (PastedParts) other;
        return Intrinsics.areEqual(this.partsJson, pastedParts.partsJson) && Intrinsics.areEqual(this.modelText, pastedParts.modelText) && Intrinsics.areEqual(this.uiNames, pastedParts.uiNames) && Intrinsics.areEqual(this.uiUris, pastedParts.uiUris) && Intrinsics.areEqual(this.consumedIds, pastedParts.consumedIds);
    }

    public int hashCode() {
        return (((((((this.partsJson.hashCode() * 31) + this.modelText.hashCode()) * 31) + this.uiNames.hashCode()) * 31) + this.uiUris.hashCode()) * 31) + this.consumedIds.hashCode();
    }

    public String toString() {
        return "PastedParts(partsJson=" + this.partsJson + ", modelText=" + this.modelText + ", uiNames=" + this.uiNames + ", uiUris=" + this.uiUris + ", consumedIds=" + this.consumedIds + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PastedParts(List<String> partsJson, String modelText, List<String> uiNames, List<? extends Uri> uiUris, Set<Integer> consumedIds) {
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        Intrinsics.checkNotNullParameter(modelText, "modelText");
        Intrinsics.checkNotNullParameter(uiNames, "uiNames");
        Intrinsics.checkNotNullParameter(uiUris, "uiUris");
        Intrinsics.checkNotNullParameter(consumedIds, "consumedIds");
        this.partsJson = partsJson;
        this.modelText = modelText;
        this.uiNames = uiNames;
        this.uiUris = uiUris;
        this.consumedIds = consumedIds;
    }

    public final List<String> getPartsJson() {
        return this.partsJson;
    }

    public final String getModelText() {
        return this.modelText;
    }

    public final List<String> getUiNames() {
        return this.uiNames;
    }

    public final List<Uri> getUiUris() {
        return this.uiUris;
    }

    public final Set<Integer> getConsumedIds() {
        return this.consumedIds;
    }
}
