package com.omegabot.ui;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaChatHome.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/omegabot/ui/OmegaChatModelInfo;", "", "label", "", "noModel", "", "openPicker", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getNoModel", "()Z", "getOpenPicker", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OmegaChatModelInfo {
    public static final int $stable = 0;
    private final String label;
    private final boolean noModel;
    private final Function0<Unit> openPicker;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OmegaChatModelInfo copy$default(OmegaChatModelInfo omegaChatModelInfo, String str, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = omegaChatModelInfo.label;
        }
        if ((i & 2) != 0) {
            z = omegaChatModelInfo.noModel;
        }
        if ((i & 4) != 0) {
            function0 = omegaChatModelInfo.openPicker;
        }
        return omegaChatModelInfo.copy(str, z, function0);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getNoModel() {
        return this.noModel;
    }

    public final Function0<Unit> component3() {
        return this.openPicker;
    }

    public final OmegaChatModelInfo copy(String label, boolean noModel, Function0<Unit> openPicker) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(openPicker, "openPicker");
        return new OmegaChatModelInfo(label, noModel, openPicker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OmegaChatModelInfo)) {
            return false;
        }
        OmegaChatModelInfo omegaChatModelInfo = (OmegaChatModelInfo) other;
        return Intrinsics.areEqual(this.label, omegaChatModelInfo.label) && this.noModel == omegaChatModelInfo.noModel && Intrinsics.areEqual(this.openPicker, omegaChatModelInfo.openPicker);
    }

    public int hashCode() {
        return (((this.label.hashCode() * 31) + Boolean.hashCode(this.noModel)) * 31) + this.openPicker.hashCode();
    }

    public String toString() {
        return "OmegaChatModelInfo(label=" + this.label + ", noModel=" + this.noModel + ", openPicker=" + this.openPicker + ")";
    }

    public OmegaChatModelInfo(String label, boolean noModel, Function0<Unit> openPicker) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(openPicker, "openPicker");
        this.label = label;
        this.noModel = noModel;
        this.openPicker = openPicker;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean getNoModel() {
        return this.noModel;
    }

    public final Function0<Unit> getOpenPicker() {
        return this.openPicker;
    }
}
