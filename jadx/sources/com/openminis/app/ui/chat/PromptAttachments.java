package com.openminis.app.ui.chat;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PromptAttachments.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0005J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/chat/PromptAttachments;", "", "<init>", "()V", "of", "", ExifInterface.GPS_DIRECTION_TRUE, "ownsComposer", "", "own", "composer", "clearsComposer", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromptAttachments {
    public static final int $stable = 0;
    public static final PromptAttachments INSTANCE = new PromptAttachments();

    private PromptAttachments() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> List<T> of(boolean ownsComposer, List<? extends T> own, List<? extends T> composer) {
        Intrinsics.checkNotNullParameter(own, "own");
        Intrinsics.checkNotNullParameter(composer, "composer");
        return ownsComposer ? composer : own;
    }

    public final boolean clearsComposer(boolean ownsComposer) {
        return ownsComposer;
    }
}
