package com.openminis.app.backup;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.core.cap.phone.AppAfterTask;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: BackupJsonlWriter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ \u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u001fH\u0002J\b\u0010(\u001a\u00020\u001fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001d¨\u0006)"}, d2 = {"Lcom/openminis/app/backup/BackupJsonlWriter;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "directory", "Ljava/io/File;", "baseName", "", "maxShardBytes", "", "<init>", "(Ljava/io/File;Ljava/lang/String;I)V", "stream", "Ljava/io/BufferedOutputStream;", "currentBytes", "shardIndex", "value", "writtenRecords", "getWrittenRecords", "()I", "", "totalBytes", "getTotalBytes", "()J", "shardPaths", "", "getShardPaths", "()Ljava/util/List;", "isEmpty", "", "()Z", "write", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "version", "payload", "Lkotlinx/serialization/json/JsonElement;", "append", "data", "", "rollover", AppAfterTask.CLOSE, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupJsonlWriter implements AutoCloseable {
    public static final int $stable = 8;
    private final String baseName;
    private int currentBytes;
    private final File directory;
    private final int maxShardBytes;
    private int shardIndex;
    private final List<String> shardPaths;
    private BufferedOutputStream stream;
    private long totalBytes;
    private int writtenRecords;

    public BackupJsonlWriter(File directory, String baseName, int maxShardBytes) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(baseName, "baseName");
        this.directory = directory;
        this.baseName = baseName;
        this.maxShardBytes = maxShardBytes;
        this.shardIndex = 1;
        this.shardPaths = new ArrayList();
    }

    public /* synthetic */ BackupJsonlWriter(File file, String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, str, (i2 & 4) != 0 ? 67108864 : i);
    }

    public final int getWrittenRecords() {
        return this.writtenRecords;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final List<String> getShardPaths() {
        return this.shardPaths;
    }

    public final boolean isEmpty() {
        return this.writtenRecords == 0;
    }

    public static /* synthetic */ void write$default(BackupJsonlWriter backupJsonlWriter, String str, int i, JsonElement jsonElement, int i2, Object obj) throws BackupException, IOException {
        if ((i2 & 2) != 0) {
            i = 1;
        }
        backupJsonlWriter.write(str, i, jsonElement);
    }

    public final void write(String type, int version, JsonElement payload) throws BackupException, IOException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(payload, "payload");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        builder$iv.put("t", JsonElementKt.JsonPrimitive(type));
        builder$iv.put("v", JsonElementKt.JsonPrimitive(Integer.valueOf(version)));
        builder$iv.put("d", payload);
        JsonObject envelope = builder$iv.build();
        byte[] line = (BackupFormat.INSTANCE.getJson().encodeToString(JsonObject.INSTANCE.serializer(), envelope) + StringUtils.LF).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(line, "getBytes(...)");
        append(line);
        this.writtenRecords++;
    }

    private final void append(byte[] data) throws BackupException, IOException {
        if (this.stream == null || this.currentBytes + data.length > this.maxShardBytes) {
            rollover();
        }
        BufferedOutputStream out = this.stream;
        if (out == null) {
            throw new BackupException("no open shard for " + this.baseName, null, 2, null);
        }
        out.write(data);
        this.currentBytes += data.length;
        this.totalBytes += (long) data.length;
    }

    private final void rollover() throws IOException {
        String name;
        close();
        if (this.shardIndex == 1) {
            name = this.baseName + ".jsonl";
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            name = String.format("%s-%04d.jsonl", Arrays.copyOf(new Object[]{this.baseName, Integer.valueOf(this.shardIndex)}, 2));
            Intrinsics.checkNotNullExpressionValue(name, "format(...)");
        }
        this.directory.mkdirs();
        this.stream = new BufferedOutputStream(new FileOutputStream(new File(this.directory, name)));
        this.currentBytes = 0;
        this.shardIndex++;
        this.shardPaths.add(name);
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.stream;
        if (bufferedOutputStream != null) {
            bufferedOutputStream.flush();
        }
        BufferedOutputStream bufferedOutputStream2 = this.stream;
        if (bufferedOutputStream2 != null) {
            bufferedOutputStream2.close();
        }
        this.stream = null;
    }
}
