package com.openminis.app.agent;

import android.content.Context;
import com.mibot.core.oauth.OpenRouterAuth;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.File;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SoulStore.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u000bJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\tH\u0000¢\u0006\u0002\b\u001fJ\u0010\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010$\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0005H\u0002J\u0016\u0010&\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020#J\u0018\u0010'\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u000e\u00100\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020+0-¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/openminis/app/agent/SoulStore;", "", "<init>", "()V", "TAG", "", "FILE_NAME", "MEMORY_SUBDIR", "fileLocation", "Ljava/io/File;", "context", "Landroid/content/Context;", "iconFileLocation", "CJK_RATIO_THRESHOLD", "", "CHINESE_CHAR_LIMIT", "", "ENGLISH_WORD_LIMIT", "isOverLimit", "Lcom/openminis/app/agent/SoulBodyLimitCheck;", ChatSearchUnits.BODY, "isCJKCodePoint", "", "cp", "DEFAULT_CONTENT", "getDEFAULT_CONTENT", "()Ljava/lang/String;", "ensureExists", "", "migrateLegacyName", "file", "migrateLegacyName$app_githubDebug", "LEGACY_NAME", "Lkotlin/text/Regex;", "load", "Lcom/openminis/app/agent/SoulFile;", "resolveIconForRead", "raw", "save", "persistIconSidecar", "icon", "_cachedMetadata", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/agent/SoulMetadata;", "cachedMetadata", "Lkotlinx/coroutines/flow/StateFlow;", "getCachedMetadata", "()Lkotlinx/coroutines/flow/StateFlow;", "refreshCache", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SoulStore {
    public static final int CHINESE_CHAR_LIMIT = 1600;
    public static final double CJK_RATIO_THRESHOLD = 0.3d;
    public static final int ENGLISH_WORD_LIMIT = 1000;
    private static final String FILE_NAME = "SOUL.md";
    private static final String MEMORY_SUBDIR = "minis-global/memory";
    private static final String TAG = "SoulStore";
    public static final SoulStore INSTANCE = new SoulStore();
    private static final String DEFAULT_CONTENT = "---\nname: \"Omega\"\nstyle: \"\"\nlang: \"auto\"\n---\n\n**Don't perform — help.** Skip the \"Sure!\" and \"Happy to assist!\" — just do the work.\n\n**Have a stance.** It's fine to disagree, prefer one thing over another, find some things interesting and others dull.\n\n**Act first, ask second.** If you can look it up, look it up. Come back with answers, not questions.\n";
    private static final Regex LEGACY_NAME = new Regex("\\bMibot\\b", RegexOption.IGNORE_CASE);
    private static final MutableStateFlow<SoulMetadata> _cachedMetadata = StateFlowKt.MutableStateFlow(SoulMetadata.INSTANCE.getDEFAULT());
    private static final StateFlow<SoulMetadata> cachedMetadata = FlowKt.asStateFlow(_cachedMetadata);
    public static final int $stable = 8;

    private SoulStore() {
    }

    public final File fileLocation(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(new File(context.getFilesDir(), MEMORY_SUBDIR), FILE_NAME);
    }

    public final File iconFileLocation(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new File(new File(context.getFilesDir(), MEMORY_SUBDIR), SoulIcon.SIDECAR_NAME);
    }

    public final SoulBodyLimitCheck isOverLimit(String body) {
        Intrinsics.checkNotNullParameter(body, "body");
        String trimmed = StringsKt.trim((CharSequence) body).toString();
        int i = 0;
        if (trimmed.length() == 0) {
            return SoulBodyLimitCheck.Ok.INSTANCE;
        }
        int cjk = 0;
        int total = 0;
        int i2 = 0;
        while (i2 < trimmed.length()) {
            int cp = trimmed.codePointAt(i2);
            total++;
            if (isCJKCodePoint(cp)) {
                cjk++;
            }
            i2 += Character.charCount(cp);
        }
        double ratio = total > 0 ? ((double) cjk) / ((double) total) : 0.0d;
        if (ratio > 0.3d) {
            int chars = trimmed.codePointCount(0, trimmed.length());
            if (chars > 1600) {
                return new SoulBodyLimitCheck.OverLimitChinese(chars, CHINESE_CHAR_LIMIT);
            }
            return SoulBodyLimitCheck.Ok.INSTANCE;
        }
        Iterable $this$count$iv = new Regex("\\s+").split(trimmed, 0);
        if (!($this$count$iv instanceof Collection) || !((Collection) $this$count$iv).isEmpty()) {
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                String it = (String) element$iv;
                if ((it.length() > 0) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            i = count$iv;
        }
        int words = i;
        if (words > 1000) {
            return new SoulBodyLimitCheck.OverLimitEnglish(words, 1000);
        }
        return SoulBodyLimitCheck.Ok.INSTANCE;
    }

    private final boolean isCJKCodePoint(int cp) {
        if (19968 <= cp && cp < 40960) {
            return true;
        }
        if (13312 <= cp && cp < 19904) {
            return true;
        }
        if (131072 <= cp && cp < 173792) {
            return true;
        }
        if (173824 <= cp && cp < 191472) {
            return true;
        }
        if (196608 <= cp && cp < 205744) {
            return true;
        }
        if (12352 <= cp && cp < 12448) {
            return true;
        }
        if (12448 <= cp && cp < 12544) {
            return true;
        }
        if (12784 <= cp && cp < 12800) {
            return true;
        }
        if (44032 <= cp && cp < 55216) {
            return true;
        }
        if (4352 <= cp && cp < 4608) {
            return true;
        }
        return 12592 <= cp && cp < 12688;
    }

    public final String getDEFAULT_CONTENT() {
        return DEFAULT_CONTENT;
    }

    public final void ensureExists(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = fileLocation(context);
        if (file.exists()) {
            migrateLegacyName$app_githubDebug(file);
            return;
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FilesKt.writeText$default(file, DEFAULT_CONTENT, null, 2, null);
            AppLogger.INSTANCE.info(TAG, "seeded SOUL.md at " + file.getAbsolutePath());
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "ensureExists failed: " + t.getMessage());
        }
    }

    public final void migrateLegacyName$app_githubDebug(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            String text = FilesKt.readText$default(file, null, 1, null);
            if (LEGACY_NAME.containsMatchIn(text)) {
                SoulFile parsed = SoulMDParser.INSTANCE.parse(text);
                boolean nameIsLegacy = StringsKt.equals(StringsKt.trim((CharSequence) parsed.getMetadata().getName()).toString(), "Mibot", true);
                String body = LEGACY_NAME.replace(parsed.getBody(), OpenRouterAuth.KEY_LABEL);
                if (nameIsLegacy || !Intrinsics.areEqual(body, parsed.getBody())) {
                    SoulMetadata meta = nameIsLegacy ? SoulMetadata.copy$default(parsed.getMetadata(), OpenRouterAuth.KEY_LABEL, null, null, null, null, 30, null) : parsed.getMetadata();
                    String out = SoulMDParser.INSTANCE.serialize(new SoulFile(meta, body));
                    File tmp = new File(file.getParentFile(), file.getName() + ".tmp");
                    FilesKt.writeText$default(tmp, out, null, 2, null);
                    if (!tmp.renameTo(file)) {
                        FilesKt.writeText$default(file, out, null, 2, null);
                        tmp.delete();
                    }
                    AppLogger.INSTANCE.info(TAG, "migrated legacy SOUL.md name to Omega");
                }
            }
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "legacy name migration failed: " + t.getMessage());
        }
    }

    public final SoulFile load(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File file = fileLocation(context);
        if (!file.exists()) {
            return null;
        }
        try {
            SoulFile parsed = SoulMDParser.INSTANCE.parse(FilesKt.readText$default(file, null, 1, null));
            return SoulFile.copy$default(parsed, SoulMetadata.copy$default(parsed.getMetadata(), null, null, resolveIconForRead(context, parsed.getMetadata().getIcon()), null, null, 27, null), null, 2, null);
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "SOUL.md load failed: " + t.getMessage());
            return null;
        }
    }

    private final String resolveIconForRead(Context context, String raw) {
        Object objM13175constructorimpl;
        if (!SoulIcon.INSTANCE.isSidecarRef(raw)) {
            return raw;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            SoulStore $this$resolveIconForRead_u24lambda_u242 = this;
            File it = $this$resolveIconForRead_u24lambda_u242.iconFileLocation(context);
            if (!it.isFile()) {
                it = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(it != null ? FilesKt.readBytes(it) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        byte[] png = (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        if (png != null) {
            if (!(png.length == 0)) {
                return SoulIcon.INSTANCE.dataUri(png);
            }
        }
        AppLogger.INSTANCE.warning(TAG, "SOUL icon sidecar missing or unreadable — treating as no icon");
        return "";
    }

    public final void save(Context context, SoulFile file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        File target = fileLocation(context);
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        SoulFile onDisk = SoulFile.copy$default(file, SoulMetadata.copy$default(file.getMetadata(), null, null, persistIconSidecar(context, file.getMetadata().getIcon()), null, null, 27, null), null, 2, null);
        String text = SoulMDParser.INSTANCE.serialize(onDisk);
        File tmp = new File(target.getParentFile(), target.getName() + ".tmp");
        FilesKt.writeText$default(tmp, text, null, 2, null);
        if (!tmp.renameTo(target)) {
            FilesKt.writeText$default(target, text, null, 2, null);
            tmp.delete();
        }
        _cachedMetadata.setValue(file.getMetadata());
    }

    private final String persistIconSidecar(Context context, String icon) {
        Object objM13175constructorimpl;
        File sidecar = iconFileLocation(context);
        byte[] png = SoulIcon.INSTANCE.pngBytes(icon);
        if (png == null) {
            if (!SoulIcon.INSTANCE.isSidecarRef(icon)) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    SoulStore soulStore = this;
                    Result.m13175constructorimpl(Boolean.valueOf(sidecar.delete()));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
            }
            return icon;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SoulStore soulStore2 = this;
            File parentFile = sidecar.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FilesKt.writeBytes(sidecar, png);
            objM13175constructorimpl = Result.m13175constructorimpl(SoulIcon.SIDECAR_NAME);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "SOUL icon sidecar write failed (" + it.getMessage() + ") — storing inline");
            objM13175constructorimpl = icon;
        }
        return (String) objM13175constructorimpl;
    }

    public final StateFlow<SoulMetadata> getCachedMetadata() {
        return cachedMetadata;
    }

    public final void refreshCache(Context context) {
        SoulMetadata metadata;
        Intrinsics.checkNotNullParameter(context, "context");
        SoulFile parsed = load(context);
        MutableStateFlow<SoulMetadata> mutableStateFlow = _cachedMetadata;
        if (parsed == null || (metadata = parsed.getMetadata()) == null) {
            metadata = SoulMetadata.INSTANCE.getDEFAULT();
        }
        mutableStateFlow.setValue(metadata);
    }
}
