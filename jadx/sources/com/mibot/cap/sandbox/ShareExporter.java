package com.mibot.cap.sandbox;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import androidx.autofill.HintConstants;
import androidx.core.view.MotionEventCompat;
import com.mibot.chat.SharedFile;
import com.mibot.core.cap.sandbox.ShareRules;
import com.mibot.core.workspace.GatedFile;
import com.mibot.core.workspace.SandboxError;
import com.openminis.app.sandbox.offload.SessionsUpdateRules;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: ShareExporter.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/sandbox/ShareExporter;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "export", "Lcom/mibot/chat/SharedFile;", "file", "Lcom/mibot/core/workspace/GatedFile;", "requestedName", "", "(Lcom/mibot/core/workspace/GatedFile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyOut", "input", "Ljava/io/InputStream;", HintConstants.AUTOFILL_HINT_NAME, "(Ljava/io/InputStream;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanPending", "", "displayName", "uri", "Landroid/net/Uri;", "mimeOf", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ShareExporter {
    public static final int $stable = 8;
    private final Context context;

    public ShareExporter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.ShareExporter$export$2, reason: invalid class name */
    /* JADX INFO: compiled from: ShareExporter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/chat/SharedFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.ShareExporter$export$2", f = "ShareExporter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_7}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SharedFile>, Object> {
        final /* synthetic */ GatedFile $file;
        final /* synthetic */ String $requestedName;
        int label;
        final /* synthetic */ ShareExporter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, GatedFile gatedFile, ShareExporter shareExporter, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$requestedName = str;
            this.$file = gatedFile;
            this.this$0 = shareExporter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$requestedName, this.$file, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SharedFile> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws FileTooLarge, NoSuchAlgorithmException, SandboxError {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!ShareRules.INSTANCE.plainName(this.$requestedName)) {
                        throw new SandboxError(SessionsUpdateRules.INVALID_ARGUMENTS, "name: must be a plain file name", true);
                    }
                    String name = ShareRules.fitName$default(ShareRules.INSTANCE, this.$requestedName, 0, 0, 6, null);
                    if (ShareRules.INSTANCE.refusedType(name) || ShareRules.INSTANCE.refusedType(this.$file.getName())) {
                        throw new SandboxError("share_refused_type", "App installation packages cannot be shared.", false);
                    }
                    if (this.$file.getSize() <= 104857600) {
                        this.label = 1;
                        Object objCopyOut = this.this$0.copyOut(this.$file.input(), name, this);
                        if (objCopyOut == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return objCopyOut;
                    }
                    throw new FileTooLarge(this.$file.getSize());
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object export(GatedFile file, String requestedName, Continuation<? super SharedFile> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(requestedName, file, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object copyOut(InputStream input, String name, Continuation<? super SharedFile> continuation) throws NoSuchAlgorithmException {
        OutputStream outputStream;
        Throwable th;
        ContentResolver resolver = this.context.getContentResolver();
        ContentValues $this$copyOut_u24lambda_u241 = new ContentValues();
        $this$copyOut_u24lambda_u241.put("_display_name", name);
        $this$copyOut_u24lambda_u241.put("relative_path", Environment.DIRECTORY_DOWNLOADS + "/Omega/");
        String it = mimeOf(name);
        if (it != null) {
            $this$copyOut_u24lambda_u241.put("mime_type", it);
        }
        $this$copyOut_u24lambda_u241.put("is_pending", Boxing.boxInt(1));
        Uri uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, $this$copyOut_u24lambda_u241);
        if (uri == null) {
            throw new IllegalStateException("MediaStore insert failed");
        }
        MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        long size = 0;
        try {
            OutputStream outputStreamOpenOutputStream = resolver.openOutputStream(uri);
            Intrinsics.checkNotNull(outputStreamOpenOutputStream);
            OutputStream outputStream2 = outputStreamOpenOutputStream;
            try {
                OutputStream out = outputStream2;
                byte[] buf = new byte[65536];
                while (true) {
                    JobKt.ensureActive(continuation.get$context());
                    int n = input.read(buf);
                    if (n >= 0) {
                        OutputStream outputStream3 = outputStream2;
                        size += (long) n;
                        if (size > 104857600) {
                            throw new FileTooLarge(size);
                        }
                        try {
                            out.write(buf, 0, n);
                            digest.update(buf, 0, n);
                            outputStream2 = outputStream3;
                        } catch (Throwable th2) {
                            th = th2;
                            outputStream = outputStream3;
                        }
                        th = th2;
                        outputStream = outputStream3;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(outputStream, th);
                            throw th3;
                        }
                    }
                    OutputStream outputStream4 = outputStream2;
                    try {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream4, null);
                        JobKt.ensureActive(continuation.get$context());
                        ContentValues $this$copyOut_u24lambda_u243 = new ContentValues();
                        $this$copyOut_u24lambda_u243.put("is_pending", Boxing.boxInt(0));
                        Unit unit2 = Unit.INSTANCE;
                        resolver.update(uri, $this$copyOut_u24lambda_u243, null, null);
                        String actual = displayName(uri);
                        if (actual == null) {
                            actual = name;
                        }
                        String str = "Download/Omega/" + actual;
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        byte[] bArrDigest = digest.digest();
                        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                        return new SharedFile(actual, size, str, string, ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.cap.sandbox.ShareExporter$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ShareExporter.copyOut$lambda$5(((Byte) obj).byteValue());
                            }
                        }, 30, (Object) null));
                    } catch (Throwable th4) {
                        th = th4;
                        outputStream = outputStream4;
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                outputStream = outputStream2;
            }
        } catch (Throwable e) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m13175constructorimpl(Boxing.boxInt(resolver.delete(uri, null, null)));
                throw e;
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th6));
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence copyOut$lambda$5(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void cleanPending() {
        List listEmptyList;
        ContentResolver resolver = this.context.getContentResolver();
        Bundle args = new Bundle();
        args.putString("android:query-arg-sql-selection", "is_pending = 1 AND relative_path LIKE ? AND owner_package_name = ?");
        args.putStringArray("android:query-arg-sql-selection-args", new String[]{Environment.DIRECTORY_DOWNLOADS + "/Omega/%", this.context.getPackageName()});
        args.putInt("android:query-arg-match-pending", 1);
        Cursor cursorQuery = resolver.query(MediaStore.Downloads.EXTERNAL_CONTENT_URI, new String[]{"_id"}, args, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor c = cursor;
                List $this$cleanPending_u24lambda_u248_u24lambda_u247 = CollectionsKt.createListBuilder();
                while (c.moveToNext()) {
                    $this$cleanPending_u24lambda_u248_u24lambda_u247.add(Long.valueOf(c.getLong(0)));
                }
                listEmptyList = CollectionsKt.build($this$cleanPending_u24lambda_u248_u24lambda_u247);
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } else {
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List ids = listEmptyList;
        Iterator it = ids.iterator();
        while (it.hasNext()) {
            long id = ((Number) it.next()).longValue();
            try {
                Result.Companion companion = Result.INSTANCE;
                ShareExporter shareExporter = this;
                Result.m13175constructorimpl(Integer.valueOf(resolver.delete(ContentUris.withAppendedId(MediaStore.Downloads.EXTERNAL_CONTENT_URI, id), null, null)));
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }

    private final String displayName(Uri uri) {
        Cursor cursorQuery = this.context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor c = cursor;
            String string = c.moveToFirst() ? c.getString(0) : null;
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
    }

    private final String mimeOf(String name) {
        String it = StringsKt.substringAfterLast(name, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(it, "toLowerCase(...)");
        if (!(it.length() > 0)) {
            it = null;
        }
        if (it != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(it);
        }
        return null;
    }
}
