package com.openminis.app.ui.sandbox;

import android.text.format.Formatter;
import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.verify.Verifier;
import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;

/* JADX INFO: compiled from: FileBrowserViewModel.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 52\u00020\u0001:\u00015B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003JE\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u00100\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\u001c\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u001d\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\u001e\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012R\u0011\u0010\u001f\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010 \u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b \u0010\u0012R\u0011\u0010!\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b!\u0010\u0012R\u0011\u0010\"\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0012R\u0011\u0010#\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b#\u0010\u0012R\u0011\u0010$\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b$\u0010\u0012R\u0011\u0010%\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b%\u0010\u0012R\u0011\u0010&\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b&\u0010\u0012R\u0011\u0010'\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b(\u0010\u0011¨\u00066"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileItem;", "", "file", "Ljava/io/File;", HintConstants.AUTOFILL_HINT_NAME, "", "isDirectory", "", "isSymlink", "size", "", "modifiedMs", "<init>", "(Ljava/io/File;Ljava/lang/String;ZZJJ)V", "getFile", "()Ljava/io/File;", "getName", "()Ljava/lang/String;", "()Z", "getSize", "()J", "getModifiedMs", "iconRes", "getIconRes", "formattedSize", "getFormattedSize", "isPreviewable", "isTextFile", "isImageFile", "isMarkdownFile", "isHtmlFile", "isAudioFile", "isVideoFile", "isPdfFile", "isCsvFile", "isJsonFile", "isApkFile", "isArchiveFile", "isOfficeFile", "formattedDate", "getFormattedDate", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FileItem {
    public static final int $stable = 0;
    private final File file;
    private final boolean isDirectory;
    private final boolean isSymlink;
    private final long modifiedMs;
    private final String name;
    private final long size;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SimpleDateFormat timeFormatter = new SimpleDateFormat("h:mm a", Locale.getDefault());
    private static final SimpleDateFormat weekdayFormatter = new SimpleDateFormat("EEEE", Locale.getDefault());
    private static final SimpleDateFormat shortDateFormatter = new SimpleDateFormat("MMM d, yyyy", Locale.getDefault());

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDirectory() {
        return this.isDirectory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSymlink() {
        return this.isSymlink;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getModifiedMs() {
        return this.modifiedMs;
    }

    public final FileItem copy(File file, String name, boolean isDirectory, boolean isSymlink, long size, long modifiedMs) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(name, "name");
        return new FileItem(file, name, isDirectory, isSymlink, size, modifiedMs);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileItem)) {
            return false;
        }
        FileItem fileItem = (FileItem) other;
        return Intrinsics.areEqual(this.file, fileItem.file) && Intrinsics.areEqual(this.name, fileItem.name) && this.isDirectory == fileItem.isDirectory && this.isSymlink == fileItem.isSymlink && this.size == fileItem.size && this.modifiedMs == fileItem.modifiedMs;
    }

    public int hashCode() {
        return (((((((((this.file.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.isDirectory)) * 31) + Boolean.hashCode(this.isSymlink)) * 31) + Long.hashCode(this.size)) * 31) + Long.hashCode(this.modifiedMs);
    }

    public String toString() {
        return "FileItem(file=" + this.file + ", name=" + this.name + ", isDirectory=" + this.isDirectory + ", isSymlink=" + this.isSymlink + ", size=" + this.size + ", modifiedMs=" + this.modifiedMs + ")";
    }

    public FileItem(File file, String name, boolean isDirectory, boolean isSymlink, long size, long modifiedMs) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(name, "name");
        this.file = file;
        this.name = name;
        this.isDirectory = isDirectory;
        this.isSymlink = isSymlink;
        this.size = size;
        this.modifiedMs = modifiedMs;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FileItem(File file, String str, boolean z, boolean z2, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long j3;
        if ((i & 32) == 0) {
            j3 = j2;
        } else {
            j3 = 0;
        }
        this(file, str, z, z2, j, j3);
    }

    public final File getFile() {
        return this.file;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public final boolean isSymlink() {
        return this.isSymlink;
    }

    public final long getSize() {
        return this.size;
    }

    public final long getModifiedMs() {
        return this.modifiedMs;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:139:0x01c3 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x01d1 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01df A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x01ed A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0219 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x024f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x028f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x02b0 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x02bd A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x02d4 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x02d7 A[ORIG_RETURN, RETURN] */
    public final String getIconRes() {
        if (this.isDirectory) {
            return "folder";
        }
        String ext = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        switch (ext) {
            case "sqlite3":
            case "sqlite":
                return "database";
            case "a":
                return "library";
            case "c":
            case "h":
            case "m":
                return "code";
            case "7z":
                return "archive";
            case "db":
                return "database";
            case "go":
                return "code";
            case "gz":
                return "archive";
            case "js":
            case "kt":
                return "code";
            case "md":
                return "text";
            case "pl":
            case "py":
            case "rb":
            case "rs":
                return "code";
            case "sh":
                return "terminal";
            case "so":
                return "library";
            case "ts":
                return "code";
            case "xz":
                return "archive";
            case "aac":
                return "audio";
            case "apk":
                return MainScreenWatch.KEY_PACKAGE;
            case "avi":
                return "video";
            case "bmp":
                return Verifier.IMAGE;
            case "bz2":
                return "archive";
            case "cfg":
                return "text";
            case "cpp":
                return "code";
            case "csv":
                return "text";
            case "deb":
                return MainScreenWatch.KEY_PACKAGE;
            case "gif":
            case "ico":
                return Verifier.IMAGE;
            case "ini":
                return "text";
            case "jpg":
                return Verifier.IMAGE;
            case "m4a":
                return "audio";
            case "log":
                return "text";
            case "lua":
                return "code";
            case "mkv":
                return "video";
            case "mp3":
                return "audio";
            case "mp4":
            case "mov":
                return "video";
            case "ogg":
                return "audio";
            case "pdf":
                return "pdf";
            case "php":
                return "code";
            case "png":
                return Verifier.IMAGE;
            case "rar":
                return "archive";
            case "rpm":
                return MainScreenWatch.KEY_PACKAGE;
            case "svg":
                return Verifier.IMAGE;
            case "tar":
                return "archive";
            case "txt":
                return "text";
            case "wav":
                return "audio";
            case "xml":
            case "yml":
                return "text";
            case "zip":
                return "archive";
            case "zsh":
            case "bash":
                return "terminal";
            case "conf":
                return "text";
            case "fish":
                return "terminal";
            case "flac":
                return "audio";
            case "java":
                return "code";
            case "jpeg":
                return Verifier.IMAGE;
            case "json":
                return "text";
            case "webm":
                return "video";
            case "webp":
                return Verifier.IMAGE;
            case "yaml":
                return "text";
            case "dylib":
                return "library";
            case "swift":
                return "code";
            default:
                return "file";
        }
    }

    public final String getFormattedSize() {
        String fileSize = Formatter.formatFileSize(null, this.size);
        Intrinsics.checkNotNullExpressionValue(fileSize, "formatFileSize(...)");
        return fileSize;
    }

    public final boolean isPreviewable() {
        return isTextFile() || isImageFile();
    }

    public final boolean isTextFile() {
        String ext = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        if (!SetsKt.setOf((Object[]) new String[]{"txt", "md", "json", "xml", "yaml", "yml", "conf", "cfg", "ini", "log", "csv", "sh", "bash", "zsh", "fish", "py", "js", "ts", "kt", "java", "c", "cpp", "h", "m", "swift", "rs", "go", "rb", "php", "lua", "pl", "html", "css", "scss", "toml", "env", "gitignore", "dockerfile", "makefile"}).contains(ext)) {
            if (!(ext.length() == 0)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isImageFile() {
        String ext = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        return SetsKt.setOf((Object[]) new String[]{"png", "jpg", "jpeg", "gif", "bmp", "webp", "ico"}).contains(ext);
    }

    public final boolean isMarkdownFile() {
        Set of = SetsKt.setOf((Object[]) new String[]{"md", "markdown", "mdown", "mkd"});
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final boolean isHtmlFile() {
        Set of = SetsKt.setOf((Object[]) new String[]{"html", "htm", "xhtml"});
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final boolean isAudioFile() {
        Set of = SetsKt.setOf((Object[]) new String[]{"mp3", "wav", "aac", "flac", "ogg", "m4a"});
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final boolean isVideoFile() {
        Set of = SetsKt.setOf((Object[]) new String[]{"mp4", "mov", "avi", "mkv", "webm"});
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final boolean isPdfFile() {
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, "pdf");
    }

    public final boolean isCsvFile() {
        Set of = SetsKt.setOf((Object[]) new String[]{"csv", "tsv"});
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final boolean isJsonFile() {
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(lowerCase, "json");
    }

    public final boolean isApkFile() {
        Set of = SetsKt.setOf((Object[]) new String[]{"apk", ArchiveStreamFactory.APKS, ArchiveStreamFactory.XAPK});
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final boolean isArchiveFile() {
        Set of = SetsKt.setOf((Object[]) new String[]{ArchiveStreamFactory.ZIP, ArchiveStreamFactory.JAR, "apk", "aar"});
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final boolean isOfficeFile() {
        Set of = SetsKt.setOf((Object[]) new String[]{"xlsx", "xls", "docx", "doc", "pptx", "ppt", "odt", "ods", "odp"});
        String lowerCase = FilesKt.getExtension(this.file).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return of.contains(lowerCase);
    }

    public final String getFormattedDate() {
        if (this.modifiedMs <= 0) {
            return "";
        }
        Date date = new Date(this.modifiedMs);
        Calendar now = Calendar.getInstance();
        Calendar then = Calendar.getInstance();
        then.setTime(date);
        boolean sameDay = now.get(1) == then.get(1) && now.get(6) == then.get(6);
        if (sameDay) {
            String str = timeFormatter.format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        Calendar yesterday = Calendar.getInstance();
        yesterday.add(6, -1);
        boolean isYesterday = yesterday.get(1) == then.get(1) && yesterday.get(6) == then.get(6);
        if (isYesterday) {
            return "Yesterday";
        }
        long daysAgo = (now.getTimeInMillis() - then.getTimeInMillis()) / 86400000;
        if (0 <= daysAgo && daysAgo < 7) {
            String str2 = weekdayFormatter.format(date);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        String str3 = shortDateFormatter.format(date);
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        return str3;
    }

    /* JADX INFO: compiled from: FileBrowserViewModel.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileItem$Companion;", "", "<init>", "()V", "timeFormatter", "Ljava/text/SimpleDateFormat;", "weekdayFormatter", "shortDateFormatter", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/ui/sandbox/FileItem;", "file", "Ljava/io/File;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FileItem from(File file) {
            File target;
            Intrinsics.checkNotNullParameter(file, "file");
            if (!file.exists()) {
                return null;
            }
            boolean isSymlink = Files.isSymbolicLink(file.toPath());
            if (isSymlink) {
                try {
                    target = Files.readSymbolicLink(file.toPath()).toFile();
                    if (!target.isAbsolute()) {
                        target = new File(file.getParentFile(), target.getPath());
                    }
                } catch (Exception e) {
                    target = file;
                }
            } else {
                target = file;
            }
            File resolved = target;
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return new FileItem(file, name, resolved.isDirectory(), isSymlink, resolved.isDirectory() ? 0L : resolved.length(), resolved.lastModified());
        }
    }
}
