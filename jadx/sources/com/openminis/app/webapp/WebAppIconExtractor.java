package com.openminis.app.webapp;

import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: WebAppIconExtractor.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/webapp/WebAppIconExtractor;", "", "<init>", "()V", "LINK_RE", "Lkotlin/text/Regex;", "HREF_RE", "extractFromHtml", "Lcom/openminis/app/webapp/WebAppIconExtractor$IconCandidate;", "htmlPath", "", "IconCandidate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebAppIconExtractor {
    public static final WebAppIconExtractor INSTANCE = new WebAppIconExtractor();
    private static final Regex LINK_RE = new Regex("<link\\s+[^>]*rel\\s*=\\s*[\"'](?:apple-touch-icon|icon|shortcut\\s+icon)[\"'][^>]*>", RegexOption.IGNORE_CASE);
    private static final Regex HREF_RE = new Regex("href\\s*=\\s*[\"']([^\"']+)[\"']", RegexOption.IGNORE_CASE);
    public static final int $stable = 8;

    private WebAppIconExtractor() {
    }

    /* JADX INFO: compiled from: WebAppIconExtractor.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/webapp/WebAppIconExtractor$IconCandidate;", "", "localPath", "", "<init>", "(Ljava/lang/String;)V", "getLocalPath", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class IconCandidate {
        public static final int $stable = 0;
        private final String localPath;

        public static /* synthetic */ IconCandidate copy$default(IconCandidate iconCandidate, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = iconCandidate.localPath;
            }
            return iconCandidate.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLocalPath() {
            return this.localPath;
        }

        public final IconCandidate copy(String localPath) {
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            return new IconCandidate(localPath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IconCandidate) && Intrinsics.areEqual(this.localPath, ((IconCandidate) other).localPath);
        }

        public int hashCode() {
            return this.localPath.hashCode();
        }

        public String toString() {
            return "IconCandidate(localPath=" + this.localPath + ")";
        }

        public IconCandidate(String localPath) {
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            this.localPath = localPath;
        }

        public final String getLocalPath() {
            return this.localPath;
        }
    }

    public final IconCandidate extractFromHtml(String htmlPath) {
        File parent;
        Object objM13175constructorimpl;
        List<String> groupValues;
        String href;
        Intrinsics.checkNotNullParameter(htmlPath, "htmlPath");
        File htmlFile = new File(htmlPath);
        if (!htmlFile.exists() || !htmlFile.isFile() || (parent = htmlFile.getParentFile()) == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            WebAppIconExtractor webAppIconExtractor = this;
            FileInputStream fileInputStream = new FileInputStream(htmlFile);
            try {
                FileInputStream input = fileInputStream;
                byte[] buf = new byte[262144];
                int n = input.read(buf);
                String str = n <= 0 ? "" : new String(buf, 0, n, Charsets.UTF_8);
                CloseableKt.closeFinally(fileInputStream, null);
                objM13175constructorimpl = Result.m13175constructorimpl(str);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String head = (String) objM13175constructorimpl;
        if (head == null) {
            return null;
        }
        for (MatchResult match : Regex.findAll$default(LINK_RE, head, 0, 2, null)) {
            MatchResult matchResultFind$default = Regex.find$default(HREF_RE, match.getValue(), 0, 2, null);
            if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (href = (String) CollectionsKt.getOrNull(groupValues, 1)) != null && !StringsKt.startsWith$default(href, "data:", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) href, (CharSequence) "://", false, 2, (Object) null)) {
                File candidate = new File(parent, StringsKt.trimStart(href, IOUtils.DIR_SEPARATOR_UNIX));
                if (candidate.exists() && candidate.isFile()) {
                    String absolutePath = candidate.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                    return new IconCandidate(absolutePath);
                }
            }
        }
        return null;
    }
}
