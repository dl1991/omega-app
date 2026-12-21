package com.omegabot.ui;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/omegabot/ui/OmegaRowSpec;", "", ChatSearchUnits.TITLE, "", "sub", "trailing", "danger", "", "onClick", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getSub", "getTrailing", "getDanger", "()Z", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OmegaRowSpec {
    public static final int $stable = 0;
    private final boolean danger;
    private final Function0<Unit> onClick;
    private final String sub;
    private final String title;
    private final String trailing;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OmegaRowSpec copy$default(OmegaRowSpec omegaRowSpec, String str, String str2, String str3, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = omegaRowSpec.title;
        }
        if ((i & 2) != 0) {
            str2 = omegaRowSpec.sub;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = omegaRowSpec.trailing;
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            z = omegaRowSpec.danger;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            function0 = omegaRowSpec.onClick;
        }
        return omegaRowSpec.copy(str, str4, str5, z2, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTrailing() {
        return this.trailing;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDanger() {
        return this.danger;
    }

    public final Function0<Unit> component5() {
        return this.onClick;
    }

    public final OmegaRowSpec copy(String title, String sub, String trailing, boolean danger, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        return new OmegaRowSpec(title, sub, trailing, danger, onClick);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmegaRowSpec)) {
            return false;
        }
        OmegaRowSpec omegaRowSpec = (OmegaRowSpec) other;
        return Intrinsics.areEqual(this.title, omegaRowSpec.title) && Intrinsics.areEqual(this.sub, omegaRowSpec.sub) && Intrinsics.areEqual(this.trailing, omegaRowSpec.trailing) && this.danger == omegaRowSpec.danger && Intrinsics.areEqual(this.onClick, omegaRowSpec.onClick);
    }

    public int hashCode() {
        return (((((((this.title.hashCode() * 31) + (this.sub == null ? 0 : this.sub.hashCode())) * 31) + (this.trailing != null ? this.trailing.hashCode() : 0)) * 31) + Boolean.hashCode(this.danger)) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "OmegaRowSpec(title=" + this.title + ", sub=" + this.sub + ", trailing=" + this.trailing + ", danger=" + this.danger + ", onClick=" + this.onClick + ")";
    }

    public OmegaRowSpec(String title, String sub, String trailing, boolean danger, Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.title = title;
        this.sub = sub;
        this.trailing = trailing;
        this.danger = danger;
        this.onClick = onClick;
    }

    public /* synthetic */ OmegaRowSpec(String str, String str2, String str3, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z, function0);
    }

    public final boolean getDanger() {
        return this.danger;
    }

    public final Function0<Unit> getOnClick() {
        return this.onClick;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTrailing() {
        return this.trailing;
    }
}
