package com.mibot.cap.web;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PageScript.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/mibot/cap/web/PageFacts;", "", "passwordField", "", "frameUrls", "", "", "<init>", "(ZLjava/util/List;)V", "getPasswordField", "()Z", "getFrameUrls", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PageFacts {
    public static final int $stable = 8;
    private final List<String> frameUrls;
    private final boolean passwordField;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageFacts copy$default(PageFacts pageFacts, boolean z, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pageFacts.passwordField;
        }
        if ((i & 2) != 0) {
            list = pageFacts.frameUrls;
        }
        return pageFacts.copy(z, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPasswordField() {
        return this.passwordField;
    }

    public final List<String> component2() {
        return this.frameUrls;
    }

    public final PageFacts copy(boolean passwordField, List<String> frameUrls) {
        Intrinsics.checkNotNullParameter(frameUrls, "frameUrls");
        return new PageFacts(passwordField, frameUrls);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageFacts)) {
            return false;
        }
        PageFacts pageFacts = (PageFacts) other;
        return this.passwordField == pageFacts.passwordField && Intrinsics.areEqual(this.frameUrls, pageFacts.frameUrls);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.passwordField) * 31) + this.frameUrls.hashCode();
    }

    public String toString() {
        return "PageFacts(passwordField=" + this.passwordField + ", frameUrls=" + this.frameUrls + ")";
    }

    public PageFacts(boolean passwordField, List<String> frameUrls) {
        Intrinsics.checkNotNullParameter(frameUrls, "frameUrls");
        this.passwordField = passwordField;
        this.frameUrls = frameUrls;
    }

    public final List<String> getFrameUrls() {
        return this.frameUrls;
    }

    public final boolean getPasswordField() {
        return this.passwordField;
    }
}
