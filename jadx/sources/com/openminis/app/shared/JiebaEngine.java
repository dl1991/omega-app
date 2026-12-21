package com.openminis.app.shared;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JiebaEngine.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0001\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\r\u001a\u00020\nJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0010J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0010J \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00140\u000f2\u0006\u0010\u0011\u001a\u00020\u0010J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0016H\u0002J\u0011\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0010H\u0082 J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082 ¢\u0006\u0002\u0010\u001fJ\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082 ¢\u0006\u0002\u0010\u001fJ\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u001e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082 ¢\u0006\u0002\u0010\u001fR\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006#"}, d2 = {"Lcom/openminis/app/shared/JiebaEngine;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "initialized", "", "isReady", "()Z", "ensureInitialized", "segment", "", "", "text", "segmentForSearch", "posTag", "Lkotlin/Pair;", "extractDictionaries", "Ljava/io/File;", "copyAsset", "", "assetPath", "dest", "nativeInit", "dictDir", "nativeSegment", "", "(Ljava/lang/String;)[Ljava/lang/String;", "nativeSegmentForSearch", "nativePosTag", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JiebaEngine {
    private static final int DICT_VERSION = 1;
    private static final String KEY_DICT_VERSION = "jieba_dict_version";
    private static final String PREFS_NAME = "text_segmenter";
    private static final String TAG = "JiebaEngine";
    private final Context appContext;
    private volatile boolean initialized;
    public static final int $stable = 8;
    private static final List<String> DICT_FILES = CollectionsKt.listOf((Object[]) new String[]{"jieba.dict.utf8", "hmm_model.utf8"});

    private final native boolean nativeInit(String dictDir);

    private final native String[] nativePosTag(String text);

    private final native String[] nativeSegment(String text);

    private final native String[] nativeSegmentForSearch(String text);

    public JiebaEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: isReady, reason: from getter */
    public final boolean getInitialized() {
        return this.initialized;
    }

    public final synchronized boolean ensureInitialized() {
        boolean z;
        if (this.initialized) {
            return true;
        }
        try {
            File dictDir = extractDictionaries();
            String absolutePath = dictDir.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            this.initialized = nativeInit(absolutePath);
            z = this.initialized;
        } catch (Throwable t) {
            Log.e(TAG, "Jieba init failed", t);
            z = false;
        }
        return z;
    }

    public final List<String> segment(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if ((text.length() == 0) || !ensureInitialized()) {
            return CollectionsKt.emptyList();
        }
        return ArraysKt.asList(nativeSegment(text));
    }

    public final List<String> segmentForSearch(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if ((text.length() == 0) || !ensureInitialized()) {
            return CollectionsKt.emptyList();
        }
        return ArraysKt.asList(nativeSegmentForSearch(text));
    }

    public final List<Pair<String, String>> posTag(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if ((text.length() == 0) || !ensureInitialized()) {
            return CollectionsKt.emptyList();
        }
        String[] flat = nativePosTag(text);
        ArrayList out = new ArrayList(flat.length / 2);
        for (int i = 0; i + 1 < flat.length; i += 2) {
            out.add(TuplesKt.to(flat[i], flat[i + 1]));
        }
        return out;
    }

    private final File extractDictionaries() throws IOException {
        String it;
        File targetDir = new File(this.appContext.getFilesDir(), "jieba");
        boolean allPresent = false;
        SharedPreferences prefs = this.appContext.getSharedPreferences(PREFS_NAME, 0);
        int extractedVersion = prefs.getInt(KEY_DICT_VERSION, -1);
        Iterable $this$all$iv = DICT_FILES;
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            allPresent = true;
        } else {
            Iterator it2 = $this$all$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    allPresent = true;
                    break;
                }
                Object element$iv = it2.next();
                it = (String) element$iv;
            } while (new File(targetDir, it).exists());
        }
        if (extractedVersion == 1 && allPresent) {
            return targetDir;
        }
        if (!targetDir.exists() && !targetDir.mkdirs()) {
            throw new IOException("Cannot create dict dir: " + targetDir);
        }
        for (String name : DICT_FILES) {
            copyAsset("jieba/" + name, new File(targetDir, name));
        }
        prefs.edit().putInt(KEY_DICT_VERSION, 1).apply();
        return targetDir;
    }

    private final void copyAsset(String assetPath, File dest) throws IOException {
        InputStream inputStreamOpen = this.appContext.getAssets().open(assetPath);
        try {
            InputStream input = inputStreamOpen;
            FileOutputStream fileOutputStream = new FileOutputStream(dest);
            try {
                FileOutputStream output = fileOutputStream;
                Intrinsics.checkNotNull(input);
                ByteStreamsKt.copyTo(input, output, 65536);
                CloseableKt.closeFinally(fileOutputStream, null);
                CloseableKt.closeFinally(inputStreamOpen, null);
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
                throw th3;
            } catch (Throwable th4) {
                CloseableKt.closeFinally(inputStreamOpen, th3);
                throw th4;
            }
        }
    }

    static {
        System.loadLibrary("jieba_jni");
    }
}
