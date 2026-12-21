package com.omegabot.core;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: OmegaControl.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/omegabot/core/OmegaTaste;", "", "<init>", "()V", "ASSET", "", "file", "Ljava/io/File;", "ctx", "Landroid/content/Context;", "default", "load", "save", "", "text", "reset", "enabled", "", "promptBlock", "voiceAndProactive", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OmegaTaste {
    public static final int $stable = 0;
    private static final String ASSET = "omega/TASTE.md";
    public static final OmegaTaste INSTANCE = new OmegaTaste();

    private OmegaTaste() {
    }

    private final File file(Context ctx) {
        return new File(ctx.getFilesDir(), ASSET);
    }

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public final String m9040default(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaTaste omegaTaste = this;
            InputStream inputStreamOpen = ctx.getAssets().open(ASSET);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader it = bufferedReader;
                String text = TextStreamsKt.readText(it);
                CloseableKt.closeFinally(bufferedReader, null);
                objM13175constructorimpl = Result.m13175constructorimpl(text);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "";
        }
        return (String) objM13175constructorimpl;
    }

    public final String load(Context ctx) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.INSTANCE;
            OmegaTaste $this$load_u24lambda_u243 = this;
            File it = $this$load_u24lambda_u243.file(ctx);
            if (!it.exists()) {
                it = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(it != null ? FilesKt.readText$default(it, null, 1, null) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        String str = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        return str == null ? m9040default(ctx) : str;
    }

    public final void save(Context ctx, String text) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(text, "text");
        File parentFile = file(ctx).getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.writeText$default(file(ctx), text, null, 2, null);
    }

    public final void reset(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        file(ctx).delete();
    }

    public final boolean enabled(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return OmegaControl.INSTANCE.p(ctx).getBoolean("taste_on", true);
    }

    public final String promptBlock(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (!enabled(ctx)) {
            return "";
        }
        String t = StringsKt.trim((CharSequence) load(ctx)).toString();
        return t.length() == 0 ? "" : "\n\nTaste & expression guide (Omega 审美与表达 — follow it for voice, for any UI/cards/summaries you generate, and for when to proactively interrupt; the user's latest message wins on conflict; the 对照示例 are few-shot examples of good vs bad):\n" + t + StringUtils.LF;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3 A[LOOP:1: B:11:0x0070->B:29:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1 A[SYNTHETIC] */
    public final String voiceAndProactive(Context ctx) {
        List keep;
        Iterable $this$filter$iv;
        boolean z;
        boolean z2;
        Iterator it;
        boolean z3;
        boolean z4;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        String t = load(ctx);
        boolean z5 = false;
        List keep2 = CollectionsKt.listOf((Object[]) new String[]{"说话", "主动", "对照", "示例"});
        Iterable $this$filter$iv2 = new Regex("(?m)^## ").split(t, 0);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv2) {
            String sec = (String) element$iv$iv;
            List $this$any$iv = keep2;
            if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                keep = keep2;
                $this$filter$iv = $this$filter$iv2;
                z = z5;
                z2 = true;
            } else {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        keep = keep2;
                        $this$filter$iv = $this$filter$iv2;
                        z = z5;
                        z2 = true;
                        break;
                    }
                    Object element$iv = it2.next();
                    String it3 = (String) element$iv;
                    keep = keep2;
                    z = false;
                    if (StringsKt.startsWith$default(sec, it3, false, 2, (Object) null)) {
                        $this$filter$iv = $this$filter$iv2;
                        it = it2;
                        z2 = true;
                    } else {
                        String str = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(sec));
                        if (str != null) {
                            $this$filter$iv = $this$filter$iv2;
                            String str2 = str;
                            it = it2;
                            boolean zContains$default = StringsKt.contains$default((CharSequence) str2, (CharSequence) it3, false, 2, (Object) null);
                            z2 = true;
                            z4 = zContains$default;
                            if (z4) {
                                z3 = false;
                            }
                            if (z3) {
                                z5 = z2;
                                break;
                            }
                            z5 = false;
                            it2 = it;
                            keep2 = keep;
                            $this$filter$iv2 = $this$filter$iv;
                        } else {
                            $this$filter$iv = $this$filter$iv2;
                            it = it2;
                            z2 = true;
                        }
                        if (z4) {
                            z3 = false;
                        }
                        if (z3) {
                            z5 = z2;
                            break;
                        }
                        z5 = false;
                        it2 = it;
                        keep2 = keep;
                        $this$filter$iv2 = $this$filter$iv;
                    }
                    z3 = z2;
                    if (z3) {
                        z5 = z2;
                        break;
                    }
                    z5 = false;
                    it2 = it;
                    keep2 = keep;
                    $this$filter$iv2 = $this$filter$iv;
                }
            }
            if (z5) {
                destination$iv$iv.add(element$iv$iv);
            }
            z5 = z;
            keep2 = keep;
            $this$filter$iv2 = $this$filter$iv;
        }
        List parts = (List) destination$iv$iv;
        return parts.isEmpty() ? StringsKt.take(t, 1800) : CollectionsKt.joinToString$default(parts, "\n## ", "## ", null, 0, null, null, 60, null);
    }
}
