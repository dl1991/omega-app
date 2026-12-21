package com.openminis.app.ui.chat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PastedTextBuffer.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/chat/PastedMedia;", "", "<init>", "()V", "PASTED_FILENAME_PREFIX", "", "MIME", "MISSING_PLACEHOLDER", "fileNameFor", "id", "", "isPastedRef", "", "mimeType", "originalFileName", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PastedMedia {
    public static final int $stable = 0;
    public static final PastedMedia INSTANCE = new PastedMedia();
    public static final String MIME = "text/plain";
    public static final String MISSING_PLACEHOLDER = "[pasted content unavailable — the stored text file is missing]";
    public static final String PASTED_FILENAME_PREFIX = "Pasted#";

    private PastedMedia() {
    }

    public final String fileNameFor(int id) {
        return PASTED_FILENAME_PREFIX + id + ".txt";
    }

    public final boolean isPastedRef(String mimeType, String originalFileName) {
        return Intrinsics.areEqual(mimeType, "text/plain") && originalFileName != null && StringsKt.startsWith$default(originalFileName, PASTED_FILENAME_PREFIX, false, 2, (Object) null);
    }
}
