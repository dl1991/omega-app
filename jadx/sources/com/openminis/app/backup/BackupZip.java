package com.openminis.app.backup;

import androidx.autofill.HintConstants;
import com.google.common.base.Ascii;
import com.google.mlkit.common.sdkinternal.Constants;
import com.openminis.app.logging.AppLogger;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.Deflater;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: BackupZip.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u00012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J(\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\rH\u0002J\u001d\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001bJ\u0015\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\rH\u0000¢\u0006\u0002\b\u001eJ0\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\rH\u0002J(\u0010!\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\rH\u0002J.\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010%J\"\u0010&\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u0007J\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010#\u001a\u00020\u0011J\u000e\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0011J\u0018\u0010+\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0005H\u0002J\f\u0010.\u001a\u00020\u0005*\u00020\u0011H\u0002J\u0014\u0010/\u001a\u00020\r*\u0002002\u0006\u00101\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/openminis/app/backup/BackupZip;", "", "<init>", "()V", "TAG", "", "COPY_BUFFER_BYTES", "", "PROBE_BYTES", "MAX_DEFLATE_BYTES", "", "INCOMPRESSIBLE_MAGIC", "", "", "archive", "", "staging", "Ljava/io/File;", "destination", "writeEntry", "zos", "Ljava/util/zip/ZipOutputStream;", HintConstants.AUTOFILL_HINT_NAME, "file", "buf", "shouldStore", "", "shouldStore$app_githubDebug", "shouldStoreBytes", "head", "shouldStoreBytes$app_githubDebug", "writeStoredEntry", "size", "writeDeflatedEntry", "extract", "zipFile", "onProgress", "Lkotlin/Function1;", "readEntry", "maxBytes", "listEntries", "packageRoot", "extracted", "safeResolve", "root", "entryName", "invariantPath", "readAtMost", "Ljava/io/InputStream;", "max", "ZipException", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupZip {
    private static final int COPY_BUFFER_BYTES = 262144;
    private static final long MAX_DEFLATE_BYTES = 33554432;
    private static final int PROBE_BYTES = 65536;
    private static final String TAG = "Backup";
    public static final BackupZip INSTANCE = new BackupZip();
    private static final List<byte[]> INCOMPRESSIBLE_MAGIC = CollectionsKt.listOf((Object[]) new byte[][]{new byte[]{-1, -40, -1}, new byte[]{-119, 80, 78, 71}, new byte[]{71, 73, 70, 56}, new byte[]{82, 73, 70, 70}, new byte[]{80, TarConstants.LF_GNUTYPE_LONGLINK, 3, 4}, new byte[]{37, 80, 68, 70}, new byte[]{73, 68, TarConstants.LF_CHR}, new byte[]{-1, -5}, new byte[]{79, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, TarConstants.LF_GNUTYPE_SPARSE}, new byte[]{102, TarConstants.LF_GNUTYPE_LONGNAME, 97, 67}, new byte[]{Ascii.SUB, 69, -33, -93}, new byte[]{66, 90, 104}, new byte[]{Ascii.US, -117}, new byte[]{-3, TarConstants.LF_CONTIG, 122, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 90}, new byte[]{TarConstants.LF_CONTIG, 122, -68, -81, 39, Ascii.FS}, new byte[]{82, 97, 114, 33}});
    public static final int $stable = 8;

    private BackupZip() {
    }

    /* JADX INFO: compiled from: BackupZip.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupZip$ZipException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ZipException extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZipException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    public final void archive(File staging, File destination) throws IOException {
        Intrinsics.checkNotNullParameter(staging, "staging");
        Intrinsics.checkNotNullParameter(destination, "destination");
        final File base = staging.getCanonicalFile();
        Intrinsics.checkNotNull(base);
        Sequence $this$sortedBy$iv = SequencesKt.filter(FilesKt.walkTopDown(base), new Function1() { // from class: com.openminis.app.backup.BackupZip$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BackupZip.archive$lambda$0((File) obj));
            }
        });
        Iterable members = SequencesKt.toList(SequencesKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.backup.BackupZip$archive$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t;
                BackupZip backupZip = BackupZip.INSTANCE;
                Intrinsics.checkNotNull(base);
                String strInvariantPath = backupZip.invariantPath(FilesKt.relativeTo(it, base));
                File it2 = (File) t2;
                BackupZip backupZip2 = BackupZip.INSTANCE;
                Intrinsics.checkNotNull(base);
                return ComparisonsKt.compareValues(strInvariantPath, backupZip2.invariantPath(FilesKt.relativeTo(it2, base)));
            }
        }));
        OutputStream fileOutputStream = new FileOutputStream(destination);
        ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192));
        try {
            ZipOutputStream zos = zipOutputStream;
            zos.setMethod(0);
            byte[] buf = new byte[262144];
            Iterable $this$forEach$iv = members;
            for (Object element$iv : $this$forEach$iv) {
                File file = (File) element$iv;
                INSTANCE.writeEntry(zos, INSTANCE.invariantPath(FilesKt.relativeTo(file, base)), file, buf);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean archive$lambda$0(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final void writeEntry(ZipOutputStream zos, String name, File file, byte[] buf) throws IOException {
        long size = file.length();
        boolean deflatable = size <= MAX_DEFLATE_BYTES && !shouldStore$app_githubDebug(file, buf);
        if (!deflatable) {
            writeStoredEntry(zos, name, file, size, buf);
        } else {
            writeDeflatedEntry(zos, name, file, buf);
        }
    }

    public final boolean shouldStore$app_githubDebug(File file, byte[] buf) {
        int n;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(buf, "buf");
        byte[] head = new byte[(int) Math.min(65536L, file.length())];
        if (head.length == 0) {
            return true;
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream input = fileInputStream;
            int read = 0;
            while (read < head.length && (n = input.read(head, read, head.length - read)) >= 0) {
                read += n;
            }
            if (read >= head.length) {
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileInputStream, null);
                return shouldStoreBytes$app_githubDebug(head);
            }
            BackupZip backupZip = INSTANCE;
            byte[] bArrCopyOf = Arrays.copyOf(head, read);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            boolean zShouldStoreBytes$app_githubDebug = backupZip.shouldStoreBytes$app_githubDebug(bArrCopyOf);
            CloseableKt.closeFinally(fileInputStream, null);
            return zShouldStoreBytes$app_githubDebug;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final boolean shouldStoreBytes$app_githubDebug(byte[] head) {
        int n;
        boolean z;
        Intrinsics.checkNotNullParameter(head, "head");
        if (head.length == 0) {
            return true;
        }
        for (byte[] magic : INCOMPRESSIBLE_MAGIC) {
            if (head.length >= magic.length) {
                Iterable $this$all$iv = ArraysKt.getIndices(magic);
                if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                    Iterator it = $this$all$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            int element$iv = ((IntIterator) it).nextInt();
                            int it2 = head[element$iv] == magic[element$iv] ? 1 : 0;
                            if (it2 == 0) {
                                z = false;
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                } else {
                    z = true;
                }
                if (z) {
                    return true;
                }
            }
        }
        if (head.length >= 8 && head[4] == 102 && head[5] == 116 && head[6] == 121 && head[7] == 112) {
            return true;
        }
        Deflater deflater = new Deflater(-1, true);
        try {
            deflater.setInput(head);
            deflater.finish();
            byte[] out = new byte[head.length + 64];
            int total = 0;
            while (!deflater.finished() && total < out.length && (n = deflater.deflate(out, total, out.length - total)) != 0) {
                total += n;
            }
            if (deflater.finished()) {
                boolean z2 = total > (head.length * 95) / 100;
                deflater.end();
                return z2;
            }
            deflater.end();
            return true;
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    private final void writeStoredEntry(ZipOutputStream zos, String name, File file, long size, byte[] buf) throws IOException {
        CRC32 crc = new CRC32();
        InputStream fileInputStream = new FileInputStream(file);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream input = bufferedInputStream;
            while (true) {
                int n = input.read(buf);
                if (n < 0) {
                    break;
                } else {
                    crc.update(buf, 0, n);
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedInputStream, null);
            ZipEntry entry = new ZipEntry(name);
            entry.setMethod(0);
            entry.setSize(size);
            entry.setCompressedSize(size);
            entry.setCrc(crc.getValue());
            entry.setTime(file.lastModified());
            zos.putNextEntry(entry);
            InputStream fileInputStream2 = new FileInputStream(file);
            BufferedInputStream bufferedInputStream2 = fileInputStream2 instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream2 : new BufferedInputStream(fileInputStream2, 8192);
            try {
                BufferedInputStream input2 = bufferedInputStream2;
                while (true) {
                    int n2 = input2.read(buf);
                    if (n2 < 0) {
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedInputStream2, null);
                        zos.closeEntry();
                        return;
                    }
                    zos.write(buf, 0, n2);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedInputStream2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(bufferedInputStream, th3);
                throw th4;
            }
        }
    }

    private final void writeDeflatedEntry(ZipOutputStream zos, String name, File file, byte[] buf) throws IOException {
        ZipEntry entry = new ZipEntry(name);
        entry.setMethod(8);
        entry.setTime(file.lastModified());
        zos.putNextEntry(entry);
        InputStream fileInputStream = new FileInputStream(file);
        BufferedInputStream bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
        try {
            BufferedInputStream input = bufferedInputStream;
            while (true) {
                int n = input.read(buf);
                if (n < 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    zos.closeEntry();
                    return;
                }
                zos.write(buf, 0, n);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void extract$default(BackupZip backupZip, File file, File file2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        backupZip.extract(file, file2, function1);
    }

    public final void extract(File zipFile, File destination, Function1<? super String, Unit> onProgress) {
        Intrinsics.checkNotNullParameter(zipFile, "zipFile");
        Intrinsics.checkNotNullParameter(destination, "destination");
        destination.mkdirs();
        File root = destination.getCanonicalFile();
        byte[] buf = new byte[262144];
        InputStream fileInputStream = new FileInputStream(zipFile);
        int i = 8192;
        ZipInputStream zipInputStream = new ZipInputStream(fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192));
        try {
            ZipInputStream zis = zipInputStream;
            while (true) {
                ZipEntry entry = zis.getNextEntry();
                if (entry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    return;
                }
                BackupZip backupZip = INSTANCE;
                Intrinsics.checkNotNull(root);
                String name = entry.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                File out = backupZip.safeResolve(root, name);
                if (entry.isDirectory()) {
                    out.mkdirs();
                } else {
                    File parentFile = out.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    OutputStream fileOutputStream = new FileOutputStream(out);
                    BufferedOutputStream bufferedOutputStream = fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, i);
                    try {
                        BufferedOutputStream sink = bufferedOutputStream;
                        while (true) {
                            int n = zis.read(buf);
                            if (n < 0) {
                                break;
                            } else {
                                sink.write(buf, 0, n);
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedOutputStream, null);
                        if (onProgress != null) {
                            String name2 = entry.getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            onProgress.invoke(name2);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedOutputStream, th);
                            throw th2;
                        }
                    }
                }
                zis.closeEntry();
                i = 8192;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(zipInputStream, th3);
                throw th4;
            }
        }
    }

    public static /* synthetic */ byte[] readEntry$default(BackupZip backupZip, File file, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 33554432;
        }
        return backupZip.readEntry(file, str, i);
    }

    public final byte[] readEntry(File zipFile, String name, int maxBytes) {
        Intrinsics.checkNotNullParameter(zipFile, "zipFile");
        Intrinsics.checkNotNullParameter(name, "name");
        InputStream fileInputStream = new FileInputStream(zipFile);
        ZipInputStream zipInputStream = new ZipInputStream(fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192));
        try {
            ZipInputStream zis = zipInputStream;
            while (true) {
                ZipEntry entry = zis.getNextEntry();
                if (entry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    return null;
                }
                if (Intrinsics.areEqual(entry.getName(), name)) {
                    break;
                }
                String name2 = entry.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (StringsKt.endsWith$default(name2, "/" + name, false, 2, (Object) null)) {
                    break;
                }
                zis.closeEntry();
            }
            byte[] atMost = INSTANCE.readAtMost(zis, maxBytes);
            CloseableKt.closeFinally(zipInputStream, null);
            return atMost;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipInputStream, th);
                throw th2;
            }
        }
    }

    public final List<String> listEntries(File zipFile) {
        Intrinsics.checkNotNullParameter(zipFile, "zipFile");
        List out = new ArrayList();
        InputStream fileInputStream = new FileInputStream(zipFile);
        ZipInputStream zipInputStream = new ZipInputStream(fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192));
        try {
            ZipInputStream zis = zipInputStream;
            while (true) {
                ZipEntry entry = zis.getNextEntry();
                if (entry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    return out;
                }
                String name = entry.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                out.add(name);
                zis.closeEntry();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipInputStream, th);
                throw th2;
            }
        }
    }

    public final File packageRoot(File extracted) {
        Collection destination$iv$iv;
        Object element$iv;
        File it;
        Intrinsics.checkNotNullParameter(extracted, "extracted");
        if (new File(extracted, Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME).exists()) {
            return extracted;
        }
        File[] fileArrListFiles = extracted.listFiles();
        if (fileArrListFiles != null) {
            Collection destination$iv$iv2 = new ArrayList();
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    destination$iv$iv2.add(file);
                }
            }
            destination$iv$iv = (List) destination$iv$iv2;
        } else {
            destination$iv$iv = CollectionsKt.emptyList();
        }
        Collection dirs = destination$iv$iv;
        Collection $this$firstOrNull$iv = dirs;
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (File) element$iv;
        } while (!new File(it, Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME).exists());
        File wrapped = (File) element$iv;
        if (wrapped != null) {
            AppLogger.INSTANCE.info(TAG, "[Backup] package root is wrapped in '" + wrapped.getName() + "'");
            return wrapped;
        }
        return extracted;
    }

    private final File safeResolve(File root, String entryName) throws IOException, ZipException {
        boolean z;
        String it;
        if (StringsKt.startsWith$default(entryName, "/", false, 2, (Object) null) || StringsKt.startsWith$default(entryName, "\\", false, 2, (Object) null)) {
            throw new ZipException("Refusing unsafe entry path: " + entryName);
        }
        Iterable $this$filter$iv = StringsKt.split$default((CharSequence) entryName, new char[]{IOUtils.DIR_SEPARATOR_UNIX, '\\'}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        Iterator it2 = $this$filter$iv.iterator();
        while (true) {
            z = true;
            if (!it2.hasNext()) {
                break;
            }
            Object element$iv$iv = it2.next();
            String it3 = (String) element$iv$iv;
            if (it3.length() > 0) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable parts = (List) destination$iv$iv;
        Iterable $this$any$iv = parts;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            z = false;
        } else {
            Iterator it4 = $this$any$iv.iterator();
            do {
                if (!it4.hasNext()) {
                    z = false;
                    break;
                }
                Object element$iv = it4.next();
                it = (String) element$iv;
            } while (!Intrinsics.areEqual(it, ".."));
        }
        if (z) {
            throw new ZipException("Refusing unsafe entry path: " + entryName);
        }
        Iterable $this$fold$iv = parts;
        File file = root;
        for (Object element$iv2 : $this$fold$iv) {
            String part = (String) element$iv2;
            File acc = file;
            file = new File(acc, part);
        }
        File resolved = file;
        String canonicalPath = resolved.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
        if (!StringsKt.startsWith$default(canonicalPath, root.getCanonicalPath() + File.separator, false, 2, (Object) null) && !Intrinsics.areEqual(resolved.getCanonicalPath(), root.getCanonicalPath())) {
            throw new ZipException("Refusing unsafe entry path: " + entryName);
        }
        return resolved;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String invariantPath(File $this$invariantPath) {
        String path = $this$invariantPath.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return StringsKt.replace$default(path, File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null);
    }

    private final byte[] readAtMost(InputStream $this$readAtMost, int max) throws IOException {
        byte[] buf = new byte[Math.min(max, 65536)];
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int total = 0;
        while (total < max) {
            int n = $this$readAtMost.read(buf, 0, Math.min(buf.length, max - total));
            if (n < 0) {
                break;
            }
            out.write(buf, 0, n);
            total += n;
        }
        byte[] byteArray = out.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
