package com.openminis.app.ui.sandbox;

import java.io.File;
import java.net.URLDecoder;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.acra.ACRAConstants;

/* JADX INFO: compiled from: MarkdownPreviewLinks.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinks;", "", "<init>", "()V", "schemePrefix", "Lkotlin/text/Regex;", "target", "Lcom/openminis/app/ui/sandbox/MarkdownPreviewLinkTarget;", "rawUrl", "", "document", "Ljava/io/File;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarkdownPreviewLinks {
    public static final MarkdownPreviewLinks INSTANCE = new MarkdownPreviewLinks();
    private static final Regex schemePrefix = new Regex("^[A-Za-z][A-Za-z0-9+.-]*:");
    public static final int $stable = 8;

    private MarkdownPreviewLinks() {
    }

    public final MarkdownPreviewLinkTarget target(String rawUrl, File document) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
        Intrinsics.checkNotNullParameter(document, "document");
        String url = StringsKt.trim((CharSequence) rawUrl).toString();
        if ((url.length() == 0) || StringsKt.startsWith$default(url, "#", false, 2, (Object) null)) {
            return MarkdownPreviewLinkTarget.Ignore.INSTANCE;
        }
        if (StringsKt.startsWith$default(url, "/", false, 2, (Object) null) || schemePrefix.containsMatchIn(url)) {
            return new MarkdownPreviewLinkTarget.Chat(url);
        }
        String path = StringsKt.substringBefore$default(StringsKt.substringBefore$default(url, '#', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null);
        if (path.length() == 0) {
            return MarkdownPreviewLinkTarget.Ignore.INSTANCE;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            MarkdownPreviewLinks markdownPreviewLinks = this;
            objM13175constructorimpl = Result.m13175constructorimpl(URLDecoder.decode(StringsKt.replace$default(path, "+", "%2B", false, 4, (Object) null), ACRAConstants.UTF8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = path;
        }
        String decoded = (String) objM13175constructorimpl;
        File folder = document.getAbsoluteFile().getParentFile();
        return folder == null ? MarkdownPreviewLinkTarget.Ignore.INSTANCE : new MarkdownPreviewLinkTarget.Relative(FilesKt.normalize(new File(folder, decoded)));
    }
}
