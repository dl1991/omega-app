package com.openminis.app.tools;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolExecutionResult.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u001c\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003Jm\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013¨\u0006+"}, d2 = {"Lcom/openminis/app/tools/ToolExecutionResult;", "", "output", "", "success", "", "imageData", "", "imageMimeType", "toolTitle", "pageURL", "imageFilePath", "imageLinuxPath", "timedOut", "<init>", "(Ljava/lang/String;Z[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getOutput", "()Ljava/lang/String;", "getSuccess", "()Z", "getImageData", "()[B", "getImageMimeType", "getToolTitle", "getPageURL", "getImageFilePath", "getImageLinuxPath", "getTimedOut", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ToolExecutionResult {
    public static final int $stable = 8;
    private final byte[] imageData;
    private final String imageFilePath;
    private final String imageLinuxPath;
    private final String imageMimeType;
    private final String output;
    private final String pageURL;
    private final boolean success;
    private final boolean timedOut;
    private final String toolTitle;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOutput() {
        return this.output;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final byte[] getImageData() {
        return this.imageData;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageMimeType() {
        return this.imageMimeType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getToolTitle() {
        return this.toolTitle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPageURL() {
        return this.pageURL;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getImageFilePath() {
        return this.imageFilePath;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getImageLinuxPath() {
        return this.imageLinuxPath;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getTimedOut() {
        return this.timedOut;
    }

    public final ToolExecutionResult copy(String output, boolean success, byte[] imageData, String imageMimeType, String toolTitle, String pageURL, String imageFilePath, String imageLinuxPath, boolean timedOut) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
        return new ToolExecutionResult(output, success, imageData, imageMimeType, toolTitle, pageURL, imageFilePath, imageLinuxPath, timedOut);
    }

    public String toString() {
        return "ToolExecutionResult(output=" + this.output + ", success=" + this.success + ", imageData=" + Arrays.toString(this.imageData) + ", imageMimeType=" + this.imageMimeType + ", toolTitle=" + this.toolTitle + ", pageURL=" + this.pageURL + ", imageFilePath=" + this.imageFilePath + ", imageLinuxPath=" + this.imageLinuxPath + ", timedOut=" + this.timedOut + ")";
    }

    public ToolExecutionResult(String output, boolean success, byte[] imageData, String imageMimeType, String toolTitle, String pageURL, String imageFilePath, String imageLinuxPath, boolean timedOut) {
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(toolTitle, "toolTitle");
        this.output = output;
        this.success = success;
        this.imageData = imageData;
        this.imageMimeType = imageMimeType;
        this.toolTitle = toolTitle;
        this.pageURL = pageURL;
        this.imageFilePath = imageFilePath;
        this.imageLinuxPath = imageLinuxPath;
        this.timedOut = timedOut;
    }

    public /* synthetic */ ToolExecutionResult(String str, boolean z, byte[] bArr, String str2, String str3, String str4, String str5, String str6, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? null : bArr, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? "" : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? false : z2);
    }

    public final String getOutput() {
        return this.output;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final byte[] getImageData() {
        return this.imageData;
    }

    public final String getImageMimeType() {
        return this.imageMimeType;
    }

    public final String getToolTitle() {
        return this.toolTitle;
    }

    public final String getPageURL() {
        return this.pageURL;
    }

    public final String getImageFilePath() {
        return this.imageFilePath;
    }

    public final String getImageLinuxPath() {
        return this.imageLinuxPath;
    }

    public final boolean getTimedOut() {
        return this.timedOut;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof ToolExecutionResult) {
            return Intrinsics.areEqual(this.output, ((ToolExecutionResult) other).output) && this.success == ((ToolExecutionResult) other).success && Arrays.equals(this.imageData, ((ToolExecutionResult) other).imageData) && Intrinsics.areEqual(this.imageMimeType, ((ToolExecutionResult) other).imageMimeType) && Intrinsics.areEqual(this.toolTitle, ((ToolExecutionResult) other).toolTitle) && Intrinsics.areEqual(this.pageURL, ((ToolExecutionResult) other).pageURL) && Intrinsics.areEqual(this.imageFilePath, ((ToolExecutionResult) other).imageFilePath) && Intrinsics.areEqual(this.imageLinuxPath, ((ToolExecutionResult) other).imageLinuxPath) && this.timedOut == ((ToolExecutionResult) other).timedOut;
        }
        return false;
    }

    public int hashCode() {
        int result = this.output.hashCode();
        int result2 = ((result * 31) + Boolean.hashCode(this.success)) * 31;
        byte[] bArr = this.imageData;
        int result3 = (result2 + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        String str = this.imageMimeType;
        int result4 = (((result3 + (str != null ? str.hashCode() : 0)) * 31) + this.toolTitle.hashCode()) * 31;
        String str2 = this.pageURL;
        int result5 = (result4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.imageFilePath;
        int result6 = (result5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.imageLinuxPath;
        return ((result6 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.timedOut);
    }
}
