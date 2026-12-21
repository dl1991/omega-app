package com.openminis.app.ui.chat.share;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.base.Ascii;
import com.mibot.core.cap.phone.AppAfterTask;
import com.mibot.core.eval.RunFacts;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: ChatSharePngWriter.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\r\b\u0001\u0018\u0000 *2\u00060\u0001j\u0002`\u0002:\u0001*B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004J\b\u0010!\u001a\u00020\u000fH\u0002J\u0010\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u000fH\u0002J\u0010\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u0004H\u0002J\b\u0010&\u001a\u00020\u001cH\u0002J\u000e\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u0006J\b\u0010)\u001a\u00020\u001cH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006+"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePngWriter;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "width", "", "idatFile", "Ljava/io/File;", "<init>", "(ILjava/io/File;)V", "deflater", "Ljava/util/zip/Deflater;", "idat", "Ljava/io/DataOutputStream;", "rowBytes", "prev", "", "cur", "filtered", "", "[[B", "deflateOut", "pending", "Ljava/io/ByteArrayOutputStream;", "value", "rows", "getRows", "()I", "writeRows", "", "argb", "", "offset", "count", "pickFilter", "deflateRow", "row", "drain", "flush", "flushChunk", RunFacts.LEGACY_FINISH, "out", AppAfterTask.CLOSE, "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatSharePngWriter implements AutoCloseable {

    @Deprecated
    public static final int CHUNK = 65536;
    private byte[] cur;
    private final byte[] deflateOut;
    private final Deflater deflater;
    private final byte[][] filtered;
    private final DataOutputStream idat;
    private final File idatFile;
    private final ByteArrayOutputStream pending;
    private byte[] prev;
    private final int rowBytes;
    private int rows;
    private final int width;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public ChatSharePngWriter(int width, File idatFile) {
        Intrinsics.checkNotNullParameter(idatFile, "idatFile");
        this.width = width;
        this.idatFile = idatFile;
        this.deflater = new Deflater(6);
        this.idat = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(this.idatFile), 65536));
        this.rowBytes = this.width * 3;
        this.prev = new byte[this.rowBytes];
        this.cur = new byte[this.rowBytes];
        byte[][] bArr = new byte[3][];
        for (int i = 0; i < 3; i++) {
            bArr[i] = new byte[this.rowBytes + 1];
        }
        this.filtered = bArr;
        this.deflateOut = new byte[65536];
        this.pending = new ByteArrayOutputStream(65536);
    }

    public final int getRows() {
        return this.rows;
    }

    public final void writeRows(int[] argb, int offset, int count) throws IOException {
        Intrinsics.checkNotNullParameter(argb, "argb");
        for (int r = 0; r < count; r++) {
            int base = (this.width * r) + offset;
            int j = 0;
            int i = this.width;
            for (int x = 0; x < i; x++) {
                int p = argb[base + x];
                this.cur[j] = (byte) (p >> 16);
                this.cur[j + 1] = (byte) (p >> 8);
                this.cur[j + 2] = (byte) p;
                j += 3;
            }
            deflateRow(pickFilter());
            byte[] t = this.prev;
            this.prev = this.cur;
            this.cur = t;
            this.rows++;
        }
    }

    private final byte[] pickFilter() {
        ChatSharePngWriter chatSharePngWriter = this;
        int i = 0;
        byte[] none = chatSharePngWriter.filtered[0];
        byte[] sub = chatSharePngWriter.filtered[1];
        byte[] up = chatSharePngWriter.filtered[2];
        none[0] = 0;
        sub[0] = 1;
        up[0] = 2;
        long sNone = 0;
        long sSub = 0;
        long sUp = 0;
        int i2 = 0;
        int i3 = chatSharePngWriter.rowBytes;
        while (i2 < i3) {
            int c = chatSharePngWriter.cur[i2] & 255;
            int a = i2 >= 3 ? chatSharePngWriter.cur[i2 - 3] & 255 : i;
            int b = chatSharePngWriter.prev[i2] & 255;
            byte vNone = (byte) c;
            byte vSub = (byte) (c - a);
            int i4 = i3;
            byte vUp = (byte) (c - b);
            none[i2 + 1] = vNone;
            sub[i2 + 1] = vSub;
            up[i2 + 1] = vUp;
            sNone += (long) Math.abs((int) vNone);
            sSub += (long) Math.abs((int) vSub);
            sUp += (long) Math.abs((int) vUp);
            i2++;
            i = 0;
            chatSharePngWriter = this;
            i3 = i4;
            none = none;
        }
        byte[] none2 = none;
        if (sUp > sSub || sUp > sNone) {
            return sSub <= sNone ? sub : none2;
        }
        return up;
    }

    private final void deflateRow(byte[] row) throws IOException {
        this.deflater.setInput(row, 0, row.length);
        while (!this.deflater.needsInput()) {
            drain(0);
        }
    }

    private final void drain(int flush) throws IOException {
        int n = this.deflater.deflate(this.deflateOut, 0, this.deflateOut.length, flush);
        if (n > 0) {
            this.pending.write(this.deflateOut, 0, n);
            if (this.pending.size() >= 65536) {
                flushChunk();
            }
        }
    }

    private final void flushChunk() throws IOException {
        if (this.pending.size() == 0) {
            return;
        }
        Companion companion = Companion;
        DataOutputStream dataOutputStream = this.idat;
        byte[] byteArray = this.pending.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        companion.writeChunk(dataOutputStream, "IDAT", byteArray);
        this.pending.reset();
    }

    public final void finish(File out) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        this.deflater.finish();
        while (!this.deflater.finished()) {
            drain(0);
        }
        flushChunk();
        this.idat.close();
        this.deflater.end();
        DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(out), 65536));
        try {
            DataOutputStream png = dataOutputStream;
            png.write(new byte[]{-119, 80, 78, 71, Ascii.CR, 10, Ascii.SUB, 10});
            ByteArrayOutputStream b = new ByteArrayOutputStream();
            DataOutputStream $this$finish_u24lambda_u243_u24lambda_u241_u24lambda_u240 = new DataOutputStream(b);
            $this$finish_u24lambda_u243_u24lambda_u241_u24lambda_u240.writeInt(this.width);
            $this$finish_u24lambda_u243_u24lambda_u241_u24lambda_u240.writeInt(this.rows);
            $this$finish_u24lambda_u243_u24lambda_u241_u24lambda_u240.writeByte(8);
            $this$finish_u24lambda_u243_u24lambda_u241_u24lambda_u240.writeByte(2);
            $this$finish_u24lambda_u243_u24lambda_u241_u24lambda_u240.writeByte(0);
            $this$finish_u24lambda_u243_u24lambda_u241_u24lambda_u240.writeByte(0);
            $this$finish_u24lambda_u243_u24lambda_u241_u24lambda_u240.writeByte(0);
            byte[] ihdr = b.toByteArray();
            Companion companion = Companion;
            Intrinsics.checkNotNull(ihdr);
            companion.writeChunk(png, "IHDR", ihdr);
            FileInputStream fileInputStream = new FileInputStream(this.idatFile);
            try {
                FileInputStream it = fileInputStream;
                ByteStreamsKt.copyTo(it, png, 65536);
                CloseableKt.closeFinally(fileInputStream, null);
                Companion.writeChunk(png, "IEND", new byte[0]);
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(dataOutputStream, null);
                this.idatFile.delete();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(dataOutputStream, th3);
                throw th4;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ChatSharePngWriter $this$close_u24lambda_u244 = this;
            $this$close_u24lambda_u244.idat.close();
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        this.deflater.end();
        this.idatFile.delete();
    }

    /* JADX INFO: compiled from: ChatSharePngWriter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/chat/share/ChatSharePngWriter$Companion;", "", "<init>", "()V", "CHUNK", "", "writeChunk", "", "out", "Ljava/io/DataOutputStream;", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "", "data", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void writeChunk(DataOutputStream out, String type, byte[] data) throws IOException {
            Intrinsics.checkNotNullParameter(out, "out");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(data, "data");
            byte[] typeBytes = type.getBytes(Charsets.US_ASCII);
            Intrinsics.checkNotNullExpressionValue(typeBytes, "getBytes(...)");
            out.writeInt(data.length);
            out.write(typeBytes);
            out.write(data);
            CRC32 crc = new CRC32();
            crc.update(typeBytes);
            crc.update(data);
            out.writeInt((int) crc.getValue());
        }
    }
}
