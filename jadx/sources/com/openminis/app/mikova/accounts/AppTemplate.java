package com.openminis.app.mikova.accounts;

import androidx.autofill.HintConstants;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.mibot.cap.phone.shell.ShellService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AccountModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\u0010\u0010$\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b%\u0010\u0018J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0003Jf\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0001¢\u0006\u0004\b+\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00063"}, d2 = {"Lcom/openminis/app/mikova/accounts/AppTemplate;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "color", "Landroidx/compose/ui/graphics/Color;", "category", "Lcom/openminis/app/mikova/accounts/AppCategory;", "authType", "Lcom/openminis/app/mikova/accounts/AuthType;", ShellService.KEY_COPY_SUMMARY, "scopes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLcom/openminis/app/mikova/accounts/AppCategory;Lcom/openminis/app/mikova/accounts/AuthType;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getName", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getColor-0d7_KjU", "()J", "J", "getCategory", "()Lcom/openminis/app/mikova/accounts/AppCategory;", "getAuthType", "()Lcom/openminis/app/mikova/accounts/AuthType;", "getSummary", "getScopes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component4-0d7_KjU", "component5", "component6", "component7", "component8", "copy", "copy-uDo3WH8", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLcom/openminis/app/mikova/accounts/AppCategory;Lcom/openminis/app/mikova/accounts/AuthType;Ljava/lang/String;Ljava/util/List;)Lcom/openminis/app/mikova/accounts/AppTemplate;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AppTemplate {
    public static final int $stable = 8;
    private final AuthType authType;
    private final AppCategory category;
    private final long color;
    private final ImageVector icon;
    private final String id;
    private final String name;
    private final List<String> scopes;
    private final String summary;

    public /* synthetic */ AppTemplate(String str, String str2, ImageVector imageVector, long j, AppCategory appCategory, AuthType authType, String str3, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, imageVector, j, appCategory, authType, str3, list);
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
    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AppCategory getCategory() {
        return this.category;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AuthType getAuthType() {
        return this.authType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    public final List<String> component8() {
        return this.scopes;
    }

    /* JADX INFO: renamed from: copy-uDo3WH8, reason: not valid java name */
    public final AppTemplate m10074copyuDo3WH8(String id, String name, ImageVector icon, long color, AppCategory category, AuthType authType, String summary, List<String> scopes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(authType, "authType");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        return new AppTemplate(id, name, icon, color, category, authType, summary, scopes, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppTemplate)) {
            return false;
        }
        AppTemplate appTemplate = (AppTemplate) other;
        return Intrinsics.areEqual(this.id, appTemplate.id) && Intrinsics.areEqual(this.name, appTemplate.name) && Intrinsics.areEqual(this.icon, appTemplate.icon) && Color.m5204equalsimpl0(this.color, appTemplate.color) && this.category == appTemplate.category && this.authType == appTemplate.authType && Intrinsics.areEqual(this.summary, appTemplate.summary) && Intrinsics.areEqual(this.scopes, appTemplate.scopes);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.icon.hashCode()) * 31) + Color.m5210hashCodeimpl(this.color)) * 31) + this.category.hashCode()) * 31) + this.authType.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.scopes.hashCode();
    }

    public String toString() {
        return "AppTemplate(id=" + this.id + ", name=" + this.name + ", icon=" + this.icon + ", color=" + Color.m5211toStringimpl(this.color) + ", category=" + this.category + ", authType=" + this.authType + ", summary=" + this.summary + ", scopes=" + this.scopes + ")";
    }

    private AppTemplate(String id, String name, ImageVector icon, long color, AppCategory category, AuthType authType, String summary, List<String> scopes) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(authType, "authType");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        this.id = id;
        this.name = name;
        this.icon = icon;
        this.color = color;
        this.category = category;
        this.authType = authType;
        this.summary = summary;
        this.scopes = scopes;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AppTemplate(String str, String str2, ImageVector imageVector, long j, AppCategory appCategory, AuthType authType, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        if ((i & 128) == 0) {
            listEmptyList = list;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        this(str, str2, imageVector, j, appCategory, authType, str3, listEmptyList, null);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final ImageVector getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m10075getColor0d7_KjU() {
        return this.color;
    }

    public final AppCategory getCategory() {
        return this.category;
    }

    public final AuthType getAuthType() {
        return this.authType;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final List<String> getScopes() {
        return this.scopes;
    }
}
