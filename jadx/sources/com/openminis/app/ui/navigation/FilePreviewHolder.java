package com.openminis.app.ui.navigation;

import com.openminis.app.ui.sandbox.FileBrowserViewModel;
import com.openminis.app.ui.sandbox.FileItem;
import kotlin.Metadata;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/ui/navigation/FilePreviewHolder;", "", "<init>", "()V", "currentItem", "Lcom/openminis/app/ui/sandbox/FileItem;", "getCurrentItem", "()Lcom/openminis/app/ui/sandbox/FileItem;", "setCurrentItem", "(Lcom/openminis/app/ui/sandbox/FileItem;)V", "currentSessionId", "", "getCurrentSessionId", "()Ljava/lang/String;", "setCurrentSessionId", "(Ljava/lang/String;)V", "fileBrowserViewModel", "Lcom/openminis/app/ui/sandbox/FileBrowserViewModel;", "getFileBrowserViewModel", "()Lcom/openminis/app/ui/sandbox/FileBrowserViewModel;", "setFileBrowserViewModel", "(Lcom/openminis/app/ui/sandbox/FileBrowserViewModel;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FilePreviewHolder {
    private static FileItem currentItem;
    private static String currentSessionId;
    private static FileBrowserViewModel fileBrowserViewModel;
    public static final FilePreviewHolder INSTANCE = new FilePreviewHolder();
    public static final int $stable = 8;

    private FilePreviewHolder() {
    }

    public final FileItem getCurrentItem() {
        return currentItem;
    }

    public final void setCurrentItem(FileItem fileItem) {
        currentItem = fileItem;
    }

    public final String getCurrentSessionId() {
        return currentSessionId;
    }

    public final void setCurrentSessionId(String str) {
        currentSessionId = str;
    }

    public final FileBrowserViewModel getFileBrowserViewModel() {
        return fileBrowserViewModel;
    }

    public final void setFileBrowserViewModel(FileBrowserViewModel fileBrowserViewModel2) {
        fileBrowserViewModel = fileBrowserViewModel2;
    }
}
