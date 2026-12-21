package com.mibot.core.uistate;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScreenDiagnosis.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\nHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003Js\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006,"}, d2 = {"Lcom/mibot/core/uistate/ScreenFacts;", "", ScreenFamily.APP_PLACE, "", "hasWindow", "", "readableElements", "", "changing", "blackFrames", "", "texts", "passwordField", "anyWindow", "foregroundApp", "<init>", "(Ljava/lang/String;ZIZLjava/util/List;Ljava/util/List;ZZLjava/lang/String;)V", "getCurrentApp", "()Ljava/lang/String;", "getHasWindow", "()Z", "getReadableElements", "()I", "getChanging", "getBlackFrames", "()Ljava/util/List;", "getTexts", "getPasswordField", "getAnyWindow", "getForegroundApp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenFacts {
    private final boolean anyWindow;
    private final List<Boolean> blackFrames;
    private final boolean changing;
    private final String currentApp;
    private final String foregroundApp;
    private final boolean hasWindow;
    private final boolean passwordField;
    private final int readableElements;
    private final List<String> texts;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrentApp() {
        return this.currentApp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHasWindow() {
        return this.hasWindow;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReadableElements() {
        return this.readableElements;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getChanging() {
        return this.changing;
    }

    public final List<Boolean> component5() {
        return this.blackFrames;
    }

    public final List<String> component6() {
        return this.texts;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getPasswordField() {
        return this.passwordField;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAnyWindow() {
        return this.anyWindow;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getForegroundApp() {
        return this.foregroundApp;
    }

    public final ScreenFacts copy(String currentApp, boolean hasWindow, int readableElements, boolean changing, List<Boolean> blackFrames, List<String> texts, boolean passwordField, boolean anyWindow, String foregroundApp) {
        Intrinsics.checkNotNullParameter(blackFrames, "blackFrames");
        Intrinsics.checkNotNullParameter(texts, "texts");
        return new ScreenFacts(currentApp, hasWindow, readableElements, changing, blackFrames, texts, passwordField, anyWindow, foregroundApp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenFacts)) {
            return false;
        }
        ScreenFacts screenFacts = (ScreenFacts) other;
        return Intrinsics.areEqual(this.currentApp, screenFacts.currentApp) && this.hasWindow == screenFacts.hasWindow && this.readableElements == screenFacts.readableElements && this.changing == screenFacts.changing && Intrinsics.areEqual(this.blackFrames, screenFacts.blackFrames) && Intrinsics.areEqual(this.texts, screenFacts.texts) && this.passwordField == screenFacts.passwordField && this.anyWindow == screenFacts.anyWindow && Intrinsics.areEqual(this.foregroundApp, screenFacts.foregroundApp);
    }

    public int hashCode() {
        return ((((((((((((((((this.currentApp == null ? 0 : this.currentApp.hashCode()) * 31) + Boolean.hashCode(this.hasWindow)) * 31) + Integer.hashCode(this.readableElements)) * 31) + Boolean.hashCode(this.changing)) * 31) + this.blackFrames.hashCode()) * 31) + this.texts.hashCode()) * 31) + Boolean.hashCode(this.passwordField)) * 31) + Boolean.hashCode(this.anyWindow)) * 31) + (this.foregroundApp != null ? this.foregroundApp.hashCode() : 0);
    }

    public String toString() {
        return "ScreenFacts(currentApp=" + this.currentApp + ", hasWindow=" + this.hasWindow + ", readableElements=" + this.readableElements + ", changing=" + this.changing + ", blackFrames=" + this.blackFrames + ", texts=" + this.texts + ", passwordField=" + this.passwordField + ", anyWindow=" + this.anyWindow + ", foregroundApp=" + this.foregroundApp + ")";
    }

    public ScreenFacts(String currentApp, boolean hasWindow, int readableElements, boolean changing, List<Boolean> blackFrames, List<String> texts, boolean passwordField, boolean anyWindow, String foregroundApp) {
        Intrinsics.checkNotNullParameter(blackFrames, "blackFrames");
        Intrinsics.checkNotNullParameter(texts, "texts");
        this.currentApp = currentApp;
        this.hasWindow = hasWindow;
        this.readableElements = readableElements;
        this.changing = changing;
        this.blackFrames = blackFrames;
        this.texts = texts;
        this.passwordField = passwordField;
        this.anyWindow = anyWindow;
        this.foregroundApp = foregroundApp;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ScreenFacts(String str, boolean z, int i, boolean z2, List list, List list2, boolean z3, boolean z4, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z5;
        String str3;
        if ((i2 & 128) == 0) {
            z5 = z4;
        } else {
            z5 = z;
        }
        if ((i2 & 256) == 0) {
            str3 = str2;
        } else {
            str3 = null;
        }
        this(str, z, i, z2, list, list2, z3, z5, str3);
    }

    public final String getCurrentApp() {
        return this.currentApp;
    }

    public final boolean getHasWindow() {
        return this.hasWindow;
    }

    public final int getReadableElements() {
        return this.readableElements;
    }

    public final boolean getChanging() {
        return this.changing;
    }

    public final List<Boolean> getBlackFrames() {
        return this.blackFrames;
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    public final boolean getPasswordField() {
        return this.passwordField;
    }

    public final boolean getAnyWindow() {
        return this.anyWindow;
    }

    public final String getForegroundApp() {
        return this.foregroundApp;
    }
}
