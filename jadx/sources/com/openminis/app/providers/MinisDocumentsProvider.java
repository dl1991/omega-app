package com.openminis.app.providers;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsProvider;
import android.webkit.MimeTypeMap;
import com.mibot.core.oauth.OpenRouterAuth;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: MinisDocumentsProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u001d\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010\u0014J%\u0010\u0015\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010\u0016J/\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\n2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0002\u0010\u001aJ\"\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J \u0010 \u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0016J\u0010\u0010#\u001a\u00020$2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010%\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0016¨\u0006'"}, d2 = {"Lcom/openminis/app/providers/MinisDocumentsProvider;", "Landroid/provider/DocumentsProvider;", "<init>", "()V", "onCreate", "", "providerRoot", "Ljava/io/File;", "resolveDoc", "documentId", "", "documentIdFor", "file", "flagsFor", "", "mimeFor", "queryRoots", "Landroid/database/Cursor;", "projection", "", "([Ljava/lang/String;)Landroid/database/Cursor;", "queryDocument", "(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;", "queryChildDocuments", "parentDocumentId", "sortOrder", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "openDocument", "Landroid/os/ParcelFileDescriptor;", "mode", "signal", "Landroid/os/CancellationSignal;", "createDocument", "mimeType", "displayName", "deleteDocument", "", "renameDocument", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinisDocumentsProvider extends DocumentsProvider {
    public static final int $stable = 0;
    public static final String AUTHORITY = "com.openminis.minis.documents";
    private static final String ROOT_DOC_ID = "";
    private static final String ROOT_ID = "minis-root";
    private static final List<String> TOP_LEVEL = CollectionsKt.listOf((Object[]) new String[]{Routes.MEMORY, Routes.SKILLS, WebAppShortcutRepository.SCOPE_SHARED});
    private static final Set<String> READ_ONLY_TOP = SetsKt.setOf((Object[]) new String[]{Routes.MEMORY, Routes.SKILLS});
    private static final Set<String> METADATA_BLACKLIST = SetsKt.setOf((Object[]) new String[]{"mounted-folders.json", Routes.LOGS, ".", ".."});
    private static final String[] ROOT_PROJECTION = {"root_id", "flags", "icon", ChatSearchUnits.TITLE, "document_id", "mime_types"};
    private static final String[] DOCUMENT_PROJECTION = {"document_id", "mime_type", "_display_name", "last_modified", "flags", "_size"};

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    private final File providerRoot() {
        Context ctx = getContext();
        if (ctx == null) {
            throw new IllegalStateException("Provider has no context");
        }
        File $this$providerRoot_u24lambda_u240 = new File(ctx.getFilesDir(), "minis-global");
        $this$providerRoot_u24lambda_u240.mkdirs();
        return $this$providerRoot_u24lambda_u240;
    }

    private final File resolveDoc(String documentId) throws FileNotFoundException {
        File root = providerRoot();
        String clean = StringsKt.trim(StringsKt.trim((CharSequence) documentId).toString(), IOUtils.DIR_SEPARATOR_UNIX);
        if (clean.length() == 0) {
            return root;
        }
        if (StringsKt.contains$default((CharSequence) clean, (CharSequence) "..", false, 2, (Object) null)) {
            throw new FileNotFoundException("Invalid path: " + documentId);
        }
        return new File(root, clean);
    }

    private final String documentIdFor(File file) throws FileNotFoundException {
        String rootPath = providerRoot().getAbsolutePath();
        String abs = file.getAbsolutePath();
        if (Intrinsics.areEqual(abs, rootPath)) {
            return "";
        }
        Intrinsics.checkNotNull(abs);
        if (!StringsKt.startsWith$default(abs, rootPath + "/", false, 2, (Object) null)) {
            throw new FileNotFoundException("Outside provider root: " + abs);
        }
        String strSubstring = abs.substring(rootPath.length() + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final int flagsFor(String documentId, File file) {
        int flags;
        if (documentId.length() == 0) {
            return 0;
        }
        String topLevel = StringsKt.substringBefore$default(documentId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        boolean isTop = StringsKt.indexOf$default((CharSequence) documentId, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null) < 0;
        if (READ_ONLY_TOP.contains(topLevel)) {
            return (isTop && file.isDirectory()) ? 32 : 0;
        }
        if (file.isDirectory()) {
            flags = 0 | 8;
        } else {
            flags = 0 | 2;
        }
        return flags | 4 | 64;
    }

    private final String mimeFor(File file) {
        if (file.isDirectory()) {
            return "vnd.android.document/directory";
        }
        String ext = FilesKt.getExtension(file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(ext);
        return mimeTypeFromExtension == null ? "application/octet-stream" : mimeTypeFromExtension;
    }

    @Override // android.provider.DocumentsProvider
    public Cursor queryRoots(String[] projection) {
        MatrixCursor cursor = new MatrixCursor(projection == null ? ROOT_PROJECTION : projection);
        cursor.newRow().add("root_id", ROOT_ID).add("flags", 18).add(ChatSearchUnits.TITLE, OpenRouterAuth.KEY_LABEL).add("document_id", "").add("mime_types", "*/*").add("icon", 0);
        return cursor;
    }

    @Override // android.provider.DocumentsProvider
    public Cursor queryDocument(String documentId, String[] projection) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        MatrixCursor cursor = new MatrixCursor(projection == null ? DOCUMENT_PROJECTION : projection);
        File file = resolveDoc(documentId);
        String displayName = documentId.length() == 0 ? OpenRouterAuth.KEY_LABEL : file.getName();
        cursor.newRow().add("document_id", documentId).add("_display_name", displayName).add("mime_type", mimeFor(file)).add("last_modified", Long.valueOf(file.lastModified())).add("flags", Integer.valueOf(flagsFor(documentId, file))).add("_size", Long.valueOf(file.isFile() ? file.length() : 0L));
        return cursor;
    }

    @Override // android.provider.DocumentsProvider
    public Cursor queryChildDocuments(String parentDocumentId, String[] projection, String sortOrder) throws FileNotFoundException {
        List<File> children;
        Intrinsics.checkNotNullParameter(parentDocumentId, "parentDocumentId");
        MatrixCursor cursor = new MatrixCursor(projection == null ? DOCUMENT_PROJECTION : projection);
        File parent = resolveDoc(parentDocumentId);
        boolean isRoot = parentDocumentId.length() == 0;
        File[] fileArrListFiles = parent.listFiles();
        if (fileArrListFiles == null || (children = ArraysKt.toList(fileArrListFiles)) == null) {
            children = CollectionsKt.emptyList();
        }
        for (File child : children) {
            String name = child.getName();
            Intrinsics.checkNotNull(name);
            if (!StringsKt.startsWith$default(name, ".", false, 2, (Object) null) && !METADATA_BLACKLIST.contains(name) && (!isRoot || TOP_LEVEL.contains(name))) {
                String docId = parentDocumentId.length() == 0 ? name : parentDocumentId + "/" + name;
                MatrixCursor.RowBuilder rowBuilderAdd = cursor.newRow().add("document_id", docId).add("_display_name", name);
                Intrinsics.checkNotNull(child);
                MatrixCursor.RowBuilder rowBuilderAdd2 = rowBuilderAdd.add("mime_type", mimeFor(child)).add("last_modified", Long.valueOf(child.lastModified()));
                Intrinsics.checkNotNull(docId);
                rowBuilderAdd2.add("flags", Integer.valueOf(flagsFor(docId, child))).add("_size", Long.valueOf(child.isFile() ? child.length() : 0L));
            }
        }
        return cursor;
    }

    @Override // android.provider.DocumentsProvider
    public ParcelFileDescriptor openDocument(String documentId, String mode, CancellationSignal signal) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(mode, "mode");
        File file = resolveDoc(documentId);
        int parcelMode = ParcelFileDescriptor.parseMode(mode);
        if ((536870912 & parcelMode) != 0 || (805306368 & parcelMode) != 0) {
            String top = StringsKt.substringBefore$default(documentId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            if (READ_ONLY_TOP.contains(top)) {
                throw new UnsupportedOperationException(top + " is read-only");
            }
        }
        ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, parcelMode);
        Intrinsics.checkNotNullExpressionValue(parcelFileDescriptorOpen, "open(...)");
        return parcelFileDescriptorOpen;
    }

    @Override // android.provider.DocumentsProvider
    public String createDocument(String parentDocumentId, String mimeType, String displayName) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(parentDocumentId, "parentDocumentId");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        File parent = resolveDoc(parentDocumentId);
        String strSubstringBefore$default = StringsKt.substringBefore$default(parentDocumentId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        if (strSubstringBefore$default.length() == 0) {
            strSubstringBefore$default = parentDocumentId;
        }
        String top = strSubstringBefore$default;
        if (READ_ONLY_TOP.contains(top)) {
            throw new UnsupportedOperationException(top + " is read-only");
        }
        String safeName = StringsKt.replace$default(StringsKt.replace$default(displayName, "/", "_", false, 4, (Object) null), "..", "_", false, 4, (Object) null);
        File created = new File(parent, safeName);
        boolean ok = Intrinsics.areEqual(mimeType, "vnd.android.document/directory") ? created.mkdirs() : created.createNewFile();
        if (ok || created.exists()) {
            return documentIdFor(created);
        }
        throw new FileNotFoundException("Failed to create " + safeName);
    }

    @Override // android.provider.DocumentsProvider
    public void deleteDocument(String documentId) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        File file = resolveDoc(documentId);
        String top = StringsKt.substringBefore$default(documentId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        if (READ_ONLY_TOP.contains(top)) {
            throw new UnsupportedOperationException(top + " is read-only");
        }
        if (!FilesKt.deleteRecursively(file)) {
            throw new FileNotFoundException("Failed to delete " + documentId);
        }
    }

    @Override // android.provider.DocumentsProvider
    public String renameDocument(String documentId, String displayName) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        File file = resolveDoc(documentId);
        String top = StringsKt.substringBefore$default(documentId, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        if (READ_ONLY_TOP.contains(top)) {
            throw new UnsupportedOperationException(top + " is read-only");
        }
        String safe = StringsKt.replace$default(StringsKt.replace$default(displayName, "/", "_", false, 4, (Object) null), "..", "_", false, 4, (Object) null);
        File target = new File(file.getParentFile(), safe);
        if (file.renameTo(target)) {
            return documentIdFor(target);
        }
        throw new FileNotFoundException("Failed to rename " + documentId);
    }
}
