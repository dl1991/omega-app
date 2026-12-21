package com.openminis.app.data.storage;

import android.content.Context;
import com.openminis.app.data.model.MediaRef;
import com.openminis.app.data.session.SessionStorage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MediaStore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fJ,\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u000bJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000fJ\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/data/storage/MediaStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mediaBaseDir", "Ljava/io/File;", "getMediaBaseDir", "()Ljava/io/File;", "saveMedia", "Lcom/openminis/app/data/model/MediaRef;", "data", "", "mimeType", "", "sessionId", "originalFileName", "saveMediaStreamed", "source", "Ljava/io/InputStream;", "loadMedia", "ref", "deleteSessionMedia", "", "extensionFor", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaStore {
    public static final int $stable = 8;
    private final File mediaBaseDir;

    public MediaStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mediaBaseDir = new File(context.getFilesDir(), SessionStorage.MEDIA_DIR);
    }

    public final File getMediaBaseDir() {
        return this.mediaBaseDir;
    }

    public static /* synthetic */ MediaRef saveMedia$default(MediaStore mediaStore, byte[] bArr, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return mediaStore.saveMedia(bArr, str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    public final MediaRef saveMedia(byte[] data, String mimeType, String sessionId, String originalFileName) {
        String originalExt;
        String it;
        char element$iv;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        String dateDir = new SimpleDateFormat("yyyy/MM/dd", Locale.US).format(new Date());
        if (originalFileName == null || (it = StringsKt.substringAfterLast(originalFileName, '.', "")) == null) {
            originalExt = null;
        } else {
            int length = it.length();
            boolean z = false;
            if (1 <= length && length < 11) {
                String $this$all$iv = it;
                int i = 0;
                while (true) {
                    if (i >= $this$all$iv.length()) {
                        element$iv = 1;
                        break;
                    }
                    char element$iv2 = $this$all$iv.charAt(i);
                    if (!Character.isLetterOrDigit(element$iv2)) {
                        element$iv = 0;
                        break;
                    }
                    i++;
                }
                if (element$iv != 0) {
                    z = true;
                }
            }
            if (!z) {
                it = null;
            }
            if (it != null) {
                originalExt = it.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(originalExt, "toLowerCase(...)");
            } else {
                originalExt = null;
            }
        }
        String ext = originalExt == null ? extensionFor(mimeType) : originalExt;
        String relativePath = dateDir + "/" + sessionId + "/" + id + "." + ext;
        File file = new File(this.mediaBaseDir, relativePath);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeBytes(file, data);
        return new MediaRef(id, relativePath, mimeType, originalFileName);
    }

    public static /* synthetic */ MediaRef saveMediaStreamed$default(MediaStore mediaStore, InputStream inputStream, String str, String str2, String str3, int i, Object obj) {
        if ((i & 8) != 0) {
            str3 = null;
        }
        return mediaStore.saveMediaStreamed(inputStream, str, str2, str3);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    public final MediaRef saveMediaStreamed(InputStream source, String mimeType, String sessionId, String originalFileName) {
        String originalExt;
        String it;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        String id = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(id, "toString(...)");
        String dateDir = new SimpleDateFormat("yyyy/MM/dd", Locale.US).format(new Date());
        if (originalFileName == null || (it = StringsKt.substringAfterLast(originalFileName, '.', "")) == null) {
            originalExt = null;
        } else {
            int length = it.length();
            if (1 <= length && length < 11) {
                String $this$all$iv = it;
                int i = 0;
                while (true) {
                    if (i >= $this$all$iv.length()) {
                        z2 = true;
                        break;
                    }
                    char element$iv = $this$all$iv.charAt(i);
                    if (!Character.isLetterOrDigit(element$iv)) {
                        z2 = false;
                        break;
                    }
                    i++;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z) {
                it = null;
            }
            if (it != null) {
                originalExt = it.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(originalExt, "toLowerCase(...)");
            } else {
                originalExt = null;
            }
        }
        String ext = originalExt == null ? extensionFor(mimeType) : originalExt;
        String relativePath = dateDir + "/" + sessionId + "/" + id + "." + ext;
        File file = new File(this.mediaBaseDir, relativePath);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                FileOutputStream out = fileOutputStream;
                ByteStreamsKt.copyTo$default(source, out, 0, 2, null);
                CloseableKt.closeFinally(fileOutputStream, null);
                return new MediaRef(id, relativePath, mimeType, originalFileName);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m13175constructorimpl(Boolean.valueOf(file.delete()));
                return null;
            } catch (Throwable th4) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th4));
                return null;
            }
        }
    }

    public final byte[] loadMedia(MediaRef ref) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        File file = new File(this.mediaBaseDir, ref.getRelativePath());
        if (file.exists()) {
            return FilesKt.readBytes(file);
        }
        return null;
    }

    public final void deleteSessionMedia(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Sequence $this$forEach$iv = FilesKt.walkTopDown(this.mediaBaseDir);
        for (Object element$iv : $this$forEach$iv) {
            File dir = (File) element$iv;
            if (dir.isDirectory() && Intrinsics.areEqual(dir.getName(), sessionId)) {
                FilesKt.deleteRecursively(dir);
            }
        }
    }

    private final String extensionFor(String mimeType) {
        if (StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "jpeg", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "jpg", false, 2, (Object) null)) {
            return "jpg";
        }
        if (StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "png", false, 2, (Object) null)) {
            return "png";
        }
        if (StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "gif", false, 2, (Object) null)) {
            return "gif";
        }
        if (StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "webp", false, 2, (Object) null)) {
            return "webp";
        }
        return StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "pdf", false, 2, (Object) null) ? "pdf" : "bin";
    }
}
