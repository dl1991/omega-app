package com.openminis.app.backup;

import com.mibot.core.cap.phone.AppAfterTask;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: BackupFileTreeExporter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u000fH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/backup/BackupFileIndexWriter;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "stream", "Ljava/io/FileOutputStream;", "value", "", "written", "getWritten", "()I", "write", "", "entry", "Lcom/openminis/app/backup/BackupFileIndexEntry;", AppAfterTask.CLOSE, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupFileIndexWriter implements AutoCloseable {
    public static final int $stable = 8;
    private final FileOutputStream stream;
    private int written;

    public BackupFileIndexWriter(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        this.stream = new FileOutputStream(file);
    }

    public final int getWritten() {
        return this.written;
    }

    public final void write(BackupFileIndexEntry entry) throws IOException {
        Intrinsics.checkNotNullParameter(entry, "entry");
        String line = BackupFormat.INSTANCE.getJson().encodeToString(BackupFileIndexEntry.INSTANCE.serializer(), entry) + StringUtils.LF;
        FileOutputStream fileOutputStream = this.stream;
        byte[] bytes = line.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        fileOutputStream.write(bytes);
        this.stream.flush();
        this.written++;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.stream.flush();
        this.stream.close();
    }
}
