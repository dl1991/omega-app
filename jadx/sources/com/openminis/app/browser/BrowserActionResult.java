package com.openminis.app.browser;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BrowserActionResult.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001f\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001+Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001bJj\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\rHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/openminis/app/browser/BrowserActionResult;", "", "text", "", "success", "", "base64Image", "imageFilePath", "fetchedFileData", "", "fetchedFileName", "pageURL", "tabId", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getText", "()Ljava/lang/String;", "getSuccess", "()Z", "getBase64Image", "getImageFilePath", "getFetchedFileData", "()[B", "getFetchedFileName", "getPageURL", "getTabId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/openminis/app/browser/BrowserActionResult;", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BrowserActionResult {
    private final String base64Image;
    private final byte[] fetchedFileData;
    private final String fetchedFileName;
    private final String imageFilePath;
    private final String pageURL;
    private final boolean success;
    private final Integer tabId;
    private final String text;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBase64Image() {
        return this.base64Image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageFilePath() {
        return this.imageFilePath;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final byte[] getFetchedFileData() {
        return this.fetchedFileData;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFetchedFileName() {
        return this.fetchedFileName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPageURL() {
        return this.pageURL;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getTabId() {
        return this.tabId;
    }

    public final BrowserActionResult copy(String text, boolean success, String base64Image, String imageFilePath, byte[] fetchedFileData, String fetchedFileName, String pageURL, Integer tabId) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new BrowserActionResult(text, success, base64Image, imageFilePath, fetchedFileData, fetchedFileName, pageURL, tabId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrowserActionResult)) {
            return false;
        }
        BrowserActionResult browserActionResult = (BrowserActionResult) other;
        return Intrinsics.areEqual(this.text, browserActionResult.text) && this.success == browserActionResult.success && Intrinsics.areEqual(this.base64Image, browserActionResult.base64Image) && Intrinsics.areEqual(this.imageFilePath, browserActionResult.imageFilePath) && Intrinsics.areEqual(this.fetchedFileData, browserActionResult.fetchedFileData) && Intrinsics.areEqual(this.fetchedFileName, browserActionResult.fetchedFileName) && Intrinsics.areEqual(this.pageURL, browserActionResult.pageURL) && Intrinsics.areEqual(this.tabId, browserActionResult.tabId);
    }

    public int hashCode() {
        return (((((((((((((this.text.hashCode() * 31) + Boolean.hashCode(this.success)) * 31) + (this.base64Image == null ? 0 : this.base64Image.hashCode())) * 31) + (this.imageFilePath == null ? 0 : this.imageFilePath.hashCode())) * 31) + (this.fetchedFileData == null ? 0 : Arrays.hashCode(this.fetchedFileData))) * 31) + (this.fetchedFileName == null ? 0 : this.fetchedFileName.hashCode())) * 31) + (this.pageURL == null ? 0 : this.pageURL.hashCode())) * 31) + (this.tabId != null ? this.tabId.hashCode() : 0);
    }

    public String toString() {
        return "BrowserActionResult(text=" + this.text + ", success=" + this.success + ", base64Image=" + this.base64Image + ", imageFilePath=" + this.imageFilePath + ", fetchedFileData=" + Arrays.toString(this.fetchedFileData) + ", fetchedFileName=" + this.fetchedFileName + ", pageURL=" + this.pageURL + ", tabId=" + this.tabId + ")";
    }

    public BrowserActionResult(String text, boolean success, String base64Image, String imageFilePath, byte[] fetchedFileData, String fetchedFileName, String pageURL, Integer tabId) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.success = success;
        this.base64Image = base64Image;
        this.imageFilePath = imageFilePath;
        this.fetchedFileData = fetchedFileData;
        this.fetchedFileName = fetchedFileName;
        this.pageURL = pageURL;
        this.tabId = tabId;
    }

    public /* synthetic */ BrowserActionResult(String str, boolean z, String str2, String str3, byte[] bArr, String str4, String str5, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : bArr, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) == 0 ? num : null);
    }

    public final String getText() {
        return this.text;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getBase64Image() {
        return this.base64Image;
    }

    public final String getImageFilePath() {
        return this.imageFilePath;
    }

    public final byte[] getFetchedFileData() {
        return this.fetchedFileData;
    }

    public final String getFetchedFileName() {
        return this.fetchedFileName;
    }

    public final String getPageURL() {
        return this.pageURL;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    /* JADX INFO: compiled from: BrowserActionResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/browser/BrowserActionResult$Companion;", "", "<init>", "()V", "error", "Lcom/openminis/app/browser/BrowserActionResult;", "message", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BrowserActionResult error(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new BrowserActionResult("Error: " + message, false, null, null, null, null, null, null, 252, null);
        }
    }
}
