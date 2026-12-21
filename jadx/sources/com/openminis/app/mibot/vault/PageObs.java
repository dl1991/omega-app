package com.openminis.app.mibot.vault;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: AutoKeyCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b \b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0001-Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jm\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020\u00052\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u000eHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006."}, d2 = {"Lcom/openminis/app/mibot/vault/PageObs;", "", "state", "", "onKeys", "", "rendered", "dialogOpen", "nameEmpty", "createFound", "confirmFound", "formOnPage", "path", "precheck", "", "<init>", "(Ljava/lang/String;ZZZZZZZLjava/lang/String;I)V", "getState", "()Ljava/lang/String;", "getOnKeys", "()Z", "getRendered", "getDialogOpen", "getNameEmpty", "getCreateFound", "getConfirmFound", "getFormOnPage", "getPath", "getPrecheck", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PageObs {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean confirmFound;
    private final boolean createFound;
    private final boolean dialogOpen;
    private final boolean formOnPage;
    private final boolean nameEmpty;
    private final boolean onKeys;
    private final String path;
    private final int precheck;
    private final boolean rendered;
    private final String state;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getPrecheck() {
        return this.precheck;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOnKeys() {
        return this.onKeys;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getRendered() {
        return this.rendered;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDialogOpen() {
        return this.dialogOpen;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getNameEmpty() {
        return this.nameEmpty;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getCreateFound() {
        return this.createFound;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getConfirmFound() {
        return this.confirmFound;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getFormOnPage() {
        return this.formOnPage;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final PageObs copy(String state, boolean onKeys, boolean rendered, boolean dialogOpen, boolean nameEmpty, boolean createFound, boolean confirmFound, boolean formOnPage, String path, int precheck) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(path, "path");
        return new PageObs(state, onKeys, rendered, dialogOpen, nameEmpty, createFound, confirmFound, formOnPage, path, precheck);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageObs)) {
            return false;
        }
        PageObs pageObs = (PageObs) other;
        return Intrinsics.areEqual(this.state, pageObs.state) && this.onKeys == pageObs.onKeys && this.rendered == pageObs.rendered && this.dialogOpen == pageObs.dialogOpen && this.nameEmpty == pageObs.nameEmpty && this.createFound == pageObs.createFound && this.confirmFound == pageObs.confirmFound && this.formOnPage == pageObs.formOnPage && Intrinsics.areEqual(this.path, pageObs.path) && this.precheck == pageObs.precheck;
    }

    public int hashCode() {
        return (((((((((((((((((this.state.hashCode() * 31) + Boolean.hashCode(this.onKeys)) * 31) + Boolean.hashCode(this.rendered)) * 31) + Boolean.hashCode(this.dialogOpen)) * 31) + Boolean.hashCode(this.nameEmpty)) * 31) + Boolean.hashCode(this.createFound)) * 31) + Boolean.hashCode(this.confirmFound)) * 31) + Boolean.hashCode(this.formOnPage)) * 31) + this.path.hashCode()) * 31) + Integer.hashCode(this.precheck);
    }

    public String toString() {
        return "PageObs(state=" + this.state + ", onKeys=" + this.onKeys + ", rendered=" + this.rendered + ", dialogOpen=" + this.dialogOpen + ", nameEmpty=" + this.nameEmpty + ", createFound=" + this.createFound + ", confirmFound=" + this.confirmFound + ", formOnPage=" + this.formOnPage + ", path=" + this.path + ", precheck=" + this.precheck + ")";
    }

    public PageObs(String state, boolean onKeys, boolean rendered, boolean dialogOpen, boolean nameEmpty, boolean createFound, boolean confirmFound, boolean formOnPage, String path, int precheck) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(path, "path");
        this.state = state;
        this.onKeys = onKeys;
        this.rendered = rendered;
        this.dialogOpen = dialogOpen;
        this.nameEmpty = nameEmpty;
        this.createFound = createFound;
        this.confirmFound = confirmFound;
        this.formOnPage = formOnPage;
        this.path = path;
        this.precheck = precheck;
    }

    public /* synthetic */ PageObs(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? false : z3, (i2 & 16) != 0 ? false : z4, (i2 & 32) != 0 ? false : z5, (i2 & 64) != 0 ? false : z6, (i2 & 128) == 0 ? z7 : false, (i2 & 256) != 0 ? "" : str2, (i2 & 512) != 0 ? -1 : i);
    }

    public final String getState() {
        return this.state;
    }

    public final boolean getOnKeys() {
        return this.onKeys;
    }

    public final boolean getRendered() {
        return this.rendered;
    }

    public final boolean getDialogOpen() {
        return this.dialogOpen;
    }

    public final boolean getNameEmpty() {
        return this.nameEmpty;
    }

    public final boolean getCreateFound() {
        return this.createFound;
    }

    public final boolean getConfirmFound() {
        return this.confirmFound;
    }

    public final boolean getFormOnPage() {
        return this.formOnPage;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getPrecheck() {
        return this.precheck;
    }

    /* JADX INFO: compiled from: AutoKeyCore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/vault/PageObs$Companion;", "", "<init>", "()V", "parse", "Lcom/openminis/app/mibot/vault/PageObs;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PageObs parse(JSONObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            String strOptString = o.optString("state", "unknown");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            boolean zOptBoolean = o.optBoolean("onKeys");
            boolean zOptBoolean2 = o.optBoolean("rendered", true);
            boolean zOptBoolean3 = o.optBoolean("dialogOpen");
            boolean zOptBoolean4 = o.optBoolean("nameEmpty");
            boolean zOptBoolean5 = o.optBoolean("createFound");
            boolean zOptBoolean6 = o.optBoolean("confirmFound");
            boolean zOptBoolean7 = o.optBoolean("formOnPage");
            String strOptString2 = o.optString("path");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            return new PageObs(strOptString, zOptBoolean, zOptBoolean2, zOptBoolean3, zOptBoolean4, zOptBoolean5, zOptBoolean6, zOptBoolean7, strOptString2, o.optInt("precheck", -1));
        }
    }
}
