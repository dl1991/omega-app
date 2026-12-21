package com.openminis.app.share;

import android.content.Context;
import android.content.SharedPreferences;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: SharedShareStore.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u001e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/share/SharedShareStore;", "", "<init>", "()V", "TAG", "", "PREFS_NAME", "KEY_PENDING_SHARE", "SHARE_DIR", "MERGE_MAX_AGE_MS", "", "MERGE_MAX_ITEMS", "", "sharedFileDirectory", "Ljava/io/File;", "context", "Landroid/content/Context;", "savePendingShare", "", "share", "Lcom/openminis/app/share/PendingShare;", "loadPendingShare", "clearPendingShare", "cleanSharedFiles", "keep", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharedShareStore {
    public static final int $stable = 0;
    public static final SharedShareStore INSTANCE = new SharedShareStore();
    private static final String KEY_PENDING_SHARE = "pending_share";
    private static final long MERGE_MAX_AGE_MS = 300000;
    private static final int MERGE_MAX_ITEMS = 50;
    private static final String PREFS_NAME = "share_prefs";
    private static final String SHARE_DIR = "share_extension";
    private static final String TAG = "SharedShareStore";

    private SharedShareStore() {
    }

    public final File sharedFileDirectory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File $this$sharedFileDirectory_u24lambda_u240 = new File(context.getFilesDir(), SHARE_DIR);
        $this$sharedFileDirectory_u24lambda_u240.mkdirs();
        return $this$sharedFileDirectory_u24lambda_u240;
    }

    public final void savePendingShare(Context context, PendingShare share) {
        PendingShare merged;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(share, "share");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        PendingShare existing = loadPendingShare(context);
        long now = System.currentTimeMillis();
        if (existing != null && now - existing.getTimestampMs() <= 300000) {
            LinkedHashMap seen = new LinkedHashMap();
            for (PendingShare.Item item : CollectionsKt.plus((Collection) existing.getItems(), (Iterable) share.getItems())) {
                seen.put(TuplesKt.to(item.getKind(), item.getValue()), item);
            }
            Collection collectionValues = seen.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            List all = CollectionsKt.toList(collectionValues);
            List capped = all.size() > 50 ? CollectionsKt.takeLast(all, 50) : all;
            AppLogger.INSTANCE.info(TAG, "merging pending share: " + existing.getItems().size() + " + " + share.getItems().size() + " -> " + capped.size() + " item(s)" + (capped.size() < all.size() ? " (capped from " + all.size() + ")" : ""));
            merged = new PendingShare(capped, now);
        } else {
            merged = share;
        }
        prefs.edit().putString(KEY_PENDING_SHARE, merged.toJson().toString()).apply();
        AppLogger.INSTANCE.info(TAG, "saved pending share with " + merged.getItems().size() + " item(s)");
    }

    public final PendingShare loadPendingShare(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, 0);
        String raw = prefs.getString(KEY_PENDING_SHARE, null);
        if (raw == null) {
            return null;
        }
        try {
            return PendingShare.INSTANCE.fromJson(new JSONObject(raw));
        } catch (Exception e) {
            AppLogger.INSTANCE.warning(TAG, "failed to decode pending share: " + e.getMessage());
            return null;
        }
    }

    public final void clearPendingShare(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences(PREFS_NAME, 0).edit().remove(KEY_PENDING_SHARE).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void cleanSharedFiles$default(SharedShareStore sharedShareStore, Context context, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = SetsKt.emptySet();
        }
        sharedShareStore.cleanSharedFiles(context, set);
    }

    public final void cleanSharedFiles(Context context, Set<String> keep) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(keep, "keep");
        File dir = sharedFileDirectory(context);
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!keep.contains(file.getName())) {
                SharedShareStore sharedShareStore = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m13175constructorimpl(Boolean.valueOf(file.delete()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
