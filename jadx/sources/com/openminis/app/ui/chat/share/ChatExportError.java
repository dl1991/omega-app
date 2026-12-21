package com.openminis.app.ui.chat.share;

import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChatExportRenderer.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0003\t\n\u000bB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "messageRes", "", "<init>", "(I)V", "getMessageRes", "()I", "NothingToExport", "ImageTooLarge", "WriteFailed", "Lcom/openminis/app/ui/chat/share/ChatExportError$ImageTooLarge;", "Lcom/openminis/app/ui/chat/share/ChatExportError$NothingToExport;", "Lcom/openminis/app/ui/chat/share/ChatExportError$WriteFailed;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ChatExportError extends Exception {
    public static final int $stable = 0;
    private final int messageRes;

    public /* synthetic */ ChatExportError(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportError$NothingToExport;", "Lcom/openminis/app/ui/chat/share/ChatExportError;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NothingToExport extends ChatExportError {
        public static final int $stable = 0;
        public static final NothingToExport INSTANCE = new NothingToExport();

        private NothingToExport() {
            super(R.string.chat_share_error_nothing, null);
        }
    }

    private ChatExportError(int messageRes) {
        this.messageRes = messageRes;
    }

    public final int getMessageRes() {
        return this.messageRes;
    }

    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportError$ImageTooLarge;", "Lcom/openminis/app/ui/chat/share/ChatExportError;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ImageTooLarge extends ChatExportError {
        public static final int $stable = 0;
        public static final ImageTooLarge INSTANCE = new ImageTooLarge();

        private ImageTooLarge() {
            super(R.string.chat_share_error_image_too_large, null);
        }
    }

    /* JADX INFO: compiled from: ChatExportRenderer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatExportError$WriteFailed;", "Lcom/openminis/app/ui/chat/share/ChatExportError;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WriteFailed extends ChatExportError {
        public static final int $stable = 0;
        public static final WriteFailed INSTANCE = new WriteFailed();

        private WriteFailed() {
            super(R.string.chat_share_error_write_failed, null);
        }
    }
}
