package com.openminis.app.ui.settings;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.autofill.HintConstants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: ProviderImportZip.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0080\u0001\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001226\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u000e0\u0015J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u001e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/openminis/app/ui/settings/ProviderImportZip;", "", "<init>", "()V", "TAG", "", "SUPPORTED_EXTS", "", "queryDisplayName", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "importFromZip", "", "onImportSingle", "Lkotlin/Function1;", "onExtractFailed", "Lkotlin/Function0;", "onNoSupported", "onSummary", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "ok", "total", "shouldSkipEntry", "", "collectSupportedFiles", "dir", "Ljava/io/File;", "out", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProviderImportZip {
    private static final String TAG = "ProviderImportZip";
    public static final ProviderImportZip INSTANCE = new ProviderImportZip();
    private static final Set<String> SUPPORTED_EXTS = SetsKt.setOf((Object[]) new String[]{"json", "txt"});
    public static final int $stable = 8;

    private ProviderImportZip() {
    }

    public final String queryDisplayName(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                String string = cursor2.moveToFirst() ? cursor2.getString(0) : null;
                CloseableKt.closeFinally(cursor, null);
                return string;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0262 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void importFromZip(Context context, Uri uri, Function1<? super String, String> onImportSingle, Function0<Unit> onExtractFailed, Function0<Unit> onNoSupported, Function2<? super Integer, ? super Integer, Unit> onSummary) throws IOException {
        ZipInputStream zin;
        Charset charset;
        Throwable th;
        ProviderImportZip providerImportZip = this;
        onImportSingle = onImportSingle;
        Function2<? super Integer, ? super Integer, Unit> onSummary2 = onSummary;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(onImportSingle, "onImportSingle");
        Intrinsics.checkNotNullParameter(onExtractFailed, "onExtractFailed");
        Intrinsics.checkNotNullParameter(onNoSupported, "onNoSupported");
        Intrinsics.checkNotNullParameter(onSummary2, "onSummary");
        File stagingRoot = new File(context.getCacheDir(), "import-staging");
        if (!stagingRoot.exists()) {
            stagingRoot.mkdirs();
        }
        File stagingDir = new File(stagingRoot, UUID.randomUUID().toString());
        if (!stagingDir.mkdirs() && !stagingDir.isDirectory()) {
            onExtractFailed.invoke();
            return;
        }
        String rootCanonical = stagingDir.getCanonicalPath();
        String rootPrefix = rootCanonical + File.separator;
        try {
            InputStream input = context.getContentResolver().openInputStream(uri);
            if (input == null) {
                onExtractFailed.invoke();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m13175constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(stagingDir)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
                return;
            }
            try {
                ZipInputStream zipInputStream = new ZipInputStream(input instanceof BufferedInputStream ? (BufferedInputStream) input : new BufferedInputStream(input, 8192));
                try {
                    zin = zipInputStream;
                    while (true) {
                        ZipEntry entry = zin.getNextEntry();
                        charset = null;
                        if (entry == null) {
                            break;
                        }
                        try {
                            if (entry.isDirectory()) {
                                zin.closeEntry();
                            } else {
                                String rawName = entry.getName();
                                ProviderImportZip providerImportZip2 = INSTANCE;
                                Intrinsics.checkNotNull(rawName);
                                if (providerImportZip2.shouldSkipEntry(rawName)) {
                                    zin.closeEntry();
                                } else {
                                    File target = new File(stagingDir, rawName);
                                    String canonical = target.getCanonicalPath();
                                    if (!Intrinsics.areEqual(canonical, rootCanonical)) {
                                        Intrinsics.checkNotNull(canonical);
                                        if (!StringsKt.startsWith$default(canonical, rootPrefix, false, 2, (Object) null)) {
                                            Log.w(TAG, "rejected zip-slip entry: " + rawName);
                                            zin.closeEntry();
                                            providerImportZip = this;
                                            onSummary2 = onSummary;
                                        }
                                    }
                                    File parentFile = target.getParentFile();
                                    if (parentFile != null) {
                                        parentFile.mkdirs();
                                    }
                                    FileOutputStream fileOutputStream = new FileOutputStream(target);
                                    try {
                                        FileOutputStream out = fileOutputStream;
                                        try {
                                            try {
                                                ByteStreamsKt.copyTo$default(zin, out, 0, 2, null);
                                                CloseableKt.closeFinally(fileOutputStream, null);
                                                zin.closeEntry();
                                                providerImportZip = this;
                                                onSummary2 = onSummary;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                try {
                                                    throw th;
                                                } catch (Throwable th4) {
                                                    CloseableKt.closeFinally(fileOutputStream, th);
                                                    throw th4;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    List candidates = new ArrayList();
                    providerImportZip.collectSupportedFiles(stagingDir, candidates);
                    if (candidates.isEmpty()) {
                        onNoSupported.invoke();
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m13175constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(stagingDir)));
                        } catch (Throwable th8) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th8));
                        }
                        return;
                    }
                    int ok = 0;
                    for (File file : candidates) {
                        try {
                            String content = FilesKt.readText$default(file, charset, 1, charset);
                            String label = onImportSingle.invoke(content);
                            if (label != null) {
                                ok++;
                            } else {
                                onImportSingle = onImportSingle;
                                charset = null;
                            }
                        } catch (Exception e) {
                            Log.w(TAG, "skip import for " + file.getName() + ": " + e.getMessage());
                        }
                    }
                    onSummary2.invoke(Integer.valueOf(ok), Integer.valueOf(candidates.size()));
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m13175constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(stagingDir)));
                        return;
                    } catch (Throwable th9) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th9));
                        return;
                    }
                } catch (Throwable th10) {
                    try {
                        throw th10;
                    } catch (Throwable th11) {
                        CloseableKt.closeFinally(zipInputStream, th10);
                        throw th11;
                    }
                }
            } catch (ZipException e2) {
                Log.w(TAG, "zip extract failed", e2);
                onExtractFailed.invoke();
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    Result.m13175constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(stagingDir)));
                } catch (Throwable th12) {
                    Result.Companion companion8 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th12));
                }
                return;
            } catch (IOException e3) {
                Log.w(TAG, "io while extracting zip", e3);
                onExtractFailed.invoke();
                try {
                    Result.Companion companion9 = Result.INSTANCE;
                    Result.m13175constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(stagingDir)));
                } catch (Throwable th13) {
                    Result.Companion companion10 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th13));
                }
                return;
            }
        } catch (Throwable e4) {
            try {
                Result.Companion companion11 = Result.INSTANCE;
                Result.m13175constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(stagingDir)));
                throw e4;
            } catch (Throwable th14) {
                Result.Companion companion12 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th14));
                throw e4;
            }
        }
        zin.closeEntry();
        throw th;
    }

    private final boolean shouldSkipEntry(String name) {
        if (StringsKt.startsWith$default(name, "__MACOSX/", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "/__MACOSX/", false, 2, (Object) null)) {
            return true;
        }
        String leaf = StringsKt.substringAfterLast$default(name, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        return (leaf.length() == 0) || Intrinsics.areEqual(leaf, ".DS_Store") || StringsKt.startsWith$default(leaf, ".", false, 2, (Object) null);
    }

    private final void collectSupportedFiles(File dir, List<File> out) {
        File[] children = dir.listFiles();
        if (children == null) {
            return;
        }
        for (File child : children) {
            if (child.isDirectory()) {
                Intrinsics.checkNotNull(child);
                collectSupportedFiles(child, out);
            } else {
                Intrinsics.checkNotNull(child);
                String ext = FilesKt.getExtension(child).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
                if (SUPPORTED_EXTS.contains(ext)) {
                    out.add(child);
                }
            }
        }
    }
}
