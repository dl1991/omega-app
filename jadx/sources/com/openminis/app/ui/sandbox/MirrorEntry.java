package com.openminis.app.ui.sandbox;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MirrorSettingsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006$"}, d2 = {"Lcom/openminis/app/ui/sandbox/MirrorEntry;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "baseURL", "testURL", "category", "Lcom/openminis/app/ui/sandbox/MirrorCategory;", "region", "isOfficial", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/ui/sandbox/MirrorCategory;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getBaseURL", "getTestURL", "getCategory", "()Lcom/openminis/app/ui/sandbox/MirrorCategory;", "getRegion", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MirrorEntry {
    public static final int $stable = 0;
    private final String baseURL;
    private final MirrorCategory category;
    private final String id;
    private final boolean isOfficial;
    private final String name;
    private final String region;
    private final String testURL;

    public static /* synthetic */ MirrorEntry copy$default(MirrorEntry mirrorEntry, String str, String str2, String str3, String str4, MirrorCategory mirrorCategory, String str5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mirrorEntry.id;
        }
        if ((i & 2) != 0) {
            str2 = mirrorEntry.name;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = mirrorEntry.baseURL;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = mirrorEntry.testURL;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            mirrorCategory = mirrorEntry.category;
        }
        MirrorCategory mirrorCategory2 = mirrorCategory;
        if ((i & 32) != 0) {
            str5 = mirrorEntry.region;
        }
        String str9 = str5;
        if ((i & 64) != 0) {
            z = mirrorEntry.isOfficial;
        }
        return mirrorEntry.copy(str, str6, str7, str8, mirrorCategory2, str9, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBaseURL() {
        return this.baseURL;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTestURL() {
        return this.testURL;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MirrorCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsOfficial() {
        return this.isOfficial;
    }

    public final MirrorEntry copy(String id, String name, String baseURL, String testURL, MirrorCategory category, String region, boolean isOfficial) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        Intrinsics.checkNotNullParameter(testURL, "testURL");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(region, "region");
        return new MirrorEntry(id, name, baseURL, testURL, category, region, isOfficial);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MirrorEntry)) {
            return false;
        }
        MirrorEntry mirrorEntry = (MirrorEntry) other;
        return Intrinsics.areEqual(this.id, mirrorEntry.id) && Intrinsics.areEqual(this.name, mirrorEntry.name) && Intrinsics.areEqual(this.baseURL, mirrorEntry.baseURL) && Intrinsics.areEqual(this.testURL, mirrorEntry.testURL) && this.category == mirrorEntry.category && Intrinsics.areEqual(this.region, mirrorEntry.region) && this.isOfficial == mirrorEntry.isOfficial;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.baseURL.hashCode()) * 31) + this.testURL.hashCode()) * 31) + this.category.hashCode()) * 31) + this.region.hashCode()) * 31) + Boolean.hashCode(this.isOfficial);
    }

    public String toString() {
        return "MirrorEntry(id=" + this.id + ", name=" + this.name + ", baseURL=" + this.baseURL + ", testURL=" + this.testURL + ", category=" + this.category + ", region=" + this.region + ", isOfficial=" + this.isOfficial + ")";
    }

    public MirrorEntry(String id, String name, String baseURL, String testURL, MirrorCategory category, String region, boolean isOfficial) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(baseURL, "baseURL");
        Intrinsics.checkNotNullParameter(testURL, "testURL");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(region, "region");
        this.id = id;
        this.name = name;
        this.baseURL = baseURL;
        this.testURL = testURL;
        this.category = category;
        this.region = region;
        this.isOfficial = isOfficial;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MirrorEntry(String str, String str2, String str3, String str4, MirrorCategory mirrorCategory, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i & 64) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        this(str, str2, str3, str4, mirrorCategory, str5, z2);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getBaseURL() {
        return this.baseURL;
    }

    public final String getTestURL() {
        return this.testURL;
    }

    public final MirrorCategory getCategory() {
        return this.category;
    }

    public final String getRegion() {
        return this.region;
    }

    public final boolean isOfficial() {
        return this.isOfficial;
    }
}
