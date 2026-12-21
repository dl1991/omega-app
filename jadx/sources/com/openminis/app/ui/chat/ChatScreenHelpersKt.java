package com.openminis.app.ui.chat;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.core.content.FileProvider;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.speech.correction.VoiceCorrection;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatScreenHelpers.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0000\u001a \u0010\t\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0000¨\u0006\u000e"}, d2 = {"createCameraOutputUri", "Lkotlin/Pair;", "Landroid/net/Uri;", "Ljava/io/File;", "context", "Landroid/content/Context;", "getFileName", "", "uri", "captureSelectionReplacement", "", "previous", "Landroidx/compose/ui/text/input/TextFieldValue;", HelperHandoff.KEY_NEXT, "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatScreenHelpersKt {
    public static final Pair<Uri, File> createCameraOutputUri(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File it = new File(context.getFilesDir(), "camera-photos");
        it.mkdirs();
        long ts = System.currentTimeMillis();
        File file = new File(it, "photo-" + ts + ".jpg");
        file.createNewFile();
        String authority = context.getPackageName() + ".fileprovider";
        Uri uri = FileProvider.getUriForFile(context, authority, file);
        return TuplesKt.to(uri, file);
    }

    public static final String getFileName(Context context, Uri uri) {
        int nameIndex;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Cursor cursor = context.getContentResolver().query(uri, null, null, null, null);
        if (cursor == null) {
            return null;
        }
        Cursor cursor2 = cursor;
        try {
            Cursor it = cursor2;
            String string = (!it.moveToFirst() || (nameIndex = it.getColumnIndex("_display_name")) < 0) ? null : it.getString(nameIndex);
            CloseableKt.closeFinally(cursor2, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor2, th);
                throw th2;
            }
        }
    }

    public static final void captureSelectionReplacement(Context context, TextFieldValue previous, TextFieldValue next) {
        int insertedEnd;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(next, "next");
        long selection = previous.getSelection();
        if (TextRange.m7374getCollapsedimpl(selection)) {
            return;
        }
        int start = Math.min(TextRange.m7380getStartimpl(selection), TextRange.m7375getEndimpl(selection));
        int end = Math.max(TextRange.m7380getStartimpl(selection), TextRange.m7375getEndimpl(selection));
        String oldText = previous.getText();
        if (start < 0 || end > oldText.length() || start >= end) {
            return;
        }
        String replaced = oldText.substring(start, end);
        Intrinsics.checkNotNullExpressionValue(replaced, "substring(...)");
        if (StringsKt.isBlank(replaced)) {
            return;
        }
        String prefix = oldText.substring(0, start);
        Intrinsics.checkNotNullExpressionValue(prefix, "substring(...)");
        String suffix = oldText.substring(end);
        Intrinsics.checkNotNullExpressionValue(suffix, "substring(...)");
        String newText = next.getText();
        if (StringsKt.startsWith$default(newText, prefix, false, 2, (Object) null) && StringsKt.endsWith$default(newText, suffix, false, 2, (Object) null) && (insertedEnd = newText.length() - suffix.length()) >= prefix.length()) {
            String inserted = newText.substring(prefix.length(), insertedEnd);
            Intrinsics.checkNotNullExpressionValue(inserted, "substring(...)");
            if (!StringsKt.isBlank(inserted) && !Intrinsics.areEqual(inserted, replaced)) {
                VoiceCorrection.captureTextInputEdit$default(VoiceCorrection.INSTANCE, context, replaced, inserted, null, 8, null);
            }
        }
    }
}
