package com.openminis.app.backup.remote;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import androidx.autofill.HintConstants;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocalFolderDelivery.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001b\u001cB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005Jb\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2:\b\u0002\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0010J\u0016\u0010\u0016\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bJ\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/backup/remote/LocalFolderDelivery;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "deliver", "", "packageFile", "Ljava/io/File;", RcloneRemoteStore.PARAM_TREE_URI, "", "isCancelled", "Lkotlin/Function0;", "", "onProgress", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "sent", "total", "delete", "deleteChild", "parentDoc", "Landroid/net/Uri;", "displayName", "DeliveryException", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocalFolderDelivery {
    private static final String MIME_TYPE = "application/octet-stream";
    private static final String PARTIAL_SUFFIX = "partial";
    private static final String TAG = "Backup";
    private final Context context;
    public static final int $stable = 8;

    public LocalFolderDelivery(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: compiled from: LocalFolderDelivery.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/remote/LocalFolderDelivery$DeliveryException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeliveryException extends Exception {
        public static final int $stable = 0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeliveryException(String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void deliver$default(LocalFolderDelivery localFolderDelivery, File file, String str, Function0 function0, Function2 function2, int i, Object obj) throws Exception {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.openminis.app.backup.remote.LocalFolderDelivery$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(LocalFolderDelivery.deliver$lambda$0());
                }
            };
        }
        if ((i & 8) != 0) {
            function2 = null;
        }
        localFolderDelivery.deliver(file, str, function0, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean deliver$lambda$0() {
        return false;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01e6 */
    /* JADX WARN: Code duplicated, block: B:109:0x021e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0226  */
    /* JADX WARN: Code duplicated, block: B:113:0x022e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void deliver(File packageFile, String treeUri, Function0<Boolean> isCancelled, Function2<? super Long, ? super Long, Unit> onProgress) throws Exception {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Object objM13175constructorimpl3;
        Exception e;
        String message;
        Object objM13175constructorimpl4;
        String treeUri2 = treeUri;
        Intrinsics.checkNotNullParameter(packageFile, "packageFile");
        Intrinsics.checkNotNullParameter(treeUri2, "treeUri");
        Intrinsics.checkNotNullParameter(isCancelled, "isCancelled");
        if (!packageFile.exists()) {
            throw new DeliveryException("Couldn't read the backup file.");
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LocalFolderDelivery localFolderDelivery = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Uri.parse(treeUri));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Uri tree = (Uri) objM13175constructorimpl;
        if (tree == null) {
            throw new DeliveryException("That folder is no longer available.");
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            LocalFolderDelivery localFolderDelivery2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl(DocumentsContract.buildDocumentUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree)));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
            objM13175constructorimpl2 = null;
        }
        Uri parentDoc = (Uri) objM13175constructorimpl2;
        if (parentDoc == null) {
            throw new DeliveryException("That folder is no longer available.");
        }
        String name = packageFile.getName();
        String partialName = name + ".partial";
        deleteChild(parentDoc, partialName);
        try {
            Result.Companion companion5 = Result.INSTANCE;
            LocalFolderDelivery $this$deliver_u24lambda_u243 = this;
            objM13175constructorimpl3 = Result.m13175constructorimpl(DocumentsContract.createDocument($this$deliver_u24lambda_u243.context.getContentResolver(), parentDoc, MIME_TYPE, partialName));
        } catch (Throwable th3) {
            Result.Companion companion6 = Result.INSTANCE;
            objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
            objM13175constructorimpl3 = null;
        }
        Uri partial = (Uri) objM13175constructorimpl3;
        if (partial == null) {
            throw new DeliveryException("Couldn't create a file in that folder — it may have been moved or removed.");
        }
        long total = packageFile.length();
        try {
            OutputStream outputStreamOpenOutputStream = this.context.getContentResolver().openOutputStream(partial, "w");
            if (outputStreamOpenOutputStream == null) {
                throw new DeliveryException("Couldn't open that folder for writing.");
            }
            OutputStream outputStream = outputStreamOpenOutputStream;
            OutputStream out = outputStream;
            FileInputStream fileInputStream = new FileInputStream(packageFile);
            try {
                FileInputStream input = fileInputStream;
                byte[] buf = new byte[8192];
                long sent = 0;
                while (!isCancelled.invoke().booleanValue()) {
                    try {
                        int read = input.read(buf);
                        FileInputStream input2 = input;
                        if (read <= 0) {
                            try {
                                out.flush();
                                Unit unit = Unit.INSTANCE;
                                try {
                                    CloseableKt.closeFinally(fileInputStream, null);
                                    Unit unit2 = Unit.INSTANCE;
                                    try {
                                        CloseableKt.closeFinally(outputStream, null);
                                        Intrinsics.checkNotNull(name);
                                        deleteChild(parentDoc, name);
                                        try {
                                            Result.Companion companion7 = Result.INSTANCE;
                                            LocalFolderDelivery $this$deliver_u24lambda_u247 = this;
                                            objM13175constructorimpl4 = Result.m13175constructorimpl(DocumentsContract.renameDocument($this$deliver_u24lambda_u247.context.getContentResolver(), partial, name));
                                        } catch (Throwable th4) {
                                            Result.Companion companion8 = Result.INSTANCE;
                                            objM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                                        }
                                        Uri renamed = (Uri) (Result.m13181isFailureimpl(objM13175constructorimpl4) ? null : objM13175constructorimpl4);
                                        if (renamed != null) {
                                            AppLogger.INSTANCE.info(TAG, "[LocalDest] wrote " + name + " (" + total + " bytes) to " + treeUri);
                                            return;
                                        }
                                        try {
                                            Result.Companion companion9 = Result.INSTANCE;
                                            LocalFolderDelivery $this$deliver_u24lambda_u248 = this;
                                            Result.m13175constructorimpl(Boolean.valueOf(DocumentsContract.deleteDocument($this$deliver_u24lambda_u248.context.getContentResolver(), partial)));
                                        } catch (Throwable th5) {
                                            Result.Companion companion10 = Result.INSTANCE;
                                            Result.m13175constructorimpl(ResultKt.createFailure(th5));
                                        }
                                        throw new DeliveryException("Couldn't finish writing to that folder.");
                                    } catch (Exception e2) {
                                        e = e2;
                                        e = e;
                                        try {
                                            Result.Companion companion11 = Result.INSTANCE;
                                            Result.m13175constructorimpl(Boolean.valueOf(DocumentsContract.deleteDocument(this.context.getContentResolver(), partial)));
                                        } catch (Throwable th6) {
                                            Result.Companion companion12 = Result.INSTANCE;
                                            Result.m13175constructorimpl(ResultKt.createFailure(th6));
                                        }
                                        if (!(e instanceof DeliveryException)) {
                                            throw e;
                                        }
                                        message = e.getMessage();
                                        if (message == null) {
                                            message = "Couldn't write to that folder.";
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    Throwable th8 = th;
                                    try {
                                        throw th8;
                                    } catch (Throwable th9) {
                                        CloseableKt.closeFinally(outputStream, th8);
                                        throw th9;
                                    }
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                Throwable th11 = th;
                                try {
                                    throw th11;
                                } catch (Throwable th12) {
                                    CloseableKt.closeFinally(fileInputStream, th11);
                                    throw th12;
                                }
                            }
                        }
                        out.write(buf, 0, read);
                        byte[] buf2 = buf;
                        sent += (long) read;
                        if (onProgress != null) {
                            onProgress.invoke(Long.valueOf(sent), Long.valueOf(total));
                        }
                        treeUri2 = treeUri;
                        buf = buf2;
                        input = input2;
                    } catch (Throwable th13) {
                        th = th13;
                    }
                }
                throw new DeliveryException("Delivery stopped.");
            } catch (Throwable th14) {
                th = th14;
            }
        } catch (Exception e3) {
            e = e3;
            e = e;
            Result.Companion companion13 = Result.INSTANCE;
            Result.m13175constructorimpl(Boolean.valueOf(DocumentsContract.deleteDocument(this.context.getContentResolver(), partial)));
            if (!(e instanceof DeliveryException)) {
                throw e;
            }
            message = e.getMessage();
            if (message == null) {
                message = "Couldn't write to that folder.";
            }
        }
    }

    public final void delete(String treeUri, String name) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(treeUri, "treeUri");
        Intrinsics.checkNotNullParameter(name, "name");
        Uri tree = Uri.parse(treeUri);
        Uri parentDoc = DocumentsContract.buildDocumentUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree));
        Uri childrenUri = DocumentsContract.buildChildDocumentsUriUsingTree(parentDoc, DocumentsContract.getDocumentId(parentDoc));
        Cursor cursor = this.context.getContentResolver().query(childrenUri, new String[]{"document_id", "_display_name"}, null, null, null);
        if (cursor == null) {
            throw new IllegalStateException("Could not open the folder to delete '" + name + "'.");
        }
        Uri uriBuildDocumentUriUsingTree = null;
        Cursor cursor2 = cursor;
        try {
            Cursor c = cursor2;
            while (c.moveToNext()) {
                if (Intrinsics.areEqual(c.getString(1), name)) {
                    uriBuildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(parentDoc, c.getString(0));
                    break;
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor2, null);
            if (uriBuildDocumentUriUsingTree == null) {
                return;
            }
            Uri doc = uriBuildDocumentUriUsingTree;
            boolean deleted = DocumentsContract.deleteDocument(this.context.getContentResolver(), doc);
            if (!deleted) {
                throw new IllegalStateException("The folder refused to delete '" + name + "'.");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor2, th);
                throw th2;
            }
        }
    }

    private final void deleteChild(Uri parentDoc, String displayName) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            LocalFolderDelivery localFolderDelivery = this;
            objM13175constructorimpl = Result.m13175constructorimpl(DocumentsContract.buildChildDocumentsUriUsingTree(parentDoc, DocumentsContract.getDocumentId(parentDoc)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Unit unit = null;
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Uri childrenUri = (Uri) objM13175constructorimpl;
        if (childrenUri == null) {
            return;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            LocalFolderDelivery $this$deleteChild_u24lambda_u2412 = this;
            Cursor cursorQuery = $this$deleteChild_u24lambda_u2412.context.getContentResolver().query(childrenUri, new String[]{"document_id", "_display_name"}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    while (c.moveToNext()) {
                        if (Intrinsics.areEqual(c.getString(1), displayName)) {
                            Uri doc = DocumentsContract.buildDocumentUriUsingTree(parentDoc, c.getString(0));
                            DocumentsContract.deleteDocument($this$deleteChild_u24lambda_u2412.context.getContentResolver(), doc);
                            CloseableKt.closeFinally(cursor, null);
                            return;
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                    unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(cursor, th2);
                        throw th3;
                    }
                }
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th4) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th4));
        }
    }
}
