package com.openminis.app.ui.glass;

import android.content.Context;
import android.net.Uri;
import com.openminis.app.mibot.settings.MibotPhotoImport;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackdropSettingsScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/glass/BackdropPhotoStore;", "", "<init>", "()V", "MAX_EDGE", "", "importPhoto", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackdropPhotoStore {
    public static final int $stable = 0;
    public static final BackdropPhotoStore INSTANCE = new BackdropPhotoStore();
    private static final int MAX_EDGE = 2048;

    private BackdropPhotoStore() {
    }

    public final String importPhoto(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return MibotPhotoImport.INSTANCE.m10011import(context, uri).getPath();
    }
}
