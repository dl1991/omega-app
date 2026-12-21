package com.openminis.app.data;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.DocumentsContract;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MountedFoldersStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/data/SafMountHelper;", "", "<init>", "()V", "buildPickerIntent", "Landroid/content/Intent;", "handlePickerResult", "", "context", "Landroid/content/Context;", RcloneRemoteStore.PARAM_TREE_URI, "Landroid/net/Uri;", "treeDisplayPath", "", "uri", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SafMountHelper {
    public static final int $stable = 0;
    public static final SafMountHelper INSTANCE = new SafMountHelper();

    private SafMountHelper() {
    }

    public final Intent buildPickerIntent() {
        Intent $this$buildPickerIntent_u24lambda_u240 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        $this$buildPickerIntent_u24lambda_u240.addFlags(67);
        return $this$buildPickerIntent_u24lambda_u240;
    }

    public final boolean handlePickerResult(Context context, Uri treeUri) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(treeUri, "treeUri");
        try {
            Result.Companion companion = Result.INSTANCE;
            SafMountHelper safMountHelper = this;
            context.getContentResolver().takePersistableUriPermission(treeUri, 3);
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final String treeDisplayPath(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String treeDocumentId = DocumentsContract.getTreeDocumentId(uri);
        Intrinsics.checkNotNullExpressionValue(treeDocumentId, "getTreeDocumentId(...)");
        return treeDocumentId;
    }
}
