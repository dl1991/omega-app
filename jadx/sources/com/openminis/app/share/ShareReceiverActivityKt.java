package com.openminis.app.share;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShareReceiverActivity.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"singleSendSource", "Lcom/openminis/app/share/SingleSendSource;", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "hasText", "", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ShareReceiverActivityKt {
    public static final SingleSendSource singleSendSource(String type, boolean hasText) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (Intrinsics.areEqual(type, "text/plain") && hasText) ? SingleSendSource.TEXT : SingleSendSource.STREAM;
    }
}
